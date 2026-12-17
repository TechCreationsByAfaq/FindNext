package x1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class m {
    public static int a(TextView r02) {
        return r02.getBreakStrategy();
    }

    public static ColorStateList b(TextView r02) {
        return r02.getCompoundDrawableTintList();
    }

    public static PorterDuff.Mode c(TextView r02) {
        return r02.getCompoundDrawableTintMode();
    }

    public static int d(TextView r02) {
        return r02.getHyphenationFrequency();
    }

    public static void e(TextView r02, int r12) {
        r02.setBreakStrategy(r12);
    }

    public static void f(TextView r02, ColorStateList r12) {
        r02.setCompoundDrawableTintList(r12);
    }

    public static void g(TextView r02, PorterDuff.Mode r12) {
        r02.setCompoundDrawableTintMode(r12);
    }

    public static void h(TextView r02, int r12) {
        r02.setHyphenationFrequency(r12);
    }
}
