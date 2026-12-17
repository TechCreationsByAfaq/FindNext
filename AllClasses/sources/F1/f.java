package f1;

import android.app.AppOpsManager;
import android.content.Context;

/* loaded from: classes.dex */
public abstract class f {
    public static <T> T a(Context r02, Class<T> r12) {
        return (T) r02.getSystemService(r12);
    }

    public static int b(AppOpsManager r02, String r12, String r22) {
        return r02.noteProxyOp(r12, r22);
    }

    public static int c(AppOpsManager r02, String r12, String r22) {
        return r02.noteProxyOpNoThrow(r12, r22);
    }

    public static String d(String r02) {
        return AppOpsManager.permissionToOp(r02);
    }
}
