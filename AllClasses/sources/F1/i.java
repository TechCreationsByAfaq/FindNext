package f1;

import android.app.LocaleManager;
import android.os.LocaleList;

/* loaded from: classes.dex */
public abstract class i {
    public static LocaleList a(Object r02) {
        return ((LocaleManager) r02).getApplicationLocales();
    }

    public static LocaleList b(Object r02) {
        return ((LocaleManager) r02).getSystemLocales();
    }
}
