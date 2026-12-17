package o;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import d4.AbstractC0984a;
import java.util.concurrent.Future;
import s5.AbstractC1693g;
import v.AbstractC1818y;

/* renamed from: o.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1439d0 extends TextView implements x1.r {
    private final C1458n mBackgroundTintHelper;
    private C1472u mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<p1.e> mPrecomputedTextFuture;
    private InterfaceC1435b0 mSuperCaller;
    private final C1425T mTextClassifierHelper;
    private final C1433a0 mTextHelper;

    public C1439d0(Context r22, AttributeSet r32) {
        this(r22, r32, R.attr.textViewStyle);
    }

    public static /* synthetic */ int access$001(C1439d0 r02) {
        return super.getAutoSizeMaxTextSize();
    }

    public static /* synthetic */ void access$1001(C1439d0 r02, int r12) {
        super.setFirstBaselineToTopHeight(r12);
    }

    public static /* synthetic */ int access$101(C1439d0 r02) {
        return super.getAutoSizeMinTextSize();
    }

    public static /* synthetic */ void access$1101(C1439d0 r02, int r12) {
        super.setLastBaselineToBottomHeight(r12);
    }

    public static /* synthetic */ int access$201(C1439d0 r02) {
        return super.getAutoSizeStepGranularity();
    }

    public static /* synthetic */ int[] access$301(C1439d0 r02) {
        return super.getAutoSizeTextAvailableSizes();
    }

    public static /* synthetic */ int access$401(C1439d0 r02) {
        return super.getAutoSizeTextType();
    }

    public static /* synthetic */ TextClassifier access$501(C1439d0 r02) {
        return super.getTextClassifier();
    }

    public static /* synthetic */ void access$601(C1439d0 r02, int r12, int r22, int r32, int r42) {
        super.setAutoSizeTextTypeUniformWithConfiguration(r12, r22, r32, r42);
    }

    public static /* synthetic */ void access$701(C1439d0 r02, int[] r12, int r22) {
        super.setAutoSizeTextTypeUniformWithPresetSizes(r12, r22);
    }

    public static /* synthetic */ void access$801(C1439d0 r02, int r12) {
        super.setAutoSizeTextTypeWithDefaults(r12);
    }

    public static /* synthetic */ void access$901(C1439d0 r02, TextClassifier r12) {
        super.setTextClassifier(r12);
    }

    private C1472u getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper != null) goto L6;
        this.mEmojiTextViewHelper = new C1472u(this);
    L6:
        return this.mEmojiTextViewHelper;
    }

    public final void d() {
        Future<p1.e> r02 = this.mPrecomputedTextFuture;
        if (r02 != null) goto L17;
        return;
    L17:
        this.mPrecomputedTextFuture = null;     // Catch: Throwable -> L16
        if (r02.get() != null) goto L14;
        if (Build.VERSION.SDK_INT < 29) goto L11;
        throw null;     // Catch: Throwable -> L16
    L11:
        AbstractC1818y.c(this);     // Catch: Throwable -> L16
        throw null;     // Catch: Throwable -> L16
    L14:
        throw new ClassCastException();     // Catch: Throwable -> L16
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1458n r02 = this.mBackgroundTintHelper;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        C1433a0 r03 = this.mTextHelper;
        if (r03 == null) goto L9;
        r03.b();
        return;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.mTextHelper;
        if (r02 != null) goto L9;
        return -1;
    L9:
        return Math.round(r02.f13767i.f13854e);
    L5:
        return access$001((C1439d0) ((L3.c) getSuperCaller()).f3528b);
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.mTextHelper;
        if (r02 != null) goto L9;
        return -1;
    L9:
        return Math.round(r02.f13767i.f13853d);
    L5:
        return access$101((C1439d0) ((L3.c) getSuperCaller()).f3528b);
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.mTextHelper;
        if (r02 != null) goto L9;
        return -1;
    L9:
        return Math.round(r02.f13767i.f13852c);
    L5:
        return access$201((C1439d0) ((L3.c) getSuperCaller()).f3528b);
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.mTextHelper;
        if (r02 == null) goto L11;
        return r02.f13767i.f13855f;
    L11:
        return new int[0];
    L5:
        return access$301((C1439d0) ((L3.c) getSuperCaller()).f3528b);
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (y1.f13983b == true) goto L5;
        C1433a0 r02 = this.mTextHelper;
        if (r02 != null) goto L11;
        return 0;
    L11:
        return r02.f13767i.f13850a;
    L5:
        if (access$401((C1439d0) ((L3.c) getSuperCaller()).f3528b) == 1) goto L7;
        return 0;
    L7:
        return 1;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1818y.h(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC1435b0 getSuperCaller() {
        if (this.mSuperCaller != null) goto L11;
        int r02 = Build.VERSION.SDK_INT;
        if (r02 < 28) goto L8;
        this.mSuperCaller = new C1437c0(this);
        goto L11
    L8:
        if (r02 < 26) goto L11;
        this.mSuperCaller = new L3.c(this, 25);
    L11:
        return this.mSuperCaller;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.mBackgroundTintHelper;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.mBackgroundTintHelper;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        d();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        if (Build.VERSION.SDK_INT >= 28) goto L12;
        C1425T r02 = this.mTextClassifierHelper;
        if (r02 == null) goto L12;
        TextClassifier r12 = r02.f13749b;
        if (r12 == null) goto L10;
        return r12;
    L10:
        return AbstractC1424S.a(r02.f13748a);
    L12:
        return access$501((C1439d0) ((L3.c) getSuperCaller()).f3528b);
    }

    public p1.d getTextMetricsParamsCompat() {
        return AbstractC1818y.c(this);
    }

    public boolean isEmojiCompatEnabled() {
        return ((AbstractC0984a) getEmojiTextViewHelper().f13928b.f898b).H();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo r42) {
        InputConnection r02 = super.onCreateInputConnection(r42);
        this.mTextHelper.getClass();
        if (Build.VERSION.SDK_INT >= 30) goto L6;
        if (r02 == null) goto L6;
        w1.c.a(r42, getText());
    L6:
        AbstractC0984a.L(r02, r42, this);
        return r02;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
        super.onLayout(r12, r22, r32, r42, r52);
        C1433a0 r13 = this.mTextHelper;
        if (r13 != null) goto L5;
        return;
    L5:
        if (y1.f13983b == true) goto L9;
        r13.f13767i.a();
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int r12, int r22) {
        d();
        super.onMeasure(r12, r22);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence r12, int r22, int r32, int r42) {
        super.onTextChanged(r12, r22, r32, r42);
        C1433a0 r13 = this.mTextHelper;
        if (r13 != null) goto L5;
        return;
    L5:
        if (y1.f13983b == false) goto L7;
        return;
    L7:
        if (r13.f13767i.f() == false) goto L12;
        this.mTextHelper.f13767i.a();
        return;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r22) {
        super.setAllCaps(r22);
        getEmojiTextViewHelper().b(r22);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int r22, int r32, int r42, int r52) {
        if (y1.f13983b == false) goto L5;
        access$601((C1439d0) ((L3.c) getSuperCaller()).f3528b, r22, r32, r42, r52);
        return;
    L5:
        C1433a0 r02 = this.mTextHelper;
        if (r02 == null) goto L10;
        r02.h(r22, r32, r42, r52);
        return;
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] r22, int r32) {
        if (y1.f13983b == false) goto L5;
        access$701((C1439d0) ((L3.c) getSuperCaller()).f3528b, r22, r32);
        return;
    L5:
        C1433a0 r02 = this.mTextHelper;
        if (r02 == null) goto L10;
        r02.i(r22, r32);
        return;
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int r22) {
        if (y1.f13983b == false) goto L5;
        access$801((C1439d0) ((L3.c) getSuperCaller()).f3528b, r22);
        return;
    L5:
        C1433a0 r02 = this.mTextHelper;
        if (r02 == null) goto L10;
        r02.j(r22);
        return;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.mBackgroundTintHelper;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.mBackgroundTintHelper;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawables(r12, r22, r32, r42);
        C1433a0 r13 = this.mTextHelper;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawablesRelative(r12, r22, r32, r42);
        C1433a0 r13 = this.mTextHelper;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(r12, r22, r32, r42);
        C1433a0 r13 = this.mTextHelper;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawablesWithIntrinsicBounds(r12, r22, r32, r42);
        C1433a0 r13 = this.mTextHelper;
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

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] r22) {
        super.setFilters(((AbstractC0984a) getEmojiTextViewHelper().f13928b.f898b).E(r22));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int r32) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        getSuperCaller().e(r32);
        return;
    L5:
        AbstractC1818y.f(this, r32);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int r32) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        getSuperCaller().c(r32);
        return;
    L5:
        AbstractC1818y.g(this, r32);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int r32) {
        if (r32 < 0) goto L8;
        if (r32 == getPaint().getFontMetricsInt(null)) goto L9;
        setLineSpacing(r32 - r0, 1.0f);
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException();
    }

    public void setPrecomputedText(p1.e r32) {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        throw null;
    L5:
        AbstractC1818y.c(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList r22) {
        C1458n r02 = this.mBackgroundTintHelper;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.mBackgroundTintHelper;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintList(ColorStateList r22) {
        this.mTextHelper.k(r22);
        this.mTextHelper.b();
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode r22) {
        this.mTextHelper.l(r22);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context r22, int r32) {
        super.setTextAppearance(r22, r32);
        C1433a0 r02 = this.mTextHelper;
        if (r02 == null) goto L6;
        r02.g(r22, r32);
        return;
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier r32) {
        if (Build.VERSION.SDK_INT >= 28) goto L9;
        C1425T r02 = this.mTextClassifierHelper;
        if (r02 == null) goto L9;
        r02.f13749b = r32;
        return;
    L9:
        access$901((C1439d0) ((L3.c) getSuperCaller()).f3528b, r32);
    }

    public void setTextFuture(Future<p1.e> r12) {
        this.mPrecomputedTextFuture = r12;
        if (r12 == null) goto L6;
        requestLayout();
        return;
    }

    public void setTextMetricsParamsCompat(p1.d r6) {
        TextDirectionHeuristic r02 = r6.f14868b;
        TextDirectionHeuristic r12 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int r22 = 1;
        if (r02 == r12) goto L24;
        TextDirectionHeuristic r32 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        if (r02 == r32) goto L24;
        if (r02 != TextDirectionHeuristics.ANYRTL_LTR) goto L12;
        r22 = 2;
        goto L24
    L12:
        if (r02 != TextDirectionHeuristics.LTR) goto L15;
        r22 = 3;
        goto L24
    L15:
        if (r02 != TextDirectionHeuristics.RTL) goto L18;
        r22 = 4;
        goto L24
    L18:
        if (r02 != TextDirectionHeuristics.LOCALE) goto L20;
        r22 = 5;
        goto L24
    L20:
        if (r02 != r32) goto L22;
        r22 = 6;
        goto L24
    L22:
        if (r02 != r12) goto L24;
        r22 = 7;
    L24:
        setTextDirection(r22);
        getPaint().set(r6.f14867a);
        x1.m.e(this, r6.f14869c);
        x1.m.h(this, r6.f14870d);
    }

    @Override // android.widget.TextView
    public void setTextSize(int r32, float r42) {
        boolean r02 = y1.f13983b;
        if (r02 == false) goto L5;
        super.setTextSize(r32, r42);
        return;
    L5:
        C1433a0 r12 = this.mTextHelper;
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

    @Override // android.widget.TextView
    public void setTypeface(Typeface r32, int r42) {
        if (this.mIsSetTypefaceProcessing == false) goto L5;
        return;
    L5:
        if (r32 == null) goto L12;
        if (r42 <= 0) goto L12;
        Context r02 = getContext();
        D5.b r12 = j1.g.f12675a;
        if (r02 == null) goto L11;
        Typeface r03 = Typeface.create(r32, r42);
    L13:
        this.mIsSetTypefaceProcessing = true;
        if (r03 == null) goto L23;
        r32 = r03;
    L23:
        super.setTypeface(r32, r42);     // Catch: Throwable -> L20
        this.mIsSetTypefaceProcessing = false;
        return;
    L20:
        th = move-exception;
        this.mIsSetTypefaceProcessing = false;
        throw th;
    L11:
        throw new IllegalArgumentException("Context cannot be null");
    L12:
        r03 = null;
        goto L13
    }

    public C1439d0(Context r12, AttributeSet r22, int r32) {
        i1.a(r12);
        super(r12, r22, r32);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        h1.a(this, getContext());
        C1458n r13 = new C1458n(this);
        this.mBackgroundTintHelper = r13;
        r13.d(r22, r32);
        C1433a0 r14 = new C1433a0(this);
        this.mTextHelper = r14;
        r14.f(r22, r32);
        r14.b();
        C1425T r15 = new C1425T();
        r15.f13748a = this;
        this.mTextClassifierHelper = r15;
        getEmojiTextViewHelper().a(r22, r32);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int r32, int r42, int r52, int r6) {
        Context r02 = getContext();
        Drawable r12 = null;
        if (r32 == 0) goto L5;
        Drawable r33 = AbstractC1693g.C(r02, r32);
    L6:
        if (r42 == 0) goto L8;
        Drawable r43 = AbstractC1693g.C(r02, r42);
    L9:
        if (r52 == 0) goto L11;
        Drawable r53 = AbstractC1693g.C(r02, r52);
    L12:
        if (r6 == 0) goto L14;
        r12 = AbstractC1693g.C(r02, r6);
    L14:
        setCompoundDrawablesRelativeWithIntrinsicBounds(r33, r43, r53, r12);
        C1433a0 r34 = this.mTextHelper;
        if (r34 == null) goto L18;
        r34.b();
        return;
    L18:
        return;
    L11:
        r53 = null;
        goto L12
    L8:
        r43 = null;
        goto L9
    L5:
        r33 = null;
        goto L6
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int r32, int r42, int r52, int r6) {
        Context r02 = getContext();
        Drawable r12 = null;
        if (r32 == 0) goto L5;
        Drawable r33 = AbstractC1693g.C(r02, r32);
    L6:
        if (r42 == 0) goto L8;
        Drawable r43 = AbstractC1693g.C(r02, r42);
    L9:
        if (r52 == 0) goto L11;
        Drawable r53 = AbstractC1693g.C(r02, r52);
    L12:
        if (r6 == 0) goto L14;
        r12 = AbstractC1693g.C(r02, r6);
    L14:
        setCompoundDrawablesWithIntrinsicBounds(r33, r43, r53, r12);
        C1433a0 r34 = this.mTextHelper;
        if (r34 == null) goto L18;
        r34.b();
        return;
    L18:
        return;
    L11:
        r53 = null;
        goto L12
    L8:
        r43 = null;
        goto L9
    L5:
        r33 = null;
        goto L6
    }
}
