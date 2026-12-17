package a2;

import S.C0461b0;
import S.C0480l;
import S.C0488p;
import java.util.Iterator;
import o5.C1507g;
import o5.C1514n;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class E1 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7740a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0461b0 f7741b;

    public /* synthetic */ E1(C0461b0 r12, int r22) {
        this.f7740a = r22;
        this.f7741b = r12;
    }

    @Override // B5.f
    public final Object invoke(Object r25, Object r26, Object r27) {
        C1514n r32 = C1514n.f14137a;
        S.Q r42 = C0480l.f6456a;
        C0461b0 r52 = this.f7741b;
        switch(this.f7740a) {
            case 0: goto L42;
            case 1: goto L23;
            default: goto L4;
        };
    L4:
        C0488p r15 = (C0488p) r26;
        int r13 = ((Number) r27).intValue();
        kotlin.jvm.internal.l.g((A.U) r25, "$this$FlowRow");
        if ((r13 & 17) == 16) goto L7;
    L10:
        Iterator r12 = AbstractC1546l.e0(new Integer[]{15, 30, 60}).iterator();
    L12:
        if (r12.hasNext() == false) goto L22;
        int r22 = ((Number) r12.next()).intValue();
        if (r52.f() != r22) goto L16;
        boolean r132 = true;
    L17:
        r15.T(-18424156);
        boolean r6 = r15.f(r52) | r15.d(r22);
        Object r7 = r15.I();
        if (r6 == true) goto L20;
        if (r7 == r42) goto L20;
    L21:
        r15.p(false);
        C0488p r62 = r15;
        P.F.a(r132, (B5.a) r7, a0.f.b(-901470783, new D1(r22, 1), r15), null, false, null, null, null, null, r62, 384);
        r15 = r62;
    L20:
        r7 = new C1(r22, r52, 2);
        r15.c0(r7);
        goto L21
    L16:
        r132 = false;
    L22:
        return r32;
    L7:
        if (r15.z() == false) goto L10;
        r15.N();
        goto L22
    L23:
        C0488p r152 = (C0488p) r26;
        int r133 = ((Number) r27).intValue();
        kotlin.jvm.internal.l.g((A.U) r25, "$this$FlowRow");
        if ((r133 & 17) == 16) goto L26;
    L29:
        Iterator r14 = AbstractC1546l.e0(new C1507g[]{new C1507g(15, "15 min"), new C1507g(60, "1 hour"), new C1507g(480, "8 hours")}).iterator();
    L31:
        if (r14.hasNext() == false) goto L41;
        C1507g r23 = (C1507g) r14.next();
        int r63 = ((Number) r23.f14126a).intValue();
        String r24 = (String) r23.f14127b;
        if (r52.f() != r63) goto L35;
        boolean r134 = true;
    L36:
        r152.T(-18432576);
        boolean r72 = r152.f(r52) | r152.d(r63);
        Object r8 = r152.I();
        if (r72 == true) goto L39;
        if (r8 == r42) goto L39;
    L40:
        r152.p(false);
        C0488p r64 = r152;
        P.F.a(r134, (B5.a) r8, a0.f.b(-1721344067, new T2(r24, 1), r152), null, false, null, null, null, null, r64, 384);
        r152 = r64;
    L39:
        r8 = new C1(r63, r52, 1);
        r152.c0(r8);
        goto L40
    L35:
        r134 = false;
    L41:
        return r32;
    L26:
        if (r152.z() == false) goto L29;
        r152.N();
        goto L41
    L42:
        C0488p r28 = (C0488p) r26;
        int r122 = ((Number) r27).intValue();
        kotlin.jvm.internal.l.g((A.U) r25, "$this$FlowRow");
        if ((r122 & 17) == 16) goto L45;
    L48:
        Iterator r16 = AbstractC1546l.e0(new Integer[]{150, 250, 500}).iterator();
    L50:
        if (r16.hasNext() == false) goto L60;
        int r65 = ((Number) r16.next()).intValue();
        if (r52.f() != r65) goto L54;
        boolean r123 = true;
    L55:
        r28.T(-1547107639);
        boolean r73 = r28.f(r52) | r28.d(r65);
        Object r82 = r28.I();
        if (r73 == true) goto L58;
        if (r82 == r42) goto L58;
    L59:
        r28.p(false);
        P.F.a(r123, (B5.a) r82, a0.f.b(512994297, new D1(r65, 0), r28), null, false, null, null, null, null, r28, 384);
    L58:
        r82 = new C1(r65, r52, 0);
        r28.c0(r82);
        goto L59
    L54:
        r123 = false;
    L60:
        return r32;
    L45:
        if (r28.z() == false) goto L48;
        r28.N();
        goto L60
    }
}
