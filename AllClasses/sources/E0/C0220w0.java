package E0;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* renamed from: E0.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0220w0 implements InterfaceC0216u0 {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f2133a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f2134b;

    public C0220w0() {
        this.f2133a = new Matrix();
        this.f2134b = new int[2];
    }

    @Override // E0.InterfaceC0216u0
    public void a(View r7, float[] r8) {
        Matrix r02 = this.f2133a;
        r02.reset();
        Q.p(r7, r02);
        ViewParent r12 = r7.getParent();
    L4:
        if ((r12 instanceof View) == false) goto L6;
        r7 = r12;
        r12 = r7.getParent();
        goto L4
    L6:
        int[] r13 = this.f2134b;
        r7.getLocationOnScreen(r13);
        int r32 = r13[0];
        int r52 = r13[1];
        r7.getLocationInWindow(r13);
        int r72 = r13[0];
        r02.postTranslate(r72 - r32, r13[1] - r52);
        l0.M.y(r02, r8);
    }
}
