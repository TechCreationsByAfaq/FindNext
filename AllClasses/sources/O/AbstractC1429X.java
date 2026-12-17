package o;

import android.os.LocaleList;
import android.widget.TextView;

/* renamed from: o.X, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1429X {
    public static LocaleList a(String r02) {
        return LocaleList.forLanguageTags(r02);
    }

    public static void b(TextView r02, LocaleList r12) {
        r02.setTextLocales(r12);
    }
}
