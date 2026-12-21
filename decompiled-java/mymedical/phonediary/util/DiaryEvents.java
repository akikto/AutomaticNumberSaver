package com.mymedical.phonediary.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: DiaryEvents.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0006\u0010\t\u001a\u00020\u0006R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mymedical/phonediary/util/DiaryEvents;", "", "<init>", "()V", "listener", "Lkotlin/Function0;", "", "setListener", "newListener", "notifyChanged", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DiaryEvents {
    public static final DiaryEvents INSTANCE = new DiaryEvents();
    private static volatile Function0<Unit> listener;

    private DiaryEvents() {
    }

    public final void setListener(Function0<Unit> newListener) {
        listener = newListener;
    }

    public final void notifyChanged() {
        try {
            Function0<Unit> function0 = listener;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Exception e) {
        }
    }
}
