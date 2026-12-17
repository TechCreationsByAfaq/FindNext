package x1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
public abstract class b {
    public static ColorStateList a(CompoundButton r02) {
        return r02.getButtonTintList();
    }

    public static PorterDuff.Mode b(CompoundButton r02) {
        return r02.getButtonTintMode();
    }

    public static void c(CompoundButton r02, ColorStateList r12) {
        r02.setButtonTintList(r12);
    }

    public static void d(CompoundButton r02, PorterDuff.Mode r12) {
        r02.setButtonTintMode(r12);
    }
}
