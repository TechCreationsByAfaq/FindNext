package N0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import r1.WindowInsetsControllerOnControllableInsetsChangedListenerC1661t;
import r1.c0;

/* loaded from: classes.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ void A(WindowInsetsController r02, int r12) {
        r02.hide(r12);
    }

    public static /* bridge */ /* synthetic */ void B(WindowInsetsController r02, WindowInsetsControllerOnControllableInsetsChangedListenerC1661t r12) {
        r02.removeOnControllableInsetsChangedListener(r12);
    }

    public static /* bridge */ /* synthetic */ int C() {
        return WindowInsets.Type.navigationBars();
    }

    public static /* bridge */ /* synthetic */ int D() {
        return WindowInsets.Type.captionBar();
    }

    public static /* bridge */ /* synthetic */ float a(WindowInsetsAnimation r02) {
        return r02.getInterpolatedFraction();
    }

    public static /* bridge */ /* synthetic */ int b() {
        return WindowInsets.Type.ime();
    }

    public static /* bridge */ /* synthetic */ long c(WindowInsetsAnimation r22) {
        return r22.getDurationMillis();
    }

    public static /* bridge */ /* synthetic */ Insets d(WindowInsets r02, int r12) {
        return r02.getInsets(r12);
    }

    public static /* bridge */ /* synthetic */ Insets e(WindowInsetsAnimation.Bounds r02) {
        return r02.getUpperBound();
    }

    public static /* bridge */ /* synthetic */ WindowInsets f() {
        return WindowInsets.CONSUMED;
    }

    public static /* synthetic */ WindowInsetsAnimation.Bounds g(Insets r12, Insets r22) {
        return new WindowInsetsAnimation.Bounds(r12, r22);
    }

    public static /* synthetic */ WindowInsetsAnimation h(int r12, Interpolator r22, long r32) {
        return new WindowInsetsAnimation(r12, r22, r32);
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation i(Object r02) {
        return (WindowInsetsAnimation) r02;
    }

    public static /* bridge */ /* synthetic */ WindowInsetsController j(View r02) {
        return r02.getWindowInsetsController();
    }

    public static /* bridge */ /* synthetic */ String k(Context r02) {
        return r02.getAttributionTag();
    }

    public static /* synthetic */ void l() {
    }

    public static /* bridge */ /* synthetic */ void m(Outline r02, Path r12) {
        r02.setPath(r12);
    }

    public static /* bridge */ /* synthetic */ void n(View r02, c0 r12) {
        r02.setWindowInsetsAnimationCallback(r12);
    }

    public static /* bridge */ /* synthetic */ void o(WindowInsets.Builder r02, int r12, Insets r22) {
        r02.setInsets(r12, r22);
    }

    public static /* bridge */ /* synthetic */ void p(WindowInsetsAnimation r02, float r12) {
        r02.setFraction(r12);
    }

    public static /* bridge */ /* synthetic */ void q(WindowInsetsController r02, int r12) {
        r02.show(r12);
    }

    public static /* bridge */ /* synthetic */ void r(WindowInsetsController r02, WindowInsetsControllerOnControllableInsetsChangedListenerC1661t r12) {
        r02.addOnControllableInsetsChangedListener(r12);
    }

    public static /* bridge */ /* synthetic */ boolean s(Canvas r02, float r12, float r22, float r32, float r42) {
        return r02.quickReject(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ boolean t(Canvas r02, Path r12) {
        return r02.quickReject(r12);
    }

    public static /* bridge */ /* synthetic */ boolean u(Canvas r02, RectF r12) {
        return r02.quickReject(r12);
    }

    public static /* bridge */ /* synthetic */ boolean v(WindowInsets r02, int r12) {
        return r02.isVisible(r12);
    }

    public static /* bridge */ /* synthetic */ float w(WindowInsetsAnimation r02) {
        return r02.getFraction();
    }

    public static /* bridge */ /* synthetic */ int x() {
        return WindowInsets.Type.statusBars();
    }

    public static /* bridge */ /* synthetic */ Insets y(WindowInsets r02, int r12) {
        return r02.getInsetsIgnoringVisibility(r12);
    }

    public static /* bridge */ /* synthetic */ Insets z(WindowInsetsAnimation.Bounds r02) {
        return r02.getLowerBound();
    }
}
