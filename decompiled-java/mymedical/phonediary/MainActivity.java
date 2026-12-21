package com.mymedical.phonediary;

import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.getcapacitor.Bridge;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginHandle;
import com.mymedical.phonediary.plugin.DiaryNativePlugin;
import com.mymedical.phonediary.worker.CallLogScanWorker;
import kotlin.Metadata;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mymedical/phonediary/MainActivity;", "Lcom/getcapacitor/BridgeActivity;", "<init>", "()V", "interceptBack", "", "getInterceptBack", "()Z", "setInterceptBack", "(Z)V", "backCallbackAdded", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onResume", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MainActivity extends BridgeActivity {
    private boolean backCallbackAdded;
    private volatile boolean interceptBack;

    public final boolean getInterceptBack() {
        return this.interceptBack;
    }

    public final void setInterceptBack(boolean z) {
        this.interceptBack = z;
    }

    @Override // com.getcapacitor.BridgeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        registerPlugin(DiaryNativePlugin.class);
        super.onCreate(savedInstanceState);
        CallLogScanWorker.INSTANCE.schedulePeriodic(this);
    }

    @Override // com.getcapacitor.BridgeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (!this.backCallbackAdded) {
            this.backCallbackAdded = true;
            getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mymedical.phonediary.MainActivity$onStart$1
                {
                    super(true);
                }

                @Override // androidx.activity.OnBackPressedCallback
                public void handleOnBackPressed() {
                    Bridge bridge;
                    PluginHandle plugin;
                    bridge = MainActivity.this.bridge;
                    Plugin pluginHandle = (bridge == null || (plugin = bridge.getPlugin("DiaryNative")) == null) ? null : plugin.getInstance();
                    DiaryNativePlugin plugin2 = pluginHandle instanceof DiaryNativePlugin ? (DiaryNativePlugin) pluginHandle : null;
                    if (MainActivity.this.getInterceptBack() && plugin2 != null) {
                        plugin2.emitBackPressed();
                    } else {
                        MainActivity.this.finish();
                    }
                }
            });
        }
    }

    @Override // com.getcapacitor.BridgeActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CallLogScanWorker.INSTANCE.runNow(this);
    }
}
