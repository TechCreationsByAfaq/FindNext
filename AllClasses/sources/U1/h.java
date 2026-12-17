package U1;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* loaded from: classes.dex */
public abstract class h {
    public static PackageInfo a(PackageManager r22, Context r32) {
        return r22.getPackageInfo(r32.getPackageName(), PackageManager.PackageInfoFlags.of(0));
    }
}
