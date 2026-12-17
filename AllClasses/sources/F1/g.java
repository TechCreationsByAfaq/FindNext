package f1;

import android.app.AppOpsManager;
import android.content.Context;

/* loaded from: classes.dex */
public abstract class g {
    public static int a(AppOpsManager r02, String r12, int r22, String r32) {
        if (r02 != null) goto L6;
        return 1;
    L6:
        return r02.checkOpNoThrow(r12, r22, r32);
    }

    public static String b(Context r02) {
        return r02.getOpPackageName();
    }

    public static AppOpsManager c(Context r12) {
        return (AppOpsManager) r12.getSystemService(AppOpsManager.class);
    }
}
