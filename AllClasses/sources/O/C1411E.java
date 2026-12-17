package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import k1.AbstractC1247a;
import k1.AbstractC1248b;
import l0.C1278f;

/* renamed from: o.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1411E extends C1482z {

    /* renamed from: e, reason: collision with root package name */
    public final C1410D f13664e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f13665f;
    public ColorStateList g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f13666h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13667i;
    public boolean j;

    public C1411E(C1410D r22) {
        super(r22);
        this.g = null;
        this.f13666h = null;
        this.f13667i = false;
        this.j = false;
        this.f13664e = r22;
    }

    @Override // o.C1482z
    public final void b(AttributeSet r8, int r9) {
        super.b(r8, R.attr.seekBarStyle);
        C1410D r92 = this.f13664e;
        Context r02 = r92.getContext();
        int[] r22 = AbstractC1133a.g;
        C1278f r6 = C1278f.A(r02, r8, r22, R.attr.seekBarStyle);
        r1.N.g(r92, r92.getContext(), r22, r8, (TypedArray) r6.f13046b, R.attr.seekBarStyle);
        Drawable r82 = r6.u(0);
        if (r82 == null) goto L5;
        r92.setThumb(r82);
    L5:
        Drawable r03 = r6.t(1);
        Drawable r12 = this.f13665f;
        if (r12 == null) goto L8;
        r12.setCallback(null);
    L8:
        this.f13665f = r03;
        if (r03 == null) goto L14;
        r03.setCallback(r92);
        AbstractC1248b.b(r03, r92.getLayoutDirection());
        if (r03.isStateful() == false) goto L13;
        r03.setState(r92.getDrawableState());
    L13:
        f();
    L14:
        r92.invalidate();
        TypedArray r93 = (TypedArray) r6.f13046b;
        if (r93.hasValue(3) == false) goto L18;
        this.f13666h = AbstractC1463p0.b(r93.getInt(3, -1), this.f13666h);
        this.j = true;
    L18:
        if (r93.hasValue(2) == false) goto L20;
        this.g = r6.p(2);
        this.f13667i = true;
    L20:
        r6.G();
        f();
    }

    public final void f() {
        Drawable r02 = this.f13665f;
        if (r02 != null) goto L5;
        return;
    L5:
        if (this.f13667i == false) goto L7;
    L8:
        Drawable r03 = r02.mutate();
        this.f13665f = r03;
        if (this.f13667i == false) goto L12;
        AbstractC1247a.h(r03, this.g);
    L12:
        if (this.j == false) goto L15;
        AbstractC1247a.i(this.f13665f, this.f13666h);
    L15:
        if (this.f13665f.isStateful() == false) goto L20;
        this.f13665f.setState(this.f13664e.getDrawableState());
        return;
    L20:
        return;
    L7:
        if (this.j == true) goto L8;
    }

    public final void g(Canvas r8) {
        if (this.f13665f == null) goto L18;
        int r12 = this.f13664e.getMax();
        int r22 = 1;
        if (r12 <= 1) goto L19;
        int r32 = this.f13665f.getIntrinsicWidth();
        int r42 = this.f13665f.getIntrinsicHeight();
        if (r32 < 0) goto L9;
        int r33 = r32 / 2;
    L10:
        if (r42 < 0) goto L12;
        r22 = r42 / 2;
    L12:
        this.f13665f.setBounds(-r33, -r22, r33, r22);
        float r23 = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / r12;
        int r34 = r8.save();
        r8.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
        int r02 = 0;
    L13:
        if (r02 > r12) goto L15;
        this.f13665f.draw(r8);
        r8.translate(r23, 0.0f);
        r02 = r02 + 1;
        goto L13
    L15:
        r8.restoreToCount(r34);
        return;
    L9:
        r33 = 1;
        goto L10
    L19:
        return;
    }
}
