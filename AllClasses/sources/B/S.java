package B;

import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class S {

    /* renamed from: a, reason: collision with root package name */
    public static final C0038g f323a = null;

    static {
        String r02 = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(r02, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (r02.equals("robolectric") == false) goto L5;
        C0038g r03 = new C0038g();
    L6:
        f323a = r03;
        return;
    L5:
        r03 = null;
        goto L6
    }
}
