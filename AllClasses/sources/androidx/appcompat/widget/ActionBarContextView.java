package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import i.ViewOnClickListenerC1152a;
import java.util.WeakHashMap;
import n.A;
import n.l;
import o.C1440e;
import o.C1448i;
import o.y1;
import r1.N;
import r1.V;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final Y2.b f8761a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f8762b;

    /* renamed from: c, reason: collision with root package name */
    public ActionMenuView f8763c;

    /* renamed from: d, reason: collision with root package name */
    public C1448i f8764d;

    /* renamed from: e, reason: collision with root package name */
    public int f8765e;

    /* renamed from: f, reason: collision with root package name */
    public V f8766f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f8767l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8768m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f8769n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f8770o;

    /* renamed from: p, reason: collision with root package name */
    public View f8771p;

    /* renamed from: q, reason: collision with root package name */
    public View f8772q;

    /* renamed from: r, reason: collision with root package name */
    public View f8773r;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f8774s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f8775t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f8776u;

    /* renamed from: v, reason: collision with root package name */
    public final int f8777v;

    /* renamed from: w, reason: collision with root package name */
    public final int f8778w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f8779x;

    /* renamed from: y, reason: collision with root package name */
    public final int f8780y;

    public ActionBarContextView(Context r6, AttributeSet r7) {
        super(r6, r7, R.attr.actionModeStyle);
        this.f8761a = new Y2.b(this);
        TypedValue r12 = new TypedValue();
        if (r6.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, r12, true) == true) goto L5;
    L7:
        this.f8762b = r6;
    L8:
        TypedArray r72 = r6.obtainStyledAttributes(r7, AbstractC1133a.f12208d, R.attr.actionModeStyle, 0);
        if (r72.hasValue(0) == false) goto L13;
        int r02 = r72.getResourceId(0, 0);
        if (r02 == 0) goto L13;
        Drawable r62 = AbstractC1693g.C(r6, r02);
    L14:
        WeakHashMap r03 = N.f15274a;
        setBackground(r62);
        this.f8777v = r72.getResourceId(5, 0);
        this.f8778w = r72.getResourceId(4, 0);
        this.f8765e = r72.getLayoutDimension(3, 0);
        this.f8780y = r72.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        r72.recycle();
        return;
    L13:
        r62 = r72.getDrawable(0);
        goto L14
    L5:
        if (r12.resourceId == 0) goto L7;
        this.f8762b = new ContextThemeWrapper(r6, r12.resourceId);
        goto L8
    }

    public static /* synthetic */ void a(ActionBarContextView r12) {
        super.setVisibility(0);
    }

    public static /* synthetic */ void b(ActionBarContextView r02, int r12) {
        super.setVisibility(r12);
    }

    public static int f(View r12, int r22, int r32) {
        r12.measure(View.MeasureSpec.makeMeasureSpec(r22, Integer.MIN_VALUE), r32);
        return Math.max(0, r22 - r12.getMeasuredWidth());
    }

    public static int g(View r22, int r32, int r42, int r52, boolean r6) {
        int r02 = r22.getMeasuredWidth();
        int r12 = r22.getMeasuredHeight();
        int r53 = ((r52 - r12) / 2) + r42;
        if (r6 == false) goto L5;
        r22.layout(r32 - r02, r53, r32, r12 + r53);
    L6:
        if (r6 == true) goto L8;
        return r02;
    L8:
        return -r02;
    L5:
        r22.layout(r32, r53, r32 + r02, r12 + r53);
        goto L6
    }

    public final void c(m.a r6) {
        int r02 = 1;
        View r12 = this.f8771p;
        if (r12 != null) goto L6;
        View r13 = LayoutInflater.from(getContext()).inflate(this.f8780y, this, false);
        this.f8771p = r13;
        addView(r13);
    L8:
        View r14 = this.f8771p.findViewById(R.id.action_mode_close_button);
        this.f8772q = r14;
        r14.setOnClickListener(new ViewOnClickListenerC1152a(r6, r02));
        l r62 = r6.c();
        C1448i r15 = this.f8764d;
        if (r15 == null) goto L15;
        r15.c();
        C1440e r16 = r15.f13839y;
        if (r16 == null) goto L15;
        if (r16.b() == false) goto L15;
        r16.f13591i.dismiss();
    L15:
        C1448i r17 = new C1448i(getContext());
        this.f8764d = r17;
        r17.f13831q = true;
        r17.f13832r = true;
        ViewGroup.LayoutParams r03 = new ViewGroup.LayoutParams(-2, -1);
        r62.b(this.f8764d, this.f8762b);
        C1448i r63 = this.f8764d;
        A r18 = r63.f13827m;
        if (r18 != null) goto L18;
        A r22 = (A) r63.f13823d.inflate(r63.f13825f, this, false);
        r63.f13827m = r22;
        r22.b(r63.f13822c);
        r63.d();
    L18:
        A r23 = r63.f13827m;
        if (r18 == r23) goto L21;
        ((ActionMenuView) r23).setPresenter(r63);
    L21:
        ActionMenuView r24 = (ActionMenuView) r23;
        this.f8763c = r24;
        WeakHashMap r64 = N.f15274a;
        r24.setBackground(null);
        addView(this.f8763c, r03);
        return;
    L6:
        if (r12.getParent() != null) goto L8;
        addView(this.f8771p);
        goto L8
    }

    public final void d() {
        if (this.f8774s != null) goto L10;
        LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
        LinearLayout r02 = (LinearLayout) getChildAt(getChildCount() - 1);
        this.f8774s = r02;
        this.f8775t = (TextView) r02.findViewById(R.id.action_bar_title);
        this.f8776u = (TextView) this.f8774s.findViewById(R.id.action_bar_subtitle);
        int r03 = this.f8777v;
        if (r03 == 0) goto L7;
        this.f8775t.setTextAppearance(getContext(), r03);
    L7:
        int r04 = this.f8778w;
        if (r04 == 0) goto L10;
        this.f8776u.setTextAppearance(getContext(), r04);
    L10:
        this.f8775t.setText(this.f8769n);
        this.f8776u.setText(this.f8770o);
        boolean r05 = TextUtils.isEmpty(this.f8769n);
        boolean r12 = TextUtils.isEmpty(this.f8770o);
        TextView r22 = this.f8776u;
        int r32 = 8;
        if (r12 == true) goto L13;
        int r52 = 0;
    L14:
        r22.setVisibility(r52);
        LinearLayout r23 = this.f8774s;
        if (r05 == false) goto L17;
        if (r12 == false) goto L17;
    L18:
        r23.setVisibility(r32);
        if (this.f8774s.getParent() != null) goto L22;
        addView(this.f8774s);
        return;
    L22:
        return;
    L17:
        r32 = 0;
        goto L18
    L13:
        r52 = 8;
        goto L14
    }

    public final void e() {
        removeAllViews();
        this.f8773r = null;
        this.f8763c = null;
        this.f8764d = null;
        View r12 = this.f8772q;
        if (r12 == null) goto L6;
        r12.setOnClickListener(null);
        return;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r32) {
        return new ViewGroup.MarginLayoutParams(getContext(), r32);
    }

    public int getAnimatedVisibility() {
        if (this.f8766f == null) goto L6;
        return this.f8761a.f7448b;
    L6:
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f8765e;
    }

    public CharSequence getSubtitle() {
        return this.f8770o;
    }

    public CharSequence getTitle() {
        return this.f8769n;
    }

    public final void h(int r22) {
        if (r22 == getVisibility()) goto L9;
        V r02 = this.f8766f;
        if (r02 == null) goto L7;
        r02.b();
    L7:
        super.setVisibility(r22);
        return;
    }

    public final V i(int r42, long r52) {
        V r02 = this.f8766f;
        if (r02 == null) goto L5;
        r02.b();
    L5:
        Y2.b r03 = this.f8761a;
        if (r42 == 0) goto L8;
        V r22 = N.a(this);
        r22.a(0.0f);
        r22.c(r52);
        ((ActionBarContextView) r03.f7450d).f8766f = r22;
        r03.f7448b = r42;
        r22.d(r03);
        return r22;
    L8:
        if (getVisibility() == 0) goto L10;
        setAlpha(0.0f);
    L10:
        V r12 = N.a(this);
        r12.a(1.0f);
        r12.c(r52);
        ((ActionBarContextView) r03.f7450d).f8766f = r12;
        r03.f7448b = r42;
        r12.d(r03);
        return r12;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r52) {
        super.onConfigurationChanged(r52);
        TypedArray r53 = getContext().obtainStyledAttributes(null, AbstractC1133a.f12205a, R.attr.actionBarStyle, 0);
        setContentHeight(r53.getLayoutDimension(13, 0));
        r53.recycle();
        C1448i r54 = this.f8764d;
        if (r54 == null) goto L31;
        Configuration r02 = r54.f13821b.getResources().getConfiguration();
        int r12 = r02.screenWidthDp;
        int r22 = r02.screenHeightDp;
        if (r02.smallestScreenWidthDp > 600) goto L26;
        if (r12 > 600) goto L26;
        if (r12 <= 960) goto L10;
        if (r22 > 720) goto L26;
    L10:
        if (r12 <= 720) goto L14;
        if (r22 > 960) goto L26;
    L14:
        if (r12 < 500) goto L16;
    L25:
        int r03 = 4;
    L27:
        r54.f13835u = r03;
        l r55 = r54.f13822c;
        if (r55 == null) goto L32;
        r55.p(true);
        return;
    L32:
        return;
    L16:
        if (r12 <= 640) goto L18;
        if (r22 > 480) goto L25;
    L18:
        if (r12 <= 480) goto L22;
        if (r22 > 640) goto L25;
    L22:
        if (r12 < 360) goto L24;
        r03 = 3;
        goto L27
    L24:
        r03 = 2;
    L26:
        r03 = 5;
        goto L27
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1448i r02 = this.f8764d;
        if (r02 == null) goto L10;
        r02.c();
        C1440e r03 = this.f8764d.f13839y;
        if (r03 != null) goto L7;
        return;
    L7:
        if (r03.b() == false) goto L12;
        r03.f13591i.dismiss();
        return;
    L12:
        return;
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent r6) {
        int r02 = r6.getActionMasked();
        if (r02 != 9) goto L6;
        this.f8768m = false;
    L6:
        if (this.f8768m == true) goto L12;
        boolean r62 = super.onHoverEvent(r6);
        if (r02 != 9) goto L12;
        if (r62 == true) goto L12;
        this.f8768m = true;
    L12:
        if (r02 != 10) goto L14;
    L15:
        this.f8768m = false;
    L16:
        return true;
    L14:
        if (r02 != 3) goto L16;
        goto L15
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r52, int r6, int r7, int r8, int r9) {
        boolean r53 = y1.a(this);
        if (r53 == false) goto L5;
        int r02 = (r8 - r6) - getPaddingRight();
    L6:
        int r12 = getPaddingTop();
        int r92 = ((r9 - r7) - getPaddingTop()) - getPaddingBottom();
        View r72 = this.f8771p;
        if (r72 != null) goto L9;
    L25:
        LinearLayout r73 = this.f8774s;
        if (r73 != null) goto L28;
    L32:
        View r74 = this.f8773r;
        if (r74 == null) goto L35;
        g(r74, r02, r12, r92, r53);
    L35:
        if (r53 == false) goto L37;
        int r62 = getPaddingLeft();
    L38:
        ActionMenuView r75 = this.f8763c;
        if (r75 == null) goto L42;
        g(r75, r62, r12, r92, !r53);
        return;
    L42:
        return;
    L37:
        r62 = (r8 - r6) - getPaddingRight();
        goto L38
    L28:
        if (this.f8773r != null) goto L32;
        if (r73.getVisibility() == 8) goto L32;
        r02 = r02 + g(this.f8774s, r02, r12, r92, r53);
        goto L32
    L9:
        if (r72.getVisibility() == 8) goto L25;
        ViewGroup.MarginLayoutParams r76 = (ViewGroup.MarginLayoutParams) this.f8771p.getLayoutParams();
        if (r53 == false) goto L13;
        int r32 = r76.rightMargin;
    L14:
        if (r53 == false) goto L16;
        int r77 = r76.leftMargin;
    L17:
        if (r53 == false) goto L19;
        int r03 = r02 - r32;
    L20:
        int r33 = g(this.f8771p, r03, r12, r92, r53) + r03;
        if (r53 == false) goto L24;
        int r34 = r33 - r77;
    L23:
        r02 = r34;
        goto L25
    L24:
        r34 = r33 + r77;
        goto L23
    L19:
        r03 = r02 + r32;
        goto L20
    L16:
        r77 = r76.rightMargin;
        goto L17
    L13:
        r32 = r76.leftMargin;
        goto L14
    L5:
        r02 = getPaddingLeft();
        goto L6
    }

    @Override // android.view.View
    public final void onMeasure(int r11, int r12) {
        int r13 = 1073741824;
        if (View.MeasureSpec.getMode(r11) != 1073741824) goto L65;
        if (View.MeasureSpec.getMode(r12) == 0) goto L63;
        int r112 = View.MeasureSpec.getSize(r11);
        int r02 = this.f8765e;
        if (r02 > 0) goto L10;
        r02 = View.MeasureSpec.getSize(r12);
    L10:
        int r22 = getPaddingBottom() + getPaddingTop();
        int r122 = (r112 - getPaddingLeft()) - getPaddingRight();
        int r32 = r02 - r22;
        int r52 = View.MeasureSpec.makeMeasureSpec(r32, Integer.MIN_VALUE);
        View r6 = this.f8771p;
        if (r6 == null) goto L13;
        int r123 = f(r6, r122, r52);
        ViewGroup.MarginLayoutParams r62 = (ViewGroup.MarginLayoutParams) this.f8771p.getLayoutParams();
        r122 = r123 - (r62.leftMargin + r62.rightMargin);
    L13:
        ActionMenuView r63 = this.f8763c;
        if (r63 != null) goto L16;
    L18:
        LinearLayout r64 = this.f8774s;
        int r7 = 0;
        if (r64 != null) goto L21;
    L36:
        View r53 = this.f8773r;
        if (r53 == null) goto L52;
        ViewGroup.LayoutParams r54 = r53.getLayoutParams();
        int r65 = r54.width;
        if (r65 == (-2)) goto L41;
        int r9 = 1073741824;
    L42:
        if (r65 < 0) goto L44;
        r122 = Math.min(r65, r122);
    L44:
        int r55 = r54.height;
        if (r55 != (-2)) goto L48;
        r13 = Integer.MIN_VALUE;
    L48:
        if (r55 < 0) goto L50;
        r32 = Math.min(r55, r32);
    L50:
        this.f8773r.measure(View.MeasureSpec.makeMeasureSpec(r122, r9), View.MeasureSpec.makeMeasureSpec(r32, r13));
        goto L52
    L41:
        r9 = Integer.MIN_VALUE;
    L52:
        if (this.f8765e > 0) goto L60;
        int r124 = getChildCount();
        int r03 = 0;
    L54:
        if (r7 >= r124) goto L59;
        int r14 = getChildAt(r7).getMeasuredHeight() + r22;
        if (r14 <= r03) goto L58;
        r03 = r14;
    L58:
        r7 = r7 + 1;
        goto L54
    L59:
        setMeasuredDimension(r112, r03);
        return;
    L60:
        setMeasuredDimension(r112, r02);
        return;
    L21:
        if (this.f8773r != null) goto L36;
        if (this.f8779x == false) goto L35;
        this.f8774s.measure(View.MeasureSpec.makeMeasureSpec(0, 0), r52);
        int r56 = this.f8774s.getMeasuredWidth();
        if (r56 > r122) goto L27;
        boolean r66 = true;
    L28:
        if (r66 == false) goto L30;
        r122 = r122 - r56;
    L30:
        LinearLayout r57 = this.f8774s;
        if (r66 == false) goto L33;
        int r67 = 0;
    L34:
        r57.setVisibility(r67);
        goto L36
    L33:
        r67 = 8;
        goto L34
    L27:
        r66 = false;
        goto L28
    L35:
        r122 = f(r64, r122, r52);
        goto L36
    L16:
        if (r63.getParent() != this) goto L18;
        r122 = f(this.f8763c, r122, r52);
        goto L18
    L63:
        throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
    L65:
        throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r52) {
        int r02 = r52.getActionMasked();
        if (r02 != 0) goto L6;
        this.f8767l = false;
    L6:
        if (this.f8767l == true) goto L11;
        boolean r53 = super.onTouchEvent(r52);
        if (r02 != 0) goto L11;
        if (r53 == true) goto L11;
        this.f8767l = true;
    L11:
        if (r02 != 1) goto L13;
    L14:
        this.f8767l = false;
    L15:
        return true;
    L13:
        if (r02 != 3) goto L15;
        goto L14
    }

    public void setContentHeight(int r12) {
        this.f8765e = r12;
    }

    public void setCustomView(View r22) {
        View r02 = this.f8773r;
        if (r02 == null) goto L5;
        removeView(r02);
    L5:
        this.f8773r = r22;
        if (r22 == null) goto L10;
        LinearLayout r03 = this.f8774s;
        if (r03 == null) goto L10;
        removeView(r03);
        this.f8774s = null;
    L10:
        if (r22 == null) goto L12;
        addView(r22);
    L12:
        requestLayout();
    }

    public void setSubtitle(CharSequence r12) {
        this.f8770o = r12;
        d();
    }

    public void setTitle(CharSequence r12) {
        this.f8769n = r12;
        d();
        N.i(this, r12);
    }

    public void setTitleOptional(boolean r22) {
        if (r22 == this.f8779x) goto L5;
        requestLayout();
    L5:
        this.f8779x = r22;
    }

    @Override // android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int r12) {
        h(r12);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
