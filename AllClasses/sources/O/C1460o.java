package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import v.AbstractC1818y;

/* renamed from: o.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1460o extends Button implements x1.r {

    /* renamed from: a, reason: collision with root package name */
    public final C1458n f13879a;

    /* renamed from: b, reason: collision with root package name */
    public final C1433a0 f13880b;

    /* renamed from: c, reason: collision with root package name */
    public C1472u f13881c;

    public C1460o(Context r22, AttributeSet r32) {
        i1.a(r22);
        super(r22, r32, R.attr.buttonStyle);
        h1.a(this, getContext());
        C1458n r23 = new C1458n(this);
        this.f13879a = r23;
        r23.d(r32, R.attr.buttonStyle);
        C1433a0 r24 = new C1433a0(this);
        this.f13880b = r24;
        r24.f(r32, R.attr.buttonStyle);
        r24.b();
        getEmojiTextViewHelper().a(r32, R.attr.buttonStyle);
    }

    private C1472u getEmojiTextViewHelper() {
        if (this.f13881c != null) goto L6;
        this.f13881c = new C1472u(this);
    L6:
        return this.f13881c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1458n r02 = this.f13879a;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        C1433a0 r03 = this.f13880b;
        if (r03 == null) goto L9;
        r03.b();
        return;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.f13880b;
        if (r02 != null) goto L9;
        return -1;
    L9:
        return Math.round(r02.f13767i.f13854e);
    L5:
        return super.getAutoSizeMaxTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.f13880b;
        if (r02 != null) goto L9;
        return -1;
    L9:
        return Math.round(r02.f13767i.f13853d);
    L5:
        return super.getAutoSizeMinTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.f13880b;
        if (r02 != null) goto L9;
        return -1;
    L9:
        return Math.round(r02.f13767i.f13852c);
    L5:
        return super.getAutoSizeStepGranularity();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.f13880b;
        if (r02 == null) goto L11;
        return r02.f13767i.f13855f;
    L11:
        return new int[0];
    L5:
        return super.getAutoSizeTextAvailableSizes();
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.f13880b;
        if (r02 != null) goto L11;
        return 0;
    L11:
        return r02.f13767i.f13850a;
    L5:
        if (super.getAutoSizeTextType() == 1) goto L7;
        return 0;
    L7:
        return 1;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1818y.h(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.f13879a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.f13879a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f13880b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f13880b.e();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent r22) {
        super.onInitializeAccessibilityEvent(r22);
        r22.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r22) {
        super.onInitializeAccessibilityNodeInfo(r22);
        r22.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
        super.onLayout(r12, r22, r32, r42, r52);
        C1433a0 r13 = this.f13880b;
        if (r13 != null) goto L5;
        return;
    L5:
        if (y1.f13983b == true) goto L9;
        r13.f13767i.a();
        return;
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence r12, int r22, int r32, int r42) {
        super.onTextChanged(r12, r22, r32, r42);
        C1433a0 r13 = this.f13880b;
        if (r13 != null) goto L5;
        return;
    L5:
        if (y1.f13983b == true) goto L11;
        C1453k0 r14 = r13.f13767i;
        if (r14.f() == false) goto L12;
        r14.a();
        return;
    L12:
        return;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r22) {
        super.setAllCaps(r22);
        getEmojiTextViewHelper().b(r22);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int r22, int r32, int r42, int r52) {
        if (y1.f13983b == false) goto L5;
        super.setAutoSizeTextTypeUniformWithConfiguration(r22, r32, r42, r52);
        return;
    L5:
        C1433a0 r02 = this.f13880b;
        if (r02 == null) goto L10;
        r02.h(r22, r32, r42, r52);
        return;
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] r22, int r32) {
        if (y1.f13983b == false) goto L5;
        super.setAutoSizeTextTypeUniformWithPresetSizes(r22, r32);
        return;
    L5:
        C1433a0 r02 = this.f13880b;
        if (r02 == null) goto L10;
        r02.i(r22, r32);
        return;
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int r22) {
        if (y1.f13983b == false) goto L5;
        super.setAutoSizeTextTypeWithDefaults(r22);
        return;
    L5:
        C1433a0 r02 = this.f13880b;
        if (r02 == null) goto L10;
        r02.j(r22);
        return;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.f13879a;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.f13879a;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback r12) {
        super.setCustomSelectionActionModeCallback(AbstractC1818y.i(r12, this));
    }

    public void setEmojiCompatEnabled(boolean r22) {
        getEmojiTextViewHelper().c(r22);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] r22) {
        super.setFilters(((AbstractC0984a) getEmojiTextViewHelper().f13928b.f898b).E(r22));
    }

    public void setSupportAllCaps(boolean r22) {
        C1433a0 r02 = this.f13880b;
        if (r02 == null) goto L6;
        r02.f13760a.setAllCaps(r22);
        return;
    }

    public void setSupportBackgroundTintList(ColorStateList r22) {
        C1458n r02 = this.f13879a;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.f13879a;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintList(ColorStateList r22) {
        C1433a0 r02 = this.f13880b;
        r02.k(r22);
        r02.b();
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode r22) {
        C1433a0 r02 = this.f13880b;
        r02.l(r22);
        r02.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context r22, int r32) {
        super.setTextAppearance(r22, r32);
        C1433a0 r02 = this.f13880b;
        if (r02 == null) goto L6;
        r02.g(r22, r32);
        return;
    }

    @Override // android.widget.TextView
    public final void setTextSize(int r32, float r42) {
        boolean r02 = y1.f13983b;
        if (r02 == false) goto L5;
        super.setTextSize(r32, r42);
        return;
    L5:
        C1433a0 r12 = this.f13880b;
        if (r12 == null) goto L13;
        if (r02 == true) goto L14;
        C1453k0 r03 = r12.f13767i;
        if (r03.f() == true) goto L15;
        r03.g(r32, r42);
        return;
    L15:
        return;
    L14:
        return;
    }
}
