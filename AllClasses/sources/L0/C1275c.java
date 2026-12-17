package l0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import k0.C1243c;
import k0.C1244d;

/* renamed from: l0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1275c implements r {

    /* renamed from: a, reason: collision with root package name */
    public Canvas f13040a;

    /* renamed from: b, reason: collision with root package name */
    public Rect f13041b;

    /* renamed from: c, reason: collision with root package name */
    public Rect f13042c;

    public C1275c() {
        this.f13040a = AbstractC1276d.f13043a;
    }

    @Override // l0.r
    public final void a(float r7, float r8, float r9, float r10, O5.K r11) {
        this.f13040a.drawRect(r7, r8, r9, r10, (Paint) r11.f4658b);
    }

    @Override // l0.r
    public final void b(float r22, float r32) {
        this.f13040a.scale(r22, r32);
    }

    @Override // l0.r
    public final void c(C1244d r7, O5.K r8) {
        a(r7.f12875a, r7.f12876b, r7.f12877c, r7.f12878d, r8);
    }

    @Override // l0.r
    public final void d(L r32, O5.K r42) {
        Canvas r02 = this.f13040a;
        if ((r32 instanceof C1281i) == false) goto L7;
        r02.drawPath(((C1281i) r32).f13051a, (Paint) r42.f4658b);
        return;
    L7:
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // l0.r
    public final void e(C1244d r8, O5.K r9) {
        Canvas r02 = this.f13040a;
        Paint r52 = (Paint) r9.f4658b;
        float r32 = r8.f12877c;
        float r42 = r8.f12878d;
        r02.saveLayer(r8.f12875a, r8.f12876b, r32, r42, r52, 31);
    }

    @Override // l0.r
    public final void f(float r9, float r10, float r11, float r12, float r13, float r14, O5.K r15) {
        this.f13040a.drawRoundRect(r9, r10, r11, r12, r13, r14, (Paint) r15.f4658b);
    }

    @Override // l0.r
    public final void g(long r7, long r9, O5.K r11) {
        this.f13040a.drawLine(C1243c.d(r7), C1243c.e(r7), C1243c.d(r9), C1243c.e(r9), (Paint) r11.f4658b);
    }

    @Override // l0.r
    public final void h(float r7, float r8, float r9, float r10, int r11) {
        Canvas r02 = this.f13040a;
        if (r11 != 0) goto L6;
        Region.Op r112 = Region.Op.DIFFERENCE;
    L7:
        r02.clipRect(r7, r8, r9, r10, r112);
        return;
    L6:
        r112 = Region.Op.INTERSECT;
        goto L7
    }

    @Override // l0.r
    public final void i(float r22, float r32) {
        this.f13040a.translate(r22, r32);
    }

    @Override // l0.r
    public final void j(C1244d r7) {
        h(r7.f12875a, r7.f12876b, r7.f12877c, r7.f12878d, 1);
    }

    @Override // l0.r
    public final void k() {
        this.f13040a.rotate(45.0f);
    }

    @Override // l0.r
    public final void l(C1279g r14, long r15, long r17, long r19, O5.K r21) {
        if (this.f13041b != null) goto L5;
        this.f13041b = new Rect();
        this.f13042c = new Rect();
    L5:
        Canvas r12 = this.f13040a;
        Bitmap r22 = M.k(r14);
        Rect r32 = this.f13041b;
        kotlin.jvm.internal.l.d(r32);
        int r52 = (int) (r15 >> 32);
        r32.left = r52;
        int r8 = (int) (r15 & 4294967295L);
        r32.top = r8;
        r32.right = r52 + ((int) (r17 >> 32));
        r32.bottom = r8 + ((int) (r17 & 4294967295L));
        Rect r53 = this.f13042c;
        kotlin.jvm.internal.l.d(r53);
        int r10 = (int) 0;
        r53.left = r10;
        int r82 = (int) 0;
        r53.top = r82;
        r53.right = r10 + ((int) (r19 >> 32));
        r53.bottom = r82 + ((int) (r19 & 4294967295L));
        r12.drawBitmap(r22, r32, r53, (Paint) r21.f4658b);
    }

    @Override // l0.r
    public final void m() {
        this.f13040a.restore();
    }

    @Override // l0.r
    public final void n(float r11, float r12, float r13, float r14, float r15, float r16, O5.K r17) {
        this.f13040a.drawArc(r11, r12, r13, r14, r15, r16, false, (Paint) r17.f4658b);
    }

    @Override // l0.r
    public final void o(float r32, long r42, O5.K r6) {
        this.f13040a.drawCircle(C1243c.d(r42), C1243c.e(r42), r32, (Paint) r6.f4658b);
    }

    @Override // l0.r
    public final void p() {
        this.f13040a.save();
    }

    @Override // l0.r
    public final void q() {
        M.n(this.f13040a, false);
    }

    @Override // l0.r
    public final void r(C1279g r52, O5.K r6) {
        this.f13040a.drawBitmap(M.k(r52), C1243c.d(0), C1243c.e(0), (Paint) r6.f4658b);
    }

    @Override // l0.r
    public final void s(L r32) {
        Canvas r02 = this.f13040a;
        if ((r32 instanceof C1281i) == false) goto L7;
        r02.clipPath(((C1281i) r32).f13051a, Region.Op.INTERSECT);
        return;
    L7:
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // l0.r
    public final void t(float[] r7) {
        int r12 = 0;
    L4:
        if (r12 >= 4) goto L19;
        int r32 = 0;
    L6:
        if (r32 >= 4) goto L14;
        if (r12 != r32) goto L9;
        float r42 = 1.0f;
    L11:
        if (r7[(r12 * 4) + r32] != r42) goto L13;
        r32 = r32 + 1;
        goto L6
    L13:
        Matrix r02 = new Matrix();
        M.x(r02, r7);
        this.f13040a.concat(r02);
        return;
    L9:
        r42 = 0.0f;
        goto L11
    L14:
        r12 = r12 + 1;
        goto L4
    }

    @Override // l0.r
    public final void u() {
        M.n(this.f13040a, true);
    }

    public final Canvas v() {
        return this.f13040a;
    }

    public final void w(Canvas r12) {
        this.f13040a = r12;
    }
}
