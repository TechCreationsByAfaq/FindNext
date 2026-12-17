package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import s5.AbstractC1693g;

/* renamed from: o.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1407A extends RadioButton implements x1.r {

    /* renamed from: a, reason: collision with root package name */
    public final V1.d f13641a;

    /* renamed from: b, reason: collision with root package name */
    public final C1458n f13642b;

    /* renamed from: c, reason: collision with root package name */
    public final C1433a0 f13643c;

    /* renamed from: d, reason: collision with root package name */
    public C1472u f13644d;

    public C1407A(Context r22, AttributeSet r32) {
        i1.a(r22);
        super(r22, r32, R.attr.radioButtonStyle);
        h1.a(this, getContext());
        V1.d r23 = new V1.d(this);
        this.f13641a = r23;
        r23.e(r32, R.attr.radioButtonStyle);
        C1458n r24 = new C1458n(this);
        this.f13642b = r24;
        r24.d(r32, R.attr.radioButtonStyle);
        C1433a0 r25 = new C1433a0(this);
        this.f13643c = r25;
        r25.f(r32, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(r32, R.attr.radioButtonStyle);
    }

    private C1472u getEmojiTextViewHelper() {
        if (this.f13644d != null) goto L6;
        this.f13644d = new C1472u(this);
    L6:
        return this.f13644d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1458n r02 = this.f13642b;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        C1433a0 r03 = this.f13643c;
        if (r03 == null) goto L9;
        r03.b();
        return;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int r02 = super.getCompoundPaddingLeft();
        V1.d r12 = this.f13641a;
        if (r12 == null) goto L5;
        r12.getClass();
    L5:
        return r02;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.f13642b;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.f13642b;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    public ColorStateList getSupportButtonTintList() {
        V1.d r02 = this.f13641a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (ColorStateList) r02.f7088e;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        V1.d r02 = this.f13641a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (PorterDuff.Mode) r02.f7089f;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f13643c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f13643c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r22) {
        super.setAllCaps(r22);
        getEmojiTextViewHelper().b(r22);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.f13642b;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.f13642b;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable r22) {
        super.setButtonDrawable(r22);
        V1.d r23 = this.f13641a;
        if (r23 != null) goto L5;
        return;
    L5:
        if (r23.f7086c == false) goto L7;
        r23.f7086c = false;
        return;
    L7:
        r23.f7086c = true;
        r23.a();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawables(r12, r22, r32, r42);
        C1433a0 r13 = this.f13643c;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawablesRelative(r12, r22, r32, r42);
        C1433a0 r13 = this.f13643c;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    public void setEmojiCompatEnabled(boolean r22) {
        getEmojiTextViewHelper().c(r22);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] r22) {
        super.setFilters(((AbstractC0984a) getEmojiTextViewHelper().f13928b.f898b).E(r22));
    }

    public void setSupportBackgroundTintList(ColorStateList r22) {
        C1458n r02 = this.f13642b;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.f13642b;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    public void setSupportButtonTintList(ColorStateList r22) {
        V1.d r02 = this.f13641a;
        if (r02 == null) goto L6;
        r02.f7088e = r22;
        r02.f7084a = true;
        r02.a();
        return;
    }

    public void setSupportButtonTintMode(PorterDuff.Mode r22) {
        V1.d r02 = this.f13641a;
        if (r02 == null) goto L6;
        r02.f7089f = r22;
        r02.f7085b = true;
        r02.a();
        return;
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintList(ColorStateList r22) {
        C1433a0 r02 = this.f13643c;
        r02.k(r22);
        r02.b();
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode r22) {
        C1433a0 r02 = this.f13643c;
        r02.l(r22);
        r02.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int r22) {
        setButtonDrawable(AbstractC1693g.C(getContext(), r22));
    }
}
