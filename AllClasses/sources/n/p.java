package n;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class p extends FrameLayout implements m.b {

    /* renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f13575a;

    /* JADX WARN: Multi-variable type inference failed */
    public p(View r22) {
        super(r22.getContext());
        this.f13575a = (CollapsibleActionView) r22;
        addView(r22);
    }

    @Override // m.b
    public final void a() {
        this.f13575a.onActionViewExpanded();
    }

    @Override // m.b
    public final void d() {
        this.f13575a.onActionViewCollapsed();
    }
}
