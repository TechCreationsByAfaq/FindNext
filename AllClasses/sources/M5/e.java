package M5;

import K2.h;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.jvm.internal.l;
import o5.C1509i;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4069a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object r02 = new d(a(Looper.getMainLooper()));     // Catch: Throwable -> L4
    L7:
        if ((r02 instanceof C1509i) == false) goto L9;
        r02 = null;
    L9:
        d r03 = (d) r02;
        return;
    L4:
        th = move-exception;
        r02 = h.s(th);
        goto L7
    }

    public static final Handler a(Looper r9) {
        if (Build.VERSION.SDK_INT < 28) goto L11;
        Object r92 = Handler.class.getDeclaredMethod("createAsync", new Class[]{Looper.class}).invoke(null, new Object[]{r9});
        l.e(r92, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) r92;
    L11:
        return (Handler) Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{r9, null, Boolean.TRUE});
    L10:
        return new Handler(r9);
    }
}
