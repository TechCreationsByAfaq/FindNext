package x1;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class o {
    public static String[] b(DecimalFormatSymbols r02) {
        return r02.getDigitStrings();
    }

    public static PrecomputedText.Params c(TextView r02) {
        return r02.getTextMetricsParams();
    }

    public static void d(TextView r02, int r12) {
        r02.setFirstBaselineToTopHeight(r12);
    }

    public static CharSequence a(PrecomputedText r02) {
        return r02;
    }
}
