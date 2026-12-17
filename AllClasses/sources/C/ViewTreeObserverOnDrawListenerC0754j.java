package c;

import B3.RunnableC0079d;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* renamed from: c.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC0754j implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* renamed from: a, reason: collision with root package name */
    public final long f9586a;

    /* renamed from: b, reason: collision with root package name */
    public Runnable f9587b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9588c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0756l f9589d;

    public ViewTreeObserverOnDrawListenerC0754j(AbstractActivityC0756l r52) {
        this.f9589d = r52;
        this.f9586a = SystemClock.uptimeMillis() + 10000;
    }

    public final void a(View r22) {
        if (this.f9588c == true) goto L6;
        this.f9588c = true;
        r22.getViewTreeObserver().addOnDrawListener(this);
        return;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r32) {
        kotlin.jvm.internal.l.g(r32, "runnable");
        this.f9587b = r32;
        View r33 = this.f9589d.getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r33, "window.decorView");
        if (this.f9588c == true) goto L5;
        r33.postOnAnimation(new RunnableC0079d(this, 16));
        return;
    L5:
        if (kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L7;
        r33.invalidate();
        return;
    L7:
        r33.postInvalidate();
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        Runnable r02 = this.f9587b;
        if (r02 == null) goto L14;
        r02.run();
        this.f9587b = null;
        C0764t r03 = (C0764t) this.f9589d.f9603l.getValue();
        Object r22 = r03.f9621b;
        monitor-enter(r22);
        boolean r04 = r03.f9622c;     // Catch: Throwable -> L10
        monitor-exit(r22);
        if (r04 == false) goto L19;
        this.f9588c = false;
        this.f9589d.getWindow().getDecorView().post(this);
        return;
    L19:
        return;
    L10:
        th = move-exception;
        throw th;
    L14:
        if (SystemClock.uptimeMillis() <= this.f9586a) goto L21;
        this.f9588c = false;
        this.f9589d.getWindow().getDecorView().post(this);
        return;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9589d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
