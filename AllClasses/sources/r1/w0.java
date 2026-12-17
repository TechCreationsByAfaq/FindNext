package r1;

import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class w0 extends v0 {
    @Override // I2.b
    public final void P(boolean r22) {
        Window r02 = this.g;
        if (r22 == false) goto L5;
        r02.clearFlags(134217728);
        r02.addFlags(Integer.MIN_VALUE);
        View r23 = r02.getDecorView();
        r23.setSystemUiVisibility(r23.getSystemUiVisibility() | 16);
        return;
    L5:
        View r24 = r02.getDecorView();
        r24.setSystemUiVisibility(r24.getSystemUiVisibility() & (-17));
    }
}
