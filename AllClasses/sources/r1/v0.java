package r1;

import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public class v0 extends I2.b {
    public final Window g;

    public v0(Window r12) {
        this.g = r12;
    }

    @Override // I2.b
    public final void Q(boolean r22) {
        Window r02 = this.g;
        if (r22 == false) goto L5;
        r02.clearFlags(67108864);
        r02.addFlags(Integer.MIN_VALUE);
        View r23 = r02.getDecorView();
        r23.setSystemUiVisibility(r23.getSystemUiVisibility() | 8192);
        return;
    L5:
        View r24 = r02.getDecorView();
        r24.setSystemUiVisibility(r24.getSystemUiVisibility() & (-8193));
    }
}
