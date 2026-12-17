package n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.neartrack.familygps.R;
import java.util.WeakHashMap;
import o.C1475v0;
import o.N0;
import r1.N;

/* loaded from: classes.dex */
public final class D extends t implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: b, reason: collision with root package name */
    public final Context f13438b;

    /* renamed from: c, reason: collision with root package name */
    public final l f13439c;

    /* renamed from: d, reason: collision with root package name */
    public final i f13440d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13441e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13442f;

    /* renamed from: l, reason: collision with root package name */
    public final int f13443l;

    /* renamed from: m, reason: collision with root package name */
    public final N0 f13444m;

    /* renamed from: n, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1384d f13445n;

    /* renamed from: o, reason: collision with root package name */
    public final E0.E f13446o;

    /* renamed from: p, reason: collision with root package name */
    public u f13447p;

    /* renamed from: q, reason: collision with root package name */
    public View f13448q;

    /* renamed from: r, reason: collision with root package name */
    public View f13449r;

    /* renamed from: s, reason: collision with root package name */
    public x f13450s;

    /* renamed from: t, reason: collision with root package name */
    public ViewTreeObserver f13451t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f13452u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13453v;

    /* renamed from: w, reason: collision with root package name */
    public int f13454w;

    /* renamed from: x, reason: collision with root package name */
    public int f13455x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f13456y;

    public D(int r42, Context r52, View r6, l r7, boolean r8) {
        this.f13445n = new ViewTreeObserverOnGlobalLayoutListenerC1384d(this, 1);
        this.f13446o = new E0.E(this, 5);
        this.f13455x = 0;
        this.f13438b = r52;
        this.f13439c = r7;
        this.f13441e = r8;
        this.f13440d = new i(r7, LayoutInflater.from(r52), r8, R.layout.abc_popup_menu_item_layout);
        this.f13443l = r42;
        Resources r82 = r52.getResources();
        this.f13442f = Math.max(r82.getDisplayMetrics().widthPixels / 2, r82.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f13448q = r6;
        this.f13444m = new N0(r52, null, r42);
        r7.b(this, r52);
    }

    @Override // n.C
    public final void a() {
        if (c() == false) goto L6;
        return;
    L6:
        if (this.f13452u == true) goto L34;
        View r02 = this.f13448q;
        if (r02 == null) goto L34;
        this.f13449r = r02;
        N0 r03 = this.f13444m;
        r03.f13680D.setOnDismissListener(this);
        r03.f13696u = this;
        r03.f13679C = true;
        r03.f13680D.setFocusable(true);
        View r22 = this.f13449r;
        if (this.f13451t != null) goto L12;
        boolean r32 = true;
    L13:
        ViewTreeObserver r52 = r22.getViewTreeObserver();
        this.f13451t = r52;
        if (r32 == false) goto L16;
        r52.addOnGlobalLayoutListener(this.f13445n);
    L16:
        r22.addOnAttachStateChangeListener(this.f13446o);
        r03.f13695t = r22;
        r03.f13692q = this.f13455x;
        boolean r23 = this.f13453v;
        Context r33 = this.f13438b;
        i r53 = this.f13440d;
        if (r23 == true) goto L19;
        this.f13454w = t.m(r53, r33, this.f13442f);
        this.f13453v = true;
    L19:
        r03.q(this.f13454w);
        r03.f13680D.setInputMethodMode(2);
        Rect r12 = this.f13582a;
        if (r12 == null) goto L22;
        Rect r6 = new Rect(r12);
    L23:
        r03.f13678B = r6;
        r03.a();
        C1475v0 r13 = r03.f13683c;
        r13.setOnKeyListener(this);
        if (this.f13456y == false) goto L31;
        l r62 = this.f13439c;
        if (r62.f13530m == null) goto L31;
        FrameLayout r34 = (FrameLayout) LayoutInflater.from(r33).inflate(R.layout.abc_popup_menu_header_item_layout, r13, false);
        TextView r7 = (TextView) r34.findViewById(android.R.id.title);
        if (r7 == null) goto L30;
        r7.setText(r62.f13530m);
    L30:
        r34.setEnabled(false);
        r13.addHeaderView(r34, null, false);
    L31:
        r03.o(r53);
        r03.a();
        return;
    L22:
        r6 = null;
        goto L23
    L12:
        r32 = false;
    L34:
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // n.y
    public final void b(l r22, boolean r32) {
        if (r22 == this.f13439c) goto L5;
        return;
    L5:
        dismiss();
        x r02 = this.f13450s;
        if (r02 == null) goto L9;
        r02.b(r22, r32);
        return;
    }

    @Override // n.C
    public final boolean c() {
        if (this.f13452u == false) goto L5;
    L7:
        return false;
    L5:
        if (this.f13444m.f13680D.isShowing() == false) goto L7;
        return true;
    }

    @Override // n.y
    public final void d() {
        this.f13453v = false;
        i r02 = this.f13440d;
        if (r02 == null) goto L6;
        r02.notifyDataSetChanged();
        return;
    }

    @Override // n.C
    public final void dismiss() {
        if (c() == false) goto L6;
        this.f13444m.dismiss();
        return;
    }

    @Override // n.C
    public final C1475v0 e() {
        return this.f13444m.f13683c;
    }

    @Override // n.y
    public final boolean h(E r9) {
        if (r9.hasVisibleItems() == false) goto L24;
        View r52 = this.f13449r;
        Context r42 = this.f13438b;
        boolean r7 = this.f13441e;
        w r02 = new w(this.f13443l, r42, r52, r9, r7);
        x r22 = this.f13450s;
        r02.f13590h = r22;
        t r32 = r02.f13591i;
        if (r32 == null) goto L7;
        r32.j(r22);
    L7:
        boolean r23 = t.u(r9);
        r02.g = r23;
        t r33 = r02.f13591i;
        if (r33 == null) goto L10;
        r33.o(r23);
    L10:
        r02.j = this.f13447p;
        this.f13447p = null;
        this.f13439c.c(false);
        N0 r24 = this.f13444m;
        int r34 = r24.f13686f;
        int r25 = r24.m();
        int r43 = this.f13455x;
        View r53 = this.f13448q;
        WeakHashMap r6 = N.f15274a;
        if ((Gravity.getAbsoluteGravity(r43, r53.getLayoutDirection()) & 7) != 5) goto L14;
        r34 = r34 + this.f13448q.getWidth();
    L14:
        if (r02.b() == false) goto L17;
    L20:
        x r03 = this.f13450s;
        if (r03 == null) goto L23;
        r03.i(r9);
    L23:
        return true;
    L17:
        if (r02.f13588e == null) goto L24;
        r02.d(r34, r25, true, true);
    L24:
        return false;
    }

    @Override // n.y
    public final boolean i() {
        return false;
    }

    @Override // n.y
    public final void j(x r12) {
        this.f13450s = r12;
    }

    @Override // n.t
    public final void n(View r12) {
        this.f13448q = r12;
    }

    @Override // n.t
    public final void o(boolean r22) {
        this.f13440d.f13515c = r22;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f13452u = true;
        this.f13439c.c(true);
        ViewTreeObserver r02 = this.f13451t;
        if (r02 != null) goto L5;
    L8:
        this.f13449r.removeOnAttachStateChangeListener(this.f13446o);
        u r03 = this.f13447p;
        if (r03 == null) goto L12;
        r03.onDismiss();
        return;
    L12:
        return;
    L5:
        if (r02.isAlive() == true) goto L7;
        this.f13451t = this.f13449r.getViewTreeObserver();
    L7:
        this.f13451t.removeGlobalOnLayoutListener(this.f13445n);
        this.f13451t = null;
        goto L8
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View r12, int r22, KeyEvent r32) {
        if (r32.getAction() == 1) goto L5;
        return false;
    L5:
        if (r22 != 82) goto L10;
        dismiss();
        return true;
    L10:
        return false;
    }

    @Override // n.t
    public final void p(int r12) {
        this.f13455x = r12;
    }

    @Override // n.t
    public final void q(int r22) {
        this.f13444m.f13686f = r22;
    }

    @Override // n.t
    public final void r(PopupWindow.OnDismissListener r12) {
        this.f13447p = (u) r12;
    }

    @Override // n.t
    public final void s(boolean r12) {
        this.f13456y = r12;
    }

    @Override // n.t
    public final void t(int r22) {
        this.f13444m.i(r22);
    }

    @Override // n.t
    public final void l(l r12) {
    }
}
