package S0;

import android.os.Handler;

/* loaded from: classes.dex */
public class q extends p {
    @Override // S0.p
    public final void a(I.D r12) {
        r12.closeConnection();
    }

    @Override // S0.p, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.deleteSurroundingTextInCodePoints(r22, r32);
    }

    @Override // S0.p, android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }
}
