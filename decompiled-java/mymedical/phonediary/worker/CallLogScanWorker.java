package com.mymedical.phonediary.worker;

import android.content.Context;
import android.util.Log;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.mymedical.phonediary.util.CallLogScanner;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CallLogScanWorker.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/mymedical/phonediary/worker/CallLogScanWorker;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "Companion", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CallLogScanWorker extends Worker {
    private static final long AFTER_CALL_DELAY_SECONDS = 5;
    private static final String AFTER_CALL_NAME = "call_log_after_call_scan";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ONE_TIME_NAME = "call_log_one_time_scan";
    private static final long PERIODIC_MINUTES = 15;
    private static final String PERIODIC_NAME = "call_log_periodic_scan";
    private static final String TAG = "CallLogScanWorker";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallLogScanWorker(Context context, WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        try {
            CallLogScanner callLogScanner = CallLogScanner.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            callLogScanner.scan(applicationContext);
            ListenableWorker.Result success = ListenableWorker.Result.success();
            Intrinsics.checkNotNull(success);
            return success;
        } catch (Exception e) {
            Log.e(TAG, "Call log scan failed", e);
            ListenableWorker.Result retry = ListenableWorker.Result.retry();
            Intrinsics.checkNotNull(retry);
            return retry;
        }
    }

    /* compiled from: CallLogScanWorker.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mymedical/phonediary/worker/CallLogScanWorker$Companion;", "", "<init>", "()V", "TAG", "", "PERIODIC_NAME", "ONE_TIME_NAME", "AFTER_CALL_NAME", "AFTER_CALL_DELAY_SECONDS", "", "PERIODIC_MINUTES", "schedulePeriodic", "", "context", "Landroid/content/Context;", "runAfterCall", "runNow", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void schedulePeriodic(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            PeriodicWorkRequest request = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) CallLogScanWorker.class, CallLogScanWorker.PERIODIC_MINUTES, TimeUnit.MINUTES).build();
            WorkManager.INSTANCE.getInstance(context).enqueueUniquePeriodicWork(CallLogScanWorker.PERIODIC_NAME, ExistingPeriodicWorkPolicy.KEEP, request);
        }

        public final void runAfterCall(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            OneTimeWorkRequest request = new OneTimeWorkRequest.Builder((Class<? extends ListenableWorker>) CallLogScanWorker.class).setInitialDelay(CallLogScanWorker.AFTER_CALL_DELAY_SECONDS, TimeUnit.SECONDS).build();
            WorkManager.INSTANCE.getInstance(context).enqueueUniqueWork(CallLogScanWorker.AFTER_CALL_NAME, ExistingWorkPolicy.REPLACE, request);
        }

        public final void runNow(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            OneTimeWorkRequest request = new OneTimeWorkRequest.Builder((Class<? extends ListenableWorker>) CallLogScanWorker.class).build();
            WorkManager.INSTANCE.getInstance(context).enqueueUniqueWork(CallLogScanWorker.ONE_TIME_NAME, ExistingWorkPolicy.REPLACE, request);
        }
    }
}
