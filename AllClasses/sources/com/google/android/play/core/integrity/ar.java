package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* loaded from: classes.dex */
final class ar extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ as f10557a;

    public ar(as r12, Handler r22) {
        this.f10557a = r12;
        super(r22);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int r32, Bundle r42) {
        if (r32 != 1) goto L5;
        this.f10557a.f10558a.trySetResult(3);
        return;
    L5:
        if (r32 == 2) goto L10;
        if (r32 == 3) goto L8;
        return;
    L8:
        this.f10557a.f10558a.trySetResult(1);
        return;
    L10:
        this.f10557a.f10558a.trySetResult(2);
    }
}
