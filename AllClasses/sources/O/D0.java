package o;

import android.graphics.Rect;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
public abstract class D0 {
    public static void a(PopupWindow r02, Rect r12) {
        r02.setEpicenterBounds(r12);
    }

    public static void b(PopupWindow r02, boolean r12) {
        r02.setIsClippedToScreen(r12);
    }
}
