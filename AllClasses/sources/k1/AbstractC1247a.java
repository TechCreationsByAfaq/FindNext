package k1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: k1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1247a {
    public static void a(Drawable r02, Resources.Theme r12) {
        r02.applyTheme(r12);
    }

    public static boolean b(Drawable r02) {
        return r02.canApplyTheme();
    }

    public static ColorFilter c(Drawable r02) {
        return r02.getColorFilter();
    }

    public static void d(Drawable r02, Resources r12, XmlPullParser r22, AttributeSet r32, Resources.Theme r42) {
        r02.inflate(r12, r22, r32, r42);
    }

    public static void e(Drawable r02, float r12, float r22) {
        r02.setHotspot(r12, r22);
    }

    public static void f(Drawable r02, int r12, int r22, int r32, int r42) {
        r02.setHotspotBounds(r12, r22, r32, r42);
    }

    public static void g(Drawable r02, int r12) {
        r02.setTint(r12);
    }

    public static void h(Drawable r02, ColorStateList r12) {
        r02.setTintList(r12);
    }

    public static void i(Drawable r02, PorterDuff.Mode r12) {
        r02.setTintMode(r12);
    }
}
