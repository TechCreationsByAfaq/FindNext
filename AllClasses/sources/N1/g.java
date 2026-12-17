package n1;

import java.util.Locale;
import p1.AbstractC1522c;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Locale[] f13608a = null;

    static {
        f13608a = new Locale[]{new Locale("en", "XA"), new Locale("ar", "XB")};
    }

    public static Locale a(String r02) {
        return Locale.forLanguageTag(r02);
    }

    public static boolean b(Locale r6, Locale r7) {
        if (r6.equals(r7) == false) goto L6;
        return true;
    L6:
        if (r6.getLanguage().equals(r7.getLanguage()) == true) goto L8;
        return false;
    L8:
        Locale[] r02 = f13608a;
        int r32 = r02.length;
        int r42 = 0;
    L9:
        if (r42 >= r32) goto L14;
        if (r02[r42].equals(r6) == true) goto L18;
        r42 = r42 + 1;
    L18:
        return false;
    L14:
        int r33 = r02.length;
        int r43 = 0;
    L15:
        if (r43 >= r33) goto L20;
        if (r02[r43].equals(r7) == true) goto L18;
        r43 = r43 + 1;
        goto L15
    L20:
        String r03 = AbstractC1522c.a(r6);
        if (r03.isEmpty() == false) goto L30;
        String r62 = r6.getCountry();
        if (r62.isEmpty() == false) goto L25;
        return true;
    L25:
        if (r62.equals(r7.getCountry()) == false) goto L28;
        return true;
    L28:
        return false;
    L30:
        return r03.equals(AbstractC1522c.a(r7));
    }
}
