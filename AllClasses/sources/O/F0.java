package o;

import android.os.Handler;
import android.widget.AbsListView;

/* loaded from: classes.dex */
public final class F0 implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0 f13672a;

    public F0(H0 r12) {
        this.f13672a = r12;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView r22, int r32) {
        if (r32 != 1) goto L11;
        H0 r23 = this.f13672a;
        if (r23.f13680D.getInputMethodMode() != 2) goto L8;
        return;
    L8:
        if (r23.f13680D.getContentView() == null) goto L12;
        Handler r33 = r23.f13701z;
        E0 r24 = r23.f13697v;
        r33.removeCallbacks(r24);
        r24.run();
        return;
    L12:
        return;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView r12, int r22, int r32, int r42) {
    }
}
