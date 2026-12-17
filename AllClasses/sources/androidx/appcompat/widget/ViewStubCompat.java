package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import h.AbstractC1133a;
import java.lang.ref.WeakReference;
import o.x1;

/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: a, reason: collision with root package name */
    public int f8914a;

    /* renamed from: b, reason: collision with root package name */
    public int f8915b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f8916c;

    /* renamed from: d, reason: collision with root package name */
    public LayoutInflater f8917d;

    public ViewStubCompat(Context r42, AttributeSet r52) {
        super(r42, r52, 0);
        this.f8914a = 0;
        TypedArray r43 = r42.obtainStyledAttributes(r52, AbstractC1133a.f12204A, 0, 0);
        this.f8915b = r43.getResourceId(2, -1);
        this.f8914a = r43.getResourceId(1, 0);
        setId(r43.getResourceId(0, -1));
        r43.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public final View a() {
        ViewParent r02 = getParent();
        if ((r02 instanceof ViewGroup) == false) goto L22;
        if (this.f8914a == 0) goto L20;
        ViewGroup r03 = (ViewGroup) r02;
        LayoutInflater r12 = this.f8917d;
        if (r12 != null) goto L10;
        r12 = LayoutInflater.from(getContext());
    L10:
        View r13 = r12.inflate(this.f8914a, r03, false);
        int r22 = this.f8915b;
        if (r22 == (-1)) goto L13;
        r13.setId(r22);
    L13:
        int r23 = r03.indexOfChild(this);
        r03.removeViewInLayout(this);
        ViewGroup.LayoutParams r32 = getLayoutParams();
        if (r32 == null) goto L16;
        r03.addView(r13, r23, r32);
    L17:
        this.f8916c = new WeakReference(r13);
        return r13;
    L16:
        r03.addView(r13, r23);
        goto L17
    L20:
        throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
    L22:
        throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas r12) {
    }

    @Override // android.view.View
    public final void draw(Canvas r12) {
    }

    public int getInflatedId() {
        return this.f8915b;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f8917d;
    }

    public int getLayoutResource() {
        return this.f8914a;
    }

    @Override // android.view.View
    public final void onMeasure(int r12, int r22) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int r12) {
        this.f8915b = r12;
    }

    public void setLayoutInflater(LayoutInflater r12) {
        this.f8917d = r12;
    }

    public void setLayoutResource(int r12) {
        this.f8914a = r12;
    }

    @Override // android.view.View
    public void setVisibility(int r22) {
        WeakReference r02 = this.f8916c;
        if (r02 == null) goto L9;
        View r03 = (View) r02.get();
        if (r03 == null) goto L8;
        r03.setVisibility(r22);
        return;
    L8:
        throw new IllegalStateException("setVisibility called on un-referenced view");
    L9:
        super.setVisibility(r22);
        if (r22 != 0) goto L12;
    L13:
        a();
        return;
    L12:
        if (r22 == 4) goto L13;
    }

    public void setOnInflateListener(x1 r12) {
    }
}
