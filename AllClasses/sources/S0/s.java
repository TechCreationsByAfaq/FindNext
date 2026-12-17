package S0;

import android.os.Bundle;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public class s extends q {
    @Override // S0.p, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo r22, int r32, Bundle r42) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.commitContent(r22, r32, r42);
    }
}
