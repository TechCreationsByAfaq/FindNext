package x;

import k0.C1243c;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1920i;
import x0.C1926o;
import x0.C1927p;

/* renamed from: x.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1851B {

    /* renamed from: a, reason: collision with root package name */
    public static final float f16381a = 0.0f;

    static {
        f16381a = ((float) 0.125d) / 18;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005d -> B:22:0x0062). Please report as a decompilation issue!!! */
    public static final Object a(x0.y r17, long r18, AbstractC1783c r20) {
        if ((r20 instanceof C1906v) == false) goto L7;
        C1906v r32 = (C1906v) r20;
        int r42 = r32.f16662d;
        if ((r42 & Integer.MIN_VALUE) == 0) goto L7;
        r32.f16662d = r42 - Integer.MIN_VALUE;
    L8:
        Object r22 = r32.f16661c;
        EnumC1740a r43 = EnumC1740a.f15587a;
        int r52 = r32.f16662d;
        if (r52 == 0) goto L14;
        if (r52 != 1) goto L13;
        kotlin.jvm.internal.w r02 = r32.f16660b;
        x0.y r12 = r32.f16659a;
        K2.h.R(r22);
    L22:
        C1918g r23 = (C1918g) r22;
        ?? r53 = r23.f16734a;
        int r8 = r53.size();
        int r9 = 0;
        int r10 = 0;
    L23:
        if (r10 >= r8) goto L28;
        Object r11 = r53.get(r10);
        if (C1926o.a(((C1927p) r11).f16748a, r02.f12980a) == true) goto L29;
        r10 = r10 + 1;
    L29:
        C1927p r112 = (C1927p) r11;
        if (r112 != null) goto L33;
        r112 = null;
    L47:
        if (r112 != null) goto L49;
        return null;
    L49:
        if (r112.b() == false) goto L51;
        return null;
    L51:
        return r112;
    L33:
        if (AbstractC1925n.c(r112) == false) goto L46;
        ?? r24 = r23.f16734a;
        int r54 = r24.size();
    L35:
        if (r9 >= r54) goto L40;
        Object r82 = r24.get(r9);
        if (((C1927p) r82).f16751d == true) goto L41;
        r9 = r9 + 1;
    L41:
        C1927p r83 = (C1927p) r82;
        if (r83 == null) goto L47;
        r02.f12980a = r83.f16748a;
    L52:
        x0.y r25 = r12;
    L18:
        r32.f16659a = r25;
        r32.f16660b = r02;
        r32.f16662d = 1;
        Object r13 = f5.f.d(r25, r32);
        if (r13 != r43) goto L21;
        return r43;
    L21:
        x0.y r16 = r25;
        r22 = r13;
        r12 = r16;
        goto L22
    L40:
        r82 = null;
        goto L41
    L46:
        if (C1243c.b(AbstractC1925n.h(r112, true), 0) == true) goto L52;
    L28:
        r11 = null;
        goto L29
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r22);
        r25 = r17;
        if (d(r25.f16790e.f16710w, r18) == false) goto L17;
        return null;
    L17:
        kotlin.jvm.internal.w r55 = new kotlin.jvm.internal.w();
        r55.f12980a = r18;
        r02 = r55;
    L7:
        r32 = new C1906v(r20);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.util.List] */
    public static final Object b(x0.y r9, long r10, AbstractC1783c r12) {
        if ((r12 instanceof C1907w) == false) goto L7;
        C1907w r02 = (C1907w) r12;
        int r13 = r02.f16668d;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16668d = r13 - Integer.MIN_VALUE;
    L8:
        Object r122 = r02.f16667c;
        Object r14 = EnumC1740a.f15587a;
        int r22 = r02.f16668d;
        if (r22 == 0) goto L16;
        if (r22 != 1) goto L15;
        kotlin.jvm.internal.x r92 = r02.f16666b;
        C1927p r102 = r02.f16665a;
        K2.h.R(r122);     // Catch: C1920i -> L39
        return null;
    L34:
        C1927p r93 = (C1927p) r92.f12981a;
        if (r93 != null) goto L38;
        return r102;
    L38:
        return r93;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        K2.h.R(r122);
        if (d(r9.f16790e.f16710w, r10) == false) goto L19;
        return null;
    L19:
        ?? r123 = r9.f16790e.f16710w.f16734a;
        int r23 = r123.size();
        int r52 = 0;
    L20:
        if (r52 >= r23) goto L25;
        Object r6 = r123.get(r52);
        if (C1926o.a(((C1927p) r6).f16748a, r10) == true) goto L26;
        r52 = r52 + 1;
    L26:
        r102 = (C1927p) r6;
        if (r102 != null) goto L29;
        return null;
    L29:
        kotlin.jvm.internal.x r11 = new kotlin.jvm.internal.x();
        kotlin.jvm.internal.x r124 = new kotlin.jvm.internal.x();
        r124.f12981a = r102;
        long r53 = r9.d().c();
        B5.e r24 = new C1908x(r124, r11, null);     // Catch: C1920i -> L33
        r02.f16665a = r102;     // Catch: C1920i -> L33
        r02.f16666b = r11;     // Catch: C1920i -> L33
        r02.f16668d = 1;     // Catch: C1920i -> L33
        if (r9.g(r53, r24, r02) != r14) goto L46;
        return r14;
    L46:
        return null;
    L33:
        r92 = r11;
        goto L34
    L25:
        r6 = null;
    L7:
        r02 = new C1907w(r12);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    public static final Object c(x0.y r42, long r52, B5.c r7, AbstractC1783c r8) {
        if ((r8 instanceof C1850A) == false) goto L7;
        C1850A r02 = (C1850A) r8;
        int r12 = r02.f16374d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16374d = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f16373c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16374d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        B5.c r43 = r02.f16372b;
        x0.y r53 = r02.f16371a;
        K2.h.R(r82);
        r7 = r43;
        r42 = r53;
    L18:
        C1927p r83 = (C1927p) r82;
        if (r83 != null) goto L23;
        return Boolean.FALSE;
    L23:
        if (AbstractC1925n.c(r83) == true) goto L25;
        r7.invoke(r83);
        r52 = r83.f16748a;
    L15:
        r02.f16371a = r42;
        r02.f16372b = r7;
        r02.f16374d = 1;
        r82 = a(r42, r52, r02);
        if (r82 != r13) goto L18;
        return r13;
    L25:
        return Boolean.TRUE;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r82);
    L7:
        r02 = new C1850A(r8);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static final boolean d(C1918g r6, long r7) {
        ?? r62 = r6.f16734a;
        int r02 = r62.size();
        boolean r12 = false;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L8;
        Object r32 = r62.get(r22);
        if (C1926o.a(((C1927p) r32).f16748a, r7) == true) goto L9;
        r22 = r22 + 1;
    L9:
        C1927p r33 = (C1927p) r32;
        if (r33 == null) goto L15;
        if (r33.f16751d != true) goto L15;
        r12 = true;
    L15:
        return true ^ r12;
    L8:
        r32 = null;
        goto L9
    }
}
