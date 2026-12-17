package r1;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: r1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1660s implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f15349a;

    /* renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f15350b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f15351c;

    public ViewTreeObserverOnPreDrawListenerC1660s(View r12, Runnable r22) {
        this.f15349a = r12;
        this.f15350b = r12.getViewTreeObserver();
        this.f15351c = r22;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean r02 = this.f15350b.isAlive();
        View r12 = this.f15349a;
        if (r02 == false) goto L5;
        this.f15350b.removeOnPreDrawListener(this);
    L6:
        r12.removeOnAttachStateChangeListener(this);
        this.f15351c.run();
        return true;
    L5:
        r12.getViewTreeObserver().removeOnPreDrawListener(this);
        goto L6
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r12) {
        this.f15350b = r12.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r22) {
        boolean r23 = this.f15350b.isAlive();
        View r02 = this.f15349a;
        if (r23 == false) goto L5;
        this.f15350b.removeOnPreDrawListener(this);
    L6:
        r02.removeOnAttachStateChangeListener(this);
        return;
    L5:
        r02.getViewTreeObserver().removeOnPreDrawListener(this);
        goto L6
    }
}
