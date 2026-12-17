package o;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import h.AbstractC1133a;
import l0.C1278f;
import n.ViewTreeObserverOnGlobalLayoutListenerC1384d;
import s5.AbstractC1693g;

/* renamed from: o.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1423Q extends Spinner {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f13724n = null;

    /* renamed from: a, reason: collision with root package name */
    public final C1458n f13725a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f13726b;

    /* renamed from: c, reason: collision with root package name */
    public final C1412F f13727c;

    /* renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f13728d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13729e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1422P f13730f;

    /* renamed from: l, reason: collision with root package name */
    public int f13731l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f13732m;

    static {
        f13724n = new int[]{R.attr.spinnerMode};
    }

    public C1423Q(Context r13, AttributeSet r14) {
        super(r13, r14, com.neartrack.familygps.R.attr.spinnerStyle);
        this.f13732m = new Rect();
        h1.a(this, getContext());
        int[] r12 = AbstractC1133a.f12224v;
        C1278f r22 = C1278f.A(r13, r14, r12, com.neartrack.familygps.R.attr.spinnerStyle);
        this.f13725a = new C1458n(this);
        TypedArray r32 = (TypedArray) r22.f13046b;
        int r42 = r32.getResourceId(4, 0);
        if (r42 == 0) goto L5;
        this.f13726b = new m.c(r13, r42);
    L6:
        int r43 = -1;
        TypedArray r6 = null;
        TypedArray r7 = r13.obtainStyledAttributes(r14, f13724n, com.neartrack.familygps.R.attr.spinnerStyle, 0);     // Catch: Throwable -> L17 Exception -> L19
    L14:
        e = e;
    L21:
        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);     // Catch: Throwable -> L12
        if (r7 == null) goto L25;
    L16:
        r7.recycle();
    L25:
        if (r43 == 0) goto L29;
        if (r43 != 1) goto L30;
        C1420N r44 = new C1420N(this, this.f13726b, r14);
        C1278f r15 = C1278f.A(this.f13726b, r14, r12, com.neartrack.familygps.R.attr.spinnerStyle);
        this.f13731l = ((TypedArray) r15.f13046b).getLayoutDimension(3, -2);
        r44.h(r15.t(1));
        r44.f13716H = r32.getString(2);
        r15.G();
        this.f13730f = r44;
        this.f13727c = new C1412F(this, this, r44);
    L30:
        CharSequence[] r16 = r32.getTextArray(0);
        if (r16 == null) goto L33;
        ArrayAdapter r33 = new ArrayAdapter(r13, R.layout.simple_spinner_item, r16);
        r33.setDropDownViewResource(com.neartrack.familygps.R.layout.support_simple_spinner_dropdown_item);
        setAdapter(r33);
    L33:
        r22.G();
        this.f13729e = true;
        SpinnerAdapter r132 = this.f13728d;
        if (r132 == null) goto L36;
        setAdapter(r132);
        this.f13728d = null;
    L36:
        this.f13725a.d(r14, com.neartrack.familygps.R.attr.spinnerStyle);
        return;
    L29:
        DialogInterfaceOnClickListenerC1416J r17 = new DialogInterfaceOnClickListenerC1416J(this);
        this.f13730f = r17;
        r17.f13704c = r32.getString(2);
    L12:
        th = th;
        r6 = r7;
    L38:
        if (r6 == null) goto L40;
        r6.recycle();
    L40:
        throw th;
    L9:
        if (r7.hasValue(0) == false) goto L16;
        r43 = r7.getInt(0, 0);     // Catch: Throwable -> L12 Exception -> L14
        goto L16
    L19:
        e = e;
        r7 = null;
    L17:
        th = th;
        goto L38
    L5:
        this.f13726b = r13;
        goto L6
    }

    public final int a(SpinnerAdapter r11, Drawable r12) {
        int r02 = 0;
        if (r11 != null) goto L5;
        return 0;
    L5:
        int r13 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int r22 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int r32 = Math.max(0, getSelectedItemPosition());
        int r42 = Math.min(r11.getCount(), r32 + 15);
        int r6 = Math.max(0, r32 - (15 - (r42 - r32)));
        View r7 = null;
        int r33 = 0;
    L6:
        if (r6 >= r42) goto L14;
        int r8 = r11.getItemViewType(r6);
        if (r8 == r02) goto L10;
        r7 = null;
        r02 = r8;
    L10:
        r7 = r11.getView(r6, r7, this);
        if (r7.getLayoutParams() != null) goto L13;
        r7.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    L13:
        r7.measure(r13, r22);
        r33 = Math.max(r33, r7.getMeasuredWidth());
        r6 = r6 + 1;
        goto L6
    L14:
        if (r12 == null) goto L20;
        Rect r112 = this.f13732m;
        r12.getPadding(r112);
        return r33 + (r112.left + r112.right);
    L20:
        return r33;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1458n r02 = this.f13725a;
        if (r02 == null) goto L6;
        r02.a();
        return;
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L7;
        return r02.b();
    L7:
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L7;
        return r02.m();
    L7:
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f13730f == null) goto L7;
        return this.f13731l;
    L7:
        return super.getDropDownWidth();
    }

    public final InterfaceC1422P getInternalPopup() {
        return this.f13730f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L7;
        return r02.d();
    L7:
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f13726b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L6;
        return r02.n();
    L6:
        return super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.f13725a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.f13725a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC1422P r02 = this.f13730f;
        if (r02 != null) goto L5;
        return;
    L5:
        if (r02.c() == false) goto L9;
        r02.dismiss();
        return;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int r32, int r42) {
        super.onMeasure(r32, r42);
        if (this.f13730f != null) goto L5;
        return;
    L5:
        if (View.MeasureSpec.getMode(r32) != Integer.MIN_VALUE) goto L9;
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(r32)), getMeasuredHeight());
        return;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable r32) {
        C1421O r33 = (C1421O) r32;
        super.onRestoreInstanceState(r33.getSuperState());
        if (r33.f13722a == false) goto L8;
        ViewTreeObserver r34 = getViewTreeObserver();
        if (r34 == null) goto L9;
        r34.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC1384d(this, 2));
        return;
    L9:
        return;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C1421O r02 = new C1421O(super.onSaveInstanceState());
        InterfaceC1422P r12 = this.f13730f;
        if (r12 != null) goto L5;
    L7:
        boolean r13 = false;
    L8:
        r02.f13722a = r13;
        return r02;
    L5:
        if (r12.c() == false) goto L7;
        r13 = true;
        goto L8
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent r22) {
        C1412F r02 = this.f13727c;
        if (r02 == null) goto L9;
        if (r02.onTouch(this, r22) == false) goto L9;
        return true;
    L9:
        return super.onTouchEvent(r22);
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L10;
        if (r02.c() == true) goto L11;
        int r03 = AbstractC1414H.b(this);
        int r12 = AbstractC1414H.a(this);
        this.f13730f.l(r03, r12);
        return true;
    L11:
        return true;
    L10:
        return super.performClick();
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter r12) {
        setAdapter((SpinnerAdapter) r12);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.f13725a;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.f13725a;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int r22) {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L5;
        r02.j(r22);
        r02.k(r22);
        return;
    L5:
        super.setDropDownHorizontalOffset(r22);
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int r22) {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L5;
        r02.i(r22);
        return;
    L5:
        super.setDropDownVerticalOffset(r22);
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int r22) {
        if (this.f13730f == null) goto L5;
        this.f13731l = r22;
        return;
    L5:
        super.setDropDownWidth(r22);
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable r22) {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L5;
        r02.h(r22);
        return;
    L5:
        super.setPopupBackgroundDrawable(r22);
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int r22) {
        setPopupBackgroundDrawable(AbstractC1693g.C(getPopupContext(), r22));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence r22) {
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L5;
        r02.f(r22);
        return;
    L5:
        super.setPrompt(r22);
    }

    public void setSupportBackgroundTintList(ColorStateList r22) {
        C1458n r02 = this.f13725a;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.f13725a;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter r52) {
        if (this.f13729e == true) goto L6;
        this.f13728d = r52;
        return;
    L6:
        super.setAdapter(r52);
        InterfaceC1422P r02 = this.f13730f;
        if (r02 == null) goto L20;
        Context r12 = this.f13726b;
        if (r12 != null) goto L11;
        r12 = getContext();
    L11:
        Resources.Theme r13 = r12.getTheme();
        C1417K r22 = new C1417K();
        r22.f13706a = r52;
        if ((r52 instanceof ListAdapter) == false) goto L14;
        r22.f13707b = (ListAdapter) r52;
    L14:
        if (r13 != null) goto L16;
    L18:
        r02.o(r22);
        return;
    L16:
        if ((r52 instanceof ThemedSpinnerAdapter) == false) goto L18;
        AbstractC1415I.a((ThemedSpinnerAdapter) r52, r13);
        goto L18
    }
}
