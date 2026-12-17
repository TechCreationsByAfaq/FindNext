package S0;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* loaded from: classes.dex */
public final class t extends s {
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture r22, Executor r32, IntConsumer r42) {
        I.D r02 = this.f6700b;
        if (r02 == null) goto L6;
        r02.performHandwritingGesture(r22, r32, r42);
        return;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture r22, CancellationSignal r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.previewHandwritingGesture(r22, r32);
    }
}
