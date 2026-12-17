package f1;

import android.app.Activity;
import android.app.SharedElementCallback;

/* renamed from: f1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1105a {
    public static void a(Object r02) {
        ((SharedElementCallback.OnSharedElementsReadyListener) r02).onSharedElementsReady();
    }

    public static void b(Activity r02, String[] r12, int r22) {
        r02.requestPermissions(r12, r22);
    }

    public static boolean c(Activity r02, String r12) {
        return r02.shouldShowRequestPermissionRationale(r12);
    }
}
