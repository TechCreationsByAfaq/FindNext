package x5;

/* renamed from: x5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1950a {

    /* renamed from: a, reason: collision with root package name */
    public static final Integer f16990a = null;

    static {
        Integer r02 = null;
        Object r12 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);     // Catch: Throwable -> L14
        if ((r12 instanceof Integer) == false) goto L7;
        Integer r13 = (Integer) r12;     // Catch: Throwable -> L14
    L8:
        if (r13 != null) goto L10;
    L12:
        f16990a = r02;
        return;
    L10:
        if (r13.intValue() <= 0) goto L12;
        r02 = r13;
    L7:
        r13 = null;
        goto L8
    }
}
