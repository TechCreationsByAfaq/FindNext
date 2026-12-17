package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import h.AbstractC1133a;
import n.AbstractC1383c;
import n.C1382b;
import n.k;
import n.l;
import n.n;
import n.z;
import o.C1439d0;
import o.InterfaceC1450j;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public class ActionMenuItemView extends C1439d0 implements z, View.OnClickListener, InterfaceC1450j {

    /* renamed from: a, reason: collision with root package name */
    public n f8722a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f8723b;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f8724c;

    /* renamed from: d, reason: collision with root package name */
    public k f8725d;

    /* renamed from: e, reason: collision with root package name */
    public C1382b f8726e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC1383c f8727f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f8728l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8729m;

    /* renamed from: n, reason: collision with root package name */
    public final int f8730n;

    /* renamed from: o, reason: collision with root package name */
    public int f8731o;

    /* renamed from: p, reason: collision with root package name */
    public final int f8732p;

    public ActionMenuItemView(Context r42, AttributeSet r52) {
        super(r42, r52, 0);
        Resources r12 = r42.getResources();
        this.f8728l = e();
        TypedArray r43 = r42.obtainStyledAttributes(r52, AbstractC1133a.f12207c, 0, 0);
        this.f8730n = r43.getDimensionPixelSize(0, 0);
        r43.recycle();
        this.f8732p = (int) ((r12.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f8731o = -1;
        setSaveEnabled(false);
    }

    @Override // n.z
    public final void a(n r22) {
        this.f8722a = r22;
        setIcon(r22.getIcon());
        setTitle(r22.getTitleCondensed());
        setId(r22.f13548a);
        if (r22.isVisible() == false) goto L5;
        int r02 = 0;
    L6:
        setVisibility(r02);
        setEnabled(r22.isEnabled());
        if (r22.hasSubMenu() == true) goto L9;
        return;
    L9:
        if (this.f8726e != null) goto L13;
        this.f8726e = new C1382b(this);
        return;
    L13:
        return;
    L5:
        r02 = 8;
        goto L6
    }

    @Override // o.InterfaceC1450j
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // o.InterfaceC1450j
    public final boolean c() {
        if (TextUtils.isEmpty(getText()) == false) goto L5;
    L7:
        return false;
    L5:
        if (this.f8722a.getIcon() != null) goto L7;
        return true;
    }

    public final boolean e() {
        Configuration r02 = getContext().getResources().getConfiguration();
        int r12 = r02.screenWidthDp;
        int r22 = r02.screenHeightDp;
        if (r12 < 480) goto L5;
    L11:
        return true;
    L5:
        if (r12 < 640) goto L8;
        if (r22 >= 480) goto L11;
    L8:
        if (r02.orientation == 2) goto L11;
        return false;
    }

    public final void f() {
        boolean r12 = true;
        boolean r02 = !TextUtils.isEmpty(this.f8723b);
        if (this.f8724c != null) goto L5;
    L12:
        boolean r03 = r02 & r12;
        CharSequence r13 = null;
        if (r03 == false) goto L15;
        CharSequence r22 = this.f8723b;
    L16:
        setText(r22);
        CharSequence r23 = this.f8722a.f13562q;
        if (TextUtils.isEmpty(r23) == false) goto L22;
        if (r03 == false) goto L20;
        CharSequence r24 = null;
    L21:
        setContentDescription(r24);
    L23:
        CharSequence r25 = this.f8722a.f13563r;
        if (TextUtils.isEmpty(r25) == false) goto L29;
        if (r03 == true) goto L28;
        r13 = this.f8722a.f13552e;
    L28:
        AbstractC1693g.P(this, r13);
        return;
    L29:
        AbstractC1693g.P(this, r25);
        return;
    L20:
        r24 = this.f8722a.f13552e;
        goto L21
    L22:
        setContentDescription(r23);
        goto L23
    L15:
        r22 = null;
        goto L16
    L5:
        if ((this.f8722a.f13570y & 4) == 4) goto L7;
    L11:
        r12 = false;
        goto L12
    L7:
        if (this.f8728l == true) goto L12;
        if (this.f8729m == false) goto L11;
        goto L11
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // n.z
    public n getItemData() {
        return this.f8722a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r22) {
        k r23 = this.f8725d;
        if (r23 == null) goto L6;
        r23.c(this.f8722a);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration r12) {
        super.onConfigurationChanged(r12);
        this.f8728l = e();
        f();
    }

    @Override // o.C1439d0, android.widget.TextView, android.view.View
    public final void onMeasure(int r6, int r7) {
        boolean r02 = TextUtils.isEmpty(getText());
        if (r02 == true) goto L7;
        int r12 = this.f8731o;
        if (r12 < 0) goto L7;
        super.setPadding(r12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    L7:
        super.onMeasure(r6, r7);
        int r13 = View.MeasureSpec.getMode(r6);
        int r62 = View.MeasureSpec.getSize(r6);
        int r22 = getMeasuredWidth();
        int r32 = this.f8730n;
        if (r13 != Integer.MIN_VALUE) goto L10;
        int r63 = Math.min(r62, r32);
    L12:
        if (r13 == 1073741824) goto L16;
        if (r32 <= 0) goto L16;
        if (r22 >= r63) goto L16;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r63, 1073741824), r7);
    L16:
        if (r02 == true) goto L18;
        return;
    L18:
        if (this.f8724c == null) goto L22;
        super.setPadding((getMeasuredWidth() - this.f8724c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        return;
    L22:
        return;
    L10:
        r63 = r32;
        goto L12
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable r12) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent r22) {
        if (this.f8722a.hasSubMenu() == false) goto L11;
        C1382b r02 = this.f8726e;
        if (r02 == null) goto L11;
        if (r02.onTouch(this, r22) == false) goto L11;
        return true;
    L11:
        return super.onTouchEvent(r22);
    }

    public void setCheckable(boolean r12) {
    }

    public void setChecked(boolean r12) {
    }

    public void setExpandedFormat(boolean r22) {
        if (this.f8729m == r22) goto L8;
        this.f8729m = r22;
        n r23 = this.f8722a;
        if (r23 == null) goto L9;
        l r24 = r23.f13559n;
        r24.f13528k = true;
        r24.p(true);
        return;
    L9:
        return;
    }

    public void setIcon(Drawable r52) {
        this.f8724c = r52;
        if (r52 == null) goto L11;
        int r02 = r52.getIntrinsicWidth();
        int r12 = r52.getIntrinsicHeight();
        int r22 = this.f8732p;
        if (r02 <= r22) goto L7;
        r12 = (int) (r12 * (r22 / r02));
        r02 = r22;
    L7:
        if (r12 <= r22) goto L9;
        r02 = (int) (r02 * (r22 / r12));
    L10:
        r52.setBounds(0, 0, r02, r22);
        goto L11
    L9:
        r22 = r12;
    L11:
        setCompoundDrawables(r52, null, null, null);
        f();
    }

    public void setItemInvoker(k r12) {
        this.f8725d = r12;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int r12, int r22, int r32, int r42) {
        this.f8731o = r12;
        super.setPadding(r12, r22, r32, r42);
    }

    public void setPopupCallback(AbstractC1383c r12) {
        this.f8727f = r12;
    }

    public void setTitle(CharSequence r12) {
        this.f8723b = r12;
        f();
    }
}
