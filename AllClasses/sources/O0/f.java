package o0;

import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.RenderNode;
import android.view.WindowInsets;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public abstract /* synthetic */ class f {
    public static /* bridge */ /* synthetic */ void A(RenderNode r12) {
        r12.setTranslationX(0.0f);
    }

    public static /* bridge */ /* synthetic */ void B(RenderNode r12) {
        r12.setRotationY(0.0f);
    }

    public static /* bridge */ /* synthetic */ void C(RenderNode r12) {
        r12.setRotationZ(0.0f);
    }

    public static /* bridge */ /* synthetic */ void D(RenderNode r12) {
        r12.setTranslationY(0.0f);
    }

    public static /* synthetic */ RenderNode a() {
        return new RenderNode("graphicsLayer");
    }

    public static /* synthetic */ WindowInsets.Builder b() {
        return new WindowInsets.Builder();
    }

    public static /* bridge */ /* synthetic */ WindowInsets c(WindowInsets.Builder r02) {
        return r02.build();
    }

    public static /* bridge */ /* synthetic */ String d(SSLSocket r02) {
        return r02.getApplicationProtocol();
    }

    public static /* bridge */ /* synthetic */ void e(RenderNode r12) {
        r12.setHasOverlappingRendering(true);
    }

    public static /* bridge */ /* synthetic */ void f(RenderNode r02, float r12) {
        r02.setElevation(r12);
    }

    public static /* bridge */ /* synthetic */ void g(RenderNode r02, int r12) {
        r02.setAmbientShadowColor(r12);
    }

    public static /* bridge */ /* synthetic */ void h(RenderNode r02, int r12, int r22, int r32, int r42) {
        r02.setPosition(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ void i(RenderNode r02, Matrix r12) {
        r02.getMatrix(r12);
    }

    public static /* bridge */ /* synthetic */ void j(RenderNode r02, boolean r12) {
        r02.setClipToBounds(r12);
    }

    public static /* bridge */ /* synthetic */ void k(WindowInsets.Builder r02, Insets r12) {
        r02.setSystemWindowInsets(r12);
    }

    public static /* bridge */ /* synthetic */ void l(SSLParameters r02, String[] r12) {
        r02.setApplicationProtocols(r12);
    }

    public static /* bridge */ /* synthetic */ boolean m(RenderNode r02) {
        return r02.hasDisplayList();
    }

    public static /* bridge */ /* synthetic */ void n(RenderNode r22) {
        r22.setUseCompositingLayer(false, null);
    }

    public static /* bridge */ /* synthetic */ void o(RenderNode r02, float r12) {
        r02.setPivotX(r12);
    }

    public static /* bridge */ /* synthetic */ void p(RenderNode r02, int r12) {
        r02.setSpotShadowColor(r12);
    }

    public static /* bridge */ /* synthetic */ void q(WindowInsets.Builder r02, Insets r12) {
        r02.setStableInsets(r12);
    }

    public static /* bridge */ /* synthetic */ void r(RenderNode r12) {
        r12.setHasOverlappingRendering(false);
    }

    public static /* bridge */ /* synthetic */ void s(RenderNode r02, float r12) {
        r02.setPivotY(r12);
    }

    public static /* bridge */ /* synthetic */ void t(WindowInsets.Builder r02, Insets r12) {
        r02.setSystemGestureInsets(r12);
    }

    public static /* bridge */ /* synthetic */ void u(RenderNode r12) {
        r12.setRotationX(0.0f);
    }

    public static /* bridge */ /* synthetic */ void v(RenderNode r02, float r12) {
        r02.setCameraDistance(r12);
    }

    public static /* bridge */ /* synthetic */ void w(WindowInsets.Builder r02, Insets r12) {
        r02.setMandatorySystemGestureInsets(r12);
    }

    public static /* bridge */ /* synthetic */ void x(RenderNode r02) {
        r02.resetPivot();
    }

    public static /* bridge */ /* synthetic */ void y(WindowInsets.Builder r02, Insets r12) {
        r02.setTappableElementInsets(r12);
    }

    public static /* bridge */ /* synthetic */ void z(RenderNode r12) {
        r12.setClipToBounds(false);
    }
}
