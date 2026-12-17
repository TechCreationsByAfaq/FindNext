package i;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import c5.p0;
import h.AbstractC1133a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import o.InterfaceC1436c;
import o.InterfaceC1461o0;
import o.r1;
import r1.AbstractC1641B;
import r1.D;
import r1.N;
import r1.V;

/* renamed from: i.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1151A extends K2.h implements InterfaceC1436c {

    /* renamed from: D, reason: collision with root package name */
    public static final AccelerateInterpolator f12300D = null;

    /* renamed from: E, reason: collision with root package name */
    public static final DecelerateInterpolator f12301E = null;

    /* renamed from: A, reason: collision with root package name */
    public final C1176y f12302A;

    /* renamed from: B, reason: collision with root package name */
    public final C1176y f12303B;

    /* renamed from: C, reason: collision with root package name */
    public final L3.c f12304C;
    public Context g;

    /* renamed from: h, reason: collision with root package name */
    public Context f12305h;

    /* renamed from: i, reason: collision with root package name */
    public ActionBarOverlayLayout f12306i;
    public ActionBarContainer j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC1461o0 f12307k;

    /* renamed from: l, reason: collision with root package name */
    public ActionBarContextView f12308l;

    /* renamed from: m, reason: collision with root package name */
    public final View f12309m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f12310n;

    /* renamed from: o, reason: collision with root package name */
    public C1177z f12311o;

    /* renamed from: p, reason: collision with root package name */
    public C1177z f12312p;

    /* renamed from: q, reason: collision with root package name */
    public p0 f12313q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f12314r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f12315s;

    /* renamed from: t, reason: collision with root package name */
    public int f12316t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f12317u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f12318v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f12319w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f12320x;

    /* renamed from: y, reason: collision with root package name */
    public m.j f12321y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f12322z;

    static {
        f12300D = new AccelerateInterpolator();
        f12301E = new DecelerateInterpolator();
    }

    public C1151A(Activity r32, boolean r42) {
        new ArrayList();
        this.f12315s = new ArrayList();
        this.f12316t = 0;
        this.f12317u = true;
        this.f12320x = true;
        this.f12302A = new C1176y(this, 0);
        this.f12303B = new C1176y(this, 1);
        this.f12304C = new L3.c(this, 20);
        View r33 = r32.getWindow().getDecorView();
        Z(r33);
        if (r42 == true) goto L6;
        this.f12309m = r33.findViewById(R.id.content);
        return;
    }

    public final void Y(boolean r10) {
        if (r10 == false) goto L11;
        if (this.f12319w == true) goto L16;
        this.f12319w = true;
        ActionBarOverlayLayout r22 = this.f12306i;
        if (r22 == null) goto L9;
        r22.setShowingForActionMode(true);
    L9:
        b0(false);
    L16:
        ActionBarContainer r12 = this.j;
        WeakHashMap r23 = N.f15274a;
        if (r12.isLaidOut() == true) goto L19;
        if (r10 == false) goto L32;
        ((r1) this.f12307k).f13903a.setVisibility(4);
        this.f12308l.setVisibility(0);
        return;
    L32:
        ((r1) this.f12307k).f13903a.setVisibility(0);
        this.f12308l.setVisibility(8);
        return;
    L19:
        if (r10 == false) goto L21;
        r1 r102 = (r1) this.f12307k;
        V r13 = N.a(r102.f13903a);
        r13.a(0.0f);
        r13.c(100);
        r13.d(new m.i(r102, 4));
        V r103 = this.f12308l.i(0, 200);
    L22:
        m.j r02 = new m.j();
        ArrayList r24 = r02.f13314a;
        r24.add(r13);
        View r14 = (View) r13.f15281a.get();
        if (r14 == null) goto L25;
        long r32 = r14.animate().getDuration();
    L26:
        View r15 = (View) r103.f15281a.get();
        if (r15 == null) goto L29;
        r15.animate().setStartDelay(r32);
    L29:
        r24.add(r103);
        r02.b();
        return;
    L25:
        r32 = 0;
        goto L26
    L21:
        r1 r104 = (r1) this.f12307k;
        V r16 = N.a(r104.f13903a);
        r16.a(1.0f);
        r16.c(200);
        r16.d(new m.i(r104, 0));
        r13 = this.f12308l.i(8, 100);
        r103 = r16;
        goto L22
    L11:
        if (this.f12319w == false) goto L16;
        this.f12319w = false;
        ActionBarOverlayLayout r17 = this.f12306i;
        if (r17 == null) goto L15;
        r17.setShowingForActionMode(false);
    L15:
        b0(false);
        goto L16
    }

    public final void Z(View r7) {
        ActionBarOverlayLayout r02 = (ActionBarOverlayLayout) r7.findViewById(com.neartrack.familygps.R.id.decor_content_parent);
        this.f12306i = r02;
        if (r02 == null) goto L5;
        r02.setActionBarVisibilityCallback(this);
    L5:
        KeyEvent.Callback r03 = r7.findViewById(com.neartrack.familygps.R.id.action_bar);
        if ((r03 instanceof InterfaceC1461o0) == false) goto L9;
        InterfaceC1461o0 r04 = (InterfaceC1461o0) r03;
    L11:
        this.f12307k = r04;
        this.f12308l = (ActionBarContextView) r7.findViewById(com.neartrack.familygps.R.id.action_context_bar);
        ActionBarContainer r72 = (ActionBarContainer) r7.findViewById(com.neartrack.familygps.R.id.action_bar_container);
        this.j = r72;
        InterfaceC1461o0 r05 = this.f12307k;
        if (r05 == null) goto L39;
        if (this.f12308l == null) goto L39;
        if (r72 == null) goto L39;
        Context r73 = ((r1) r05).f13903a.getContext();
        this.g = r73;
        if ((((r1) this.f12307k).f13904b & 4) == 0) goto L19;
        boolean r06 = true;
    L20:
        if (r06 == false) goto L22;
        this.f12310n = true;
    L22:
        int r32 = r73.getApplicationInfo().targetSdkVersion;
        this.f12307k.getClass();
        if (r73.getResources().getBoolean(com.neartrack.familygps.R.bool.abc_action_bar_embed_tabs) == true) goto L25;
        ((r1) this.f12307k).getClass();
        this.j.setTabContainer(null);
    L26:
        this.f12307k.getClass();
        ((r1) this.f12307k).f13903a.setCollapsible(false);
        this.f12306i.setHasNonEmbeddedTabs(false);
        TypedArray r74 = this.g.obtainStyledAttributes(null, AbstractC1133a.f12205a, com.neartrack.familygps.R.attr.actionBarStyle, 0);
        if (r74.getBoolean(14, false) == false) goto L33;
        ActionBarOverlayLayout r07 = this.f12306i;
        if (r07.f8795m == false) goto L32;
        this.f12322z = true;
        r07.setHideOnContentScrollEnabled(true);
        goto L33
    L32:
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    L33:
        int r08 = r74.getDimensionPixelSize(12, 0);
        if (r08 == 0) goto L36;
        ActionBarContainer r12 = this.j;
        WeakHashMap r22 = N.f15274a;
        D.s(r12, r08);
    L36:
        r74.recycle();
        return;
    L25:
        this.j.setTabContainer(null);
        ((r1) this.f12307k).getClass();
        goto L26
    L19:
        r06 = false;
    L39:
        throw new IllegalStateException(C1151A.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    L9:
        if ((r03 instanceof Toolbar) == false) goto L41;
        r04 = ((Toolbar) r03).getWrapper();
        goto L11
    L41:
        if (r03 == null) goto L43;
        String r09 = r03.getClass().getSimpleName();
    L45:
        throw new IllegalStateException("Can't make a decor toolbar out of ".concat(r09));
    L43:
        r09 = "null";
        goto L45
    }

    public final void a0(boolean r52) {
        if (this.f12310n == false) goto L5;
        return;
    L5:
        if (r52 == false) goto L7;
        int r53 = 4;
    L8:
        r1 r12 = (r1) this.f12307k;
        int r22 = r12.f13904b;
        this.f12310n = true;
        r12.a((r53 & 4) | (r22 & (-5)));
        return;
    L7:
        r53 = 0;
        goto L8
    }

    public final void b0(boolean r12) {
        boolean r02 = this.f12318v;
        if (this.f12319w == false) goto L5;
    L4:
        boolean r03 = true;
    L7:
        View r13 = this.f12309m;
        D4.b r6 = null;
        L3.c r8 = this.f12304C;
        if (r03 == false) goto L51;
        if (this.f12320x == true) goto L85;
        this.f12320x = true;
        m.j r04 = this.f12321y;
        if (r04 == null) goto L14;
        r04.a();
    L14:
        this.j.setVisibility(0);
        int r05 = this.f12316t;
        C1176y r9 = this.f12303B;
        if (r05 != 0) goto L42;
        if (r12 == false) goto L42;
        this.j.setTranslationY(0.0f);
        float r06 = -this.j.getHeight();
        if (r12 == false) goto L20;
        this.j.getLocationInWindow(new int[]{0, 0});
        r06 = r06 - r12[1];
    L20:
        this.j.setTranslationY(r06);
        m.j r122 = new m.j();
        V r22 = N.a(this.j);
        r22.e(0.0f);
        View r32 = (View) r22.f15281a.get();
        if (r32 == null) goto L25;
        if (r8 == null) goto L24;
        r6 = new D4.b(r8, r32);
    L24:
        r32.animate().setUpdateListener(r6);
    L25:
        boolean r33 = r122.f13318e;
        ArrayList r62 = r122.f13314a;
        if (r33 == true) goto L29;
        r62.add(r22);
    L29:
        if (this.f12317u == false) goto L34;
        if (r13 == null) goto L34;
        r13.setTranslationY(r06);
        V r07 = N.a(r13);
        r07.e(0.0f);
        if (r122.f13318e == true) goto L34;
        r62.add(r07);
    L34:
        DecelerateInterpolator r08 = f12301E;
        boolean r14 = r122.f13318e;
        if (r14 == true) goto L37;
        r122.f13316c = r08;
    L37:
        if (r14 == true) goto L39;
        r122.f13315b = 250;
    L39:
        if (r14 == true) goto L41;
        r122.f13317d = r9;
    L41:
        this.f12321y = r122;
        r122.b();
    L47:
        ActionBarOverlayLayout r123 = this.f12306i;
        if (r123 == null) goto L86;
        WeakHashMap r09 = N.f15274a;
        AbstractC1641B.c(r123);
        return;
    L86:
        return;
    L42:
        this.j.setAlpha(1.0f);
        this.j.setTranslationY(0.0f);
        if (this.f12317u == false) goto L46;
        if (r13 == null) goto L46;
        r13.setTranslationY(0.0f);
    L46:
        r9.a();
        goto L47
    L85:
        return;
    L51:
        if (this.f12320x == false) goto L88;
        this.f12320x = false;
        m.j r010 = this.f12321y;
        if (r010 == null) goto L55;
        r010.a();
    L55:
        int r011 = this.f12316t;
        C1176y r92 = this.f12302A;
        if (r011 != 0) goto L83;
        if (r12 == false) goto L83;
        this.j.setAlpha(1.0f);
        this.j.setTransitioning(true);
        m.j r012 = new m.j();
        float r7 = -this.j.getHeight();
        if (r12 == false) goto L61;
        this.j.getLocationInWindow(new int[]{0, 0});
        r7 = r7 - r12[1];
    L61:
        V r124 = N.a(this.j);
        r124.e(r7);
        View r23 = (View) r124.f15281a.get();
        if (r23 == null) goto L66;
        if (r8 == null) goto L65;
        r6 = new D4.b(r8, r23);
    L65:
        r23.animate().setUpdateListener(r6);
    L66:
        boolean r24 = r012.f13318e;
        ArrayList r34 = r012.f13314a;
        if (r24 == true) goto L70;
        r34.add(r124);
    L70:
        if (this.f12317u == false) goto L75;
        if (r13 == null) goto L75;
        V r125 = N.a(r13);
        r125.e(r7);
        if (r012.f13318e == true) goto L75;
        r34.add(r125);
    L75:
        AccelerateInterpolator r126 = f12300D;
        boolean r15 = r012.f13318e;
        if (r15 == true) goto L78;
        r012.f13316c = r126;
    L78:
        if (r15 == true) goto L80;
        r012.f13315b = 250;
    L80:
        if (r15 == true) goto L82;
        r012.f13317d = r92;
    L82:
        this.f12321y = r012;
        r012.b();
        return;
    L83:
        r92.a();
        return;
    L88:
        return;
    L5:
        if (r02 == false) goto L4;
        r03 = false;
        goto L7
    }

    public C1151A(Dialog r32) {
        new ArrayList();
        this.f12315s = new ArrayList();
        this.f12316t = 0;
        this.f12317u = true;
        this.f12320x = true;
        this.f12302A = new C1176y(this, 0);
        this.f12303B = new C1176y(this, 1);
        this.f12304C = new L3.c(this, 20);
        Z(r32.getWindow().getDecorView());
    }
}
