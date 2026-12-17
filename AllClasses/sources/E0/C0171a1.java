package E0;

import android.view.RenderNode;

/* renamed from: E0.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0171a1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0171a1 f2007a = null;

    static {
        f2007a = new C0171a1();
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
