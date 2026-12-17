package g1;

import android.content.Context;
import java.io.File;

/* renamed from: g1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1121c {
    public static Context a(Context r02) {
        return r02.createDeviceProtectedStorageContext();
    }

    public static File b(Context r02) {
        return r02.getDataDir();
    }

    public static boolean c(Context r02) {
        return r02.isDeviceProtectedStorage();
    }
}
