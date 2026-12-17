package androidx.appcompat.widget;

import C2.f;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import n.A;
import n.k;
import n.l;
import n.n;
import o.A0;
import o.C1440e;
import o.C1446h;
import o.C1448i;
import o.C1452k;
import o.C1483z0;
import o.InterfaceC1450j;
import o.InterfaceC1454l;
import o.y1;
import x2.i;

/* loaded from: classes.dex */
public class ActionMenuView extends A0 implements k, A {

    /* renamed from: A, reason: collision with root package name */
    public boolean f8809A;

    /* renamed from: B, reason: collision with root package name */
    public int f8810B;

    /* renamed from: C, reason: collision with root package name */
    public final int f8811C;

    /* renamed from: D, reason: collision with root package name */
    public final int f8812D;

    /* renamed from: E, reason: collision with root package name */
    public InterfaceC1454l f8813E;

    /* renamed from: u, reason: collision with root package name */
    public l f8814u;

    /* renamed from: v, reason: collision with root package name */
    public Context f8815v;

    /* renamed from: w, reason: collision with root package name */
    public int f8816w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f8817x;

    /* renamed from: y, reason: collision with root package name */
    public C1448i f8818y;

    /* renamed from: z, reason: collision with root package name */
    public f f8819z;

    public ActionMenuView(Context r32, AttributeSet r42) {
        super(r32, r42, 0);
        setBaselineAligned(false);
        float r43 = r32.getResources().getDisplayMetrics().density;
        this.f8811C = (int) (56.0f * r43);
        this.f8812D = (int) (r43 * 4.0f);
        this.f8815v = r32;
        this.f8816w = 0;
    }

    public static C1452k k() {
        C1452k r02 = new C1452k(-2, -2);
        r02.f13842a = false;
        ((LinearLayout.LayoutParams) r02).gravity = 16;
        return r02;
    }

    public static C1452k l(ViewGroup.LayoutParams r12) {
        if (r12 == null) goto L12;
        if ((r12 instanceof C1452k) == false) goto L6;
        C1452k r13 = (C1452k) r12;
        C1452k r02 = new C1452k(r13);
        r02.f13842a = r13.f13842a;
    L8:
        if (((LinearLayout.LayoutParams) r02).gravity > 0) goto L10;
        ((LinearLayout.LayoutParams) r02).gravity = 16;
    L10:
        return r02;
    L6:
        r02 = new C1452k(r12);
        goto L8
    L12:
        return k();
    }

    @Override // n.A
    public final void b(l r12) {
        this.f8814u = r12;
    }

    @Override // n.k
    public final boolean c(n r42) {
        return this.f8814u.q(r42, null, 0);
    }

