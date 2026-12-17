package a2;

import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;

/* renamed from: a2.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0580g1 extends FrameLayout {
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent r52) {
        kotlin.jvm.internal.l.g(r52, "event");
        ViewParent r02 = getParent();
        if (r02 == null) goto L12;
        boolean r22 = true;
        if (r52.getActionMasked() != 1) goto L7;
    L9:
        r22 = false;
    L10:
        r02.requestDisallowInterceptTouchEvent(r22);
        goto L12
    L7:
        if (r52.getActionMasked() == 3) goto L9;
    L12:
        return super.dispatchTouchEvent(r52);
    }
}
