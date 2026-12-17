package r1;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public final class x0 extends I2.b {
    public final WindowInsetsController g;

    /* renamed from: h, reason: collision with root package name */
    public final Window f15362h;

    public x0(Window r22) {
        this.g = s0.b(r22);
        this.f15362h = r22;
    }

    @Override // I2.b
    public final void P(boolean r22) {
        Window r02 = this.f15362h;
        if (r22 == false) goto L7;
        if (r02 == null) goto L6;
        View r23 = r02.getDecorView();
        r23.setSystemUiVisibility(r23.getSystemUiVisibility() | 16);
    L6:
        s0.i(this.g);
        return;
    L7:
        if (r02 == null) goto L9;
        View r24 = r02.getDecorView();
        r24.setSystemUiVisibility(r24.getSystemUiVisibility() & (-17));
    L9:
        s0.k(this.g);
    }

    @Override // I2.b
    public final void Q(boolean r22) {
        Window r02 = this.f15362h;
        if (r22 == false) goto L7;
        if (r02 == null) goto L6;
        View r23 = r02.getDecorView();
        r23.setSystemUiVisibility(r23.getSystemUiVisibility() | 8192);
    L6:
        s0.d(this.g);
        return;
    L7:
        if (r02 == null) goto L9;
        View r24 = r02.getDecorView();
        r24.setSystemUiVisibility(r24.getSystemUiVisibility() & (-8193));
    L9:
        s0.g(this.g);
    }
}
