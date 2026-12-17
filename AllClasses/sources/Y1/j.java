package Y1;

import B.K;
import android.content.res.ColorStateList;
import android.graphics.Paint;

/* loaded from: classes.dex */
public final class j extends m {

    /* renamed from: d, reason: collision with root package name */
    public K f7391d;

    /* renamed from: e, reason: collision with root package name */
    public float f7392e;

    /* renamed from: f, reason: collision with root package name */
    public K f7393f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f7394h;

    /* renamed from: i, reason: collision with root package name */
    public float f7395i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public float f7396k;

    /* renamed from: l, reason: collision with root package name */
    public Paint.Cap f7397l;

    /* renamed from: m, reason: collision with root package name */
    public Paint.Join f7398m;

    /* renamed from: n, reason: collision with root package name */
    public float f7399n;

    @Override // Y1.l
    public final boolean a() {
        if (this.f7393f.f() == false) goto L5;
    L8:
        return true;
    L5:
        if (this.f7391d.f() == true) goto L8;
        return false;
    }

    @Override // Y1.l
    public final boolean b(int[] r7) {
        K r02 = this.f7393f;
        boolean r22 = false;
        if (r02.f() == false) goto L7;
        ColorStateList r12 = (ColorStateList) r02.f296d;
        int r13 = r12.getColorForState(r7, r12.getDefaultColor());
        if (r13 == r02.f294b) goto L7;
        r02.f294b = r13;
        boolean r03 = true;
    L8:
        K r14 = this.f7391d;
        if (r14.f() == false) goto L14;
        ColorStateList r42 = (ColorStateList) r14.f296d;
        int r72 = r42.getColorForState(r7, r42.getDefaultColor());
        if (r72 == r14.f294b) goto L14;
        r14.f294b = r72;
        r22 = true;
    L14:
        return r03 | r22;
    L7:
        r03 = false;
        goto L8
    }

    public float getFillAlpha() {
        return this.f7394h;
    }

    public int getFillColor() {
        return this.f7393f.f294b;
    }

    public float getStrokeAlpha() {
        return this.g;
    }

    public int getStrokeColor() {
        return this.f7391d.f294b;
    }

    public float getStrokeWidth() {
        return this.f7392e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.f7396k;
    }

    public float getTrimPathStart() {
        return this.f7395i;
    }

    public void setFillAlpha(float r12) {
        this.f7394h = r12;
    }

    public void setFillColor(int r22) {
        this.f7393f.f294b = r22;
    }

    public void setStrokeAlpha(float r12) {
        this.g = r12;
    }

    public void setStrokeColor(int r22) {
        this.f7391d.f294b = r22;
    }

    public void setStrokeWidth(float r12) {
        this.f7392e = r12;
    }

    public void setTrimPathEnd(float r12) {
        this.j = r12;
    }

    public void setTrimPathOffset(float r12) {
        this.f7396k = r12;
    }

    public void setTrimPathStart(float r12) {
        this.f7395i = r12;
    }
}
