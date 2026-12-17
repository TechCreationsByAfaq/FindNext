package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0706w {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f9418a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f9419b = null;

    static {
        f9418a = new HashMap();
        f9419b = new HashMap();
    }

    public static void a(Constructor r22, InterfaceC0702s r32) {
        kotlin.jvm.internal.l.f(r22.newInstance(new Object[]{r32}), "{\n            constructo…tance(`object`)\n        }");     // Catch: InvocationTargetException -> L5 InstantiationException -> L7 IllegalAccessException -> L9
        throw new ClassCastException();     // Catch: InvocationTargetException -> L5 InstantiationException -> L7 IllegalAccessException -> L9
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int b(Class r13) {
        int r12 = 1;
        HashMap r22 = f9418a;
        Integer r32 = (Integer) r22.get(r13);
        if (r32 == null) goto L7;
        return r32.intValue();
    L7:
        if (r13.getCanonicalName() == null) goto L78;
        ArrayList r33 = null;
        Package r42 = r13.getPackage();     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
        String r52 = r13.getCanonicalName();     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
        if (r42 == null) goto L15;
        String r43 = r42.getName();     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
    L16:
        kotlin.jvm.internal.l.f(r43, "fullPackage");     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
        if (r43.length() == 0) goto L20;
        kotlin.jvm.internal.l.f(r52, "name");     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
        r52 = r52.substring(r43.length() + 1);     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
        kotlin.jvm.internal.l.f(r52, "this as java.lang.String).substring(startIndex)");     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
    L20:
        kotlin.jvm.internal.l.f(r52, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
        String r53 = K5.m.g0(r52, ".", "_").concat("_LifecycleAdapter");     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
        if (r43.length() == 0) goto L24;
        r53 = r43 + '.' + r53;     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
    L24:
        Constructor r44 = Class.forName(r53).getDeclaredConstructor(new Class[]{r13});     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
        if (r44.isAccessible() == true) goto L31;
        r44.setAccessible(true);     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L30
    L31:
        HashMap r54 = f9419b;
        if (r44 == null) goto L35;
        r54.put(r13, v0.c.W(r44));
    L34:
        r12 = 2;
        goto L78
    L35:
        C0688d r45 = C0688d.f9393c;
        HashMap r7 = r45.f9395b;
        Boolean r8 = (Boolean) r7.get(r13);
        if (r8 == null) goto L83;
        boolean r46 = r8.booleanValue();
    L46:
        if (r46 == true) goto L78;
        Class r47 = r13.getSuperclass();
        if (r47 != null) goto L51;
    L53:
        boolean r82 = false;
    L54:
        if (r82 == false) goto L59;
        kotlin.jvm.internal.l.f(r47, "superclass");
        if (b(r47) == 1) goto L78;
        Object r48 = r54.get(r47);
        kotlin.jvm.internal.l.d(r48);
        r33 = new ArrayList((Collection) r48);
    L59:
        Class<?>[] r49 = r13.getInterfaces();
        kotlin.jvm.internal.l.f(r49, "klass.interfaces");
        int r83 = r49.length;
        int r9 = 0;
    L60:
        if (r9 >= r83) goto L76;
        Class<?> r10 = r49[r9];
        if (r10 != null) goto L64;
    L66:
        boolean r11 = false;
    L67:
        if (r11 == false) goto L75;
        kotlin.jvm.internal.l.f(r10, "intrface");
        if (b(r10) == 1) goto L78;
        if (r33 != null) goto L74;
        r33 = new ArrayList();
    L74:
        Object r102 = r54.get(r10);
        kotlin.jvm.internal.l.d(r102);
        r33.addAll((Collection) r102);
    L75:
        r9 = r9 + 1;
        goto L60
    L64:
        if (InterfaceC0702s.class.isAssignableFrom(r10) == false) goto L66;
        r11 = true;
        goto L67
    L76:
        if (r33 == null) goto L78;
        r54.put(r13, r33);
        goto L34
    L51:
        if (InterfaceC0702s.class.isAssignableFrom(r47) == false) goto L53;
        r82 = true;
        goto L54
    L83:
        Method[] r84 = r13.getDeclaredMethods();     // Catch: NoClassDefFoundError -> L80
        int r92 = r84.length;
        int r103 = 0;
    L40:
        if (r103 >= r92) goto L45;
        if (((C) r84[r103].getAnnotation(C.class)) != null) goto L43;
        r103 = r103 + 1;
        goto L40
    L43:
        r45.a(r13, r84);
        r46 = true;
        goto L46
    L45:
        r7.put(r13, Boolean.FALSE);
        r46 = false;
    L80:
        e = move-exception;
        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
    L15:
        r43 = "";
    L30:
        r44 = null;
    L13:
        e = move-exception;
        throw new RuntimeException(e);
    L78:
        r22.put(r13, Integer.valueOf(r12));
        return r12;
    }
}
