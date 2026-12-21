package com.mymedical.phonediary.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.mymedical.phonediary.data.DiaryRepository;
import com.mymedical.phonediary.worker.CallLogScanWorker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PhoneStateReceiver.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/mymedical/phonediary/receiver/PhoneStateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PhoneStateReceiver extends BroadcastReceiver {
    private static final String TAG = "PhoneStateReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String state;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.PHONE_STATE") && (state = intent.getStringExtra("state")) != null) {
            final Context appContext = context.getApplicationContext();
            if (Intrinsics.areEqual(state, TelephonyManager.EXTRA_STATE_RINGING)) {
                final String number = intent.getStringExtra("incoming_number");
                String str = number;
                if (str == null || StringsKt.isBlank(str)) {
                    return;
                }
                final BroadcastReceiver.PendingResult pending = goAsync();
                new Thread(new Runnable() { // from class: com.mymedical.phonediary.receiver.PhoneStateReceiver$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        PhoneStateReceiver.onReceive$lambda$0(appContext, number, pending);
                    }
                }).start();
                return;
            }
            if (Intrinsics.areEqual(state, TelephonyManager.EXTRA_STATE_IDLE)) {
                CallLogScanWorker.Companion companion = CallLogScanWorker.INSTANCE;
                Intrinsics.checkNotNull(appContext);
                companion.runAfterCall(appContext);
                Log.i(TAG, "Call ended. Scan scheduled.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$0(Context $appContext, String $number, BroadcastReceiver.PendingResult $pending) {
        try {
            try {
                DiaryRepository diaryRepository = DiaryRepository.INSTANCE;
                Intrinsics.checkNotNull($appContext);
                DiaryRepository.SaveResult result = diaryRepository.saveIfNew($appContext, $number);
                Log.i(TAG, "Ringing. Result=" + result);
            } catch (Exception e) {
                Log.e(TAG, "Saving the number failed", e);
            }
        } finally {
            $pending.finish();
        }
    }
}
