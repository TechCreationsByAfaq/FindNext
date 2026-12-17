package N0;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;

/* loaded from: classes.dex */
public final class x extends Canvas {

    /* renamed from: a, reason: collision with root package name */
    public Canvas f4106a;

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path r32) {
        f r02 = f.f4073a;
        Canvas r12 = this.f4106a;
        if (r12 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.a(r12, r32);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF r32) {
        f r02 = f.f4073a;
        Canvas r12 = this.f4106a;
        if (r12 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.e(r12, r32);
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path r22, Region.Op r32) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipPath(r22, r32);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF r22, Region.Op r32) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipRect(r22, r32);
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.concat(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        g r02 = g.f4074a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.a(r12);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int r22, int r32, int r42, int r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawARGB(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF r7, float r8, float r9, boolean r10, Paint r11) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawArc(r7, r8, r9, r10, r11);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap r22, float r32, float r42, Paint r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawBitmap(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap r11, int r12, int r13, float[] r14, int r15, int[] r16, int r17, Paint r18) {
        Canvas r19 = this.f4106a;
        if (r19 == null) goto L6;
        r19.drawBitmapMesh(r11, r12, r13, r14, r15, r16, r17, r18);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float r22, float r32, float r42, Paint r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawCircle(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawColor(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF r11, float r12, float r13, RectF r14, float r15, float r16, Paint r17) {
        g r02 = g.f4074a;
        Canvas r18 = this.f4106a;
        if (r18 == null) goto L6;
        r02.e(r18, r11, r12, r13, r14, r15, r16, r17);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] r11, int r12, float[] r13, int r14, int r15, Font r16, Paint r17) {
        j r02 = j.f4076a;
        Canvas r18 = this.f4106a;
        if (r18 == null) goto L6;
        r02.a(r18, r11, r12, r13, r14, r15, r16, r17);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float r7, float r8, float r9, float r10, Paint r11) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawLine(r7, r8, r9, r10, r11);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] r22, int r32, int r42, Paint r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawLines(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF r22, Paint r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawOval(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPaint(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch r32, Rect r42, Paint r52) {
        j r02 = j.f4076a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.b(r12, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path r22, Paint r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPath(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPicture(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float r22, float r32, Paint r42) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPoint(r22, r32, r42);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] r22, int r32, int r42, Paint r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPoints(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] r7, int r8, int r9, float[] r10, Paint r11) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPosText(r7, r8, r9, r10, r11);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int r22, int r32, int r42) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawRGB(r22, r32, r42);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF r22, Paint r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawRect(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode r32) {
        g r02 = g.f4074a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.g(r12, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF r22, float r32, float r42, Paint r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawRoundRect(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] r8, int r9, int r10, float r11, float r12, Paint r13) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawText(r8, r9, r10, r11, r12, r13);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] r9, int r10, int r11, Path r12, float r13, float r14, Paint r15) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawTextOnPath(r9, r10, r11, r12, r13, r14, r15);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, Paint r21) {
        e r02 = e.f4072a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.b(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode r15, int r16, float[] r17, int r18, float[] r19, int r20, int[] r21, int r22, short[] r23, int r24, int r25, Paint r26) {
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r12.drawVertices(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        g r02 = g.f4074a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.i(r12);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L8;
        boolean r03 = r02.getClipBounds(r52);
        if (r03 == false) goto L7;
        r52.set(0, 0, r52.width(), com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    L7:
        return r03;
    L8:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.getDensity();
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.getDrawFilter();
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.getHeight();
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.getMatrix(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.getMaximumBitmapHeight();
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.getMaximumBitmapWidth();
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.getSaveCount();
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.getWidth();
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.isOpaque();
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF r22, Canvas.EdgeType r32) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.quickReject(r22, r32);
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.restore();
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.restoreToCount(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void rotate(float r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.rotate(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int save() {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.save();
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF r22, Paint r32, int r42) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.saveLayer(r22, r32, r42);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF r22, int r32, int r42) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.saveLayerAlpha(r22, r32, r42);
    }

    @Override // android.graphics.Canvas
    public final void scale(float r22, float r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.scale(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.setBitmap(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.setDensity(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.setDrawFilter(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix r22) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.setMatrix(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void skew(float r22, float r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.skew(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void translate(float r22, float r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.translate(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect r32) {
        f r02 = f.f4073a;
        Canvas r12 = this.f4106a;
        if (r12 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.d(r12, r32);
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path r22) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipPath(r22);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect r22, Region.Op r32) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipRect(r22, r32);
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float r11, float r12, float r13, float r14, float r15, float r16, boolean r17, Paint r18) {
        Canvas r19 = this.f4106a;
        if (r19 == null) goto L6;
        r19.drawArc(r11, r12, r13, r14, r15, r16, r17, r18);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap r22, Rect r32, RectF r42, Paint r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawBitmap(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long r32) {
        g r02 = g.f4074a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.c(r12, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] r22, Paint r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawLines(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float r7, float r8, float r9, float r10, Paint r11) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawOval(r7, r8, r9, r10, r11);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch r32, RectF r42, Paint r52) {
        j r02 = j.f4076a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.c(r12, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture r22, RectF r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPicture(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] r22, Paint r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPoints(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String r22, float[] r32, Paint r42) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPosText(r22, r32, r42);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect r22, Paint r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawRect(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float r9, float r10, float r11, float r12, float r13, float r14, Paint r15) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawRoundRect(r9, r10, r11, r12, r13, r14, r15);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawText(String r22, float r32, float r42, Paint r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawText(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String r7, Path r8, float r9, float r10, Paint r11) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawTextOnPath(r7, r8, r9, r10, r11);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF r32) {
        i r02 = i.f4075a;
        Canvas r12 = this.f4106a;
        if (r12 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.c(r12, r32);
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF r22, Paint r32) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.saveLayer(r22, r32);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF r22, int r32) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.saveLayerAlpha(r22, r32);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float r7, float r8, float r9, float r10) {
        f r02 = f.f4073a;
        Canvas r12 = this.f4106a;
        if (r12 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.b(r12, r7, r8, r9, r10);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF r22) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipRect(r22);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap r22, Rect r32, Rect r42, Paint r52) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawBitmap(r22, r32, r42, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int r22, PorterDuff.Mode r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawColor(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture r22, Rect r32) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawPicture(r22, r32);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float r7, float r8, float r9, float r10, Paint r11) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawRect(r7, r8, r9, r10, r11);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawText(String r8, int r9, int r10, float r11, float r12, Paint r13) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawText(r8, r9, r10, r11, r12, r13);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path r22, Canvas.EdgeType r32) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.quickReject(r22, r32);
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float r8, float r9, float r10, float r11, Paint r12, int r13) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.saveLayer(r8, r9, r10, r11, r12, r13);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float r8, float r9, float r10, float r11, int r12, int r13) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.saveLayerAlpha(r8, r9, r10, r11, r12, r13);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int r7, int r8, int r9, int r10) {
        f r02 = f.f4073a;
        Canvas r12 = this.f4106a;
        if (r12 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.c(r12, r7, r8, r9, r10);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect r22) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipRect(r22);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] r12, int r13, int r14, float r15, float r16, int r17, int r18, boolean r19, Paint r20) {
        Canvas r110 = this.f4106a;
        if (r110 == null) goto L6;
        r110.drawBitmap(r12, r13, r14, r15, r16, r17, r18, r19, r20);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int r32, BlendMode r42) {
        g r02 = g.f4074a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.b(r12, r32, r42);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence r8, int r9, int r10, float r11, float r12, Paint r13) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawText(r8, r9, r10, r11, r12, r13);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path r32) {
        i r02 = i.f4075a;
        Canvas r12 = this.f4106a;
        if (r12 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.b(r12, r32);
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float r7, float r8, float r9, float r10, Paint r11) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.saveLayer(r7, r8, r9, r10, r11);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float r7, float r8, float r9, float r10, int r11) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.saveLayerAlpha(r7, r8, r9, r10, r11);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float r7, float r8, float r9, float r10, Region.Op r11) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipRect(r7, r8, r9, r10, r11);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] r12, int r13, int r14, int r15, int r16, int r17, int r18, boolean r19, Paint r20) {
        Canvas r110 = this.f4106a;
        if (r110 == null) goto L6;
        r110.drawBitmap(r12, r13, r14, r15, r16, r17, r18, r19, r20);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long r32, BlendMode r52) {
        g r02 = g.f4074a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.d(r12, r32, r52);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF r8, float[] r9, RectF r10, float[] r11, Paint r12) {
        g r02 = g.f4074a;
        Canvas r13 = this.f4106a;
        if (r13 == null) goto L6;
        r02.f(r13, r8, r9, r10, r11, r12);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, Paint r21) {
        e r02 = e.f4072a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float r7, float r8, float r9, float r10, Canvas.EdgeType r11) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.quickReject(r7, r8, r9, r10, r11);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float r22, float r32, float r42, float r52) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipRect(r22, r32, r42, r52);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap r22, Matrix r32, Paint r42) {
        Canvas r02 = this.f4106a;
        if (r02 == null) goto L6;
        r02.drawBitmap(r22, r32, r42);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float r7, float r8, float r9, float r10) {
        i r02 = i.f4075a;
        Canvas r12 = this.f4106a;
        if (r12 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.a(r12, r7, r8, r9, r10);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int r22, int r32, int r42, int r52) {
        Canvas r02 = this.f4106a;
        if (r02 != null) goto L5;
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    L5:
        return r02.clipRect(r22, r32, r42, r52);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, Paint r21) {
        g r02 = g.f4074a;
        Canvas r12 = this.f4106a;
        if (r12 == null) goto L6;
        r02.h(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
        return;
    L6:
        kotlin.jvm.internal.l.l("nativeCanvas");
        throw null;
    }
}
