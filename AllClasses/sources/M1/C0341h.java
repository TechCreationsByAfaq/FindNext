package M1;

import a.AbstractC0552a;
import android.app.Dialog;
import android.view.View;

/* renamed from: M1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0341h extends AbstractC0552a {

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ C0343j f3920w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0342i f3921x;

    public C0341h(DialogInterfaceOnCancelListenerC0342i r12, C0343j r22) {
        this.f3921x = r12;
        this.f3920w = r22;
    }

    @Override // a.AbstractC0552a
    public final View Q(int r22) {
        this.f3920w.R();
        Dialog r02 = this.f3921x.f3931d0;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.findViewById(r22);
    }

    @Override // a.AbstractC0552a
    public final boolean R() {
        this.f3920w.R();
        return this.f3921x.f3935h0;
    }
}
