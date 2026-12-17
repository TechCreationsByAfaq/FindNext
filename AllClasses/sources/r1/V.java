package r1;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f15281a;

    public V(View r22) {
        this.f15281a = new WeakReference(r22);
    }

    public final void a(float r22) {
        View r02 = (View) this.f15281a.get();
        if (r02 == null) goto L6;
        r02.animate().alpha(r22);
        return;
    }

    public final void b() {
        View r02 = (View) this.f15281a.get();
        if (r02 == null) goto L6;
        r02.animate().cancel();
        return;
    }

    public final void c(long r22) {
        View r02 = (View) this.f15281a.get();
        if (r02 == null) goto L6;
        r02.animate().setDuration(r22);
        return;
    }

    public final void d(W r42) {
        View r02 = (View) this.f15281a.get();
        if (r02 == null) goto L8;
        if (r42 == null) goto L6;
        r02.animate().setListener(new D4.f(r42, r02));
        return;
    L6:
        r02.animate().setListener(null);
        return;
    }

    public final void e(float r22) {
        View r02 = (View) this.f15281a.get();
        if (r02 == null) goto L6;
        r02.animate().translationY(r22);
        return;
    }
}
