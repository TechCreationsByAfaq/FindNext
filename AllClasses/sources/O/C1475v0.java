package o;

import B3.RunnableC0078c;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.neartrack.familygps.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import k1.AbstractC1247a;
import n1.AbstractC1395b;

/* renamed from: o.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1475v0 extends ListView {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f13945a;

    /* renamed from: b, reason: collision with root package name */
    public int f13946b;

    /* renamed from: c, reason: collision with root package name */
    public int f13947c;

    /* renamed from: d, reason: collision with root package name */
    public int f13948d;

    /* renamed from: e, reason: collision with root package name */
    public int f13949e;

    /* renamed from: f, reason: collision with root package name */
    public int f13950f;

    /* renamed from: l, reason: collision with root package name */
    public C1471t0 f13951l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13952m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f13953n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f13954o;

    /* renamed from: p, reason: collision with root package name */
    public x1.g f13955p;

    /* renamed from: q, reason: collision with root package name */
    public RunnableC0078c f13956q;

    public C1475v0(Context r32, boolean r42) {
        super(r32, null, R.attr.dropDownListViewStyle);
        this.f13945a = new Rect();
        this.f13946b = 0;
        this.f13947c = 0;
        this.f13948d = 0;
        this.f13949e = 0;
        this.f13953n = r42;
        setCacheColorHint(0);
    }

    public final int a(int r12, int r13) {
        int r02 = getListPaddingTop();
        int r14 = getListPaddingBottom();
        int r22 = getDividerHeight();
        Drawable r32 = getDivider();
        ListAdapter r42 = getAdapter();
        if (r42 == null) goto L5;
        int r03 = r02 + r14;
        if (r22 <= 0) goto L10;
        if (r32 == null) goto L10;
    L11:
        int r33 = r42.getCount();
        int r6 = 0;
        int r7 = 0;
        View r8 = null;
    L12:
        if (r6 >= r33) goto L30;
        int r9 = r42.getItemViewType(r6);
        if (r9 == r7) goto L16;
        r8 = null;
        r7 = r9;
    L16:
        r8 = r42.getView(r6, r8, this);
        ViewGroup.LayoutParams r92 = r8.getLayoutParams();
        if (r92 != null) goto L19;
        r92 = generateDefaultLayoutParams();
        r8.setLayoutParams(r92);
    L19:
        int r93 = r92.height;
        if (r93 <= 0) goto L22;
        int r94 = View.MeasureSpec.makeMeasureSpec(r93, 1073741824);
    L23:
        r8.measure(r12, r94);
        r8.forceLayout();
        if (r6 <= 0) goto L26;
        r03 = r03 + r22;
    L26:
        r03 = r03 + r8.getMeasuredHeight();
        if (r03 >= r13) goto L28;
        r6 = r6 + 1;
        goto L12
    L28:
        return r13;
    L22:
        r94 = View.MeasureSpec.makeMeasureSpec(0, 0);
        goto L23
    L30:
        return r03;
    L10:
        r22 = 0;
        goto L11
    L5:
        return r02 + r14;
    }

    public final boolean b(MotionEvent r17, int r18) {
        int r32 = r17.getActionMasked();
        boolean r52 = false;
        if (r32 != 1) goto L5;
        boolean r02 = false;
    L12:
        int r6 = r17.findPointerIndex(r18);
        if (r6 < 0) goto L9;
        int r7 = (int) r17.getX(r6);
        int r62 = (int) r17.getY(r6);
        int r8 = pointToPosition(r7, r62);
        if (r8 != (-1)) goto L18;
        r52 = true;
    L80:
        if (r02 == false) goto L82;
        if (r52 == true) goto L82;
    L85:
        if (r02 == true) goto L87;
        x1.g r22 = this.f13955p;
        if (r22 != null) goto L93;
    L96:
        return r02;
    L93:
        if (r22.f16817u == false) goto L95;
        r22.d();
    L95:
        r22.f16817u = false;
        goto L96
    L87:
        if (this.f13955p != null) goto L89;
        this.f13955p = new x1.g(this);
    L89:
        x1.g r33 = this.f13955p;
        boolean r53 = r33.f16817u;
        r33.f16817u = true;
        r33.onTouch(this, r17);
    L82:
        this.f13954o = false;
        setPressed(false);
        drawableStateChanged();
        View r54 = getChildAt(this.f13950f - getFirstVisiblePosition());
        if (r54 == null) goto L85;
        r54.setPressed(false);
        goto L85
    L18:
        View r10 = getChildAt(r8 - getFirstVisiblePosition());
        float r72 = r7;
        float r63 = r62;
        this.f13954o = true;
        AbstractC1465q0.a(this, r72, r63);
        if (isPressed() == true) goto L21;
        setPressed(true);
    L21:
        layoutChildren();
        int r03 = this.f13950f;
        if (r03 == (-1)) goto L29;
        View r04 = getChildAt(r03 - getFirstVisiblePosition());
        if (r04 == null) goto L29;
        if (r04 == r10) goto L29;
        if (r04.isPressed() == false) goto L29;
        r04.setPressed(false);
    L29:
        this.f13950f = r8;
        AbstractC1465q0.a(r10, r72 - r10.getLeft(), r63 - r10.getTop());
        if (r10.isPressed() == true) goto L32;
        r10.setPressed(true);
    L32:
        Drawable r11 = getSelector();
        if (r11 == null) goto L36;
        if (r8 == (-1)) goto L36;
        boolean r12 = true;
    L37:
        if (r12 == false) goto L39;
        r11.setVisible(false, false);
    L39:
        int r05 = r10.getLeft();
        int r13 = r10.getTop();
        int r14 = r10.getRight();
        int r15 = r10.getBottom();
        Rect r55 = this.f13945a;
        r55.set(r05, r13, r14, r15);
        r55.left -= this.f13946b;
        r55.top -= this.f13947c;
        r55.right += this.f13948d;
        r55.bottom += this.f13949e;
        if (AbstractC1395b.a() == false) goto L42;
        boolean r06 = AbstractC1469s0.a(this);
    L50:
        if (r10.isEnabled() == r06) goto L62;
        boolean r07 = !r06;
        if (AbstractC1395b.a() == false) goto L54;
        AbstractC1469s0.b(this, r07);
    L60:
        if (r8 == (-1)) goto L62;
        refreshDrawableState();
        goto L62
    L54:
        Field r132 = AbstractC1473u0.f13929a;
        if (r132 == null) goto L60;
        r132.set(this, Boolean.valueOf(r07));     // Catch: IllegalAccessException -> L58
    L58:
        e = move-exception;
        e.printStackTrace();
    L62:
        if (r12 == false) goto L69;
        float r08 = r55.exactCenterX();
        float r56 = r55.exactCenterY();
        if (getVisibility() != 0) goto L67;
        boolean r122 = true;
    L68:
        r11.setVisible(r122, false);
        AbstractC1247a.e(r11, r08, r56);
        goto L69
    L67:
        r122 = false;
    L69:
        Drawable r09 = getSelector();
        if (r09 == null) goto L73;
        if (r8 == (-1)) goto L73;
        AbstractC1247a.e(r09, r72, r63);
    L73:
        C1471t0 r010 = this.f13951l;
        if (r010 == null) goto L76;
        r010.f13924b = false;
    L76:
        refreshDrawableState();
        if (r32 != 1) goto L79;
        performItemClick(r10, r8, getItemIdAtPosition(r8));
    L79:
        r02 = true;
        r52 = false;
        goto L80
    L42:
        Field r011 = AbstractC1473u0.f13929a;
        if (r011 != null) goto L99;
    L48:
        r06 = false;
        goto L50
    L99:
        r06 = r011.getBoolean(this);     // Catch: IllegalAccessException -> L46
    L46:
        e = move-exception;
        e.printStackTrace();
    L36:
        r12 = false;
    L9:
        r02 = false;
        goto L80
    L5:
        if (r32 != 2) goto L7;
        r02 = true;
        goto L12
    L7:
        if (r32 == 3) goto L9;
        r02 = true;
        goto L80
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas r32) {
        Rect r02 = this.f13945a;
        if (r02.isEmpty() == true) goto L7;
        Drawable r12 = getSelector();
        if (r12 == null) goto L7;
        r12.setBounds(r02);
        r12.draw(r32);
    L7:
        super.dispatchDraw(r32);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f13956q == null) goto L5;
        return;
    L5:
        super.drawableStateChanged();
        C1471t0 r02 = this.f13951l;
        if (r02 == null) goto L8;
        r02.f13924b = true;
    L8:
        Drawable r03 = getSelector();
        if (r03 != null) goto L11;
        return;
    L11:
        if (this.f13954o == true) goto L13;
        return;
    L13:
        if (isPressed() == false) goto L18;
        r03.setState(getDrawableState());
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        if (this.f13953n == false) goto L5;
    L8:
        return true;
    L5:
        if (super.hasFocus() == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        if (this.f13953n == false) goto L5;
    L8:
        return true;
    L5:
        if (super.hasWindowFocus() == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public final boolean isFocused() {
        if (this.f13953n == false) goto L5;
    L8:
        return true;
    L5:
        if (super.isFocused() == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        if (this.f13953n == false) goto L7;
        if (this.f13952m == false) goto L7;
    L8:
        return true;
    L7:
        if (super.isInTouchMode() == true) goto L8;
        return false;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f13956q = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent r10) {
        int r22 = Build.VERSION.SDK_INT;
        if (r22 < 26) goto L5;
        int r32 = r10.getActionMasked();
        if (r32 == 10) goto L9;
    L11:
        boolean r42 = super.onHoverEvent(r10);
        if (r32 != 9) goto L14;
    L17:
        int r102 = pointToPosition((int) r10.getX(), (int) r10.getY());
        if (r102 != (-1)) goto L20;
    L43:
        return r42;
    L20:
        if (r102 == getSelectedItemPosition()) goto L43;
        View r33 = getChildAt(r102 - getFirstVisiblePosition());
        if (r33.isEnabled() == false) goto L36;
        requestFocus();
        if (r22 >= 30) goto L26;
    L35:
        setSelectionFromTop(r102, r33.getTop() - getTop());
        goto L36
    L26:
        if (AbstractC1467r0.f13902d == false) goto L35;
        AbstractC1467r0.f13899a.invoke(this, new Object[]{Integer.valueOf(r102), r33, Boolean.FALSE, -1, -1});     // Catch: InvocationTargetException -> L29 IllegalAccessException -> L31
        AbstractC1467r0.f13900b.invoke(this, new Object[]{Integer.valueOf(r102)});     // Catch: InvocationTargetException -> L29 IllegalAccessException -> L31
        AbstractC1467r0.f13901c.invoke(this, new Object[]{Integer.valueOf(r102)});     // Catch: InvocationTargetException -> L29 IllegalAccessException -> L31
    L31:
        e = move-exception;
        e.printStackTrace();
    L29:
        e = move-exception;
        e.printStackTrace();
    L36:
        Drawable r103 = getSelector();
        if (r103 == null) goto L43;
        if (this.f13954o == false) goto L43;
        if (isPressed() == false) goto L43;
        r103.setState(getDrawableState());
        goto L43
    L14:
        if (r32 == 7) goto L17;
        setSelection(-1);
        goto L43
    L9:
        if (this.f13956q != null) goto L11;
        RunnableC0078c r43 = new RunnableC0078c(this, 25);
        this.f13956q = r43;
        post(r43);
        goto L11
    L5:
        return super.onHoverEvent(r10);
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent r42) {
        if (r42.getAction() != 0) goto L6;
        this.f13950f = pointToPosition((int) r42.getX(), (int) r42.getY());
    L6:
        RunnableC0078c r02 = this.f13956q;
        if (r02 == null) goto L10;
        C1475v0 r12 = (C1475v0) r02.f603b;
        r12.f13956q = null;
        r12.removeCallbacks(r02);
    L10:
        return super.onTouchEvent(r42);
    }

    public void setListSelectionHidden(boolean r12) {
        this.f13952m = r12;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable r42) {
        C1471t0 r02 = null;
        if (r42 == null) goto L8;
        C1471t0 r12 = new C1471t0();
        Drawable r22 = r12.f13923a;
        if (r22 == null) goto L7;
        r22.setCallback(null);
    L7:
        r12.f13923a = r42;
        r42.setCallback(r12);
        r12.f13924b = true;
        r02 = r12;
    L8:
        this.f13951l = r02;
        super.setSelector(r02);
        Rect r03 = new Rect();
        if (r42 == null) goto L11;
        r42.getPadding(r03);
    L11:
        this.f13946b = r03.left;
        this.f13947c = r03.top;
        this.f13948d = r03.right;
        this.f13949e = r03.bottom;
    }
}
