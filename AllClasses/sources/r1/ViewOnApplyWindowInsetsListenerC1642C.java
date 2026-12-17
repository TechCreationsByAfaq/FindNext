package r1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* renamed from: r1.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC1642C implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public u0 f15266a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f15267b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1658p f15268c;

    public ViewOnApplyWindowInsetsListenerC1642C(View r12, InterfaceC1658p r22) {
        this.f15267b = r12;
        this.f15268c = r22;
        this.f15266a = null;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View r6, WindowInsets r7) {
        u0 r02 = u0.c(r6, r7);
        int r12 = Build.VERSION.SDK_INT;
        InterfaceC1658p r22 = this.f15268c;
        if (r12 >= 30) goto L8;
        D.a(r7, this.f15267b);
        if (r02.equals(this.f15266a) == false) goto L8;
        return r22.a(r6, r02).b();
    L8:
        this.f15266a = r02;
        u0 r72 = r22.a(r6, r02);
        if (r12 >= 30) goto L11;
        WeakHashMap r03 = N.f15274a;
        AbstractC1641B.c(r6);
        return r72.b();
    L11:
        return r72.b();
    }
}
