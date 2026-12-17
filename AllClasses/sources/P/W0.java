package P;

import L5.C0309n;
import S.C0464d;
import S.C0467e0;
import s5.AbstractC1693g;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class W0 {

    /* renamed from: a, reason: collision with root package name */
    public final U5.d f4986a;

    /* renamed from: b, reason: collision with root package name */
    public final C0467e0 f4987b;

    public W0() {
        this.f4986a = new U5.d();
        this.f4987b = C0464d.M(null, S.Q.f6396f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [P.U0] */
    /* JADX WARN: Type inference failed for: r9v10, types: [U5.a] */
    public final Object a(U0 r9, AbstractC1783c r10) {
        if ((r10 instanceof V0) == false) goto L7;
        V0 r02 = (V0) r10;
        int r12 = r02.f4978f;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4978f = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f4976d;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4978f;
        if (r22 == 0) goto L20;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        U5.a r92 = r02.f4975c;
        W0 r03 = r02.f4973a;
        K2.h.R(r102);     // Catch: Throwable -> L15
    L28:
        r03.f4987b.setValue(null);     // Catch: Throwable -> L35
        ((U5.d) r92).e(null);
        return r102;
    L15:
        Throwable th = th;
    L33:
        r03.f4987b.setValue(null);     // Catch: Throwable -> L35
        throw th;     // Catch: Throwable -> L35
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        ?? r93 = r02.f4975c;
        U0 r23 = r02.f4974b;
        W0 r6 = r02.f4973a;
        K2.h.R(r102);
        U5.d r103 = r93;
        U0 r94 = r23;
    L39:
        r02.f4973a = r6;     // Catch: Throwable -> L31
        r02.f4974b = r94;     // Catch: Throwable -> L31
        r02.f4975c = r103;     // Catch: Throwable -> L31
        r02.f4978f = 2;     // Catch: Throwable -> L31
        C0309n r24 = new C0309n(1, AbstractC1693g.H(r02));     // Catch: Throwable -> L31
        r24.s();     // Catch: Throwable -> L31
        T0 r04 = new T0(r94, r24);     // Catch: Throwable -> L31
        r6.f4987b.setValue(r04);     // Catch: Throwable -> L31
        Object r95 = r24.r();     // Catch: Throwable -> L31
        if (r95 != r13) goto L27;
        return r13;
    L27:
        r03 = r6;
        U5.d r7 = r103;
        r102 = r95;
        r92 = r7;
    L31:
        th = move-exception;
        r03 = r6;
        th = th;
        goto L33
    L20:
        K2.h.R(r102);
        r02.f4973a = this;
        r02.f4974b = r9;
        r103 = this.f4986a;
        r02.f4975c = r103;
        r02.f4978f = 1;
        if (r103.c(r02) != r13) goto L23;
        return r13;
    L23:
        r6 = this;
        r94 = r9;
    L35:
        th = move-exception;
        ((U5.d) r9).e(null);
        throw th;
    L7:
        r02 = new V0(this, r10);
        goto L8
    }
}
