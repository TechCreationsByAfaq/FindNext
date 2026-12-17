package n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.neartrack.familygps.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import o.C1475v0;
import o.C1480y;
import o.J0;
import o.K0;
import o.N0;
import r1.N;

/* loaded from: classes.dex */
public final class f extends t implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A, reason: collision with root package name */
    public boolean f13480A;

    /* renamed from: B, reason: collision with root package name */
    public x f13481B;

    /* renamed from: C, reason: collision with root package name */
    public ViewTreeObserver f13482C;

    /* renamed from: D, reason: collision with root package name */
    public u f13483D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f13484E;

    /* renamed from: b, reason: collision with root package name */
    public final Context f13485b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13486c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13487d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13488e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f13489f;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f13490l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f13491m;

    /* renamed from: n, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1384d f13492n;

    /* renamed from: o, reason: collision with root package name */
    public final E0.E f13493o;

    /* renamed from: p, reason: collision with root package name */
    public final x2.i f13494p;

    /* renamed from: q, reason: collision with root package name */
    public int f13495q;

    /* renamed from: r, reason: collision with root package name */
    public int f13496r;

    /* renamed from: s, reason: collision with root package name */
    public View f13497s;

    /* renamed from: t, reason: collision with root package name */
    public View f13498t;

    /* renamed from: u, reason: collision with root package name */
    public int f13499u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13500v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f13501w;

    /* renamed from: x, reason: collision with root package name */
    public int f13502x;

    /* renamed from: y, reason: collision with root package name */
    public int f13503y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f13504z;

    public f(Context r42, View r52, int r6, boolean r7) {
        int r02 = 0;
        this.f13490l = new ArrayList();
        this.f13491m = new ArrayList();
        this.f13492n = new ViewTreeObserverOnGlobalLayoutListenerC1384d(this, r02);
        this.f13493o = new E0.E(this, 4);
        this.f13494p = new x2.i(this, 21);
        this.f13495q = 0;
        this.f13496r = 0;
        this.f13485b = r42;
        this.f13497s = r52;
        this.f13487d = r6;
        this.f13488e = r7;
        this.f13504z = false;
        WeakHashMap r62 = N.f15274a;
        if (r52.getLayoutDirection() == 1) goto L6;
        r02 = 1;
    L6:
        this.f13499u = r02;
        Resources r43 = r42.getResources();
        this.f13486c = Math.max(r43.getDisplayMetrics().widthPixels / 2, r43.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f13489f = new Handler();
    }

    @Override // n.C
    public final void a() {
        if (c() == false) goto L5;
        return;
    L5:
        ArrayList r02 = this.f13490l;
        Iterator r12 = r02.iterator();
    L7:
        if (r12.hasNext() == false) goto L9;
        v((l) r12.next());
        goto L7
    L9:
        r02.clear();
        View r03 = this.f13497s;
        this.f13498t = r03;
        if (r03 != null) goto L12;
        return;
    L12:
        if (this.f13482C != null) goto L14;
        boolean r13 = true;
    L15:
        ViewTreeObserver r04 = r03.getViewTreeObserver();
        this.f13482C = r04;
        if (r13 == false) goto L18;
        r04.addOnGlobalLayoutListener(this.f13492n);
    L18:
        this.f13498t.addOnAttachStateChangeListener(this.f13493o);
        return;
    L14:
        r13 = false;
        goto L15
    }

    @Override // n.y
    public final void b(l r8, boolean r9) {
        ArrayList r12 = this.f13491m;
        int r22 = r12.size();
        int r42 = 0;
    L3:
        if (r42 >= r22) goto L8;
        if (r8 == ((C1385e) r12.get(r42)).f13478b) goto L9;
        r42 = r42 + 1;
    L9:
        if (r42 >= 0) goto L11;
        return;
    L11:
        int r23 = r42 + 1;
        if (r23 >= r12.size()) goto L14;
        ((C1385e) r12.get(r23)).f13478b.c(false);
    L14:
        C1385e r24 = (C1385e) r12.remove(r42);
        r24.f13478b.r(this);
        boolean r43 = this.f13484E;
        N0 r25 = r24.f13477a;
        if (r43 == false) goto L17;
        J0.b(r25.f13680D, null);
        r25.f13680D.setAnimationStyle(0);
    L17:
        r25.dismiss();
        int r26 = r12.size();
        if (r26 <= 0) goto L20;
        this.f13499u = ((C1385e) r12.get(r26 - 1)).f13479c;
    L25:
        if (r26 != 0) goto L36;
        dismiss();
        x r92 = this.f13481B;
        if (r92 == null) goto L29;
        r92.b(r8, true);
    L29:
        ViewTreeObserver r82 = this.f13482C;
        if (r82 != null) goto L32;
    L35:
        this.f13498t.removeOnAttachStateChangeListener(this.f13493o);
        this.f13483D.onDismiss();
        return;
    L32:
        if (r82.isAlive() == false) goto L34;
        this.f13482C.removeGlobalOnLayoutListener(this.f13492n);
    L34:
        this.f13482C = null;
        goto L35
    L36:
        if (r9 == false) goto L42;
        ((C1385e) r12.get(0)).f13478b.c(false);
        return;
    L42:
        return;
    L20:
        View r44 = this.f13497s;
        WeakHashMap r6 = N.f15274a;
        if (r44.getLayoutDirection() != 1) goto L23;
        int r45 = 0;
    L24:
        this.f13499u = r45;
        goto L25
    L23:
        r45 = 1;
        goto L24
    L8:
        r42 = -1;
        goto L9
    }

    @Override // n.C
    public final boolean c() {
        ArrayList r02 = this.f13491m;
        if (r02.size() > 0) goto L5;
        return false;
    L5:
        if (((C1385e) r02.get(0)).f13477a.f13680D.isShowing() == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // n.y
    public final void d() {
        Iterator r02 = this.f13491m.iterator();
    L4:
        if (r02.hasNext() == false) goto L10;
        ListAdapter r12 = ((C1385e) r02.next()).f13477a.f13683c.getAdapter();
        if ((r12 instanceof HeaderViewListAdapter) == false) goto L9;
        r12 = ((HeaderViewListAdapter) r12).getWrappedAdapter();
    L9:
        ((i) r12).notifyDataSetChanged();
        goto L4
    }

    @Override // n.C
    public final void dismiss() {
        ArrayList r02 = this.f13491m;
        int r12 = r02.size();
        if (r12 <= 0) goto L10;
        C1385e[] r03 = (C1385e[]) r02.toArray(new C1385e[r12]);
        int r13 = r12 - 1;
    L5:
        if (r13 < 0) goto L14;
        C1385e r22 = r03[r13];
        if (r22.f13477a.f13680D.isShowing() == false) goto L9;
        r22.f13477a.dismiss();
    L9:
        r13 = r13 - 1;
        goto L5
    L14:
        return;
    }

    @Override // n.C
    public final C1475v0 e() {
        ArrayList r02 = this.f13491m;
        if (r02.isEmpty() == false) goto L6;
        return null;
    L6:
        return ((C1385e) r02.get(r02.size() - 1)).f13477a.f13683c;
    }

    @Override // n.y
    public final boolean h(E r52) {
        Iterator r02 = this.f13491m.iterator();
    L4:
        if (r02.hasNext() == false) goto L10;
        C1385e r12 = (C1385e) r02.next();
        if (r52 != r12.f13478b) goto L4;
        r12.f13477a.f13683c.requestFocus();
        return true;
    L10:
        if (r52.hasVisibleItems() == false) goto L15;
        l(r52);
        x r03 = this.f13481B;
        if (r03 == null) goto L14;
        r03.i(r52);
    L14:
        return true;
    L15:
        return false;
    }

    @Override // n.y
    public final boolean i() {
        return false;
    }

    @Override // n.y
    public final void j(x r12) {
        this.f13481B = r12;
    }

    @Override // n.t
    public final void l(l r22) {
        r22.b(this, this.f13485b);
        if (c() == false) goto L5;
        v(r22);
        return;
    L5:
        this.f13490l.add(r22);
    }

    @Override // n.t
    public final void n(View r32) {
        if (this.f13497s == r32) goto L6;
        this.f13497s = r32;
        int r02 = this.f13495q;
        WeakHashMap r12 = N.f15274a;
        this.f13496r = Gravity.getAbsoluteGravity(r02, r32.getLayoutDirection());
        return;
    }

    @Override // n.t
    public final void o(boolean r12) {
        this.f13504z = r12;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ArrayList r02 = this.f13491m;
        int r12 = r02.size();
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L8;
        C1385e r42 = (C1385e) r02.get(r32);
        if (r42.f13477a.f13680D.isShowing() == false) goto L9;
        r32 = r32 + 1;
    L9:
        if (r42 == null) goto L14;
        r42.f13478b.c(false);
        return;
    L14:
        return;
    L8:
        r42 = null;
        goto L9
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
    public final void p(int r32) {
        if (this.f13495q == r32) goto L6;
        this.f13495q = r32;
        View r02 = this.f13497s;
        WeakHashMap r12 = N.f15274a;
        this.f13496r = Gravity.getAbsoluteGravity(r32, r02.getLayoutDirection());
        return;
    }

    @Override // n.t
    public final void q(int r22) {
        this.f13500v = true;
        this.f13502x = r22;
    }

    @Override // n.t
    public final void r(PopupWindow.OnDismissListener r12) {
        this.f13483D = (u) r12;
    }

    @Override // n.t
    public final void s(boolean r12) {
        this.f13480A = r12;
    }

    @Override // n.t
    public final void t(int r22) {
        this.f13501w = true;
        this.f13503y = r22;
    }

    public final void v(l r19) {
        Context r32 = this.f13485b;
        LayoutInflater r42 = LayoutInflater.from(r32);
        i r52 = new i(r19, r42, this.f13488e, R.layout.abc_cascading_menu_item_layout);
        if (c() == true) goto L8;
        if (this.f13504z == false) goto L8;
        r52.f13515c = true;
    L10:
        int r6 = t.m(r52, r32, this.f13486c);
        N0 r8 = new N0(r32, null, this.f13487d);
        C1480y r33 = r8.f13680D;
        r8.f13721H = this.f13494p;
        r8.f13696u = this;
        r33.setOnDismissListener(this);
        r8.f13695t = this.f13497s;
        r8.f13692q = this.f13496r;
        r8.f13679C = true;
        r33.setFocusable(true);
        r33.setInputMethodMode(2);
        r8.o(r52);
        r8.q(r6);
        r8.f13692q = this.f13496r;
        ArrayList r53 = this.f13491m;
        if (r53.size() <= 0) goto L42;
        C1385e r11 = (C1385e) r53.get(r53.size() - 1);
        l r12 = r11.f13478b;
        int r13 = r12.f13525f.size();
        int r14 = 0;
    L13:
        if (r14 >= r13) goto L20;
        MenuItem r15 = r12.getItem(r14);
        if (r15.hasSubMenu() == false) goto L19;
        if (r19 != r15.getSubMenu()) goto L19;
    L21:
        if (r15 != null) goto L23;
        View r22 = null;
    L43:
        if (r22 == null) goto L83;
        if (Build.VERSION.SDK_INT > 28) goto L51;
        Method r9 = N0.f13720I;
        if (r9 == null) goto L52;
        r9.invoke(r33, new Object[]{Boolean.FALSE});     // Catch: Exception -> L50
    L50:
        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
    L52:
        J0.a(r33, null);
        C1475v0 r34 = ((C1385e) r53.get(r53.size() - 1)).f13477a.f13683c;
        int[] r10 = new int[2];
        r34.getLocationOnScreen(r10);
        Rect r92 = new Rect();
        this.f13498t.getWindowVisibleDisplayFrame(r92);
        if (this.f13499u != 1) goto L59;
        if (((r34.getWidth() + r10[0]) + r6) <= r92.right) goto L57;
        int r35 = 0;
    L62:
        if (r35 != 1) goto L64;
        boolean r132 = true;
    L65:
        this.f13499u = r35;
        if (Build.VERSION.SDK_INT < 26) goto L68;
        r8.f13695t = r22;
        int r36 = 0;
        int r122 = 0;
    L74:
        if ((this.f13496r & 5) != 5) goto L78;
        if (r132 == false) goto L77;
        int r123 = r122 + r6;
    L81:
        r8.f13686f = r123;
        r8.f13691p = true;
        r8.f13690o = true;
        r8.i(r36);
    L93:
        r53.add(new C1385e(r8, r19, this.f13499u));
        r8.a();
        C1475v0 r23 = r8.f13683c;
        r23.setOnKeyListener(this);
        if (r11 == null) goto L96;
        return;
    L96:
        if (this.f13480A == true) goto L98;
        return;
    L98:
        if (r19.f13530m == null) goto L111;
        FrameLayout r37 = (FrameLayout) r42.inflate(R.layout.abc_popup_menu_header_item_layout, r23, false);
        TextView r43 = (TextView) r37.findViewById(android.R.id.title);
        r37.setEnabled(false);
        r43.setText(r19.f13530m);
        r23.addHeaderView(r37, null, false);
        r8.a();
        return;
    L111:
        return;
    L77:
        r123 = r122 - r22.getWidth();
        goto L81
    L78:
        if (r132 == false) goto L80;
        r123 = r122 + r22.getWidth();
        goto L81
    L80:
        r123 = r122 - r6;
        goto L81
    L68:
        int[] r93 = new int[2];
        this.f13497s.getLocationOnScreen(r93);
        int[] r38 = new int[2];
        r22.getLocationOnScreen(r38);
        if ((this.f13496r & 7) != 5) goto L71;
        char r124 = 0;
        r93[0] = this.f13497s.getWidth() + r93[0];
        r38[0] = r22.getWidth() + r38[0];
    L72:
        r122 = r38[r124] - r93[r124];
        r36 = r38[1] - r93[1];
        goto L74
    L71:
        r124 = 0;
        goto L72
    L64:
        r132 = false;
    L57:
        r35 = 1;
        goto L62
    L59:
        if ((r10[0] - r6) < 0) goto L57;
        r35 = 0;
        goto L62
    L51:
        K0.a(r33, false);
        goto L52
    L83:
        if (this.f13500v == false) goto L86;
        r8.f13686f = this.f13502x;
    L86:
        if (this.f13501w == false) goto L88;
        r8.i(this.f13503y);
    L88:
        Rect r24 = this.f13582a;
        if (r24 == null) goto L91;
        Rect r94 = new Rect(r24);
    L92:
        r8.f13678B = r94;
        goto L93
    L91:
        r94 = null;
        goto L92
    L23:
        C1475v0 r95 = r11.f13477a.f13683c;
        ListAdapter r125 = r95.getAdapter();
        if ((r125 instanceof HeaderViewListAdapter) == false) goto L26;
        HeaderViewListAdapter r126 = (HeaderViewListAdapter) r125;
        int r133 = r126.getHeadersCount();
        i r127 = (i) r126.getWrappedAdapter();
    L27:
        int r142 = r127.getCount();
        int r102 = 0;
    L28:
        if (r102 >= r142) goto L33;
        if (r15 == r127.b(r102)) goto L31;
        r102 = r102 + 1;
        goto L28
    L31:
        int r25 = -1;
    L34:
        if (r102 != r25) goto L36;
    L35:
        r22 = null;
        goto L43
    L36:
        int r103 = (r102 + r133) - r95.getFirstVisiblePosition();
        if (r103 < 0) goto L35;
        if (r103 >= r95.getChildCount()) goto L35;
        r22 = r95.getChildAt(r103);
        goto L43
    L33:
        r25 = -1;
        r102 = -1;
        goto L34
    L26:
        r127 = (i) r125;
        r133 = 0;
    L19:
        r14 = r14 + 1;
        goto L13
    L20:
        r15 = null;
        goto L21
    L42:
        r22 = null;
        r11 = null;
    L8:
        if (c() == false) goto L10;
        r52.f13515c = t.u(r19);
        goto L10
    }
}
