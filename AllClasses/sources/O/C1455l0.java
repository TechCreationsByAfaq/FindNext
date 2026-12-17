package o;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import d4.AbstractC0984a;

/* renamed from: o.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1455l0 extends ToggleButton implements x1.r {

    /* renamed from: a, reason: collision with root package name */
    public final C1458n f13861a;

    /* renamed from: b, reason: collision with root package name */
    public final C1433a0 f13862b;

    /* renamed from: c, reason: collision with root package name */
    public C1472u f13863c;

    public C1455l0(Context r22, AttributeSet r32) {
        super(r22, r32, R.attr.buttonStyleToggle);
        h1.a(this, getContext());
        C1458n r23 = new C1458n(this);
        this.f13861a = r23;
        r23.d(r32, R.attr.buttonStyleToggle);
        C1433a0 r24 = new C1433a0(this);
        this.f13862b = r24;
        r24.f(r32, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().a(r32, R.attr.buttonStyleToggle);
    }

    private C1472u getEmojiTextViewHelper() {
        if (this.f13863c != null) goto L6;
        this.f13863c = new C1472u(this);
    L6:
        return this.f13863c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1458n r02 = this.f13861a;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        C1433a0 r03 = this.f13862b;
        if (r03 == null) goto L9;
        r03.b();
        return;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.f13861a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.f13861a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f13862b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f13862b.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r22) {
        super.setAllCaps(r22);
        getEmojiTextViewHelper().b(r22);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.f13861a;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.f13861a;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawables(r12, r22, r32, r42);
        C1433a0 r13 = this.f13862b;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawablesRelative(r12, r22, r32, r42);
        C1433a0 r13 = this.f13862b;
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
        C1458n r02 = this.f13861a;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.f13861a;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintList(ColorStateList r22) {
        C1433a0 r02 = this.f13862b;
        r02.k(r22);
        r02.b();
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode r22) {
        C1433a0 r02 = this.f13862b;
        r02.l(r22);
        r02.b();
    }
}
