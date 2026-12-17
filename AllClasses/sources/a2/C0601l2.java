package a2;

import A.C0029x;
import S.C0480l;
import S.C0488p;
import a.AbstractC0552a;
import o5.C1514n;
import p5.C1553s;
import p5.C1554t;

/* renamed from: a2.l2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0601l2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N1 f8416a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8417b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.a f8418c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8420e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f8421f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S.X f8422l;

    public C0601l2(N1 r12, boolean r22, B5.a r32, String r42, int r52, S.X r6, S.X r7) {
        this.f8416a = r12;
        this.f8417b = r22;
        this.f8418c = r32;
        this.f8419d = r42;
        this.f8420e = r52;
        this.f8421f = r6;
        this.f8422l = r7;
    }

    @Override // B5.f
    public final Object invoke(Object r11, Object r12, Object r13) {
        C0488p r122 = (C0488p) r12;
        int r132 = ((Number) r13).intValue();
        kotlin.jvm.internal.l.g((C0029x) r11, "$this$PageFrame");
        if ((r132 & 17) == 16) goto L5;
    L8:
        N1 r112 = this.f8416a;
        boolean r133 = this.f8417b;
        if (r133 == false) goto L12;
        String r02 = "Location sharing on";
    L11:
        String r14 = r02;
        String r32 = r112.b();
        G2.j(r112.f7916a, r14, null, r32, false, this.f8417b, this.f8418c, r122, 0, 20);
        C1553s r33 = C1553s.f14914a;
        C1554t r42 = C1554t.f14915a;
        G2.c(this.f8419d, r112, this.f8417b, r33, r42, this.f8420e, r122, 27648);
        G2.d("Location", r122, 6);
        if (r133 == false) goto L17;
        String r113 = "Shared with your circle";
    L16:
        String r15 = r113;
        G2.j("Current location", r15, AbstractC0552a.J(), null, false, false, null, r122, 6, 120);
        r122.T(49249715);
        S.X r114 = this.f8421f;
        boolean r134 = r122.f(r114);
        Object r03 = r122.I();
        if (r134 == false) goto L21;
    L22:
        r03 = new X1(this.f8422l, r114, 11);
        r122.c0(r03);
    L23:
        r122.p(false);
        G2.a("Manage Location Sharing", null, true, false, null, (B5.a) r03, r122, 390, 26);
    L25:
        return C1514n.f14137a;
    L21:
        if (r03 != C0480l.f6456a) goto L23;
    L17:
        r113 = "Private to you";
        goto L16
    L12:
        r02 = "Location sharing off";
        goto L11
    L5:
        if (r122.z() == false) goto L8;
        r122.N();
        goto L25
    }
}
