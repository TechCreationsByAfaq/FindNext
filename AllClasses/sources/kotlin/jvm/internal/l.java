package kotlin.jvm.internal;

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class l {
    public static boolean a(Double r22, double r32) {
        if (r22 != null) goto L4;
    L6:
        return false;
    L4:
        if (r22.doubleValue() != r32) goto L6;
        return true;
    }

    public static boolean b(Double r42, Double r52) {
        if (r42 != null) goto L6;
        if (r52 == null) goto L11;
        return false;
    L11:
        return true;
    L6:
        if (r52 != null) goto L8;
        return false;
    L8:
        if (r42.doubleValue() == r52.doubleValue()) goto L11;
        return false;
    }

    public static boolean c(Object r02, Object r12) {
        if (r02 != null) goto L7;
        if (r12 != null) goto L5;
        return true;
    L5:
        return false;
    L7:
        return r02.equals(r12);
    }

    public static void d(Object r12) {
        if (r12 == null) goto L4;
        return;
    L4:
        NullPointerException r13 = new NullPointerException();
        j(r13, l.class.getName());
        throw r13;
    }

    public static void e(Object r02, String r12) {
        if (r02 == null) goto L4;
        return;
    L4:
        NullPointerException r03 = new NullPointerException(r12);
        j(r03, l.class.getName());
        throw r03;
    }

    public static void f(Object r12, String r22) {
        if (r12 == null) goto L4;
        return;
    L4:
        NullPointerException r13 = new NullPointerException(r22.concat(" must not be null"));
        j(r13, l.class.getName());
        throw r13;
    }

    public static void g(Object r52, String r6) {
        if (r52 != null) goto L12;
        StackTraceElement[] r02 = Thread.currentThread().getStackTrace();
        String r22 = l.class.getName();
        int r32 = 0;
    L5:
        if (r02[r32].getClassName().equals(r22) == true) goto L8;
        r32 = r32 + 1;
    L8:
        if (r02[r32].getClassName().equals(r22) == false) goto L10;
        r32 = r32 + 1;
        goto L8
    L10:
        StackTraceElement r03 = r02[r32];
        NullPointerException r53 = new NullPointerException("Parameter specified as non-null is null: method " + r03.getClassName() + "." + r03.getMethodName() + ", parameter " + r6);
        j(r53, l.class.getName());
        throw r53;
    }

    public static int h(int r02, int r12) {
        if (r02 >= r12) goto L4;
        return -1;
    L4:
        if (r02 != r12) goto L6;
        return 0;
    L6:
        return 1;
    }

    public static final J5.b i(Object[] r12) {
        g(r12, "array");
        return new J5.b(r12);
    }

    public static void j(RuntimeException r52, String r6) {
        StackTraceElement[] r02 = r52.getStackTrace();
        int r12 = r02.length;
        int r22 = -1;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L8;
        if (r6.equals(r02[r32].getClassName()) == false) goto L7;
        r22 = r32;
    L7:
        r32 = r32 + 1;
        goto L3
    L8:
        r52.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(r02, r22 + 1, r12));
    }

    public static String k(Object r12, String r22) {
        return r22 + r12;
    }

    public static void l(String r22) {
        I0.f r02 = new I0.f(f5.f.s("lateinit property ", r22, " has not been initialized"));
        j(r02, l.class.getName());
        throw r02;
    }
}
