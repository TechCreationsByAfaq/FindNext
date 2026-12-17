package I;

import B3.AbstractC0083h;
import E0.i1;
import G.W;
import K.O;
import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f2887a = null;

    static {
        f2887a = new h();
    }

    public final void a(W r7, O r8, HandwritingGesture r9, i1 r10, Executor r11, IntConsumer r12, B5.c r13) {
        if (r7 == null) goto L4;
        int r72 = t.f2899a.i(r7, r9, r8, r10, r13);
    L5:
        if (r12 != null) goto L7;
        return;
    L7:
        if (r11 == null) goto L9;
        r11.execute(new g(r12, r72, 0));
        return;
    L9:
        AbstractC0083h.z(r12, r72);
        return;
    L4:
        r72 = 3;
        goto L5
    }

    public final boolean b(W r22, O r32, PreviewableHandwritingGesture r42, CancellationSignal r52) {
        if (r22 != null) goto L6;
        return false;
    L6:
        return t.f2899a.A(r22, r42, r32, r52);
    }
}
