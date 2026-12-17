package E0;

import S.C0494s0;
import android.view.View;

/* loaded from: classes.dex */
public final class u1 implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f2125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0494s0 f2126b;

    public u1(View r12, C0494s0 r22) {
        this.f2125a = r12;
        this.f2126b = r22;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r12) {
        this.f2125a.removeOnAttachStateChangeListener(this);
        this.f2126b.w();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r12) {
    }
}
