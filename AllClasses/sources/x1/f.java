package x1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* loaded from: classes.dex */
public abstract class f {
    public static ColorStateList a(ImageView r02) {
        return r02.getImageTintList();
    }

    public static PorterDuff.Mode b(ImageView r02) {
        return r02.getImageTintMode();
    }

    public static void c(ImageView r02, ColorStateList r12) {
        r02.setImageTintList(r12);
    }

    public static void d(ImageView r02, PorterDuff.Mode r12) {
        r02.setImageTintMode(r12);
    }
}
