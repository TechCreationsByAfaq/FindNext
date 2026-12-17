package u;

import E0.K0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import e0.C0991b;
import e0.InterfaceC1007r;
import java.util.concurrent.CancellationException;
import l0.C1286n;
import o5.C1514n;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import u5.AbstractC1789i;

/* renamed from: u.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1751d {

    /* renamed from: a, reason: collision with root package name */
    public static final C1761n f15717a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C1762o f15718b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1763p f15719c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1764q f15720d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C1761n f15721e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C1762o f15722f = null;
    public static final C1763p g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final C1764q f15723h = null;

    static {
        f15717a = new C1761n(Float.POSITIVE_INFINITY);
        f15718b = new C1762o(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
        f15719c = new C1763p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
        f15720d = new C1764q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
        f15721e = new C1761n(Float.NEGATIVE_INFINITY);
        f15722f = new C1762o(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        g = new C1763p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        f15723h = new C1764q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    }

    public static C1750c a(float r42) {
        return new C1750c(Float.valueOf(r42), n0.f15798a, Float.valueOf(0.01f), 8);
    }

    public static C1760m b(float r10, float r11) {
        return new C1760m(n0.f15798a, Float.valueOf(r10), new C1761n(r11), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [kotlin.jvm.internal.x] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [u.m] */
    public static final Object c(C1760m r25, InterfaceC1755h r26, long r27, B5.c r29, AbstractC1783c r30) {
        C1760m r9 = r25;
        InterfaceC1755h r02 = r26;
        if ((r30 instanceof X) == false) goto L8;
        X r22 = (X) r30;
        int r32 = r22.f15664f;
        C1760m r42 = -2147483648(0xffffffff80000000, float:-0.0);
        if ((r32 & Integer.MIN_VALUE) == 0) goto L8;
        r22.f15664f = r32 - Integer.MIN_VALUE;
    L7:
        X r10 = r22;
        Object r12 = r10.f15663e;
        EnumC1740a r11 = EnumC1740a.f15587a;
        ?? r23 = r10.f15664f;
        K0 r122 = K0.f1861a;
        if (r23 == 0) goto L23;
        if (r23 == 1) goto L20;
        if (r23 != 2) goto L19;
        kotlin.jvm.internal.x r24 = r10.f15662d;
        B5.c r03 = r10.f15661c;
        InterfaceC1755h r33 = r10.f15660b;
        C1760m r43 = r10.f15659a;
        K2.h.R(r12);     // Catch: CancellationException -> L16
        B5.c r8 = r03;
        r02 = r33;
        r23 = r24;
        r42 = r43;
    L44:
        Object r13 = r23.f12981a;     // Catch: CancellationException -> L16
        kotlin.jvm.internal.l.d(r13);     // Catch: CancellationException -> L16
        if (((Boolean) ((C1758k) r13).f15784i.getValue()).booleanValue() == false) goto L57;
        kotlin.jvm.internal.x r16 = r23;
        Z r14 = new Z(r16, k(r10.getContext()), r02, r42, r8);     // Catch: CancellationException -> L16
        r10.f15659a = r42;     // Catch: CancellationException -> L16
        r10.f15660b = r02;     // Catch: CancellationException -> L16
        r10.f15661c = r8;     // Catch: CancellationException -> L16
        r10.f15662d = r23;     // Catch: CancellationException -> L16
        r10.f15664f = 2;     // Catch: CancellationException -> L16
        if (r02.b() == true) goto L49;
        S.T r52 = new S.T(r14, 3);     // Catch: CancellationException -> L16
        Object r15 = C0464d.H(r10.getContext()).b(r52, r10);     // Catch: CancellationException -> L16
    L54:
        if (r15 != r11) goto L44;
        return r11;
    L49:
        if (r10.getContext().get(r122) != null) goto L52;
        r15 = C0464d.H(r10.getContext()).b(r14, r10);     // Catch: CancellationException -> L16
        goto L54
    L52:
        throw new ClassCastException();     // Catch: CancellationException -> L16
    L57:
        return C1514n.f14137a;
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        kotlin.jvm.internal.x r28 = r10.f15662d;
        B5.c r04 = r10.f15661c;
        InterfaceC1755h r34 = r10.f15660b;
        C1760m r44 = r10.f15659a;
        K2.h.R(r12);     // Catch: CancellationException -> L16
        r8 = r04;
        r02 = r34;
        r23 = r28;
        r42 = r44;
        goto L44
    L23:
        K2.h.R(r12);
        Object r162 = r02.c(0);
        r r18 = r02.g(0);
        kotlin.jvm.internal.x r152 = new kotlin.jvm.internal.x();
        if (r27 == Long.MIN_VALUE) goto L78;
        r8 = r29;
        kotlin.jvm.internal.x r142 = r152;
        C1758k r132 = new C1758k(r162, r26.e(), r18, r27, r26.f(), r27, new K.C(r9, 2));     // Catch: CancellationException -> L58
        j(r132, r27, k(r10.getContext()), r26, r25, r29);     // Catch: CancellationException -> L58
        r142.f12981a = r132;     // Catch: CancellationException -> L58
        r42 = r9;
        r23 = r142;
    L58:
        e = e;
    L59:
        kotlin.jvm.internal.x r210 = r142;
    L62:
        C1758k r17 = (C1758k) r210.f12981a;
        if (r17 == null) goto L66;
        Boolean r35 = Boolean.FALSE;
        r17.f15784i.setValue(r35);
    L66:
        C1758k r19 = (C1758k) r210.f12981a;
        if (r19 != null) goto L69;
    L71:
        throw e;
    L69:
        if (r19.g != r9.f15792d) goto L71;
        r9.f15794f = false;
    L60:
        e = e;
        r142 = r152;
        goto L59
    L78:
        Y r82 = new Y(r152, r162, r26, r18, r25, k(r10.getContext()), r29);     // Catch: CancellationException -> L37
        r10.f15659a = r9;     // Catch: CancellationException -> L37
        r10.f15660b = r02;     // Catch: CancellationException -> L37
        r8 = r29;
        r10.f15661c = r8;     // Catch: CancellationException -> L37
        r10.f15662d = r152;     // Catch: CancellationException -> L37
        r10.f15664f = 1;     // Catch: CancellationException -> L37
        if (r26.b() == true) goto L28;
        S.T r110 = new S.T(r82, 3);     // Catch: CancellationException -> L37
        Object r111 = C0464d.H(r10.getContext()).b(r110, r10);     // Catch: CancellationException -> L37
    L33:
        if (r111 != r11) goto L35;
        return r11;
    L35:
        r42 = r9;
        r23 = r152;
        goto L44
    L28:
        if (r10.getContext().get(r122) != null) goto L31;
        r111 = C0464d.H(r10.getContext()).b(r82, r10);     // Catch: CancellationException -> L37
        goto L33
    L31:
        throw new ClassCastException();     // Catch: CancellationException -> L37
    L37:
        e = e;
        r210 = r152;
    L16:
        e = e;
        r9 = r42;
        r210 = r23;
    L8:
        r22 = new X(r30);
        goto L7
    }

    public static Object d(float r11, InterfaceC1759l r12, B5.e r13, AbstractC1789i r14, int r15) {
        if ((r15 & 8) == 0) goto L5;
        r12 = n(7, null);
    L5:
        InterfaceC1759l r16 = r12;
        m0 r122 = n0.f15798a;
        Float r152 = new Float(0.0f);
        Float r42 = new Float(r11);
        Float r112 = new Float(0.0f);
        g0 r02 = g0.f15754l;
        r r113 = (r) r02.invoke(r112);
        if (r113 != null) goto L8;
        r113 = ((r) r02.invoke(r152)).c();
    L8:
        a0 r6 = new a0(r16, r122, r152, r42, r113);
        Object r114 = c(new C1760m(r122, r152, r113, 56), r6, Long.MIN_VALUE, new S.T(r13), r14);
        EnumC1740a r123 = EnumC1740a.f15587a;
        C1514n r132 = C1514n.f14137a;
        if (r114 == r123) goto L12;
        r114 = r132;
    L12:
        if (r114 == r123) goto L14;
        return r132;
    L14:
        return r114;
    }

    public static final Object e(C1760m r8, C1770x r9, boolean r10, B5.c r11, AbstractC1783c r12) {
        Object r02 = r8.f15790b.getValue();
        r r13 = r8.f15791c;
        C1769w r32 = new C1769w(r9, r8.f15789a, r02, r13);
        if (r10 == false) goto L6;
        long r92 = r8.f15792d;
    L7:
        Object r82 = c(r8, r32, r92, r11, r12);
        if (r82 != EnumC1740a.f15587a) goto L11;
        return r82;
    L11:
        return C1514n.f14137a;
    L6:
        r92 = Long.MIN_VALUE;
        goto L7
    }

    public static final G f(J r9, float r10, C1747F r11, C0488p r12, int r13, int r14) {
        if ((r14 & 8) == 0) goto L6;
        String r142 = "FloatAnimation";
    L5:
        String r52 = r142;
        return g(r9, Float.valueOf(0.0f), Float.valueOf(r10), n0.f15798a, r11, r52, r12, 33208 | ((r13 << 3) & 458752), 0);
    L6:
        r142 = "Location ring expansion";
        goto L5
    }

    public static final G g(J r6, Number r7, Number r8, m0 r9, C1747F r10, String r11, C0488p r12, int r13, int r14) {
        Object r112 = r12.I();
        S.Q r142 = C0480l.f6456a;
        if (r112 != r142) goto L5;
        r112 = new G(r6, r7, r8, r9, r10);
        r12.c0(r112);
    L5:
        G r113 = (G) r112;
        if (((57344 & r13) ^ 24576) <= 16384) goto L10;
        if (r12.h(r10) == false) goto L10;
    L11:
        boolean r92 = true;
    L13:
        Object r132 = r12.I();
        if (r92 == true) goto L16;
        if (r132 == r142) goto L16;
    L17:
        C0464d.i((B5.a) r132, r12);
        boolean r72 = r12.h(r6);
        Object r82 = r12.I();
        if (r72 == true) goto L20;
        if (r82 == r142) goto L20;
    L21:
        C0464d.c(r113, (B5.c) r82, r12);
        return r113;
    L20:
        r82 = new C1286n(2, r6, r113);
        r12.c0(r82);
    L16:
        r132 = new G.C(r7, r113, r8, r10, 2);
        r12.c0(r132);
    L10:
        if ((r13 & 24576) == 16384) goto L11;
        r92 = false;
        goto L13
    }

    public static final r h(r r42) {
        r r02 = r42.c();
        int r12 = r02.b();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.e(r22, r42.a(r22));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static C1760m i(C1760m r10, float r11, int r12) {
        if ((r12 & 1) == 0) goto L5;
        float r02 = ((Number) r10.f15790b.getValue()).floatValue();
    L7:
        if ((r12 & 2) == 0) goto L9;
        r11 = ((C1761n) r10.f15791c).f15797a;
    L9:
        long r52 = r10.f15792d;
        long r7 = r10.f15793e;
        boolean r9 = r10.f15794f;
        Float r32 = Float.valueOf(r02);
        C1761n r42 = new C1761n(r11);
        return new C1760m(r10.f15789a, r32, r42, r52, r7, r9);
    L5:
        r02 = 0.0f;
        goto L7
    }

    public static final void j(C1758k r22, long r32, float r52, InterfaceC1755h r6, C1760m r7, B5.c r8) {
        if (r52 != 0.0f) goto L5;
        long r02 = r6.d();
    L6:
        r22.g = r32;
        r22.f15781e.setValue(r6.c(r02));
        r22.f15782f = r6.g(r02);
        if (r6.h(r02) == false) goto L9;
        r22.f15783h = r22.g;
        r22.f15784i.setValue(Boolean.FALSE);
    L9:
        p(r22, r7);
        r8.invoke(r22);
        return;
    L5:
        r02 = (long) ((r32 - r22.f15779c) / r52);
        goto L6
    }

    public static final float k(InterfaceC1696j r12) {
        InterfaceC1007r r13 = (InterfaceC1007r) r12.get(C0991b.f11155u);
        if (r13 == null) goto L5;
        float r14 = r13.h();
    L7:
        if (r14 < 0.0f) goto L10;
        return r14;
    L10:
        throw new IllegalStateException("negative scale factor");
    L5:
        r14 = 1.0f;
        goto L7
    }

    public static C1747F l(InterfaceC1771y r32) {
        return new C1747F(r32, 0);
    }

    public static final J m(int r12, C0488p r22) {
        Object r13 = r22.I();
        if (r13 != C0480l.f6456a) goto L5;
        r13 = new J();
        r22.c0(r13);
    L5:
        J r14 = (J) r13;
        r14.a(0, r22);
        return r14;
    }

    public static U n(int r22, Object r32) {
        if ((r22 & 2) == 0) goto L5;
        float r02 = 1500.0f;
    L7:
        if ((r22 & 4) == 0) goto L10;
        r32 = null;
    L10:
        return new U(1.0f, r02, r32);
    L5:
        r02 = 400.0f;
        goto L7
    }

    public static l0 o(int r12, int r22, InterfaceC1772z r32) {
        if ((r22 & 2) == 0) goto L5;
        int r02 = 0;
    L7:
        if ((r22 & 4) == 0) goto L10;
        r32 = AbstractC1742A.f15597a;
    L10:
        return new l0(r12, r02, r32);
    L5:
        r02 = 74;
        goto L7
    }

    public static final void p(C1758k r52, C1760m r6) {
        Object r02 = r52.f15781e.getValue();
        r6.f15790b.setValue(r02);
        r r03 = r6.f15791c;
        r r12 = r52.f15782f;
        int r22 = r03.b();
        int r32 = 0;
    L3:
        if (r32 >= r22) goto L5;
        r03.e(r32, r12.a(r32));
        r32 = r32 + 1;
        goto L3
    L5:
        r6.f15793e = r52.f15783h;
        r6.f15792d = r52.g;
        r6.f15794f = ((Boolean) r52.f15784i.getValue()).booleanValue();
    }
}
