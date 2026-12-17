package r1;

import android.graphics.Rect;
import android.view.DisplayCutout;
import java.util.List;

/* renamed from: r1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1651i {
    public static DisplayCutout a(Rect r12, List<Rect> r22) {
        return new DisplayCutout(r12, r22);
    }

    public static List<Rect> b(DisplayCutout r02) {
        return r02.getBoundingRects();
    }

    public static int c(DisplayCutout r02) {
        return r02.getSafeInsetBottom();
    }

    public static int d(DisplayCutout r02) {
        return r02.getSafeInsetLeft();
    }

    public static int e(DisplayCutout r02) {
        return r02.getSafeInsetRight();
    }

    public static int f(DisplayCutout r02) {
        return r02.getSafeInsetTop();
    }
}
