package n1;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class h {
    public static LocaleList a(Locale... r12) {
        return new LocaleList(r12);
    }

    public static LocaleList b() {
        return LocaleList.getAdjustedDefault();
    }

    public static LocaleList c() {
        return LocaleList.getDefault();
    }
}
