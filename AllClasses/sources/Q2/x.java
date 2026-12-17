package Q2;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final DecimalFormat f5836a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final DecimalFormat f5837b = null;

    static {
        Locale r12 = Locale.ROOT;
        f5836a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(r12));
        DecimalFormat r02 = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(r12));
        f5837b = r02;
        r02.setRoundingMode(RoundingMode.DOWN);
    }
}
