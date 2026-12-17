package o;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import java.util.Locale;

/* renamed from: o.V, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1427V {
    public static Drawable[] a(TextView r02) {
        return r02.getCompoundDrawablesRelative();
    }

    public static void b(TextView r02, Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        r02.setCompoundDrawablesRelativeWithIntrinsicBounds(r12, r22, r32, r42);
    }

    public static void c(TextView r02, Locale r12) {
        r02.setTextLocale(r12);
    }
}
