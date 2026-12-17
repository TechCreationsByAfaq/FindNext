package E0;

import android.content.Context;
import android.content.Intent;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;
import android.os.Trace;
import android.text.TextPaint;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract /* synthetic */ class Q {
    public static /* bridge */ /* synthetic */ boolean A(RenderNode r02) {
        return r02.getClipToOutline();
    }

    public static /* bridge */ /* synthetic */ int B(RenderNode r02) {
        return r02.getWidth();
    }

    public static /* bridge */ /* synthetic */ int C(RenderNode r02) {
        return r02.getHeight();
    }

    public static /* bridge */ /* synthetic */ int D(RenderNode r02) {
        return r02.getLeft();
    }

    public static /* bridge */ /* synthetic */ float a(RenderNode r02) {
        return r02.getAlpha();
    }

    public static /* bridge */ /* synthetic */ int b(RenderNode r02) {
        return r02.getTop();
    }

    public static /* bridge */ /* synthetic */ int c(TextPaint r7, CharSequence r8, int r9, int r10) {
        return r7.getTextRunCursor(r8, 0, r9, false, r10, 2);
    }

    public static /* synthetic */ RenderNode d() {
        return new RenderNode("Compose");
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession e(Object r02) {
        return (ContentCaptureSession) r02;
    }

    public static /* bridge */ /* synthetic */ void f(Canvas r02, int r12, BlendMode r22) {
        r02.drawColor(r12, r22);
    }

    public static /* bridge */ /* synthetic */ void g(Canvas r02, long r12) {
        r02.drawColor(r12);
    }

    public static /* bridge */ /* synthetic */ void h(Canvas r02, long r12, BlendMode r32) {
        r02.drawColor(r12, r32);
    }

    public static /* bridge */ /* synthetic */ void i(Canvas r12, BlendMode r22) {
        r12.drawColor(0, r22);
    }

    public static /* bridge */ /* synthetic */ void j(Canvas r02, RectF r12, float r22, float r32, RectF r42, float r52, float r6, Paint r7) {
        r02.drawDoubleRoundRect(r12, r22, r32, r42, r52, r6, r7);
    }

    public static /* bridge */ /* synthetic */ void k(Canvas r02, RectF r12, float[] r22, RectF r32, float[] r42, Paint r52) {
        r02.drawDoubleRoundRect(r12, r22, r32, r42, r52);
    }

    public static /* bridge */ /* synthetic */ void l(Canvas r02, MeasuredText r12, int r22, int r32, int r42, int r52, float r6, float r7, boolean r8, Paint r9) {
        r02.drawTextRun(r12, r22, r32, r42, r52, r6, r7, r8, r9);
    }

    public static /* bridge */ /* synthetic */ void m(Paint r02, CharSequence r12, int r22, int r32, Rect r42) {
        r02.getTextBounds(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ void n(RenderNode r02, int r12) {
        r02.offsetTopAndBottom(r12);
    }

    public static /* bridge */ /* synthetic */ void o(View r12) {
        r12.setForceDarkAllowed(false);
    }

    public static /* bridge */ /* synthetic */ void p(View r02, Matrix r12) {
        r02.transformMatrixToGlobal(r12);
    }

    public static /* bridge */ /* synthetic */ boolean q() {
        return Trace.isEnabled();
    }

    public static /* bridge */ /* synthetic */ boolean r(Context r12, Intent r22, Executor r32, com.google.android.gms.common.internal.T r42) {
        return r12.bindService(r22, 4225, r32, r42);
    }

    public static /* bridge */ /* synthetic */ boolean s(RenderNode r12) {
        return r12.setHasOverlappingRendering(true);
    }

    public static /* bridge */ /* synthetic */ boolean t(RenderNode r02, int r12, int r22, int r32, int r42) {
        return r02.setPosition(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ float u(RenderNode r02) {
        return r02.getElevation();
    }

    public static /* bridge */ /* synthetic */ int v(RenderNode r02) {
        return r02.getRight();
    }

    public static /* bridge */ /* synthetic */ int w(TextPaint r7, CharSequence r8, int r9, int r10) {
        return r7.getTextRunCursor(r8, 0, r9, false, r10, 0);
    }

    public static /* bridge */ /* synthetic */ void x(RenderNode r02, int r12) {
        r02.offsetLeftAndRight(r12);
    }

    public static /* bridge */ /* synthetic */ boolean y(RenderNode r02) {
        return r02.getClipToBounds();
    }

    public static /* bridge */ /* synthetic */ int z(RenderNode r02) {
        return r02.getBottom();
    }
}
