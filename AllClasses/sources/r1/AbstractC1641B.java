package r1;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: r1.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1641B {
    public static WindowInsets a(View r02, WindowInsets r12) {
        return r02.dispatchApplyWindowInsets(r12);
    }

    public static WindowInsets b(View r02, WindowInsets r12) {
        return r02.onApplyWindowInsets(r12);
    }

    public static void c(View r02) {
        r02.requestApplyInsets();
    }
}
