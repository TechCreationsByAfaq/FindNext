package g1;

import android.content.Context;

/* renamed from: g1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1120b {
    public static int a(Context r02, int r12) {
        return r02.getColor(r12);
    }

    public static <T> T b(Context r02, Class<T> r12) {
        return (T) r02.getSystemService(r12);
    }

    public static String c(Context r02, Class<?> r12) {
        return r02.getSystemServiceName(r12);
    }
}
