package r1;

import android.view.View;

/* loaded from: classes.dex */
public abstract class I {
    public static int a(View r02) {
        return r02.getImportantForContentCapture();
    }

    public static CharSequence b(View r02) {
        return r02.getStateDescription();
    }

    public static boolean c(View r02) {
        return r02.isImportantForContentCapture();
    }

    public static void d(View r02, int r12) {
        r02.setImportantForContentCapture(r12);
    }

    public static void e(View r02, CharSequence r12) {
        r02.setStateDescription(r12);
    }
}
