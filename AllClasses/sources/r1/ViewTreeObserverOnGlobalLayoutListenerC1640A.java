package r1;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: r1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1640A implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final WeakHashMap f15265a;

    public ViewTreeObserverOnGlobalLayoutListenerC1640A() {
        this.f15265a = new WeakHashMap();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (Build.VERSION.SDK_INT >= 28) goto L18;
        Iterator r02 = this.f15265a.entrySet().iterator();
    L6:
        if (r02.hasNext() == false) goto L24;
        Map.Entry r12 = (Map.Entry) r02.next();
        View r22 = (View) r12.getKey();
        boolean r32 = ((Boolean) r12.getValue()).booleanValue();
        if (r22.isShown() == true) goto L10;
    L12:
        boolean r42 = false;
    L13:
        if (r32 == r42) goto L6;
        if (r42 == false) goto L16;
        int r33 = 16;
    L17:
        N.e(r22, r33);
        r12.setValue(Boolean.valueOf(r42));
        goto L6
    L16:
        r33 = 32;
        goto L17
    L10:
        if (r22.getWindowVisibility() != 0) goto L12;
        r42 = true;
        goto L13
    L24:
        return;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r12) {
        r12.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r12) {
    }
}
