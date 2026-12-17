package o;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* renamed from: o.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1479x0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13971a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractViewOnTouchListenerC1481y0 f13972b;

    public /* synthetic */ RunnableC1479x0(AbstractViewOnTouchListenerC1481y0 r12, int r22) {
        this.f13971a = r22;
        this.f13972b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f13971a) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        AbstractViewOnTouchListenerC1481y0 r02 = this.f13972b;
        r02.a();
        View r12 = r02.f13976d;
        if (r12.isEnabled() == true) goto L7;
        return;
    L7:
        if (r12.isLongClickable() == false) goto L10;
        return;
    L10:
        if (r02.c() == false) goto L20;
        r12.getParent().requestDisallowInterceptTouchEvent(true);
        long r6 = SystemClock.uptimeMillis();
        MotionEvent r22 = MotionEvent.obtain(r6, r6, 3, 0.0f, 0.0f, 0);
        r12.onTouchEvent(r22);
        r22.recycle();
        r02.f13979l = true;
        return;
    L20:
        return;
    L14:
        ViewParent r03 = this.f13972b.f13976d.getParent();
        if (r03 == null) goto L21;
        r03.requestDisallowInterceptTouchEvent(true);
        return;
    }
}
