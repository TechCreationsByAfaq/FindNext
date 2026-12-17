package p1;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: p1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1522c {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f14866a = null;

    static {
        if (Build.VERSION.SDK_INT < 24) goto L10;
        return;
    L10:
        f14866a = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", new Class[]{Locale.class});     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static String a(Locale r42) {
        if (Build.VERSION.SDK_INT < 24) goto L17;
        return AbstractC1521b.c(AbstractC1521b.a(AbstractC1521b.b(r42)));
    L17:
        return AbstractC1520a.a((Locale) f14866a.invoke(null, new Object[]{r42}));
    L9:
        e = move-exception;
        Log.w("ICUCompat", e);
    L16:
        return AbstractC1520a.a(r42);
    L11:
        e = move-exception;
        Log.w("ICUCompat", e);
        goto L16
    }
}
