package a2;

import A.AbstractC0005b;
import A.AbstractC0028w;
import A.C0029x;
import S.C0480l;
import S.C0488p;
import a.AbstractC0552a;
import e0.C1003n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import o5.C1514n;
import r0.C1628f;

/* renamed from: a2.h2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0585h2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8326a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f8327b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8328c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N1 f8330e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f8331f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f8332l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.X f8333m;

    public C0585h2(ArrayList r12, S.X r22, String r32, String r42, N1 r52, S.X r6, LinkedHashMap r7, S.X r8) {
        this.f8326a = r12;
        this.f8327b = r22;
        this.f8328c = r32;
        this.f8329d = r42;
        this.f8330e = r52;
        this.f8331f = r6;
        this.f8332l = r7;
        this.f8333m = r8;
    }

    @Override // B5.f
    public final Object invoke(Object r23, Object r24, Object r25) {
        C0029x r12 = (C0029x) r23;
        C0488p r122 = (C0488p) r24;
        int r22 = ((Number) r25).intValue();
        kotlin.jvm.internal.l.g(r12, "$this$PageFrame");
        if ((r22 & 6) != 0) goto L10;
        if (r122.f(r12) == false) goto L7;
        int r32 = 4;
    L8:
        r22 = r22 | r32;
        goto L10
    L7:
        r32 = 2;
    L10:
        if ((r22 & 19) == 18) goto L12;
    L15:
        ArrayList r13 = this.f8326a;
        boolean r26 = r13.isEmpty();
        C1003n r14 = C1003n.f11167a;
        Object r15 = C0480l.f6456a;
        S.X r11 = this.f8327b;
        S.X r9 = this.f8331f;
        if (r26 == false) goto L22;
        r122.T(1535191333);
        G2.e(I2.b.E(), "Protect your phone", "Connect with a family member so they can view your last shared location.", false, r122, 432, 8);
        G2.j("Location tracking", "View the last shared phone location", AbstractC0552a.J(), null, false, false, null, r122, 54, 120);
        G2.j("No connected members yet", "Invite a family member to get started.", v0.c.P(), null, true, false, null, r122, 24630, 104);
        AbstractC0005b.b(r122, AbstractC0028w.y(r12, r14, 1.0f));
        r122.T(49540006);
        boolean r16 = r122.f(r11);
        Object r27 = r122.I();
        if (r16 == true) goto L20;
        if (r27 == r15) goto L20;
    L21:
        r122.p(false);
        G2.a("Invite Members", null, false, false, null, (B5.a) ((I5.e) r27), r122, 6, 30);
        r122.p(false);
    L49:
        return C1514n.f14137a;
    L20:
        r27 = new C0569d2(r9, r11, 3);
        r122.c0(r27);
        goto L21
    L22:
        r122.T(1535814650);
        C1628f r42 = v0.c.P();
        S.X r20 = r11;
        G2.j(this.f8328c, this.f8329d, r42, null, true, false, null, r122, 24576, 104);
        G2.d("Connected devices", r122, 6);
        r122.T(49547614);
        Iterator r132 = r13.iterator();
    L24:
        if (r132.hasNext() == false) goto L37;
        C0598l r43 = (C0598l) r132.next();
        String r28 = r43.f8398a;
        boolean r92 = this.f8332l.containsKey(r28);
        String r29 = S0.r.u(new StringBuilder(), r43.f8399b, "’s Phone");
        if (r92 == false) goto L29;
        String r33 = "Location sharing on";
    L28:
        String r10 = r33;
        C1628f r112 = I2.b.E();
        r122.T(363725583);
        Object r52 = this.f8333m;
        S.X r8 = r20;
        boolean r34 = (r122.f(r52) | r122.f(r43)) | r122.f(r8);
        Object r6 = r122.I();
        if (r34 == true) goto L35;
        if (r6 == r15) goto L35;
        C0029x r17 = r12;
        S.X r18 = r8;
        Iterator r232 = r132;
    L36:
        r122.p(false);
        G2.j(r29, r10, r112, null, false, r92, (B5.a) r6, r122, 0, 24);
        r132 = r232;
        r20 = r18;
        r12 = r17;
    L35:
        r232 = r132;
        r17 = r12;
        r18 = r8;
        Object r7 = new M(r43, r52, r9, r8, 5);
        r122.c0(r7);
        r6 = r7;
        goto L36
    L29:
        r33 = "Location unavailable";
        goto L28
    L37:
        C0029x r172 = r12;
        S.X r19 = r20;
        r122.p(false);
        N1 r210 = this.f8330e;
        String r211 = S0.r.u(new StringBuilder(), r210.f7916a, "’s Phone (You)");
        C1628f r44 = I2.b.E();
        r122.T(49566384);
        boolean r35 = r122.f(r19);
        Object r53 = r122.I();
        if (r35 == true) goto L42;
        if (r53 == r15) goto L42;
        S.X r113 = r9;
    L43:
        r122.p(false);
        S.X r133 = r113;
        G2.j(r211, "Your connected device", r44, null, false, false, (B5.a) r53, r122, 48, 56);
        G2.f("Only phones sharing location in your circle can be located. Availability may change.", false, 0, r122, 6, 6);
        AbstractC0005b.b(r122, AbstractC0028w.y(r172, r14, 1.0f));
        r122.T(49575334);
        boolean r212 = r122.f(r19);
        Object r36 = r122.I();
        if (r212 == true) goto L46;
        if (r36 == r15) goto L46;
    L47:
        r122.p(false);
        G2.a("Invite Another Member", null, true, false, null, (B5.a) ((I5.e) r36), r122, 390, 26);
        r122.p(false);
    L46:
        r36 = new C0569d2(r133, r19, 4);
        r122.c0(r36);
    L42:
        r113 = r9;
        r53 = new X1(r113, r19, 9);
        r122.c0(r53);
        goto L43
    L12:
        if (r122.z() == false) goto L15;
        r122.N();
        goto L49
    }
}
