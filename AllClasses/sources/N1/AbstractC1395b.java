package n1;

import android.os.Build;
import java.util.Locale;

/* renamed from: n1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1395b {
    static {
        int r02 = Build.VERSION.SDK_INT;
        C1394a r12 = C1394a.f13607a;
        if (r02 < 30) goto L5;
        r12.a(30);
    L5:
        if (r02 < 30) goto L7;
        r12.a(31);
    L7:
        if (r02 < 30) goto L9;
        r12.a(33);
    L9:
        if (r02 < 30) goto L12;
        r12.a(1000000);
        return;
    }

    public static final boolean a() {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 < 33) goto L5;
    L13:
        return true;
    L5:
        if (r02 < 32) goto L12;
        String r03 = Build.VERSION.CODENAME;
        kotlin.jvm.internal.l.f(r03, "CODENAME");
        if ("REL".equals(r03) == true) goto L12;
        Locale r12 = Locale.ROOT;
        String r04 = r03.toUpperCase(r12);
        kotlin.jvm.internal.l.f(r04, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String r13 = "Tiramisu".toUpperCase(r12);
        kotlin.jvm.internal.l.f(r13, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (r04.compareTo(r13) >= 0) goto L13;
    L12:
        return false;
    }
}
