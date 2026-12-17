package kotlin.jvm.internal;

/* loaded from: classes.dex */
public final class z {
    public static String a(h r12) {
        String r13 = r12.getClass().getGenericInterfaces()[0].toString();
        if (r13.startsWith("kotlin.jvm.functions.") == true) goto L5;
        return r13;
    L5:
        return r13.substring(21);
    }
}
