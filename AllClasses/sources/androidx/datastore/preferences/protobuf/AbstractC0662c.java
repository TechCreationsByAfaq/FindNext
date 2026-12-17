package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0662c {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f9223a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f9224b = false;

    static {
        Class<?> r12 = null;
        Class<?> r02 = Class.forName("libcore.io.Memory");     // Catch: Throwable -> L5
    L6:
        f9223a = r02;
        r12 = Class.forName("org.robolectric.Robolectric");     // Catch: Throwable -> L13
    L8:
        if (r12 == null) goto L10;
        boolean r03 = true;
    L11:
        f9224b = r03;
        return;
    L10:
        r03 = false;
    L5:
        r02 = null;
        goto L6
    }

    public static boolean a() {
        if (f9223a != null) goto L5;
    L7:
        return false;
    L5:
        if (f9224b == true) goto L7;
        return true;
    }
}
