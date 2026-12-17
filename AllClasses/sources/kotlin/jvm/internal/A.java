package kotlin.jvm.internal;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import o5.InterfaceC1503c;

/* loaded from: classes.dex */
public abstract class A {
    public static Collection a(LinkedHashSet r12) {
        if ((r12 instanceof C5.a) == true) goto L5;
    L9:
        return r12;
    L5:
        if ((r12 instanceof C5.b) == true) goto L9;
        f(r12, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static List b(Object r12) {
        if ((r12 instanceof C5.a) == true) goto L5;
    L14:
        return (List) r12;
    L11:
        e = move-exception;
        l.j(e, A.class.getName());
        throw e;
    L5:
        if ((r12 instanceof C5.c) == true) goto L14;
        f(r12, "kotlin.collections.MutableList");
        throw null;
    }

    public static Map c(Object r12) {
        if ((r12 instanceof C5.a) == true) goto L5;
    L14:
        return (Map) r12;
    L11:
        e = move-exception;
        l.j(e, A.class.getName());
        throw e;
    L5:
        if ((r12 instanceof C5.e) == true) goto L14;
        f(r12, "kotlin.collections.MutableMap");
        throw null;
    }

    public static void d(int r22, Object r32) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (e(r22, r32) == true) goto L9;
        f(r32, "kotlin.jvm.functions.Function" + r22);
        throw null;
    }

    public static boolean e(int r32, Object r42) {
        if ((r42 instanceof InterfaceC1503c) == true) goto L5;
        return false;
    L5:
        if ((r42 instanceof h) == false) goto L8;
        int r43 = ((h) r42).getArity();
    L56:
        if (r43 == r32) goto L58;
        return false;
    L58:
        return true;
    L8:
        if ((r42 instanceof B5.a) == false) goto L11;
        r43 = 0;
        goto L56
    L11:
        if ((r42 instanceof B5.c) == false) goto L14;
        r43 = 1;
        goto L56
    L14:
        if ((r42 instanceof B5.e) == false) goto L17;
        r43 = 2;
        goto L56
    L17:
        if ((r42 instanceof B5.f) == false) goto L20;
        r43 = 3;
        goto L56
    L20:
        if ((r42 instanceof B5.g) == false) goto L22;
        r43 = 4;
        goto L56
    L22:
        boolean r44 = r42 instanceof a0.a;
        if (r44 == false) goto L25;
        r43 = 5;
        goto L56
    L25:
        if (r44 == false) goto L27;
        r43 = 6;
        goto L56
    L27:
        if (r44 == false) goto L29;
        r43 = 7;
        goto L56
    L29:
        if (r44 == false) goto L31;
        r43 = 8;
        goto L56
    L31:
        if (r44 == false) goto L33;
        r43 = 9;
        goto L56
    L33:
        if (r44 == false) goto L35;
        r43 = 10;
        goto L56
    L35:
        if (r44 == false) goto L37;
        r43 = 11;
        goto L56
    L37:
        if (r44 == false) goto L39;
        r43 = 13;
        goto L56
    L39:
        if (r44 == false) goto L41;
        r43 = 14;
        goto L56
    L41:
        if (r44 == false) goto L43;
        r43 = 15;
        goto L56
    L43:
        if (r44 == false) goto L45;
        r43 = 16;
        goto L56
    L45:
        if (r44 == false) goto L47;
        r43 = 17;
        goto L56
    L47:
        if (r44 == false) goto L49;
        r43 = 18;
        goto L56
    L49:
        if (r44 == false) goto L51;
        r43 = 19;
        goto L56
    L51:
        if (r44 == false) goto L53;
        r43 = 20;
        goto L56
    L53:
        if (r44 == false) goto L55;
        r43 = 21;
        goto L56
    L55:
        r43 = -1;
        goto L56
    }

    public static void f(Object r12, String r22) {
        if (r12 != null) goto L4;
        String r13 = "null";
    L5:
        ClassCastException r23 = new ClassCastException(S0.r.r(r13, " cannot be cast to ", r22));
        l.j(r23, A.class.getName());
        throw r23;
    L4:
        r13 = r12.getClass().getName();
        goto L5
    }
}
