package com.google.android.play.core.integrity;

import V2.A;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
abstract class bm extends A {

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ bn f10602f;

    public bm(bn r12, TaskCompletionSource r22) {
        this.f10602f = r12;
        super(r22);
    }

    @Override // V2.A
    public final void a(Exception r32) {
        if ((r32 instanceof V2.f) == true) goto L7;
        super.a(r32);
        return;
    L7:
        if (bn.k(this.f10602f) == false) goto L10;
        super.a(new StandardIntegrityException(-2, r32));
        return;
    L10:
        super.a(new StandardIntegrityException(-9, r32));
    }
}
