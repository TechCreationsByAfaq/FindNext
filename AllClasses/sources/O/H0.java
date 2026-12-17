package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import h.AbstractC1133a;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public abstract class H0 implements n.C {

    /* renamed from: E, reason: collision with root package name */
    public static final Method f13674E = null;

    /* renamed from: F, reason: collision with root package name */
    public static final Method f13675F = null;

    /* renamed from: G, reason: collision with root package name */
    public static final Method f13676G = null;

    /* renamed from: A, reason: collision with root package name */
    public final Rect f13677A;

    /* renamed from: B, reason: collision with root package name */
    public Rect f13678B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f13679C;

    /* renamed from: D, reason: collision with root package name */
    public final C1480y f13680D;

    /* renamed from: a, reason: collision with root package name */
    public final Context f13681a;

    /* renamed from: b, reason: collision with root package name */
    public ListAdapter f13682b;

    /* renamed from: c, reason: collision with root package name */
    public C1475v0 f13683c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13684d;

    /* renamed from: e, reason: collision with root package name */
    public int f13685e;

    /* renamed from: f, reason: collision with root package name */
    public int f13686f;

    /* renamed from: l, reason: collision with root package name */
    public int f13687l;

    /* renamed from: m, reason: collision with root package name */
    public final int f13688m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f13689n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f13690o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13691p;

    /* renamed from: q, reason: collision with root package name */
    public int f13692q;

    /* renamed from: r, reason: collision with root package name */
    public final int f13693r;

    /* renamed from: s, reason: collision with root package name */
    public A1.b f13694s;

    /* renamed from: t, reason: collision with root package name */
    public View f13695t;

    /* renamed from: u, reason: collision with root package name */
    public AdapterView.OnItemClickListener f13696u;

    /* renamed from: v, reason: collision with root package name */
    public final E0 f13697v;

    /* renamed from: w, reason: collision with root package name */
    public final G0 f13698w;

    /* renamed from: x, reason: collision with root package name */
    public final F0 f13699x;

    /* renamed from: y, reason: collision with root package name */
    public final E0 f13700y;

    /* renamed from: z, reason: collision with root package name */
    public final Handler f13701z;

    static {
        if (Build.VERSION.SDK_INT > 28) goto L11;
        f13674E = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L6
    L18:
        f13676G = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});     // Catch: NoSuchMethodException -> L9
    L9:
        Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
    L6:
        Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
    L11:
        if (Build.VERSION.SDK_INT > 23) goto L22;
        f13675F = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", new Class[]{View.class, Integer.TYPE, Boolean.TYPE});     // Catch: NoSuchMethodException -> L14
        return;
    L14:
        Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
        return;
    }

    public H0(Context r52, AttributeSet r6, int r7) {
        this.f13684d = -2;
        this.f13685e = -2;
        this.f13688m = 1002;
        this.f13692q = 0;
        this.f13693r = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f13697v = new E0(this, 1);
        this.f13698w = new G0(this);
        this.f13699x = new F0(this);
        this.f13700y = new E0(this, 0);
        this.f13677A = new Rect();
        this.f13681a = r52;
        this.f13701z = new Handler(r52.getMainLooper());
        TypedArray r12 = r52.obtainStyledAttributes(r6, AbstractC1133a.f12217o, r7, 0);
        this.f13686f = r12.getDimensionPixelOffset(0, 0);
        int r32 = r12.getDimensionPixelOffset(1, 0);
        this.f13687l = r32;
        if (r32 == 0) goto L5;
        this.f13689n = true;
    L5:
        r12.recycle();
        C1480y r13 = new C1480y(r52, r6, r7, 0);
        TypedArray r62 = r52.obtainStyledAttributes(r6, AbstractC1133a.f12221s, r7, 0);
        if (r62.hasValue(2) == false) goto L9;
        x1.l.c(r13, r62.getBoolean(2, false));
    L9:
        if (r62.hasValue(0) == false) goto L13;
        int r72 = r62.getResourceId(0, 0);
        if (r72 == 0) goto L13;
        Drawable r53 = AbstractC1693g.C(r52, r72);
    L14:
        r13.setBackgroundDrawable(r53);
        r62.recycle();
        this.f13680D = r13;
        r13.setInputMethodMode(1);
        return;
    L13:
        r53 = r62.getDrawable(0);
        goto L14
    }

    @Override // n.C
    public final void a() {
        int r22 = 0;
        C1475v0 r32 = this.f13683c;
        C1480y r42 = this.f13680D;
        Context r52 = this.f13681a;
        if (r32 != null) goto L5;
        C1475v0 r33 = p(r52, !this.f13679C);
        this.f13683c = r33;
        r33.setAdapter(this.f13682b);
        this.f13683c.setOnItemClickListener(this.f13696u);
        this.f13683c.setFocusable(true);
        this.f13683c.setFocusableInTouchMode(true);
        this.f13683c.setOnItemSelectedListener(new B0(this, 0));
        this.f13683c.setOnScrollListener(this.f13699x);
        r42.setContentView(this.f13683c);
    L6:
        Drawable r34 = r42.getBackground();
        Rect r6 = this.f13677A;
        if (r34 == null) goto L11;
        r34.getPadding(r6);
        int r35 = r6.top;
        int r7 = r6.bottom + r35;
        if (this.f13689n == true) goto L13;
        this.f13687l = -r35;
    L13:
        if (r42.getInputMethodMode() != 2) goto L15;
        boolean r36 = true;
    L16:
        View r8 = this.f13695t;
        int r9 = this.f13687l;
        if (Build.VERSION.SDK_INT > 23) goto L24;
        Method r10 = f13675F;
        if (r10 != null) goto L122;
    L23:
        int r37 = r42.getMaxAvailableHeight(r8, r9);
    L25:
        int r82 = this.f13684d;
        if (r82 != (-1)) goto L28;
        int r38 = r37 + r7;
    L41:
        if (this.f13680D.getInputMethodMode() != 2) goto L43;
        boolean r02 = true;
    L44:
        x1.l.d(r42, this.f13688m);
        if (r42.isShowing() == false) goto L78;
        View r53 = this.f13695t;
        WeakHashMap r62 = r1.N.f15274a;
        if (r53.isAttachedToWindow() == true) goto L49;
        return;
    L49:
        int r54 = this.f13685e;
        if (r54 != (-1)) goto L52;
        r54 = -1;
    L54:
        if (r82 != (-1)) goto L68;
        if (r02 == false) goto L57;
        r82 = r38;
    L58:
        if (r02 == false) goto L65;
        if (this.f13685e != (-1)) goto L62;
        int r03 = -1;
    L63:
        r42.setWidth(r03);
        r42.setHeight(0);
    L70:
        r42.setOutsideTouchable(true);
        View r04 = this.f13695t;
        int r63 = this.f13686f;
        int r72 = this.f13687l;
        if (r54 >= 0) goto L73;
        int r12 = -1;
    L74:
        if (r82 >= 0) goto L76;
        int r92 = -1;
    L77:
        r42.update(r04, r63, r72, r12, r92);
        return;
    L76:
        r92 = r82;
        goto L77
    L73:
        r12 = r54;
        goto L74
    L62:
        r03 = 0;
        goto L63
    L65:
        if (this.f13685e != (-1)) goto L67;
        r22 = -1;
    L67:
        r42.setWidth(r22);
        r42.setHeight(-1);
        goto L70
    L57:
        r82 = -1;
        goto L58
    L68:
        if (r82 != (-2)) goto L70;
        r82 = r38;
        goto L70
    L52:
        if (r54 != (-2)) goto L54;
        r54 = this.f13695t.getWidth();
        goto L54
    L78:
        int r05 = this.f13685e;
        if (r05 != (-1)) goto L81;
        r05 = -1;
    L83:
        if (r82 != (-1)) goto L85;
        r82 = -1;
    L87:
        r42.setWidth(r05);
        r42.setHeight(r82);
        if (Build.VERSION.SDK_INT > 28) goto L94;
        Method r06 = f13674E;
        if (r06 != null) goto L118;
    L95:
        r42.setOutsideTouchable(true);
        r42.setTouchInterceptor(this.f13698w);
        if (this.f13691p == false) goto L99;
        x1.l.c(r42, this.f13690o);
    L99:
        if (Build.VERSION.SDK_INT > 28) goto L106;
        Method r07 = f13676G;
        if (r07 != null) goto L120;
    L107:
        r42.showAsDropDown(this.f13695t, this.f13686f, this.f13687l, this.f13692q);
        this.f13683c.setSelection(-1);
        if (this.f13679C == true) goto L110;
    L111:
        C1475v0 r08 = this.f13683c;
        if (r08 == null) goto L115;
        r08.setListSelectionHidden(true);
        r08.requestLayout();
    L115:
        if (this.f13679C == true) goto L125;
        this.f13701z.post(this.f13700y);
        return;
    L125:
        return;
    L110:
        if (this.f13683c.isInTouchMode() == false) goto L115;
    L120:
        r07.invoke(r42, new Object[]{this.f13678B});     // Catch: Exception -> L104
    L104:
        e = move-exception;
        Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
        goto L107
    L106:
        D0.a(r42, this.f13678B);
        goto L107
    L118:
        r06.invoke(r42, new Object[]{Boolean.TRUE});     // Catch: Exception -> L93
    L93:
        Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
        goto L95
    L94:
        D0.b(r42, true);
        goto L95
    L85:
        if (r82 != (-2)) goto L87;
        r82 = r38;
        goto L87
    L81:
        if (r05 != (-2)) goto L83;
        r05 = this.f13695t.getWidth();
        goto L83
    L43:
        r02 = false;
        goto L44
    L28:
        int r11 = this.f13685e;
        if (r11 != (-2)) goto L31;
        int r55 = View.MeasureSpec.makeMeasureSpec(r52.getResources().getDisplayMetrics().widthPixels - (r6.left + r6.right), Integer.MIN_VALUE);
    L35:
        int r39 = this.f13683c.a(r55, r37);
        if (r39 <= 0) goto L38;
        int r64 = (this.f13683c.getPaddingBottom() + this.f13683c.getPaddingTop()) + r7;
    L39:
        r38 = r39 + r64;
        goto L41
    L38:
        r64 = 0;
        goto L39
    L31:
        if (r11 == (-1)) goto L33;
        r55 = View.MeasureSpec.makeMeasureSpec(r11, 1073741824);
        goto L35
    L33:
        r55 = View.MeasureSpec.makeMeasureSpec(r52.getResources().getDisplayMetrics().widthPixels - (r6.left + r6.right), 1073741824);
        goto L35
    L122:
        r37 = ((Integer) r10.invoke(r42, new Object[]{r8, Integer.valueOf(r9), Boolean.valueOf(r36)})).intValue();     // Catch: Exception -> L22
    L22:
        Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
        goto L23
    L24:
        r37 = C0.a(r42, r8, r9, r36);
        goto L25
    L15:
        r36 = false;
        goto L16
    L11:
        r6.setEmpty();
        r7 = 0;
        goto L13
    L5:
        ViewGroup r310 = (ViewGroup) r42.getContentView();
        goto L6
    }

    public final int b() {
        return this.f13686f;
    }

    @Override // n.C
    public final boolean c() {
        return this.f13680D.isShowing();
    }

    public final Drawable d() {
        return this.f13680D.getBackground();
    }

    @Override // n.C
    public final void dismiss() {
        C1480y r02 = this.f13680D;
        r02.dismiss();
        r02.setContentView(null);
        this.f13683c = null;
        this.f13701z.removeCallbacks(this.f13697v);
    }

    @Override // n.C
    public final C1475v0 e() {
        return this.f13683c;
    }

    public final void h(Drawable r22) {
        this.f13680D.setBackgroundDrawable(r22);
    }

    public final void i(int r12) {
        this.f13687l = r12;
        this.f13689n = true;
    }

    public final void k(int r12) {
        this.f13686f = r12;
    }

    public final int m() {
        if (this.f13689n == true) goto L7;
        return 0;
    L7:
        return this.f13687l;
    }

    public void o(ListAdapter r32) {
        A1.b r02 = this.f13694s;
        if (r02 != null) goto L5;
        this.f13694s = new A1.b(this, 1);
    L8:
        this.f13682b = r32;
        if (r32 == null) goto L11;
        r32.registerDataSetObserver(this.f13694s);
    L11:
        C1475v0 r33 = this.f13683c;
        if (r33 == null) goto L15;
        r33.setAdapter(this.f13682b);
        return;
    L15:
        return;
    L5:
        ListAdapter r12 = this.f13682b;
        if (r12 == null) goto L8;
        r12.unregisterDataSetObserver(r02);
        goto L8
    }

    public C1475v0 p(Context r22, boolean r32) {
        return new C1475v0(r22, r32);
    }

    public final void q(int r32) {
        Drawable r02 = this.f13680D.getBackground();
        if (r02 == null) goto L5;
        Rect r12 = this.f13677A;
        r02.getPadding(r12);
        this.f13685e = (r12.left + r12.right) + r32;
        return;
    L5:
        this.f13685e = r32;
    }
}
