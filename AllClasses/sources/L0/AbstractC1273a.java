package l0;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.text.TextDirectionHeuristic;
import android.view.View;
import android.widget.TextView;

/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1273a {
    public static /* bridge */ /* synthetic */ BlendMode A() {
        return BlendMode.SCREEN;
    }

    public static /* bridge */ /* synthetic */ BlendMode B() {
        return BlendMode.OVERLAY;
    }

    public static /* bridge */ /* synthetic */ BlendMode C() {
        return BlendMode.DARKEN;
    }

    public static /* bridge */ /* synthetic */ BlendMode D() {
        return BlendMode.LIGHTEN;
    }

    public static /* bridge */ /* synthetic */ int a(BlendMode r02) {
        return r02.ordinal();
    }

    public static /* bridge */ /* synthetic */ int b(BlendModeColorFilter r02) {
        return r02.getColor();
    }

    public static /* bridge */ /* synthetic */ long c(View r22) {
        return r22.getUniqueDrawingId();
    }

    public static /* bridge */ /* synthetic */ BlendMode d() {
        return BlendMode.SRC_OUT;
    }

    public static /* bridge */ /* synthetic */ BlendMode e(BlendModeColorFilter r02) {
        return r02.getMode();
    }

    public static /* synthetic */ BlendModeColorFilter f(int r12, BlendMode r22) {
        return new BlendModeColorFilter(r12, r22);
    }

    public static /* bridge */ /* synthetic */ TextDirectionHeuristic g(TextView r02) {
        return r02.getTextDirectionHeuristic();
    }

    public static /* synthetic */ void h() {
    }

    public static /* bridge */ /* synthetic */ void i(Canvas r02) {
        r02.enableZ();
    }

    public static /* bridge */ /* synthetic */ void j(Paint r02, BlendMode r12) {
        r02.setBlendMode(r12);
    }

    public static /* bridge */ /* synthetic */ void k(RenderNode r02) {
        r02.discardDisplayList();
    }

    public static /* bridge */ /* synthetic */ void l(RenderNode r02, float r12) {
        r02.setScaleY(r12);
    }

    public static /* bridge */ /* synthetic */ void m(RenderNode r02, Outline r12) {
        r02.setOutline(r12);
    }

    public static /* bridge */ /* synthetic */ void n(RenderNode r02, boolean r12) {
        r02.setClipToOutline(r12);
    }

    public static /* bridge */ /* synthetic */ boolean o(TextView r02) {
        return r02.isHorizontallyScrollable();
    }

    public static /* bridge */ /* synthetic */ BlendMode[] p() {
        return BlendMode.values();
    }

    public static /* bridge */ /* synthetic */ BlendMode q() {
        return BlendMode.DST_OUT;
    }

    public static /* bridge */ /* synthetic */ void r(Canvas r02) {
        r02.disableZ();
    }

    public static /* bridge */ /* synthetic */ void s(RenderNode r22) {
        r22.setUseCompositingLayer(true, null);
    }

    public static /* bridge */ /* synthetic */ void t(RenderNode r02, float r12) {
        r02.setAlpha(r12);
    }

    public static /* bridge */ /* synthetic */ BlendMode u() {
        return BlendMode.COLOR_DODGE;
    }

    public static /* bridge */ /* synthetic */ BlendMode v() {
        return BlendMode.SRC_ATOP;
    }

    public static /* bridge */ /* synthetic */ void w(RenderNode r02, float r12) {
        r02.setScaleX(r12);
    }

    public static /* bridge */ /* synthetic */ BlendMode x() {
        return BlendMode.XOR;
    }

    public static /* bridge */ /* synthetic */ BlendMode y() {
        return BlendMode.PLUS;
    }

    public static /* bridge */ /* synthetic */ BlendMode z() {
        return BlendMode.MODULATE;
    }
}
