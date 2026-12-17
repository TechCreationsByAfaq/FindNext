package r1;

import android.graphics.Insets;
import android.graphics.Rect;
import android.view.DisplayCutout;

/* renamed from: r1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1652j {
    public static DisplayCutout a(Insets r8, Rect r9, Rect r10, Rect r11, Rect r12, Insets r13) {
        return new DisplayCutout(r8, r9, r10, r11, r12, r13);
    }

    public static Insets b(DisplayCutout r02) {
        return r02.getWaterfallInsets();
    }
}
