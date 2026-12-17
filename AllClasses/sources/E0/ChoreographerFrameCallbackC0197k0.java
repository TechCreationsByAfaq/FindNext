package E0;

import android.view.Choreographer;
import java.util.ArrayList;

/* renamed from: E0.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0197k0 implements Choreographer.FrameCallback, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0199l0 f2056a;

    public ChoreographerFrameCallbackC0197k0(C0199l0 r12) {
        this.f2056a = r12;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r6) {
        this.f2056a.f2061b.removeCallbacks(this);
        C0199l0.e(this.f2056a);
        C0199l0 r02 = this.f2056a;
        Object r12 = r02.f2062c;
        monitor-enter(r12);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (r02.f2067m == true) goto L8;
        monitor-exit(r12);
        return;
    L8:
        int r22 = 0;
        r02.f2067m = false;     // Catch: Throwable -> L16
        ArrayList r32 = r02.f2064e;     // Catch: Throwable -> L16
        r02.f2064e = r02.f2065f;     // Catch: Throwable -> L16
        r02.f2065f = r32;     // Catch: Throwable -> L16
        monitor-exit(r12);
        int r03 = r32.size();
    L12:
        if (r22 >= r03) goto L14;
        ((Choreographer.FrameCallback) r32.get(r22)).doFrame(r6);
        r22 = r22 + 1;
        goto L12
    L14:
        r32.clear();
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0199l0.e(this.f2056a);
        C0199l0 r02 = this.f2056a;
        Object r12 = r02.f2062c;
        monitor-enter(r12);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (r02.f2064e.isEmpty() == false) goto L10;
        r02.f2060a.removeFrameCallback(this);     // Catch: Throwable -> L8
        r02.f2067m = false;     // Catch: Throwable -> L8
    L10:
        monitor-exit(r12);
    }
}
