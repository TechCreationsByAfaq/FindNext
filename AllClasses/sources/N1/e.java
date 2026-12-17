package n1;

import android.content.res.Configuration;
import android.os.LocaleList;

/* loaded from: classes.dex */
public abstract class e {
    public static LocaleList a(Configuration r02) {
        return r02.getLocales();
    }

    public static void b(Configuration r02, i r12) {
        r02.setLocales((LocaleList) r12.f13610a.b());
    }
}
