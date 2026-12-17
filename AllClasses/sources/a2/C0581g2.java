package a2;

import A.C0029x;
import S.C0480l;
import S.C0488p;
import a.AbstractC0552a;
import java.util.List;
import o5.C1514n;
import p5.AbstractC1545k;
import p5.AbstractC1546l;

/* renamed from: a2.g2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0581g2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8302a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8303b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0602m f8304c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f8305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f8306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5.c f8307f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S.X f8308l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ P1 f8309m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ P1 f8310n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B5.c f8311o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ S.X f8312p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ S.X f8313q;

    public C0581g2(boolean r12, String r22, C0602m r32, boolean r42, String r52, B5.c r6, S.X r7, P1 r8, P1 r9, B5.c r10, S.X r11, S.X r122) {
        this.f8302a = r12;
        this.f8303b = r22;
        this.f8304c = r32;
        this.f8305d = r42;
        this.f8306e = r52;
        this.f8307f = r6;
        this.f8308l = r7;
        this.f8309m = r8;
        this.f8310n = r9;
        this.f8311o = r10;
        this.f8312p = r11;
        this.f8313q = r122;
    }

    @Override // B5.f
    public final Object invoke(Object r12, Object r13, Object r14) {
        C0488p r132 = (C0488p) r13;
        int r142 = ((Number) r14).intValue();
        kotlin.jvm.internal.l.g((C0029x) r12, "$this$PageFrame");
        if ((r142 & 17) == 16) goto L5;
    L8:
        Object r122 = C0480l.f6456a;
        S.X r143 = this.f8308l;
        if (this.f8302a == false) goto L22;
        r132.T(1534360254);
        C0602m r02 = this.f8304c;
        if (AbstractC1545k.w0(AbstractC1546l.d0((List) r143.getValue()) - 1, (List) r143.getValue()) != P1.f7951s) goto L13;
        boolean r42 = true;
    L14:
        r132.T(49500864);
        Object r15 = r132.I();
        if (r15 != r122) goto L17;
        r15 = new G0(14);
        r132.c0(r15);
    L17:
        B5.a r52 = (B5.a) r15;
        r132.p(false);
        r132.T(49501014);
        B5.c r16 = this.f8307f;
        boolean r22 = r132.f(r16);
        Object r32 = r132.I();
        if (r22 == true) goto L20;
        if (r32 == r122) goto L20;
    L21:
        r132.p(false);
        AbstractC0552a.p(this.f8303b, r02.f8425c, this.f8305d, this.f8306e, r42, r52, (B5.a) r32, r132, 196608);
        r132.p(false);
    L31:
        r132.T(49513092);
        P1 r17 = this.f8309m;
        boolean r03 = r132.f(r17) | r132.f(r143);
        P1 r43 = this.f8310n;
        boolean r04 = (r03 | r132.f(r43)) | r132.f(this.f8311o);
        Object r23 = r132.I();
        if (r04 == true) goto L34;
        if (r23 == r122) goto L34;
    L35:
        r132.p(false);
        G2.a("Done", null, false, false, null, (B5.a) ((I5.e) r23), r132, 6, 30);
    L37:
        return C1514n.f14137a;
    L34:
        Object r123 = new C0557a2(r17, this.f8313q, this.f8312p, r43, this.f8311o, r143, 4);
        r132.c0(r123);
        r23 = r123;
    L20:
        r32 = new G(r16, 12);
        r132.c0(r32);
        goto L21
    L13:
        r42 = false;
        goto L14
    L22:
        r132.T(1534595699);
        G2.f("Join or create a circle before sharing your location.", false, 0, r132, 6, 6);
        r132.T(49507376);
        boolean r05 = r132.f(r143);
        Object r18 = r132.I();
        S.X r10 = this.f8312p;
        if (r05 == true) goto L25;
        if (r18 == r122) goto L25;
    L26:
        r132.p(false);
        G2.a("Join Family", null, false, false, null, (B5.a) r18, r132, 6, 30);
        r132.T(49510438);
        boolean r06 = r132.f(r143);
        Object r19 = r132.I();
        if (r06 == true) goto L29;
        if (r19 == r122) goto L29;
    L30:
        r132.p(false);
        G2.a("Invite Members", null, true, false, null, (B5.a) ((I5.e) r19), r132, 390, 26);
        r132.p(false);
    L29:
        r19 = new C0569d2(r10, r143, 2);
        r132.c0(r19);
    L25:
        r18 = new X1(r10, r143, 8);
        r132.c0(r18);
        goto L26
    L5:
        if (r132.z() == false) goto L8;
        r132.N();
        goto L37
    }
}
