package r1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: r1.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1662u extends C2.f {

    /* renamed from: c, reason: collision with root package name */
    public View f15353c;

    /* JADX WARN: Type inference failed for: r4v0, types: [r1.t] */
    @Override // C2.f
    public final void r() {
        View r02 = this.f15353c;
        if (r02 == null) goto L5;
        WindowInsetsController r12 = N0.h.j(r02);
    L6:
        if (r12 == null) goto L12;
        final AtomicBoolean r22 = new AtomicBoolean(false);
        ?? r42 = new WindowInsetsControllerOnControllableInsetsChangedListenerC1661t(r22);
        N0.h.r(r12, r42);
        if (r22.get() == true) goto L11;
        if (r02 == null) goto L11;
        ((InputMethodManager) r02.getContext().getSystemService("input_method")).hideSoftInputFromWindow(r02.getWindowToken(), 0);
    L11:
        N0.h.B(r12, r42);
        N0.h.A(r12, N0.h.b());
        return;
    L12:
        super.r();
        return;
    L5:
        r12 = null;
        goto L6
    }

    @Override // C2.f
    public final void v() {
        View r02 = this.f15353c;
        if (r02 != null) goto L5;
    L7:
        if (r02 == null) goto L9;
        WindowInsetsController r03 = N0.h.j(r02);
    L10:
        if (r03 == null) goto L12;
        N0.h.q(r03, N0.h.b());
    L12:
        super.v();
        return;
    L9:
        r03 = null;
        goto L10
    L5:
        if (Build.VERSION.SDK_INT >= 33) goto L7;
        ((InputMethodManager) r02.getContext().getSystemService("input_method")).isActive();
        goto L7
    }
}
