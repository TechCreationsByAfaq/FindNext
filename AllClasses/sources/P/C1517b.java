package p;

import a.AbstractC0552a;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n1.f;

/* renamed from: p.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1517b extends AbstractC0552a {

    /* renamed from: w, reason: collision with root package name */
    public final Object f14863w;

    /* renamed from: x, reason: collision with root package name */
    public final ExecutorService f14864x;

    /* renamed from: y, reason: collision with root package name */
    public volatile Handler f14865y;

    public C1517b() {
        this.f14863w = new Object();
        this.f14864x = Executors.newFixedThreadPool(4, new S1.b(1));
    }

    public static Handler a0(Looper r7) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return (Handler) Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{r7, null, Boolean.TRUE});
    L11:
        return new Handler(r7);
    L9:
        return new Handler(r7);
    L5:
        return f.b(r7);
    }
}
