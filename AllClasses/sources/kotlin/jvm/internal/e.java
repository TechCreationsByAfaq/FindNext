package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o5.C1507g;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class e implements I5.c, d {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f12970b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f12971c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f12972d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Class f12973a;

    static {
        int r12 = 0;
        List r22 = AbstractC1546l.e0(new Class[]{B5.a.class, B5.c.class, B5.e.class, B5.f.class, B5.g.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, B5.b.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, a0.a.class, B5.d.class});
        ArrayList r32 = new ArrayList(AbstractC1547m.i0(r22));
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L10;
        Object r42 = r23.next();
        int r52 = r12 + 1;
        if (r12 < 0) goto L8;
        r32.add(new C1507g((Class) r42, Integer.valueOf(r12)));
        r12 = r52;
        goto L4
    L8:
        AbstractC1546l.h0();
        throw null;
    L10:
        f12970b = AbstractC1557w.c0(r32);
        HashMap r02 = new HashMap();
        r02.put("boolean", "kotlin.Boolean");
        r02.put("char", "kotlin.Char");
        r02.put("byte", "kotlin.Byte");
        r02.put("short", "kotlin.Short");
        r02.put("int", "kotlin.Int");
        r02.put("float", "kotlin.Float");
        r02.put("long", "kotlin.Long");
        r02.put("double", "kotlin.Double");
        HashMap r13 = new HashMap();
        r13.put("java.lang.Boolean", "kotlin.Boolean");
        r13.put("java.lang.Character", "kotlin.Char");
        r13.put("java.lang.Byte", "kotlin.Byte");
        r13.put("java.lang.Short", "kotlin.Short");
        r13.put("java.lang.Integer", "kotlin.Int");
        r13.put("java.lang.Float", "kotlin.Float");
        r13.put("java.lang.Long", "kotlin.Long");
        r13.put("java.lang.Double", "kotlin.Double");
        HashMap r24 = new HashMap();
        r24.put("java.lang.Object", "kotlin.Any");
        r24.put("java.lang.String", "kotlin.String");
        r24.put("java.lang.CharSequence", "kotlin.CharSequence");
        r24.put("java.lang.Throwable", "kotlin.Throwable");
        r24.put("java.lang.Cloneable", "kotlin.Cloneable");
        r24.put("java.lang.Number", "kotlin.Number");
        r24.put("java.lang.Comparable", "kotlin.Comparable");
        r24.put("java.lang.Enum", "kotlin.Enum");
        r24.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        r24.put("java.lang.Iterable", "kotlin.collections.Iterable");
        r24.put("java.util.Iterator", "kotlin.collections.Iterator");
        r24.put("java.util.Collection", "kotlin.collections.Collection");
        r24.put("java.util.List", "kotlin.collections.List");
        r24.put("java.util.Set", "kotlin.collections.Set");
        r24.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        r24.put("java.util.Map", "kotlin.collections.Map");
        r24.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        r24.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        r24.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        r24.putAll(r02);
        r24.putAll(r13);
        Collection r03 = r02.values();
        l.f(r03, "<get-values>(...)");
        Iterator r04 = r03.iterator();
    L12:
        if (r04.hasNext() == false) goto L14;
        String r14 = (String) r04.next();
        StringBuilder r33 = new StringBuilder("kotlin.jvm.internal.");
        l.d(r14);
        r33.append(K5.f.A0(r14, r14));
        r33.append("CompanionObject");
        r24.put(r33.toString(), r14.concat(".Companion"));
        goto L12
    L14:
        Iterator r05 = f12970b.entrySet().iterator();
    L16:
        if (r05.hasNext() == false) goto L18;
        Map.Entry r15 = (Map.Entry) r05.next();
        Class r34 = (Class) r15.getKey();
        int r16 = ((Number) r15.getValue()).intValue();
        r24.put(r34.getName(), "kotlin.Function" + r16);
        goto L16
    L18:
        f12971c = r24;
        LinkedHashMap r06 = new LinkedHashMap(AbstractC1557w.X(r24.size()));
        Iterator r17 = r24.entrySet().iterator();
    L20:
        if (r17.hasNext() == false) goto L22;
        Map.Entry r25 = (Map.Entry) r17.next();
        Object r35 = r25.getKey();
        String r26 = (String) r25.getValue();
        l.d(r26);
        r06.put(r35, K5.f.A0(r26, r26));
        goto L20
    L22:
        f12972d = r06;
    }

    public e(Class r22) {
        l.g(r22, "jClass");
        this.f12973a = r22;
    }

    @Override // kotlin.jvm.internal.d
    public final Class a() {
        return this.f12973a;
    }

    public final String b() {
        Class r02 = this.f12973a;
        l.g(r02, "jClass");
        String r22 = null;
        if (r02.isAnonymousClass() == false) goto L6;
        return null;
    L6:
        if (r02.isLocalClass() == false) goto L17;
        String r12 = r02.getSimpleName();
        Method r23 = r02.getEnclosingMethod();
        if (r23 != null) goto L30;
        Constructor<?> r03 = r02.getEnclosingConstructor();
        if (r03 != null) goto L31;
        int r04 = K5.f.r0(r12, '$', 0, 6);
        if (r04 == (-1)) goto L32;
        String r05 = r12.substring(r04 + 1, r12.length());
        l.f(r05, "substring(...)");
        return r05;
    L32:
        return r12;
    L31:
        return K5.f.z0(r12, r03.getName() + '$', r12);
    L30:
        return K5.f.z0(r12, r23.getName() + '$', r12);
    L17:
        boolean r13 = r02.isArray();
        LinkedHashMap r32 = f12972d;
        if (r13 == false) goto L26;
        Class<?> r06 = r02.getComponentType();
        if (r06.isPrimitive() == false) goto L24;
        String r07 = (String) r32.get(r06.getName());
        if (r07 == null) goto L24;
        r22 = r07.concat("Array");
    L24:
        if (r22 == null) goto L35;
        return r22;
    L35:
        return "Array";
    L26:
        String r24 = (String) r32.get(r02.getName());
        if (r24 == null) goto L29;
        return r24;
    L29:
        return r02.getSimpleName();
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof e) == true) goto L5;
    L7:
        return false;
    L5:
        if (T3.A.z(this).equals(T3.A.z((I5.c) r22)) == false) goto L7;
        return true;
    }

    public final int hashCode() {
        return T3.A.z(this).hashCode();
    }

    public final String toString() {
        return this.f12973a + " (Kotlin reflection is not available)";
    }
}
