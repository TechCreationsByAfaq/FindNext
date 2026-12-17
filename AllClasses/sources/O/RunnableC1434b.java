package o;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: o.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1434b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13771a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f13772b;

    public /* synthetic */ RunnableC1434b(ActionBarOverlayLayout r12, int r22) {
        this.f13771a = r22;
        this.f13772b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f13771a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ActionBarOverlayLayout r02 = this.f13772b;
        r02.g();
        r02.f8783B = r02.f8791d.animate().translationY(-r02.f8791d.getHeight()).setListener(r02.f8784C);
        return;
    L6:
        ActionBarOverlayLayout r03 = this.f13772b;
        r03.g();
        r03.f8783B = r03.f8791d.animate().translationY(0.0f).setListener(r03.f8784C);
    }
}
