package o;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import d4.AbstractC0984a;
import l0.C1278f;
import s5.AbstractC1693g;

/* renamed from: o.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1478x extends MultiAutoCompleteTextView implements x1.r {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f13967d = null;

    /* renamed from: a, reason: collision with root package name */
    public final C1458n f13968a;

    /* renamed from: b, reason: collision with root package name */
    public final C1433a0 f13969b;

    /* renamed from: c, reason: collision with root package name */
    public final C1482z f13970c;

    static {
        f13967d = new int[]{R.attr.popupBackground};
    }

    public C1478x(Context r52, AttributeSet r6) {
        i1.a(r52);
        super(r52, r6, com.neartrack.familygps.R.attr.autoCompleteTextViewStyle);
        h1.a(this, getContext());
        C1278f r53 = C1278f.A(getContext(), r6, f13967d, com.neartrack.familygps.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) r53.f13046b).hasValue(0) == false) goto L5;
        setDropDownBackgroundDrawable(r53.t(0));
    L5:
        r53.G();
        C1458n r54 = new C1458n(this);
        this.f13968a = r54;
        r54.d(r6, com.neartrack.familygps.R.attr.autoCompleteTextViewStyle);
        C1433a0 r55 = new C1433a0(this);
        this.f13969b = r55;
        r55.f(r6, com.neartrack.familygps.R.attr.autoCompleteTextViewStyle);
        r55.b();
        C1482z r56 = new C1482z(this);
        this.f13970c = r56;
        r56.b(r6, com.neartrack.familygps.R.attr.autoCompleteTextViewStyle);
        KeyListener r62 = getKeyListener();
        if ((r62 instanceof NumberKeyListener) == true) goto L12;
        boolean r02 = isFocusable();
        boolean r12 = isClickable();
        boolean r22 = isLongClickable();
        int r32 = getInputType();
        KeyListener r57 = r56.a(r62);
        if (r57 == r62) goto L13;
        super.setKeyListener(r57);
        setRawInputType(r32);
        setFocusable(r02);
        setClickable(r12);
        setLongClickable(r22);
        return;
    L13:
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1458n r02 = this.f13968a;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        C1433a0 r03 = this.f13969b;
        if (r03 == null) goto L9;
        r03.b();
        return;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.f13968a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.f13968a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f13969b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f13969b.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo r32) {
        InputConnection r02 = super.onCreateInputConnection(r32);
        AbstractC0984a.L(r02, r32, this);
        return this.f13970c.c(r02, r32);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.f13968a;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.f13968a;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawables(r12, r22, r32, r42);
        C1433a0 r13 = this.f13969b;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawablesRelative(r12, r22, r32, r42);
        C1433a0 r13 = this.f13969b;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int r22) {
        setDropDownBackgroundDrawable(AbstractC1693g.C(getContext(), r22));
    }

    public void setEmojiCompatEnabled(boolean r22) {
        this.f13970c.d(r22);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener r22) {
        super.setKeyListener(this.f13970c.a(r22));
    }

    public void setSupportBackgroundTintList(ColorStateList r22) {
        C1458n r02 = this.f13968a;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.f13968a;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintList(ColorStateList r22) {
        C1433a0 r02 = this.f13969b;
        r02.k(r22);
        r02.b();
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode r22) {
        C1433a0 r02 = this.f13969b;
        r02.l(r22);
        r02.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context r22, int r32) {
        super.setTextAppearance(r22, r32);
        C1433a0 r02 = this.f13969b;
        if (r02 == null) goto L6;
        r02.g(r22, r32);
        return;
    }
}
