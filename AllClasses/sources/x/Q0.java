package x;

import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1781a;
import u5.AbstractC1788h;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1927p;
import x0.EnumC1919h;

/* loaded from: classes.dex */
public abstract class Q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1860K f16482a = null;

    static {
        f16482a = new C1860K(3, null, 2);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003c -> B:18:0x003f). Please report as a decompilation issue!!! */
    public static final Object a(x0.y r8, AbstractC1781a r9) {
        if ((r9 instanceof u0) == false) goto L7;
        u0 r02 = (u0) r9;
        int r12 = r02.f16658c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16658c = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.f16657b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16658c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r8 = r02.f16656a;
        K2.h.R(r92);
    L18:
        C1918g r93 = (C1918g) r92;
        ?? r23 = r93.f16734a;
        int r42 = r23.size();
        int r52 = 0;
        int r6 = 0;
    L19:
        if (r6 >= r42) goto L21;
        ((C1927p) r23.get(r6)).a();
        r6 = r6 + 1;
        goto L19
    L21:
        ?? r94 = r93.f16734a;
        int r24 = r94.size();
    L22:
        if (r52 >= r24) goto L28;
        if (((C1927p) r94.get(r52)).f16751d == true) goto L15;
        r52 = r52 + 1;
    L15:
        r02.f16656a = r8;
        r02.f16658c = 1;
        r92 = f5.f.d(r8, r02);
        if (r92 != r13) goto L18;
        return r13;
    L28:
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r92);
    L7:
        r02 = new u0(r9);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    public static final Object b(x0.y r10, boolean r11, EnumC1919h r12, AbstractC1781a r13) {
        if ((r13 instanceof t0) == false) goto L7;
        t0 r02 = (t0) r13;
        int r14 = r02.f16655e;
        if ((r14 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16655e = r14 - Integer.MIN_VALUE;
    L8:
        Object r132 = r02.f16654d;
        EnumC1740a r15 = EnumC1740a.f15587a;
        int r22 = r02.f16655e;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        boolean r102 = r02.f16653c;
        EnumC1919h r112 = r02.f16652b;
        x0.y r122 = r02.f16651a;
        K2.h.R(r132);
        r11 = r102;
        r10 = r122;
        r12 = r112;
    L18:
        C1918g r133 = (C1918g) r132;
        ?? r23 = r133.f16734a;
        int r42 = r23.size();
        int r6 = 0;
    L19:
        if (r6 >= r42) goto L34;
        C1927p r7 = (C1927p) r23.get(r6);
        if (r11 == true) goto L23;
        boolean r72 = AbstractC1925n.a(r7);
    L31:
        if (r72 == false) goto L32;
        r6 = r6 + 1;
        goto L19
    L32:
        boolean r24 = false;
    L35:
        if (r24 == true) goto L37;
    L15:
        r02.f16651a = r10;
        r02.f16652b = r12;
        r02.f16653c = r11;
        r02.f16655e = 1;
        r132 = r10.a(r12, r02);
        if (r132 != r15) goto L18;
        return r15;
    L37:
        return r133.f16734a.get(0);
    L23:
        if (r7.b() == false) goto L25;
    L29:
        r72 = false;
        goto L31
    L25:
        if (r7.f16754h == true) goto L29;
        if (r7.f16751d == false) goto L29;
        r72 = true;
        goto L31
    L34:
        r24 = true;
        goto L35
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r132);
    L7:
        r02 = new t0(r13);
        goto L8
    }

    public static /* synthetic */ Object c(x0.y r12, AbstractC1788h r22, int r32) {
        boolean r02 = true;
        if ((r32 & 1) != 0) goto L7;
        r02 = false;
    L7:
        return b(r12, r02, EnumC1919h.f16739b, r22);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00af -> B:13:0x0030). Please report as a decompilation issue!!! */
    public static final Object d(x0.y r17, EnumC1919h r18, AbstractC1781a r19) {
        if ((r19 instanceof P0) == false) goto L7;
        P0 r12 = (P0) r19;
        int r22 = r12.f16477d;
        if ((r22 & Integer.MIN_VALUE) == 0) goto L7;
        r12.f16477d = r22 - Integer.MIN_VALUE;
    L8:
        Object r02 = r12.f16476c;
        EnumC1740a r23 = EnumC1740a.f15587a;
        int r32 = r12.f16477d;
        if (r32 == 0) goto L17;
        if (r32 == 1) goto L16;
        if (r32 != 2) goto L15;
        EnumC1919h r33 = r12.f16475b;
        x0.y r8 = r12.f16474a;
        K2.h.R(r02);
    L13:
        EnumC1919h r15 = r33;
        P0 r34 = r12;
        EnumC1919h r13 = r15;
        ?? r03 = ((C1918g) r02).f16734a;
        int r7 = r03.size();
        int r9 = 0;
    L40:
        if (r9 >= r7) goto L45;
        if (((C1927p) r03.get(r9)).b() == true) goto L43;
        r9 = r9 + 1;
        goto L40
    L43:
        return null;
    L45:
        x0.y r04 = r8;
    L18:
        r34.f16474a = r04;
        r34.f16475b = r13;
        r34.f16477d = 1;
        Object r82 = r04.a(r13, r34);
        if (r82 != r23) goto L21;
        return r23;
    L21:
        r8 = r04;
        r02 = r82;
        P0 r16 = r34;
        r33 = r13;
        r12 = r16;
    L22:
        C1918g r05 = (C1918g) r02;
        ?? r92 = r05.f16734a;
        int r10 = r92.size();
        int r11 = 0;
    L23:
        ?? r122 = r05.f16734a;
        if (r11 >= r10) goto L48;
        if (AbstractC1925n.b((C1927p) r92.get(r11)) == false) goto L27;
        r11 = r11 + 1;
        goto L23
    L27:
        int r06 = r122.size();
        int r93 = 0;
    L28:
        if (r93 >= r06) goto L36;
        C1927p r102 = (C1927p) r122.get(r93);
        if (r102.b() == true) goto L35;
        if (AbstractC1925n.g(r102, r8.f16790e.f16705A, r8.c()) == true) goto L35;
        r93 = r93 + 1;
    L35:
        return null;
    L36:
        EnumC1919h r07 = EnumC1919h.f16740c;
        r12.f16474a = r8;
        r12.f16475b = r33;
        r12.f16477d = 2;
        r02 = r8.a(r07, r12);
        if (r02 != r23) goto L13;
        return r23;
    L48:
        return r122.get(0);
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r33 = r12.f16475b;
        r8 = r12.f16474a;
        K2.h.R(r02);
        goto L22
    L17:
        K2.h.R(r02);
        r04 = r17;
        r34 = r12;
        r13 = r18;
    L7:
        r12 = new P0(r19);
        goto L8
    }
}
