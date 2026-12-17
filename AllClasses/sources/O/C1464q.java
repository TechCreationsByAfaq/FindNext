package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import h.AbstractC1133a;
import l0.C1278f;
import s5.AbstractC1693g;
import v.AbstractC1818y;

/* renamed from: o.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1464q extends CheckedTextView implements x1.r {

    /* renamed from: a, reason: collision with root package name */
    public final V1.d f13890a;

    /* renamed from: b, reason: collision with root package name */
    public final C1458n f13891b;

    /* renamed from: c, reason: collision with root package name */
    public final C1433a0 f13892c;

    /* renamed from: d, reason: collision with root package name */
    public C1472u f13893d;

    public C1464q(Context r9, AttributeSet r10) {
        i1.a(r9);
        super(r9, r10, R.attr.checkedTextViewStyle);
        h1.a(this, getContext());
        C1433a0 r92 = new C1433a0(this);
        this.f13892c = r92;
        r92.f(r10, R.attr.checkedTextViewStyle);
        r92.b();
        C1458n r93 = new C1458n(this);
        this.f13891b = r93;
        r93.d(r10, R.attr.checkedTextViewStyle);
        this.f13890a = new V1.d(this);
        Context r94 = getContext();
        int[] r22 = AbstractC1133a.f12214l;
        C1278f r95 = C1278f.A(r94, r10, r22, R.attr.checkedTextViewStyle);
        TypedArray r7 = (TypedArray) r95.f13046b;
        r1.N.g(this, getContext(), r22, r10, (TypedArray) r95.f13046b, R.attr.checkedTextViewStyle);
    L9:
        th = move-exception;
        r95.G();
        throw th;
    L4:
        if (r7.hasValue(1) == false) goto L12;
        int r02 = r7.getResourceId(1, 0);     // Catch: Throwable -> L9
        if (r02 == 0) goto L12;
        setCheckMarkDrawable(AbstractC1693g.C(getContext(), r02));     // Catch: Throwable -> L9 Resources.NotFoundException -> L26
    L17:
        if (r7.hasValue(2) == false) goto L20;
        setCheckMarkTintList(r95.p(2));     // Catch: Throwable -> L9
    L20:
        if (r7.hasValue(3) == false) goto L22;
        setCheckMarkTintMode(AbstractC1463p0.b(r7.getInt(3, -1), null));     // Catch: Throwable -> L9
    L22:
        r95.G();
        getEmojiTextViewHelper().a(r10, R.attr.checkedTextViewStyle);
        return;
    L12:
        if (r7.hasValue(0) == false) goto L17;
        int r03 = r7.getResourceId(0, 0);     // Catch: Throwable -> L9
        if (r03 == 0) goto L17;
        setCheckMarkDrawable(AbstractC1693g.C(getContext(), r03));     // Catch: Throwable -> L9
        goto L17
    }

    private C1472u getEmojiTextViewHelper() {
        if (this.f13893d != null) goto L6;
        this.f13893d = new C1472u(this);
    L6:
        return this.f13893d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1433a0 r02 = this.f13892c;
        if (r02 == null) goto L5;
        r02.b();
    L5:
        C1458n r03 = this.f13891b;
        if (r03 == null) goto L8;
        r03.a();
    L8:
        V1.d r04 = this.f13890a;
        if (r04 == null) goto L12;
        r04.b();
        return;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1818y.h(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.f13891b;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.f13891b;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    public ColorStateList getSupportCheckMarkTintList() {
        V1.d r02 = this.f13890a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (ColorStateList) r02.f7088e;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        V1.d r02 = this.f13890a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (PorterDuff.Mode) r02.f7089f;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f13892c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f13892c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo r22) {
        InputConnection r02 = super.onCreateInputConnection(r22);
        AbstractC0984a.L(r02, r22, this);
        return r02;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r22) {
        super.setAllCaps(r22);
        getEmojiTextViewHelper().b(r22);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.f13891b;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.f13891b;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable r22) {
        super.setCheckMarkDrawable(r22);
        V1.d r23 = this.f13890a;
        if (r23 != null) goto L5;
        return;
    L5:
        if (r23.f7086c == false) goto L7;
        r23.f7086c = false;
        return;
    L7:
        r23.f7086c = true;
        r23.b();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawables(r12, r22, r32, r42);
        C1433a0 r13 = this.f13892c;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawablesRelative(r12, r22, r32, r42);
        C1433a0 r13 = this.f13892c;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback r12) {
        super.setCustomSelectionActionModeCallback(AbstractC1818y.i(r12, this));
    }

    public void setEmojiCompatEnabled(boolean r22) {
        getEmojiTextViewHelper().c(r22);
    }

    public void setSupportBackgroundTintList(ColorStateList r22) {
        C1458n r02 = this.f13891b;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.f13891b;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    public void setSupportCheckMarkTintList(ColorStateList r22) {
        V1.d r02 = this.f13890a;
        if (r02 == null) goto L6;
        r02.f7088e = r22;
        r02.f7084a = true;
        r02.b();
        return;
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode r22) {
        V1.d r02 = this.f13890a;
        if (r02 == null) goto L6;
        r02.f7089f = r22;
        r02.f7085b = true;
        r02.b();
        return;
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintList(ColorStateList r22) {
        C1433a0 r02 = this.f13892c;
        r02.k(r22);
        r02.b();
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode r22) {
        C1433a0 r02 = this.f13892c;
        r02.l(r22);
        r02.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context r22, int r32) {
        super.setTextAppearance(r22, r32);
        C1433a0 r02 = this.f13892c;
        if (r02 == null) goto L6;
        r02.g(r22, r32);
        return;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int r22) {
        setCheckMarkDrawable(AbstractC1693g.C(getContext(), r22));
    }
}
