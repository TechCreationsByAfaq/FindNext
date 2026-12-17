package c1;

import B0.InterfaceC0066p;
import E0.RunnableC0225z;
import android.os.Handler;
import android.os.Looper;
import o5.C1514n;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9763a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f9764b;

    public /* synthetic */ h(s r12, int r22) {
        this.f9763a = r22;
        this.f9764b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f9763a) {
            case 0: goto L18;
            case 1: goto L16;
            default: goto L4;
        };
    L4:
        B5.a r43 = (B5.a) r42;
        s r02 = this.f9764b;
        Handler r12 = r02.getHandler();
        if (r12 == null) goto L7;
        Looper r13 = r12.getLooper();
    L9:
        if (r13 != Looper.myLooper()) goto L11;
        r43.invoke();
    L15:
        return C1514n.f14137a;
    L11:
        Handler r03 = r02.getHandler();
        if (r03 == null) goto L15;
        r03.post(new RunnableC0225z(r43, 3));
        goto L15
    L7:
        r13 = null;
        goto L9
    L16:
        Y0.j r44 = new Y0.j(((Y0.j) r42).f7359a);
        s r04 = this.f9764b;
        r04.m3setPopupContentSizefhxjrPA(r44);
        r04.l();
        return C1514n.f14137a;
    L18:
        InterfaceC0066p r45 = ((InterfaceC0066p) r42).k();
        kotlin.jvm.internal.l.d(r45);
        this.f9764b.k(r45);
        return C1514n.f14137a;
    }
}
