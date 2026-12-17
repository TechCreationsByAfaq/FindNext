package o;

import android.os.Build;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public Method f13774a;

    /* renamed from: b, reason: collision with root package name */
    public Method f13775b;

    /* renamed from: c, reason: collision with root package name */
    public Method f13776c;

    public c1(Method r12, Method r22, Method r32) {
        this.f13774a = r12;
        this.f13775b = r22;
        this.f13776c = r32;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 29) goto L6;
        return;
    L6:
        throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
    }
}
