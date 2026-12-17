package O5;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* renamed from: O5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0387m implements InterfaceC0382h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C.y f4715a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D1.r f4716b;

    public C0387m(C.y r12, D1.r r22) {
        this.f4715a = r12;
        this.f4716b = r22;
    }

    @Override // O5.InterfaceC0382h
    public final Object k(InterfaceC0383i r9, InterfaceC1690d r10) {
        if ((r10 instanceof C0386l) == false) goto L7;
        C0386l r02 = (C0386l) r10;
        int r12 = r02.f4711b;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4711b = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f4710a;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4711b;
        if (r22 == 0) goto L26;
        if (r22 == 1) goto L21;
        if (r22 == 2) goto L20;
        if (r22 != 3) goto L19;
        P5.t r92 = (P5.t) r02.f4713d;
        K2.h.R(r102);     // Catch: Throwable -> L16
    L36:
        r92.releaseIntercepted();
        return C1514n.f14137a;
    L16:
        Throwable th = th;
    L40:
        r92.releaseIntercepted();
        throw th;
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        Throwable r93 = (Throwable) r02.f4713d;
        K2.h.R(r102);
        throw r93;
    L21:
        r9 = r02.f4714e;
        C0387m r23 = (C0387m) r02.f4713d;
        K2.h.R(r102);     // Catch: Throwable -> L24
    L31:
        P5.t r103 = new P5.t(r9, r02.getContext());
        D1.r r94 = r23.f4716b;     // Catch: Throwable -> L38
        r02.f4713d = r103;     // Catch: Throwable -> L38
        r02.f4714e = null;     // Catch: Throwable -> L38
        r02.f4711b = 3;     // Catch: Throwable -> L38
        if (r94.invoke(r103, null, r02) != r13) goto L35;
        return r13;
    L35:
        r92 = r103;
    L38:
        th = move-exception;
        th = th;
        r92 = r103;
    L24:
        th = th;
    L44:
        U r104 = new U(th);
        D1.r r24 = r23.f4716b;
        r02.f4713d = th;
        r02.f4714e = null;
        r02.f4711b = 2;
        if (H.c(r104, r24, th, r02) != r13) goto L56;
        return r13;
    L56:
        throw th;
    L26:
        K2.h.R(r102);
        C.y r105 = this.f4715a;     // Catch: Throwable -> L42
        r02.f4713d = this;     // Catch: Throwable -> L42
        r02.f4714e = r9;     // Catch: Throwable -> L42
        r02.f4711b = 1;     // Catch: Throwable -> L42
        if (r105.k(r9, r02) != r13) goto L30;
        return r13;
    L30:
        r23 = this;
    L42:
        th = th;
        r23 = this;
    L7:
        r02 = new C0386l(this, r10);
        goto L8
    }
}
