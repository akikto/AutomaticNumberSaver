package com.mymedical.phonediary.util;

import android.content.Context;
import android.database.Cursor;
import android.provider.CallLog;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.mymedical.phonediary.data.DiaryRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: CallLogScanner.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mymedical/phonediary/util/CallLogScanner;", "", "<init>", "()V", "TAG", "", "LOOKBACK_MS", "", "scan", "", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CallLogScanner {
    public static final CallLogScanner INSTANCE = new CallLogScanner();
    private static final long LOOKBACK_MS = 21600000;
    private static final String TAG = "CallLogScanner";

    private CallLogScanner() {
    }

    public final synchronized int scan(Context context) {
        Throwable th;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ContextCompat.checkSelfPermission(context, "android.permission.READ_CALL_LOG") != 0) {
            Log.w(TAG, "READ_CALL_LOG not granted, scan skipped");
            return 0;
        }
        DiaryRepository.INSTANCE.ensureCheckpoint(context);
        long checkpoint = DiaryRepository.INSTANCE.getCheckpoint(context);
        long newest = checkpoint;
        int saved = 0;
        long windowStart = RangesKt.coerceAtLeast(checkpoint - LOOKBACK_MS, 0L);
        String[] projection = {"number", "date", "duration"};
        String[] args = {String.valueOf(windowStart), "1", "3", "5"};
        Cursor query = context.getContentResolver().query(CallLog.Calls.CONTENT_URI, projection, "date > ? AND type IN (?, ?, ?)", args, "date ASC");
        if (query != null) {
            Cursor cursor = query;
            try {
                Cursor cursor2 = cursor;
                int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("number");
                int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("date");
                int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("duration");
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(columnIndexOrThrow2) + (cursor2.getLong(columnIndexOrThrow3) * 1000);
                    if (j > checkpoint) {
                        long checkpoint2 = checkpoint;
                        try {
                            if (DiaryRepository.INSTANCE.saveIfNew(context, cursor2.getString(columnIndexOrThrow)) == DiaryRepository.SaveResult.SAVED) {
                                saved++;
                            }
                            if (j > newest) {
                                newest = j;
                                checkpoint = checkpoint2;
                            } else {
                                checkpoint = checkpoint2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(cursor, th);
                                throw th3;
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th4) {
                th = th4;
            }
        }
        DiaryRepository.INSTANCE.advanceCheckpoint(context, Math.min(newest, System.currentTimeMillis()));
        Log.i(TAG, "Scan finished, new numbers saved: " + saved);
        return saved;
    }
}
