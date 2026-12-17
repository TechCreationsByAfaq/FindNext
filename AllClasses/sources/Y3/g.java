package Y3;

import android.content.Context;
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f7500b = null;

    /* renamed from: c, reason: collision with root package name */
    public static g f7501c;

    /* renamed from: a, reason: collision with root package name */
    public k3.f f7502a;

    static {
        f7500b = new Object();
    }

    public static g c() {
        Object r02 = f7500b;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (f7501c == null) goto L7;
        boolean r12 = true;
    L8:
        I.i("MlKitContext has not been initialized", r12);     // Catch: Throwable -> L11
        g r13 = f7501c;     // Catch: Throwable -> L11
        I.g(r13);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        return r13;
    L7:
        r12 = false;
        goto L8
    }

    public final Object a(Class r32) {
        if (f7501c != this) goto L5;
        boolean r02 = true;
    L6:
        I.i("MlKitContext has been deleted", r02);
        I.g(this.f7502a);
        return this.f7502a.b(r32);
    L5:
        r02 = false;
        goto L6
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
