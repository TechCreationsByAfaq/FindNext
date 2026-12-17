package o;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import n.ViewTreeObserverOnGlobalLayoutListenerC1384d;

/* renamed from: o.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1419M implements PopupWindow.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1384d f13710a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1420N f13711b;

    public C1419M(C1420N r12, ViewTreeObserverOnGlobalLayoutListenerC1384d r22) {
        this.f13711b = r12;
        this.f13710a = r22;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver r02 = this.f13711b.L.getViewTreeObserver();
        if (r02 == null) goto L6;
        r02.removeGlobalOnLayoutListener(this.f13710a);
        return;
    }
}
