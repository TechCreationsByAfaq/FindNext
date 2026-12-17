package J4;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.internal.l;
import o.C1476w;

/* loaded from: classes.dex */
public final class c extends C1476w implements a {

    /* renamed from: d, reason: collision with root package name */
    public e f3114d;

    public int getCompassGravity() {
        ViewGroup.LayoutParams r02 = getLayoutParams();
        l.e(r02, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        return ((FrameLayout.LayoutParams) r02).gravity;
    }

    public Drawable getCompassImage() {
        Drawable r02 = getDrawable();
        l.f(r02, "drawable");
        return r02;
    }

    public float getCompassRotation() {
        return getRotation();
    }

    public void setCompassAlpha(float r12) {
        setAlpha(r12);
    }

    public void setCompassEnabled(boolean r22) {
        if (isEnabled() == r22) goto L6;
        setEnabled(r22);
        return;
    }

    public void setCompassGravity(int r32) {
        ViewGroup.LayoutParams r02 = getLayoutParams();
        l.e(r02, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) r02).gravity = r32;
    }

    public void setCompassImage(Drawable r22) {
        l.g(r22, "compass");
        setImageDrawable(r22);
    }

    public void setCompassRotation(float r12) {
        setRotation(r12);
    }

    public void setCompassVisible(boolean r12) {
        if (r12 == false) goto L4;
        int r13 = 0;
    L5:
        setVisibility(r13);
        return;
    L4:
        r13 = 8;
        goto L5
    }
}
