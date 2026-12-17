package androidx.lifecycle;

import B3.RunnableC0081f;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import c.AbstractActivityC0756l;
import c.C0741G;
import c.C0751g;
import c.C0764t;
import c.RunnableC0748d;
import o5.C1514n;

/* loaded from: classes.dex */
public final class S extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0756l f9366b;

    public /* synthetic */ S(AbstractActivityC0756l r12, int r22) {
        this.f9365a = r22;
        this.f9366b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f9365a) {
            case 0: goto L22;
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            default: goto L4;
        };
    L4:
        AbstractActivityC0756l r22 = this.f9366b;
        C0741G r02 = new C0741G(new RunnableC0748d(r22, 1));
        if (Build.VERSION.SDK_INT >= 33) goto L7;
    L10:
        return r02;
    L7:
        if (kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper()) == true) goto L9;
        new Handler(Looper.getMainLooper()).post(new RunnableC0081f(8, r22, r02));
        goto L10
    L9:
        C0751g r12 = new C0751g(r02, r22);
        r22.f11906a.a(r12);
        goto L10
    L11:
        AbstractActivityC0756l r13 = this.f9366b;
        S r23 = new S(r13, 2);
        return new C0764t(r13.f9602f, r23);
    L13:
        this.f9366b.reportFullyDrawn();
        return C1514n.f14137a;
    L15:
        AbstractActivityC0756l r14 = this.f9366b;
        Application r24 = r14.getApplication();
        if (r14.getIntent() == null) goto L18;
        Bundle r32 = r14.getIntent().getExtras();
    L20:
        return new V(r24, r14, r32);
    L18:
        r32 = null;
        goto L20
    L22:
        return Q.f(this.f9366b);
    }
}
