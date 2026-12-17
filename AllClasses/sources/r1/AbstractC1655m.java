package r1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;

/* renamed from: r1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1655m {
    public static int a(MenuItem r02) {
        return r02.getAlphabeticModifiers();
    }

    public static CharSequence b(MenuItem r02) {
        return r02.getContentDescription();
    }

    public static ColorStateList c(MenuItem r02) {
        return r02.getIconTintList();
    }

    public static PorterDuff.Mode d(MenuItem r02) {
        return r02.getIconTintMode();
    }

    public static int e(MenuItem r02) {
        return r02.getNumericModifiers();
    }

    public static CharSequence f(MenuItem r02) {
        return r02.getTooltipText();
    }

    public static MenuItem g(MenuItem r02, char r12, int r22) {
        return r02.setAlphabeticShortcut(r12, r22);
    }

    public static MenuItem h(MenuItem r02, CharSequence r12) {
        return r02.setContentDescription(r12);
    }

    public static MenuItem i(MenuItem r02, ColorStateList r12) {
        return r02.setIconTintList(r12);
    }

    public static MenuItem j(MenuItem r02, PorterDuff.Mode r12) {
        return r02.setIconTintMode(r12);
    }

    public static MenuItem k(MenuItem r02, char r12, int r22) {
        return r02.setNumericShortcut(r12, r22);
    }

    public static MenuItem l(MenuItem r02, char r12, char r22, int r32, int r42) {
        return r02.setShortcut(r12, r22, r32, r42);
    }

    public static MenuItem m(MenuItem r02, CharSequence r12) {
        return r02.setTooltipText(r12);
    }
}
