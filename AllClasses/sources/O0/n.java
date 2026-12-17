package o0;

import android.view.RenderNode;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f14072a = null;

    static {
        f14072a = new n();
    }

    public final int a(RenderNode r12) {
        return r12.getAmbientShadowColor();
    }

    public final int b(RenderNode r12) {
        return r12.getSpotShadowColor();
    }

    public final void c(RenderNode r12, int r22) {
        r12.setAmbientShadowColor(r22);
    }

    public final void d(RenderNode r12, int r22) {
        r12.setSpotShadowColor(r22);
    }
}
