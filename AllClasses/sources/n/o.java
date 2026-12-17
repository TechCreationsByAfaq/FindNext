package n;

import android.view.ActionProvider;
import android.view.View;

/* loaded from: classes.dex */
public final class o implements ActionProvider.VisibilityListener {

    /* renamed from: a, reason: collision with root package name */
    public final ActionProvider f13572a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f13573b;

    /* renamed from: c, reason: collision with root package name */
    public L3.c f13574c;

    public o(s r12, ActionProvider r22) {
        this.f13573b = r12;
        this.f13572a = r22;
    }

    public final View a(n r22) {
        return this.f13572a.onCreateActionView(r22);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean r22) {
        L3.c r23 = this.f13574c;
        if (r23 == null) goto L6;
        l r24 = ((n) r23.f3528b).f13559n;
        r24.f13526h = true;
        r24.p(true);
        return;
    }
}
