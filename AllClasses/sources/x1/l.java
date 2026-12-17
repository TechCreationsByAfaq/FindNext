package x1;

import android.widget.PopupWindow;

/* loaded from: classes.dex */
public abstract class l {
    public static boolean a(PopupWindow r02) {
        return r02.getOverlapAnchor();
    }

    public static int b(PopupWindow r02) {
        return r02.getWindowLayoutType();
    }

    public static void c(PopupWindow r02, boolean r12) {
        r02.setOverlapAnchor(r12);
    }

    public static void d(PopupWindow r02, int r12) {
        r02.setWindowLayoutType(r12);
    }
}
