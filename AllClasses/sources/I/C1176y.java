package i;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import c5.p0;
import java.util.WeakHashMap;
import r1.AbstractC1641B;
import r1.N;
import s5.AbstractC1693g;

/* renamed from: i.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1176y extends AbstractC1693g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12468f;
    public final /* synthetic */ C1151A g;

    public /* synthetic */ C1176y(C1151A r12, int r22) {
        this.f12468f = r22;
        this.g = r12;
    }

    @Override // r1.W
    public final void a() {
        C1151A r12 = this.g;
        switch(this.f12468f) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        r12.f12321y = null;
        r12.j.requestLayout();
        return;
    L7:
        if (r12.f12317u == false) goto L11;
        View r22 = r12.f12309m;
        if (r22 == null) goto L11;
        r22.setTranslationY(0.0f);
        r12.j.setTranslationY(0.0f);
    L11:
        r12.j.setVisibility(8);
        r12.j.setTransitioning(false);
        r12.f12321y = null;
        p0 r23 = r12.f12313q;
        if (r23 == null) goto L14;
        r23.r(r12.f12312p);
        r12.f12312p = null;
        r12.f12313q = null;
    L14:
        ActionBarOverlayLayout r02 = r12.f12306i;
        if (r02 == null) goto L18;
        WeakHashMap r13 = N.f15274a;
        AbstractC1641B.c(r02);
        return;
    }
}
