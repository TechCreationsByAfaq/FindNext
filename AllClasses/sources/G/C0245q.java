package G;

import A.AbstractC0028w;
import B0.AbstractC0053c;
import B0.InterfaceC0063m;
import B0.InterfaceC0066p;
import a.AbstractC0552a;
import c0.AbstractC0782g;
import d4.AbstractC0984a;
import java.util.List;
import o5.C1507g;
import p5.AbstractC1557w;

/* renamed from: G.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0245q implements B0.F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f2573a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f2574b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S0.B f2575c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S0.v f2576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y0.b f2577e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2578f;

    /* JADX WARN: Multi-variable type inference failed */
    public C0245q(W r12, B5.c r22, S0.B r32, S0.v r42, Y0.b r52, int r6) {
        this.f2573a = r12;
        this.f2574b = (kotlin.jvm.internal.m) r22;
        this.f2575c = r32;
        this.f2576d = r42;
        this.f2577e = r52;
        this.f2578f = r6;
    }

    @Override // B0.F
    public final int c(InterfaceC0063m r12, List r22, int r32) {
        W r23 = this.f2573a;
        r23.f2381a.a(r12.getLayoutDirection());
        B3.G r13 = r23.f2381a.j;
        if (r13 == null) goto L7;
        return T.k(r13.j());
    L7:
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    @Override // B0.F
    public final /* synthetic */ int d(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.h(this, r12, r22, r32);
    }

    @Override // B0.F
    public final /* synthetic */ int e(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.k(this, r12, r22, r32);
    }

    /* JADX WARN: Type inference failed for: r2v20, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // B0.F
    public final B0.G i(B0.H r31, List r32, long r33) {
        W r11 = this.f2573a;
        AbstractC0782g r22 = c0.r.c();
        if (r22 == null) goto L5;
        B5.c r34 = r22.f();
    L6:
        AbstractC0782g r42 = c0.r.d(r22);
        y0 r10 = r11.d();     // Catch: Throwable -> L99
        c0.r.g(r22, r42, r34);
        if (r10 == null) goto L11;
        M0.G r9 = r10.f2685a;
    L12:
        e0 r23 = r11.f2381a;
        Y0.k r8 = r31.getLayoutDirection();
        int r35 = r23.f2464f;
        boolean r43 = r23.f2463e;
        int r52 = r23.f2461c;
        if (r9 == null) goto L48;
        M0.n r7 = r9.f3703b;
        if (r7.f3761a.c() == true) goto L48;
        M0.F r6 = r9.f3702a;
        if (kotlin.jvm.internal.l.c(r6.f3694a, r23.f2459a) == false) goto L48;
        if (r6.f3695b.c(r23.f2460b) == false) goto L48;
        if (kotlin.jvm.internal.l.c(r6.f3696c, r23.f2466i) == false) goto L48;
        if (r6.f3697d != r52) goto L48;
        if (r6.f3698e != r43) goto L48;
        if (T3.A.u(r6.f3699f, r35) == false) goto L48;
        if (kotlin.jvm.internal.l.c(r6.g, r23.g) == false) goto L48;
        if (r6.f3700h != r8) goto L48;
        if (kotlin.jvm.internal.l.c(r6.f3701i, r23.f2465h) == false) goto L48;
        int r12 = Y0.a.j(r33);
        long r02 = r6.j;
        if (r12 != Y0.a.j(r02)) goto L48;
        if (r43 == true) goto L44;
        if (T3.A.u(r35, 2) == true) goto L44;
    L47:
        W r20 = r11;
        y0 r18 = r10;
        M0.G r21 = r9;
        M0.G r44 = new M0.G(new M0.F(r6.f3694a, r23.f2460b, r6.f3696c, r6.f3697d, r6.f3698e, r6.f3699f, r6.g, r6.f3700h, r6.f3701i, r33), r7, AbstractC0552a.z(r33, I2.b.g(T.k(r7.f3764d), T.k(r7.f3765e))));
    L81:
        long r13 = r44.f3704c;
        Integer r03 = Integer.valueOf((int) (r13 >> 32));
        Integer r14 = Integer.valueOf((int) (r13 & 4294967295L));
        int r04 = r03.intValue();
        int r15 = r14.intValue();
        if (kotlin.jvm.internal.l.c(r21, r44) == false) goto L84;
        C0245q r53 = this;
        W r36 = r20;
    L90:
        if (r53.f2578f != 1) goto L92;
        int r122 = T.k(r44.f3703b.b(0));
    L93:
        r36.g.setValue(new Y0.e(r53.f2577e.c0(r122)));
        return r31.i(r04, r15, AbstractC1557w.Z(new C1507g[]{new C1507g(AbstractC0053c.f453a, Integer.valueOf(Math.round(r44.f3705d))), new C1507g(AbstractC0053c.f454b, Integer.valueOf(Math.round(r44.f3706e)))}), C0236h.f2474c);
    L92:
        r122 = 0;
        goto L93
    L84:
        if (r18 == null) goto L86;
        InterfaceC0066p r37 = r18.f2687c;
    L87:
        y0 r24 = new y0(r44, r37);
        r36 = r20;
        r36.f2388i.setValue(r24);
        r36.f2394p = false;
        r53 = this;
        r53.f2574b.invoke(r44);
        T.q(r36, r53.f2575c, r53.f2576d);
        goto L90
    L86:
        r37 = null;
    L44:
        if (Y0.a.h(r33) != Y0.a.h(r02)) goto L48;
        if (Y0.a.g(r33) == Y0.a.g(r02)) goto L47;
    L48:
        r21 = r9;
        r18 = r10;
        r20 = r11;
        r23.a(r8);
        int r05 = Y0.a.j(r33);
        int r16 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        if (r43 == true) goto L53;
        if (T3.A.u(r35, 2) == true) goto L53;
    L55:
        int r62 = Integer.MAX_VALUE;
    L56:
        if (r43 == false) goto L58;
    L60:
        int r26 = r52;
    L62:
        if (r05 == r62) goto L67;
        B3.G r54 = r23.j;
        if (r54 == null) goto L98;
        r62 = AbstractC0984a.w(T.k(r54.j()), r05, r62);
        goto L67
    L98:
        throw new IllegalStateException("layoutIntrinsics must be called first");
    L67:
        B3.G r55 = r23.j;
        if (r55 == null) goto L96;
        int r45 = Y0.a.g(r33);
        int r102 = Math.min(0, 262142);
        if (r62 != Integer.MAX_VALUE) goto L72;
        int r63 = Integer.MAX_VALUE;
    L73:
        if (r63 != Integer.MAX_VALUE) goto L75;
        int r72 = r102;
    L76:
        int r73 = AbstractC0552a.t(r72);
        if (r45 == Integer.MAX_VALUE) goto L80;
        r16 = Math.min(r73, r45);
    L80:
        M0.n r06 = new M0.n(r55, AbstractC0552a.k(r102, r63, Math.min(r73, 0), r16), r26, T3.A.u(r35, 2));
        r44 = new M0.G(new M0.F(r23.f2459a, r23.f2460b, r23.f2466i, r23.f2461c, r23.f2463e, r23.f2464f, r23.g, r8, r23.f2465h, r33), r06, AbstractC0552a.z(r33, I2.b.g(T.k(r06.f3764d), T.k(r06.f3765e))));
        goto L81
    L75:
        r72 = r63;
        goto L76
    L72:
        r63 = Math.min(r62, 262142);
        goto L73
    L96:
        throw new IllegalStateException("layoutIntrinsics must be called first");
    L58:
        if (T3.A.u(r35, 2) == false) goto L60;
        r26 = 1;
    L53:
        if (Y0.a.d(r33) == false) goto L55;
        r62 = Y0.a.h(r33);
        goto L56
    L11:
        r9 = null;
    L99:
        th = move-exception;
        c0.r.g(r22, r42, r34);
        throw th;
    L5:
        r34 = null;
        goto L6
    }

    @Override // B0.F
    public final /* synthetic */ int j(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.b(this, r12, r22, r32);
    }
}
