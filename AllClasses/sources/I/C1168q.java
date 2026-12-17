package i;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import s5.AbstractC1693g;

/* renamed from: i.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1168q extends ContentFrameLayout {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C1170s f12388n;

    public C1168q(LayoutInflaterFactory2C1170s r12, m.c r22) {
        this.f12388n = r12;
        super(r22, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent r22) {
        if (this.f12388n.i(r22) == false) goto L5;
    L8:
        return true;
    L5:
        if (super.dispatchKeyEvent(r22) == true) goto L8;
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r42) {
        if (r42.getAction() != 0) goto L14;
        int r02 = (int) r42.getX();
        int r12 = (int) r42.getY();
        if (r02 < (-5)) goto L11;
        if (r12 < (-5)) goto L11;
        if (r02 > (getWidth() + 5)) goto L11;
        if (r12 <= (getHeight() + 5)) goto L14;
    L11:
        LayoutInflaterFactory2C1170s r43 = this.f12388n;
        r43.h(r43.q(0), true);
        return true;
    L14:
        return super.onInterceptTouchEvent(r42);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int r22) {
        setBackgroundDrawable(AbstractC1693g.C(getContext(), r22));
    }
}
