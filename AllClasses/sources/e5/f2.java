package e5;

import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class f2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f11668a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f11669b = null;

    static {
        f11668a = Logger.getLogger(f2.class.getName());
        f11669b = "-bin".getBytes(X2.b.f7292a);
    }

    public static boolean a(byte[] r52, byte[] r6) {
        int r02 = r52.length - r6.length;
        if (r02 >= 0) goto L5;
        return false;
    L5:
        int r22 = r02;
    L7:
        if (r22 >= r52.length) goto L12;
        if (r52[r22] != r6[r22 - r02]) goto L10;
        r22 = r22 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }
}
