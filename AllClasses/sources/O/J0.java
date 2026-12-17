package o;

import android.transition.Transition;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
public abstract class J0 {
    public static void a(PopupWindow r02, Transition r12) {
        r02.setEnterTransition(r12);
    }

    public static void b(PopupWindow r02, Transition r12) {
        r02.setExitTransition(r12);
    }
}