    @Override // o.A0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams r12) {
        return r12 instanceof C1452k;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r12) {
        return false;
    }

    @Override // o.A0
    public final /* bridge */ /* synthetic */ C1483z0 g() {
        return k();
    }

    @Override // o.A0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return k();
    }

    @Override // o.A0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r12) {
        return l(r12);
    }

    public Menu getMenu() {
        if (this.f8814u != null) goto L6;
        Context r02 = getContext();
        l r12 = new l(r02);
        this.f8814u = r12;
        r12.f13524e = new i(this, 22);
        C1448i r13 = new C1448i(r02);
        this.f8818y = r13;
        r13.f13831q = true;
        r13.f13832r = true;
        r13.f13824e = new W3.a();
        this.f8814u.b(r13, this.f8815v);
        C1448i r03 = this.f8818y;
        r03.f13827m = this;
        this.f8814u = r03.f13822c;
    L6:
        return this.f8814u;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1448i r02 = this.f8818y;
        C1446h r12 = r02.f13828n;
        if (r12 == null) goto L6;
        return r12.getDrawable();
    L6:
        if (r02.f13830p == true) goto L11;
        return null;
    L11:
        return r02.f13829o;
    }

    public int getPopupTheme() {
        return this.f8816w;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // o.A0
    public final C1483z0 h(AttributeSet r32) {
        return new C1452k(getContext(), r32);
    }

    @Override // o.A0
    public final /* bridge */ /* synthetic */ C1483z0 i(ViewGroup.LayoutParams r12) {
        return l(r12);
    }

    public final boolean m(int r52) {
        boolean r02 = false;
        if (r52 != 0) goto L5;
        return false;
    L5:
        KeyEvent.Callback r12 = getChildAt(r52 - 1);
        KeyEvent.Callback r22 = getChildAt(r52);
        if (r52 < getChildCount()) goto L8;
    L10:
        if (r52 > 0) goto L12;
        return r02;
    L12:
        if ((r22 instanceof InterfaceC1450j) == true) goto L14;
        return r02;
    L14:
        return r02 | ((InterfaceC1450j) r22).c();
    L8:
        if ((r12 instanceof InterfaceC1450j) == false) goto L10;
        r02 = ((InterfaceC1450j) r12).b();
        goto L10
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r12) {
        super.onConfigurationChanged(r12);
        C1448i r13 = this.f8818y;
        if (r13 == null) goto L8;
        r13.d();
        if (this.f8818y.e() == false) goto L9;
        this.f8818y.c();
        this.f8818y.l();
        return;
    L9:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1448i r02 = this.f8818y;
        if (r02 == null) goto L10;
        r02.c();
        C1440e r03 = r02.f13839y;
        if (r03 != null) goto L7;
        return;
    L7:
        if (r03.b() == false) goto L12;
        r03.f13591i.dismiss();
        return;
    L12:
        return;
    }

    @Override // o.A0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        if (this.f8809A == true) goto L6;
        super.onLayout(r18, r19, r20, r21, r22);
        return;
    L6:
        int r12 = getChildCount();
        int r23 = (r22 - r20) / 2;
        int r32 = getDividerWidth();
        int r42 = r21 - r19;
        int r52 = (r42 - getPaddingRight()) - getPaddingLeft();
        boolean r6 = y1.a(this);
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r8 >= r12) goto L24;
        View r13 = getChildAt(r8);
        if (r13.getVisibility() == 8) goto L23;
        C1452k r122 = (C1452k) r13.getLayoutParams();
        if (r122.f13842a == false) goto L22;
        int r92 = r13.getMeasuredWidth();
        if (m(r8) == false) goto L17;
        r92 = r92 + r32;
    L17:
        int r14 = r13.getMeasuredHeight();
        if (r6 == false) goto L20;
        int r15 = getPaddingLeft() + ((LinearLayout.LayoutParams) r122).leftMargin;
        int r123 = r15 + r92;
    L21:
        int r7 = r23 - (r14 / 2);
        r13.layout(r15, r7, r123, r14 + r7);
        r52 = r52 - r92;
        r9 = 1;
        goto L23
    L20:
        r123 = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) r122).rightMargin;
        r15 = r123 - r92;
        goto L21
    L22:
        r52 = r52 - ((r13.getMeasuredWidth() + ((LinearLayout.LayoutParams) r122).leftMargin) + ((LinearLayout.LayoutParams) r122).rightMargin);
        m(r8);
        r10 = r10 + 1;
    L23:
        r8 = r8 + 1;
        goto L8
    L24:
        if (r12 != 1) goto L28;
        if (r9 != 0) goto L28;
        View r16 = getChildAt(0);
        int r33 = r16.getMeasuredWidth();
        int r53 = r16.getMeasuredHeight();
        int r43 = (r42 / 2) - (r33 / 2);
        int r24 = r23 - (r53 / 2);
        r16.layout(r43, r24, r33 + r43, r53 + r24);
        return;
    L28:
        int r102 = r10 - (r9 ^ 1);
        if (r102 <= 0) goto L32;
        int r34 = r52 / r102;
    L33:
        int r35 = Math.max(0, r34);
        if (r6 == false) goto L44;
        int r54 = getWidth() - getPaddingRight();
        int r72 = 0;
    L36:
        if (r72 >= r12) goto L53;
        View r44 = getChildAt(r72);
        C1452k r62 = (C1452k) r44.getLayoutParams();
        if (r44.getVisibility() == 8) goto L43;
        if (r62.f13842a == true) goto L43;
        int r55 = r54 - ((LinearLayout.LayoutParams) r62).rightMargin;
        int r82 = r44.getMeasuredWidth();
        int r93 = r44.getMeasuredHeight();
        int r103 = r23 - (r93 / 2);
        r44.layout(r55 - r82, r103, r55, r93 + r103);
        r54 = r55 - ((r82 + ((LinearLayout.LayoutParams) r62).leftMargin) + r35);
    L43:
        r72 = r72 + 1;
        goto L36
    L53:
        return;
    L44:
        int r56 = getPaddingLeft();
        int r73 = 0;
    L45:
        if (r73 >= r12) goto L66;
        View r45 = getChildAt(r73);
        C1452k r63 = (C1452k) r45.getLayoutParams();
        if (r45.getVisibility() == 8) goto L52;
        if (r63.f13842a == true) goto L52;
        int r57 = r56 + ((LinearLayout.LayoutParams) r63).leftMargin;
        int r83 = r45.getMeasuredWidth();
        int r94 = r45.getMeasuredHeight();
        int r104 = r23 - (r94 / 2);
        r45.layout(r57, r104, r57 + r83, r94 + r104);
        r56 = ((r83 + ((LinearLayout.LayoutParams) r63).rightMargin) + r35) + r57;
    L52:
        r73 = r73 + 1;
        goto L45
    L66:
        return;
    L32:
        r34 = 0;
        goto L33
    }

    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    @Override // o.A0, android.view.View
    public final void onMeasure(int r32, int r33) {
        boolean r12 = this.f8809A;
        if (View.MeasureSpec.getMode(r32) != 1073741824) goto L5;
        boolean r22 = true;
    L6:
        this.f8809A = r22;
        if (r12 == r22) goto L9;
        this.f8810B = 0;
    L9:
        int r13 = View.MeasureSpec.getSize(r32);
        if (this.f8809A == false) goto L16;
        l r23 = this.f8814u;
        if (r23 == null) goto L16;
        if (r13 == this.f8810B) goto L16;
        this.f8810B = r13;
        r23.p(true);
    L16:
        int r14 = getChildCount();
        if (this.f8809A == false) goto L190;
        if (r14 <= 0) goto L190;
        int r15 = View.MeasureSpec.getMode(r33);
        int r24 = View.MeasureSpec.getSize(r32);
        int r6 = View.MeasureSpec.getSize(r33);
        int r8 = getPaddingRight() + getPaddingLeft();
        int r9 = getPaddingBottom() + getPaddingTop();
        int r7 = ViewGroup.getChildMeasureSpec(r33, r9, -2);
        int r25 = r24 - r8;
        int r82 = this.f8811C;
        int r10 = r25 / r82;
        int r11 = r25 % r82;
        if (r10 != 0) goto L22;
        setMeasuredDimension(r25, 0);
        return;
    L22:
        int r112 = (r11 / r10) + r82;
        int r83 = getChildCount();
        int r42 = 0;
        int r122 = 0;
        int r132 = 0;
        int r142 = 0;
        boolean r152 = false;
        int r18 = 0;
        long r16 = 0;
    L23:
        int r52 = this.f8812D;
        if (r142 >= r83) goto L78;
        View r34 = getChildAt(r142);
        int r19 = r6;
        int r20 = r25;
        if (r34.getVisibility() != 8) goto L28;
        int r232 = r15;
        int r21 = r9;
    L77:
        r142 = r142 + 1;
        r6 = r19;
        r25 = r20;
        r9 = r21;
        r15 = r232;
        goto L23
    L28:
        boolean r26 = r34 instanceof ActionMenuItemView;
        int r123 = r122 + 1;
        if (r26 == false) goto L31;
        r34.setPadding(r52, 0, r52, 0);
    L31:
        C1452k r53 = (C1452k) r34.getLayoutParams();
        r53.f13847f = false;
        r53.f13844c = 0;
        r53.f13843b = 0;
        r53.f13845d = false;
        ((LinearLayout.LayoutParams) r53).leftMargin = 0;
        ((LinearLayout.LayoutParams) r53).rightMargin = 0;
        if (r26 == true) goto L34;
    L36:
        boolean r62 = false;
    L37:
        r53.f13846e = r62;
        if (r53.f13842a == false) goto L40;
        int r63 = 1;
    L41:
        C1452k r124 = (C1452k) r34.getLayoutParams();
        r232 = r15;
        r21 = r9;
        int r17 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(r7) - r9, View.MeasureSpec.getMode(r7));
        if (r26 == false) goto L44;
        ActionMenuItemView r27 = (ActionMenuItemView) r34;
    L45:
        if (r27 != null) goto L47;
    L49:
        boolean r28 = false;
    L50:
        if (r63 <= 0) goto L61;
        if (r28 == true) goto L53;
    L54:
        r34.measure(View.MeasureSpec.makeMeasureSpec(r63 * r112, Integer.MIN_VALUE), r17);
        int r64 = r34.getMeasuredWidth();
        int r92 = r64 / r112;
        if ((r64 % r112) == 0) goto L57;
        r92 = r92 + 1;
    L57:
        if (r28 == false) goto L63;
        if (r92 >= 2) goto L63;
        r92 = 2;
    L63:
        if (r124.f13842a == true) goto L66;
        if (r28 == false) goto L66;
        boolean r29 = true;
    L67:
        r124.f13845d = r29;
        r124.f13843b = r92;
        r34.measure(View.MeasureSpec.makeMeasureSpec(r92 * r112, 1073741824), r17);
        r132 = Math.max(r132, r92);
        if (r53.f13845d == false) goto L71;
        r18 = r18 + 1;
    L71:
        if (r53.f13842a == false) goto L73;
        r152 = true;
    L73:
        r10 = r10 - r92;
        r42 = Math.max(r42, r34.getMeasuredHeight());
        if (r92 != 1) goto L76;
        r16 = r16 | (1 << r142);
    L76:
        r122 = r123;
    L66:
        r29 = false;
        goto L67
    L53:
        if (r63 >= 2) goto L54;
    L61:
        r92 = 0;
        goto L63
    L47:
        if (TextUtils.isEmpty(r27.getText()) == true) goto L49;
        r28 = true;
        goto L50
    L44:
        r27 = null;
        goto L45
    L40:
        r63 = r10;
        goto L41
    L34:
        if (TextUtils.isEmpty(((ActionMenuItemView) r34).getText()) == true) goto L36;
        r62 = true;
        goto L37
    L78:
        int r233 = r15;
        int r202 = r25;
        int r192 = r6;
        if (r152 == true) goto L81;
    L83:
        boolean r110 = false;
    L84:
        boolean r210 = false;
    L86:
        if (r18 <= 0) goto L119;
        if (r10 <= 0) goto L119;
        int r35 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        int r65 = 0;
        int r93 = 0;
        long r242 = 0;
    L89:
        if (r93 >= r83) goto L99;
        C1452k r143 = (C1452k) getChildAt(r93).getLayoutParams();
        boolean r262 = r210;
        if (r143.f13845d == false) goto L98;
        int r211 = r143.f13843b;
        if (r211 >= r35) goto L96;
        r242 = 1 << r93;
        r35 = r211;
        r65 = 1;
        goto L98
    L96:
        if (r211 != r35) goto L98;
        r242 = r242 | (1 << r93);
        r65 = r65 + 1;
    L98:
        r93 = r93 + 1;
        r210 = r262;
        goto L89
    L99:
        boolean r263 = r210;
        r16 = r16 | r242;
        if (r65 > r10) goto L101;
        int r36 = r35 + 1;
        int r212 = 0;
    L103:
        if (r212 >= r83) goto L118;
        View r66 = getChildAt(r212);
        C1452k r94 = (C1452k) r66.getLayoutParams();
        int r272 = r42;
        int r144 = r7;
        int r282 = r83;
        long r72 = 1 << r212;
        if ((r242 & r72) == 0) goto L107;
        if (r110 == true) goto L111;
    L115:
        ?? r43 = 1;
    L116:
        r94.f13843b += r43;
        r94.f13847f = r43;
        r10 = r10 - 1;
    L117:
        r212 = r212 + 1;
        r7 = r144;
        r42 = r272;
        r83 = r282;
        goto L103
    L111:
        if (r94.f13846e == false) goto L115;
        r43 = 1;
        r43 = 1;
        if (r10 != 1) goto L116;
        r66.setPadding(r52 + r112, 0, r52, 0);
        goto L116
    L107:
        if (r94.f13843b != r36) goto L117;
        r16 = r16 | r72;
        goto L117
    L118:
        r210 = true;
    L101:
        int r273 = r42;
        int r145 = r7;
        int r283 = r83;
        if (r152 == true) goto L124;
        if (r122 != 1) goto L124;
        boolean r213 = true;
    L125:
        if (r10 > 0) goto L127;
    L133:
        int r37 = r283;
        boolean r214 = r263;
    L177:
        if (r214 == false) goto L186;
        int r111 = 0;
    L179:
        if (r111 >= r37) goto L186;
        View r215 = getChildAt(r111);
        C1452k r44 = (C1452k) r215.getLayoutParams();
        if (r44.f13847f == true) goto L183;
        int r67 = r145;
    L184:
        r111 = r111 + 1;
        r145 = r67;
        goto L179
    L183:
        r67 = r145;
        r215.measure(View.MeasureSpec.makeMeasureSpec((r44.f13843b * r112) + r44.f13844c, 1073741824), r67);
    L186:
        if (r233 == 1073741824) goto L188;
        int r216 = r202;
        int r68 = r273;
    L189:
        setMeasuredDimension(r216, r68);
        return;
    L188:
        r68 = r192;
        r216 = r202;
        goto L189
    L127:
        if (r16 == 0) goto L133;
        if (r10 < (r122 - 1)) goto L134;
        if (r213 == true) goto L134;
        if (r132 <= 1) goto L133;
    L134:
        float r113 = Long.bitCount(r16);
        if (r213 == true) goto L147;
        if ((r16 & 1) != 0) goto L139;
    L141:
        int r84 = r283 - 1;
        if ((r16 & (1 << r84)) == 0) goto L147;
        if (((C1452k) getChildAt(r84).getLayoutParams()).f13846e == true) goto L147;
        r113 = r113 - 0.5f;
        goto L147
    L139:
        if (((C1452k) getChildAt(0).getLayoutParams()).f13846e == true) goto L141;
        r113 = r113 - 0.5f;
    L147:
        if (r113 <= 0.0f) goto L149;
        int r69 = (int) ((r10 * r112) / r113);
    L150:
        boolean r114 = r263;
        r37 = r283;
        int r217 = 0;
    L151:
        if (r217 >= r37) goto L175;
        if ((r16 & (1 << r217)) == 0) goto L174;
        View r45 = getChildAt(r217);
        C1452k r54 = (C1452k) r45.getLayoutParams();
        if ((r45 instanceof ActionMenuItemView) == false) goto L166;
        r54.f13844c = r69;
        r54.f13847f = true;
        if (r217 != 0) goto L163;
        if (r54.f13846e == true) goto L163;
        ((LinearLayout.LayoutParams) r54).leftMargin = (-r69) / 2;
    L163:
        r114 = true;
        goto L174
    L166:
        if (r54.f13842a == false) goto L169;
        r54.f13844c = r69;
        r54.f13847f = true;
        ((LinearLayout.LayoutParams) r54).rightMargin = (-r69) / 2;
        r114 = true;
        goto L174
    L169:
        if (r217 == 0) goto L172;
        ((LinearLayout.LayoutParams) r54).leftMargin = r69 / 2;
    L172:
        if (r217 == (r37 - 1)) goto L174;
        ((LinearLayout.LayoutParams) r54).rightMargin = r69 / 2;
    L174:
        r217 = r217 + 1;
        goto L151
    L175:
        r214 = r114;
        goto L177
    L149:
        r69 = 0;
    L124:
        r213 = false;
    L119:
        r263 = r210;
        goto L101
    L81:
        if (r122 != 2) goto L83;
        r110 = true;
    L190:
        int r610 = 0;
    L191:
        if (r610 >= r14) goto L193;
        C1452k r218 = (C1452k) getChildAt(r610).getLayoutParams();
        ((LinearLayout.LayoutParams) r218).rightMargin = 0;
        ((LinearLayout.LayoutParams) r218).leftMargin = 0;
        r610 = r610 + 1;
        goto L191
    L193:
        super.onMeasure(r32, r33);
        return;
    L5:
        r22 = false;
        goto L6
    }

    public void setExpandedActionViewsExclusive(boolean r22) {
        this.f8818y.f13836v = r22;
    }

    public void setOnMenuItemClickListener(InterfaceC1454l r12) {
        this.f8813E = r12;
    }

    public void setOverflowIcon(Drawable r32) {
        getMenu();
        C1448i r02 = this.f8818y;
        C1446h r12 = r02.f13828n;
        if (r12 == null) goto L5;
        r12.setImageDrawable(r32);
        return;
    L5:
        r02.f13830p = true;
        r02.f13829o = r32;
    }

    public void setOverflowReserved(boolean r12) {
        this.f8817x = r12;
    }

    public void setPopupTheme(int r32) {
        if (this.f8816w == r32) goto L9;
        this.f8816w = r32;
        if (r32 != 0) goto L7;
        this.f8815v = getContext();
        return;
    L7:
        this.f8815v = new ContextThemeWrapper(getContext(), r32);
        return;
    }

    public void setPresenter(C1448i r12) {
        this.f8818y = r12;
        r12.f13827m = this;
        this.f8814u = r12.f13822c;
    }

    @Override // o.A0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet r32) {
        return new C1452k(getContext(), r32);
    }
}
