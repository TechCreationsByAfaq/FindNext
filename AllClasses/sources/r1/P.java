package r1;

import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public abstract class P {
    public static int a(ViewConfiguration r02) {
        return r02.getScaledHoverSlop();
    }

    public static boolean b(ViewConfiguration r02) {
        return r02.shouldShowMenuShortcutsWhenKeyboardPresent();
    }
}
