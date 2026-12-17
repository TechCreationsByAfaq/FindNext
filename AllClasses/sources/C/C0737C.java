package c;

import android.window.OnBackInvokedCallback;
import i.LayoutInflaterFactory2C1170s;

/* renamed from: c.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0737C implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9550a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9551b;

    public /* synthetic */ C0737C(Object r12, int r22) {
        this.f9550a = r22;
        this.f9551b = r12;
    }

    public final void onBackInvoked() {
        switch(this.f9550a) {
            case 0: goto L12;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ((Runnable) this.f9551b).run();
        return;
    L6:
        ((LayoutInflaterFactory2C1170s) this.f9551b).t();
        return;
    L8:
        B5.a r02 = (B5.a) this.f9551b;
        if (r02 == null) goto L14;
        r02.invoke();
        return;
    L14:
        return;
    L12:
        ((C0736B) this.f9551b).invoke();
    }
}
