package E0;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.neartrack.familygps.R;
import l0.AbstractC1276d;

/* loaded from: classes.dex */
public class G0 extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1816a;

    public G0(Context r22) {
        super(r22);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void a(l0.r r12, l1 r22, long r32) {
        super.drawChild(AbstractC1276d.a(r12), r22, r32);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas r6) {
        int r02 = super.getChildCount();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L18;
        View r32 = getChildAt(r22);
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
        if (((l1) r32).f2082m == true) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        this.f1816a = true;
        super.dispatchDraw(r6);     // Catch: Throwable -> L9
        this.f1816a = false;
        return;
    L9:
        th = move-exception;
        this.f1816a = false;
        throw th;
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f1816a == true) goto L7;
        return 0;
    L7:
        return super.getChildCount();
    }

    @Override // android.view.View
    public final void onMeasure(int r12, int r22) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
    }
}
