package f1;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;
import k1.AbstractC1251e;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f11907a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f11908b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11909c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11910d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11911e;

    /* renamed from: f, reason: collision with root package name */
    public final CharSequence f11912f;
    public final PendingIntent g;

    public j(int r11, String r12, PendingIntent r13) {
        if (r11 != 0) goto L4;
        IconCompat r112 = null;
    L5:
        Bundle r02 = new Bundle();
        this.f11910d = true;
        this.f11908b = r112;
        if (r112 == null) goto L27;
        int r22 = r112.f9109a;
        if (r22 != (-1)) goto L25;
        int r23 = Build.VERSION.SDK_INT;
        Object r42 = r112.f9110b;
        if (r23 < 28) goto L29;
        r22 = AbstractC1251e.c(r42);
        goto L25
    L29:
        r22 = ((Integer) r42.getClass().getMethod("getType", new Class[0]).invoke(r42, new Object[0])).intValue();     // Catch: NoSuchMethodException -> L14 InvocationTargetException -> L16 IllegalAccessException -> L18
    L18:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon type " + r42, e);
    L21:
        r22 = -1;
    L14:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon type " + r42, e);
    L16:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon type " + r42, e);
    L25:
        if (r22 != 2) goto L27;
        this.f11911e = r112.c();
    L27:
        this.f11912f = k.b(r12);
        this.g = r13;
        this.f11907a = r02;
        this.f11909c = true;
        this.f11910d = true;
        return;
    L4:
        r112 = IconCompat.b(r11);
        goto L5
    }
}
