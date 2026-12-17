package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0688d {

    /* renamed from: c, reason: collision with root package name */
    public static final C0688d f9393c = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9394a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f9395b;

    static {
        f9393c = new C0688d();
    }

    public C0688d() {
        this.f9394a = new HashMap();
        this.f9395b = new HashMap();
    }

    public static void b(HashMap r32, C0687c r42, EnumC0698n r52, Class r6) {
        EnumC0698n r02 = (EnumC0698n) r32.get(r42);
        if (r02 == null) goto L8;
        if (r52 == r02) goto L8;
        throw new IllegalArgumentException("Method " + r42.f9387b.getName() + " in " + r6.getName() + " already declared with different @OnLifecycleEvent value: previous value " + r02 + ", new value " + r52);
    L8:
        if (r02 != null) goto L11;
        r32.put(r42, r52);
        return;
    }

    public final C0686b a(Class r13, Method[] r14) {
        Class r02 = r13.getSuperclass();
        HashMap r12 = new HashMap();
        HashMap r32 = this.f9394a;
        if (r02 == null) goto L9;
        C0686b r42 = (C0686b) r32.get(r02);
        if (r42 != null) goto L8;
        r42 = a(r02, null);
    L8:
        r12.putAll(r42.f9385b);
    L9:
        Class<?>[] r03 = r13.getInterfaces();
        int r43 = r03.length;
        int r6 = 0;
    L10:
        if (r6 >= r43) goto L20;
        Class<?> r7 = r03[r6];
        C0686b r8 = (C0686b) r32.get(r7);
        if (r8 != null) goto L15;
        r8 = a(r7, null);
    L15:
        Iterator r72 = r8.f9385b.entrySet().iterator();
    L17:
        if (r72.hasNext() == false) goto L19;
        Map.Entry r82 = (Map.Entry) r72.next();
        b(r12, (C0687c) r82.getKey(), (EnumC0698n) r82.getValue(), r13);
        goto L17
    L19:
        r6 = r6 + 1;
        goto L10
    L20:
        if (r14 == null) goto L58;
    L23:
        int r04 = r14.length;
        int r22 = 0;
        boolean r44 = false;
    L24:
        if (r22 >= r04) goto L53;
        Method r62 = r14[r22];
        C r73 = (C) r62.getAnnotation(C.class);
        if (r73 == null) goto L50;
        Class<?>[] r45 = r62.getParameterTypes();
        if (r45.length > 0) goto L31;
        int r83 = 0;
    L36:
        EnumC0698n r74 = r73.value();
        if (r45.length <= 1) goto L48;
        if (EnumC0698n.class.isAssignableFrom(r45[1]) == false) goto L46;
        if (r74 != EnumC0698n.ON_ANY) goto L44;
        r83 = 2;
        goto L48
    L44:
        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
    L46:
        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
    L48:
        if (r45.length > 2) goto L52;
        b(r12, new C0687c(r62, r83), r74, r13);
        r44 = true;
        goto L50
    L52:
        throw new IllegalArgumentException("cannot have more than 2 params");
    L31:
        if (InterfaceC0703t.class.isAssignableFrom(r45[0]) == false) goto L34;
        r83 = 1;
        goto L36
    L34:
        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
    L50:
        r22 = r22 + 1;
        goto L24
    L53:
        C0686b r142 = new C0686b(r12);
        r32.put(r13, r142);
        this.f9395b.put(r13, Boolean.valueOf(r44));
        return r142;
    L58:
        r14 = r13.getDeclaredMethods();     // Catch: NoClassDefFoundError -> L55
    L55:
        e = move-exception;
        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
    }
}
