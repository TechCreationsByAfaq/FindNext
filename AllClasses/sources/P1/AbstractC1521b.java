package p1;

import android.icu.util.ULocale;
import java.util.Locale;

/* renamed from: p1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1521b {
    public static ULocale a(Object r02) {
        return ULocale.addLikelySubtags((ULocale) r02);
    }

    public static ULocale b(Locale r02) {
        return ULocale.forLocale(r02);
    }

    public static String c(Object r02) {
        return ((ULocale) r02).getScript();
    }
}
