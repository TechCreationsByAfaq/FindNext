package c;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.InterfaceC0703t;

/* renamed from: c.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0751g implements androidx.lifecycle.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0741G f9583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0756l f9584b;

    public /* synthetic */ C0751g(C0741G r12, AbstractActivityC0756l r22) {
        this.f9583a = r12;
        this.f9584b = r22;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r12, EnumC0698n r22) {
        if (r22 != EnumC0698n.ON_CREATE) goto L6;
        OnBackInvokedDispatcher r13 = AbstractC0752h.a(this.f9584b);
        C0741G r23 = this.f9583a;
        r23.f9566e = r13;
        r23.d(r23.g);
        return;
    }
}
