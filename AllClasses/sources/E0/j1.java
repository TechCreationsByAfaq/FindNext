package E0;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes.dex */
public final class j1 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2054a;

    public /* synthetic */ j1(int r12) {
        this.f2054a = r12;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View r32, Outline r42) {
        switch(this.f2054a) {
            case 0: goto L14;
            case 1: goto L12;
            case 2: goto L10;
            default: goto L5;
        };
    L10:
        r42.setRect(0, 0, r32.getWidth(), r32.getHeight());
        r42.setAlpha(0.0f);
        return;
    L12:
        r42.setRect(0, 0, r32.getWidth(), r32.getHeight());
        r42.setAlpha(0.0f);
        return;
    L14:
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
        Outline r33 = ((l1) r32).f2079e.b();
        kotlin.jvm.internal.l.d(r33);
        r42.set(r33);
        return;
    L5:
        if ((r32 instanceof o0.p) == false) goto L16;
        Outline r34 = ((o0.p) r32).f14079e;
        if (r34 == null) goto L17;
        r42.set(r34);
        return;
    L17:
        return;
    }
}
