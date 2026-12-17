package i;

import B.O;
import E0.AbstractC0172b;
import a.AbstractC0552a;
import android.R;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import d4.AbstractC0984a;
import h.AbstractC1133a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import o.C1407A;
import o.C1408B;
import o.C1410D;
import o.C1423Q;
import o.C1439d0;
import o.C1440e;
import o.C1448i;
import o.C1455l0;
import o.C1456m;
import o.C1460o;
import o.C1462p;
import o.C1464q;
import o.C1466r;
import o.C1470t;
import o.C1474v;
import o.C1476w;
import o.C1478x;
import o.InterfaceC1459n0;
import o.InterfaceC1461o0;
import o.m1;
import o.r1;
import o.w1;
import o.y1;
import r.C1590H;
import r1.C1667z;
import r1.D;
import r1.InterfaceC1654l;
import r1.N;
import r1.V;

/* renamed from: i.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C1170s extends AbstractC1158g implements n.j, LayoutInflater.Factory2 {

    /* renamed from: f0, reason: collision with root package name */
    public static final C1590H f12403f0 = null;

    /* renamed from: g0, reason: collision with root package name */
    public static final int[] f12404g0 = null;

    /* renamed from: h0, reason: collision with root package name */
    public static final boolean f12405h0 = false;

    /* renamed from: A, reason: collision with root package name */
    public View f12406A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f12407B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f12408C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f12409D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f12410E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f12411F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f12412G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f12413H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f12414I;

    /* renamed from: J, reason: collision with root package name */
    public C1169r[] f12415J;

    /* renamed from: K, reason: collision with root package name */
    public C1169r f12416K;
    public boolean L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12417O;

    /* renamed from: P, reason: collision with root package name */
    public Configuration f12418P;

    /* renamed from: Q, reason: collision with root package name */
    public final int f12419Q;

    /* renamed from: R, reason: collision with root package name */
    public int f12420R;

    /* renamed from: S, reason: collision with root package name */
    public int f12421S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f12422T;

    /* renamed from: U, reason: collision with root package name */
    public C1166o f12423U;

    /* renamed from: V, reason: collision with root package name */
    public C1166o f12424V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f12425W;

    /* renamed from: X, reason: collision with root package name */
    public int f12426X;

    /* renamed from: Y, reason: collision with root package name */
    public final RunnableC1159h f12427Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f12428Z;

    /* renamed from: a0, reason: collision with root package name */
    public Rect f12429a0;

    /* renamed from: b0, reason: collision with root package name */
    public Rect f12430b0;

    /* renamed from: c0, reason: collision with root package name */
    public C1173v f12431c0;

    /* renamed from: d, reason: collision with root package name */
    public final Dialog f12432d;

    /* renamed from: d0, reason: collision with root package name */
    public OnBackInvokedDispatcher f12433d0;

    /* renamed from: e, reason: collision with root package name */
    public final Context f12434e;

    /* renamed from: e0, reason: collision with root package name */
    public OnBackInvokedCallback f12435e0;

    /* renamed from: f, reason: collision with root package name */
    public Window f12436f;

    /* renamed from: l, reason: collision with root package name */
    public WindowCallbackC1165n f12437l;

    /* renamed from: m, reason: collision with root package name */
    public C1151A f12438m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f12439n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC1459n0 f12440o;

    /* renamed from: p, reason: collision with root package name */
    public C2.f f12441p;

    /* renamed from: q, reason: collision with root package name */
    public x2.i f12442q;

    /* renamed from: r, reason: collision with root package name */
    public m.a f12443r;

    /* renamed from: s, reason: collision with root package name */
    public ActionBarContextView f12444s;

    /* renamed from: t, reason: collision with root package name */
    public PopupWindow f12445t;

    /* renamed from: u, reason: collision with root package name */
    public RunnableC1159h f12446u;

    /* renamed from: v, reason: collision with root package name */
    public V f12447v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f12448w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f12449x;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f12450y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f12451z;

    static {
        f12403f0 = new C1590H(0);
        f12404g0 = new int[]{R.attr.windowBackground};
        f12405h0 = !"robolectric".equals(Build.FINGERPRINT);
    }

    public LayoutInflaterFactory2C1170s(DialogInterfaceC1157f r52, DialogInterfaceC1157f r6) {
        Context r62 = r52.getContext();
        Window r02 = r52.getWindow();
        this.f12447v = null;
        this.f12448w = true;
        this.f12419Q = -100;
        this.f12427Y = new RunnableC1159h(this, 0);
        this.f12434e = r62;
        this.f12432d = r52;
    L3:
        if (r62 == null) goto L8;
        if ((r62 instanceof ContextWrapper) == false) goto L8;
        r62 = ((ContextWrapper) r62).getBaseContext();
    L8:
        if (this.f12419Q != (-100)) goto L12;
        C1590H r53 = f12403f0;
        Integer r63 = (Integer) r53.get(this.f12432d.getClass().getName());
        if (r63 == null) goto L12;
        this.f12419Q = r63.intValue();
        r53.remove(this.f12432d.getClass().getName());
    L12:
        if (r02 == null) goto L14;
        e(r02);
    L14:
        C1466r.c();
    }

    @Override // i.AbstractC1158g
    public final void a() {
        this.M = true;
        d(false);
        l();
        this.f12418P = new Configuration(this.f12434e.getResources().getConfiguration());
        this.N = true;
    }

    @Override // i.AbstractC1158g
    public final boolean c(int r6) {
        if (r6 != 8) goto L6;
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
        r6 = 108;
    L9:
        if (this.f12413H == false) goto L13;
        if (r6 != 108) goto L13;
        return false;
    L13:
        if (this.f12409D == false) goto L16;
        if (r6 != 1) goto L16;
        this.f12409D = false;
    L16:
        if (r6 != 1) goto L18;
        x();
        this.f12413H = true;
        return true;
    L18:
        if (r6 != 2) goto L20;
        x();
        this.f12407B = true;
        return true;
    L20:
        if (r6 != 5) goto L22;
        x();
        this.f12408C = true;
        return true;
    L22:
        if (r6 == 10) goto L31;
        if (r6 == 108) goto L29;
        if (r6 != 109) goto L26;
        x();
        this.f12410E = true;
        return true;
    L26:
        return this.f12436f.requestFeature(r6);
    L29:
        x();
        this.f12409D = true;
        return true;
    L31:
        x();
        this.f12411F = true;
        return true;
    L6:
        if (r6 != 9) goto L9;
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        r6 = 109;
        goto L9
    }

    public final boolean d(boolean r12) {
        boolean r13 = false;
        if (this.f12417O == true) goto L121;
        int r02 = this.f12419Q;
        if (r02 != (-100)) goto L9;
        r02 = AbstractC1158g.f12373a;
    L9:
        Context r6 = this.f12434e;
        int r7 = -1;
        if (r02 == (-100)) goto L27;
        if (r02 == (-1)) goto L26;
        if (r02 == 0) goto L23;
        if (r02 == 1) goto L26;
        if (r02 == 2) goto L26;
        if (r02 != 3) goto L21;
        if (this.f12424V != null) goto L19;
        this.f12424V = new C1166o(this, r6);
    L19:
        r7 = this.f12424V.f();
        goto L27
    L21:
        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
    L23:
        if (((UiModeManager) r6.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) goto L27;
        r7 = n(r6).f();
    L26:
        r7 = r02;
    L27:
        if (r7 == 1) goto L31;
        if (r7 == 2) goto L30;
        int r22 = r6.getApplicationContext().getResources().getConfiguration().uiMode & 48;
    L32:
        Configuration r42 = new Configuration();
        r42.fontScale = 0.0f;
        r42.uiMode = r22 | (r42.uiMode & (-49));
        this.f12422T = true;
        int r72 = this.f12421S;
        Configuration r8 = this.f12418P;
        if (r8 != null) goto L35;
        r8 = r6.getResources().getConfiguration();
    L35:
        int r9 = r8.uiMode & 48;
        int r43 = r42.uiMode & 48;
        int r10 = Build.VERSION.SDK_INT;
        if (r10 < 24) goto L38;
        AbstractC1163l.b(r8);
    L39:
        if (r9 == r43) goto L41;
        int r82 = 512;
    L43:
        if (((~r72) & r82) == 0) goto L50;
        if (r12 == false) goto L50;
        if (this.M == false) goto L50;
        if (f12405h0 == true) goto L50;
        boolean r122 = this.N;
    L50:
        if (r82 == 0) goto L108;
        Resources r123 = r6.getResources();
        Configuration r14 = new Configuration(r123.getConfiguration());
        r14.uiMode = r43 | (r123.getConfiguration().uiMode & (-49));
        Object r44 = null;
        r123.updateConfiguration(r14, null);
        if (r10 >= 26) goto L104;
        if (r10 >= 28) goto L104;
        if (r10 < 24) goto L89;
        if (AbstractC0552a.f7642v == false) goto L132;
    L64:
        Field r23 = AbstractC0552a.f7641u;
        if (r23 == null) goto L104;
        Object r124 = r23.get(r123);     // Catch: IllegalAccessException -> L69
    L71:
        if (r124 == null) goto L104;
        if (AbstractC0552a.f7636p == false) goto L128;
    L80:
        Field r15 = AbstractC0552a.f7635o;
        if (r15 != null) goto L122;
    L86:
        if (r44 == null) goto L104;
        AbstractC0552a.F(r44);
        goto L104
    L122:
        r44 = r15.get(r124);     // Catch: IllegalAccessException -> L84
    L84:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e);
        goto L86
    L128:
        Field r16 = r124.getClass().getDeclaredField("mDrawableCache");     // Catch: NoSuchFieldException -> L77
        AbstractC0552a.f7635o = r16;     // Catch: NoSuchFieldException -> L77
        r16.setAccessible(true);     // Catch: NoSuchFieldException -> L77
    L79:
        AbstractC0552a.f7636p = true;
    L77:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e);
    L69:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e);
        r124 = null;
        goto L71
    L132:
        Field r24 = Resources.class.getDeclaredField("mResourcesImpl");     // Catch: NoSuchFieldException -> L61
        AbstractC0552a.f7641u = r24;     // Catch: NoSuchFieldException -> L61
        r24.setAccessible(true);     // Catch: NoSuchFieldException -> L61
    L63:
        AbstractC0552a.f7642v = true;
    L61:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
        goto L63
    L89:
        if (AbstractC0552a.f7636p == false) goto L126;
    L95:
        Field r17 = AbstractC0552a.f7635o;
        if (r17 != null) goto L130;
    L101:
        if (r44 == null) goto L104;
        AbstractC0552a.F(r44);
        goto L104
    L130:
        r44 = r17.get(r123);     // Catch: IllegalAccessException -> L99
    L99:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e);
        goto L101
    L126:
        Field r18 = Resources.class.getDeclaredField("mDrawableCache");     // Catch: NoSuchFieldException -> L92
        AbstractC0552a.f7635o = r18;     // Catch: NoSuchFieldException -> L92
        r18.setAccessible(true);     // Catch: NoSuchFieldException -> L92
    L94:
        AbstractC0552a.f7636p = true;
    L92:
        e = move-exception;
        Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
    L104:
        int r125 = this.f12420R;
        if (r125 == 0) goto L107;
        r6.setTheme(r125);
        r6.getTheme().applyStyle(this.f12420R, true);
    L107:
        r13 = true;
    L108:
        if (r02 != 0) goto L110;
        n(r6).l();
    L113:
        if (r02 == 3) goto L115;
        C1166o r126 = this.f12424V;
        if (r126 == null) goto L121;
        r126.c();
        goto L121
    L115:
        if (this.f12424V != null) goto L117;
        this.f12424V = new C1166o(this, r6);
    L117:
        this.f12424V.l();
        goto L121
    L110:
        C1166o r127 = this.f12423U;
        if (r127 == null) goto L113;
        r127.c();
        goto L113
    L41:
        r82 = 0;
        goto L43
    L38:
        n1.i.b(AbstractC1161j.a(r8.locale));
        goto L39
    L30:
        r22 = 32;
        goto L32
    L31:
        r22 = 16;
    L121:
        return r13;
    }

    public final void e(Window r8) {
        if (this.f12436f != null) goto L34;
        Window.Callback r02 = r8.getCallback();
        if ((r02 instanceof WindowCallbackC1165n) == true) goto L32;
        WindowCallbackC1165n r12 = new WindowCallbackC1165n(this, r02);
        this.f12437l = r12;
        r8.setCallback(r12);
        int[] r03 = f12404g0;
        Context r13 = this.f12434e;
        TypedArray r04 = r13.obtainStyledAttributes(null, r03);
        if (r04.hasValue(0) == false) goto L18;
        int r32 = r04.getResourceId(0, 0);
        if (r32 == 0) goto L18;
        C1466r r42 = C1466r.a();
        monitor-enter(r42);
        Drawable r14 = r42.f13898a.g(r13, r32, true);     // Catch: Throwable -> L15
        monitor-exit(r42);
    L19:
        if (r14 == null) goto L21;
        r8.setBackgroundDrawable(r14);
    L21:
        r04.recycle();
        this.f12436f = r8;
        if (Build.VERSION.SDK_INT < 33) goto L37;
        OnBackInvokedDispatcher r82 = this.f12433d0;
        if (r82 != null) goto L38;
        if (r82 == null) goto L29;
        OnBackInvokedCallback r05 = this.f12435e0;
        if (r05 == null) goto L29;
        AbstractC1164m.c(r82, r05);
        this.f12435e0 = null;
    L29:
        this.f12433d0 = null;
        y();
        return;
    L38:
        return;
    L37:
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        r14 = null;
        goto L19
    L32:
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    L34:
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public final void f(int r42, C1169r r52, n.l r6) {
        if (r6 != null) goto L10;
        if (r52 != null) goto L8;
        if (r42 < 0) goto L8;
        C1169r[] r02 = this.f12415J;
        if (r42 >= r02.length) goto L8;
        r52 = r02[r42];
    L8:
        if (r52 == null) goto L10;
        r6 = r52.f12395h;
    L10:
        if (r52 == null) goto L15;
        if (r52.f12399m == true) goto L15;
        return;
    L15:
        if (this.f12417O == true) goto L22;
        WindowCallbackC1165n r53 = this.f12437l;
        Window.Callback r03 = this.f12436f.getCallback();
        r53.getClass();
        r53.f12382d = true;     // Catch: Throwable -> L19
        r03.onPanelClosed(r42, r6);     // Catch: Throwable -> L19
        r53.f12382d = false;
        return;
    L19:
        th = move-exception;
        r53.f12382d = false;
        throw th;
    }

    public final void g(n.l r32) {
        if (this.f12414I == false) goto L5;
        return;
    L5:
        this.f12414I = true;
        ActionBarOverlayLayout r02 = (ActionBarOverlayLayout) this.f12440o;
        r02.k();
        ActionMenuView r03 = ((r1) r02.f8792e).f13903a.f8893a;
        if (r03 == null) goto L14;
        C1448i r04 = r03.f8818y;
        if (r04 == null) goto L14;
        r04.c();
        C1440e r05 = r04.f13839y;
        if (r05 == null) goto L14;
        if (r05.b() == false) goto L14;
        r05.f13591i.dismiss();
    L14:
        Window.Callback r06 = this.f12436f.getCallback();
        if (r06 != null) goto L17;
    L19:
        this.f12414I = false;
        return;
    L17:
        if (this.f12417O == true) goto L19;
        r06.onPanelClosed(108, r32);
        goto L19
    }

    public final void h(C1169r r42, boolean r52) {
        if (r52 == true) goto L4;
    L15:
        WindowManager r02 = (WindowManager) this.f12434e.getSystemService("window");
        if (r02 != null) goto L18;
    L24:
        r42.f12397k = false;
        r42.f12398l = false;
        r42.f12399m = false;
        r42.f12394f = null;
        r42.f12400n = true;
        if (this.f12416K != r42) goto L28;
        this.f12416K = null;
    L28:
        if (r42.f12389a != 0) goto L31;
        y();
        return;
    L31:
        return;
    L18:
        if (r42.f12399m == false) goto L24;
        C1168q r22 = r42.f12393e;
        if (r22 == null) goto L24;
        r02.removeView(r22);
        if (r52 == false) goto L24;
        f(r42.f12389a, r42, null);
        goto L24
    L4:
        if (r42.f12389a != 0) goto L15;
        InterfaceC1459n0 r03 = this.f12440o;
        if (r03 == null) goto L15;
        ActionBarOverlayLayout r04 = (ActionBarOverlayLayout) r03;
        r04.k();
        ActionMenuView r05 = ((r1) r04.f8792e).f13903a.f8893a;
        if (r05 == null) goto L15;
        C1448i r06 = r05.f8818y;
        if (r06 == null) goto L15;
        if (r06.e() == false) goto L15;
        g(r42.f12395h);
    }

    public final boolean i(KeyEvent r7) {
        Dialog r02 = this.f12432d;
        boolean r22 = true;
        if ((r02 instanceof InterfaceC1654l) == false) goto L5;
    L6:
        View r03 = this.f12436f.getDecorView();
        if (r03 != null) goto L9;
    L12:
        if (r7.getKeyCode() != 82) goto L21;
        WindowCallbackC1165n r04 = this.f12437l;
        Window.Callback r42 = this.f12436f.getCallback();
        r04.getClass();
        r04.f12381c = true;     // Catch: Throwable -> L18
        boolean r43 = r42.dispatchKeyEvent(r7);     // Catch: Throwable -> L18
        r04.f12381c = false;
        if (r43 == false) goto L21;
        return true;
    L18:
        th = move-exception;
        r04.f12381c = false;
        throw th;
    L21:
        int r05 = r7.getKeyCode();
        if (r7.getAction() != 0) goto L37;
        if (r05 == 4) goto L32;
        if (r05 != 82) goto L105;
        if (r7.getRepeatCount() != 0) goto L100;
        C1169r r06 = q(0);
        if (r06.f12399m == true) goto L103;
        w(r06, r7);
        return true;
    L103:
        return true;
    L100:
        return true;
    L105:
        return false;
    L32:
        if ((r7.getFlags() & 128) != 0) goto L35;
        r22 = false;
    L35:
        this.L = r22;
        goto L105
    L37:
        if (r05 == 4) goto L99;
        if (r05 != 82) goto L105;
        if (this.f12443r != null) goto L110;
        C1169r r07 = q(0);
        InterfaceC1459n0 r32 = this.f12440o;
        Context r44 = this.f12434e;
        if (r32 == null) goto L77;
        ActionBarOverlayLayout r33 = (ActionBarOverlayLayout) r32;
        r33.k();
        Toolbar r34 = ((r1) r33.f8792e).f13903a;
        if (r34.getVisibility() != 0) goto L77;
        ActionMenuView r35 = r34.f8893a;
        if (r35 == null) goto L77;
        if (r35.f8817x == false) goto L77;
        if (ViewConfiguration.get(r44).hasPermanentMenuKey() == true) goto L77;
        ActionBarOverlayLayout r36 = (ActionBarOverlayLayout) this.f12440o;
        r36.k();
        ActionMenuView r37 = ((r1) r36.f8792e).f13903a.f8893a;
        if (r37 == null) goto L67;
        C1448i r38 = r37.f8818y;
        if (r38 == null) goto L67;
        if (r38.e() == false) goto L67;
        ActionBarOverlayLayout r72 = (ActionBarOverlayLayout) this.f12440o;
        r72.k();
        ActionMenuView r73 = ((r1) r72.f8792e).f13903a.f8893a;
        if (r73 == null) goto L91;
        C1448i r74 = r73.f8818y;
        if (r74 == null) goto L91;
        if (r74.c() == false) goto L91;
    L90:
        boolean r75 = true;
    L93:
        if (r75 == false) goto L106;
        AudioManager r76 = (AudioManager) r44.getApplicationContext().getSystemService("audio");
        if (r76 == null) goto L97;
        r76.playSoundEffect(0);
        return true;
    L97:
        Log.w("AppCompatDelegate", "Couldn't get audio manager");
        return true;
    L106:
        return true;
    L91:
        r75 = false;
    L67:
        if (this.f12417O == true) goto L91;
        if (w(r07, r7) == false) goto L91;
        ActionBarOverlayLayout r77 = (ActionBarOverlayLayout) this.f12440o;
        r77.k();
        ActionMenuView r78 = ((r1) r77.f8792e).f13903a.f8893a;
        if (r78 == null) goto L91;
        C1448i r79 = r78.f8818y;
        if (r79 == null) goto L91;
        if (r79.l() == false) goto L91;
    L77:
        boolean r39 = r07.f12399m;
        if (r39 == false) goto L80;
    L92:
        h(r07, true);
        r75 = r39;
        goto L93
    L80:
        if (r07.f12398l == true) goto L92;
        if (r07.f12397k == false) goto L91;
        if (r07.f12401o == false) goto L87;
        r07.f12397k = false;
        boolean r310 = w(r07, r7);
    L88:
        if (r310 == false) goto L91;
        u(r07, r7);
        goto L90
    L87:
        r310 = true;
        goto L88
    L110:
        return true;
    L99:
        if (t() == false) goto L105;
        return true;
    L9:
        if (AbstractC0984a.z(r03, r7) == false) goto L12;
        return true;
    L5:
        if ((r02 instanceof DialogInterfaceC1157f) == false) goto L12;
        goto L6
    }

    public final void j(int r42) {
        C1169r r02 = q(r42);
        if (r02.f12395h == null) goto L8;
        Bundle r12 = new Bundle();
        r02.f12395h.t(r12);
        if (r12.size() <= 0) goto L7;
        r02.f12402p = r12;
    L7:
        r02.f12395h.w();
        r02.f12395h.clear();
    L8:
        r02.f12401o = true;
        r02.f12400n = true;
        if (r42 == 108) goto L12;
        if (r42 == 0) goto L12;
        return;
    L12:
        if (this.f12440o == null) goto L16;
        C1169r r03 = q(0);
        r03.f12397k = false;
        w(r03, null);
        return;
    }

    public final void k() {
        if (this.f12449x == true) goto L109;
        int[] r02 = AbstractC1133a.j;
        Context r12 = this.f12434e;
        TypedArray r22 = r12.obtainStyledAttributes(r02);
        if (r22.hasValue(117) == true) goto L7;
        r22.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    L7:
        if (r22.getBoolean(126, false) == false) goto L10;
        c(1);
    L13:
        if (r22.getBoolean(118, false) == false) goto L16;
        c(109);
    L16:
        if (r22.getBoolean(119, false) == false) goto L18;
        c(10);
    L18:
        this.f12412G = r22.getBoolean(0, false);
        r22.recycle();
        l();
        this.f12436f.getDecorView();
        LayoutInflater r23 = LayoutInflater.from(r12);
        if (this.f12413H == true) goto L40;
        if (this.f12412G == false) goto L24;
        ViewGroup r24 = (ViewGroup) r23.inflate(com.neartrack.familygps.R.layout.abc_dialog_title_material, null);
        this.f12410E = false;
        this.f12409D = false;
    L43:
        if (r24 == null) goto L106;
        L3.c r32 = new L3.c(this, 19);
        WeakHashMap r42 = N.f15274a;
        D.u(r24, r32);
        if (this.f12440o != null) goto L47;
        this.f12451z = (TextView) r24.findViewById(com.neartrack.familygps.R.id.title);
    L47:
        Method r33 = y1.f13982a;
        Method r9 = r24.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);     // Catch: IllegalAccessException -> L51 InvocationTargetException -> L53 NoSuchMethodException -> L59
        if (r9.isAccessible() == true) goto L55;
        r9.setAccessible(true);     // Catch: IllegalAccessException -> L51 InvocationTargetException -> L53 NoSuchMethodException -> L59
    L55:
        r9.invoke(r24, new Object[0]);     // Catch: IllegalAccessException -> L51 InvocationTargetException -> L53 NoSuchMethodException -> L59
    L60:
        ContentFrameLayout r34 = (ContentFrameLayout) r24.findViewById(com.neartrack.familygps.R.id.action_bar_activity_content);
        ViewGroup r43 = (ViewGroup) this.f12436f.findViewById(R.id.content);
        if (r43 != null) goto L63;
    L68:
        this.f12436f.setContentView(r24);
        r34.setAttachListener(new C.y(this, 15));
        this.f12450y = r24;
        CharSequence r25 = this.f12439n;
        if (TextUtils.isEmpty(r25) == true) goto L85;
        InterfaceC1459n0 r35 = this.f12440o;
        if (r35 == null) goto L73;
        r35.setWindowTitle(r25);
        goto L85
    L73:
        C1151A r36 = this.f12438m;
        if (r36 == null) goto L82;
        r1 r37 = (r1) r36.f12307k;
        if (r37.g == true) goto L85;
        r37.f13909h = r25;
        if ((r37.f13904b & 8) == 0) goto L85;
        Toolbar r44 = r37.f13903a;
        r44.setTitle(r25);
        if (r37.g == false) goto L85;
        N.i(r44.getRootView(), r25);
        goto L85
    L82:
        TextView r38 = this.f12451z;
        if (r38 == null) goto L85;
        r38.setText(r25);
    L85:
        ContentFrameLayout r26 = (ContentFrameLayout) this.f12450y.findViewById(R.id.content);
        View r39 = this.f12436f.getDecorView();
        r26.f8830l.set(r39.getPaddingLeft(), r39.getPaddingTop(), r39.getPaddingRight(), r39.getPaddingBottom());
        WeakHashMap r310 = N.f15274a;
        if (r26.isLaidOut() == false) goto L88;
        r26.requestLayout();
    L88:
        TypedArray r03 = r12.obtainStyledAttributes(r02);
        r03.getValue(124, r26.getMinWidthMajor());
        r03.getValue(125, r26.getMinWidthMinor());
        if (r03.hasValue(122) == false) goto L92;
        r03.getValue(122, r26.getFixedWidthMajor());
    L92:
        if (r03.hasValue(123) == false) goto L95;
        r03.getValue(123, r26.getFixedWidthMinor());
    L95:
        if (r03.hasValue(120) == false) goto L98;
        r03.getValue(120, r26.getFixedHeightMajor());
    L98:
        if (r03.hasValue(121) == false) goto L100;
        r03.getValue(121, r26.getFixedHeightMinor());
    L100:
        r03.recycle();
        r26.requestLayout();
        this.f12449x = true;
        C1169r r04 = q(0);
        if (this.f12417O == false) goto L103;
        return;
    L103:
        if (r04.f12395h != null) goto L114;
        s(108);
        return;
    L114:
        return;
    L63:
        if (r43.getChildCount() <= 0) goto L65;
        View r10 = r43.getChildAt(0);
        r43.removeViewAt(0);
        r34.addView(r10);
        goto L63
    L65:
        r43.setId(-1);
        r34.setId(R.id.content);
        if ((r43 instanceof FrameLayout) == false) goto L68;
        ((FrameLayout) r43).setForeground(null);
        goto L68
    L51:
        e = move-exception;
        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
    L59:
        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
    L53:
        e = move-exception;
        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        goto L60
    L106:
        throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f12409D + ", windowActionBarOverlay: " + this.f12410E + ", android:windowIsFloating: " + this.f12412G + ", windowActionModeOverlay: " + this.f12411F + ", windowNoTitle: " + this.f12413H + " }");
    L24:
        if (this.f12409D == false) goto L38;
        TypedValue r27 = new TypedValue();
        r12.getTheme().resolveAttribute(com.neartrack.familygps.R.attr.actionBarTheme, r27, true);
        if (r27.resourceId == 0) goto L28;
        Context r311 = new m.c(r12, r27.resourceId);
    L29:
        r24 = (ViewGroup) LayoutInflater.from(r311).inflate(com.neartrack.familygps.R.layout.abc_screen_toolbar, null);
        InterfaceC1459n0 r312 = (InterfaceC1459n0) r24.findViewById(com.neartrack.familygps.R.id.decor_content_parent);
        this.f12440o = r312;
        r312.setWindowCallback(this.f12436f.getCallback());
        if (this.f12410E == false) goto L33;
        ((ActionBarOverlayLayout) this.f12440o).j(109);
    L33:
        if (this.f12407B == false) goto L36;
        ((ActionBarOverlayLayout) this.f12440o).j(2);
    L36:
        if (this.f12408C == false) goto L43;
        ((ActionBarOverlayLayout) this.f12440o).j(5);
        goto L43
    L28:
        r311 = r12;
        goto L29
    L38:
        r24 = null;
        goto L43
    L40:
        if (this.f12411F == false) goto L42;
        r24 = (ViewGroup) r23.inflate(com.neartrack.familygps.R.layout.abc_screen_simple_overlay_action_mode, null);
        goto L43
    L42:
        r24 = (ViewGroup) r23.inflate(com.neartrack.familygps.R.layout.abc_screen_simple, null);
        goto L43
    L10:
        if (r22.getBoolean(117, false) == false) goto L13;
        c(108);
        goto L13
    }

    public final void l() {
        Window r02 = this.f12436f;
        if (this.f12436f == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("We have not been given a Window");
    }

    public final Context m() {
        C1151A r02 = r();
        if (r02 != null) goto L5;
        Context r03 = null;
    L12:
        if (r03 == null) goto L14;
        return r03;
    L14:
        return this.f12434e;
    L5:
        if (r02.f12305h != null) goto L10;
        TypedValue r12 = new TypedValue();
        r02.g.getTheme().resolveAttribute(com.neartrack.familygps.R.attr.actionBarWidgetTheme, r12, true);
        int r13 = r12.resourceId;
        if (r13 == 0) goto L9;
        r02.f12305h = new ContextThemeWrapper(r02.g, r13);
        goto L10
    L9:
        r02.f12305h = r02.g;
    L10:
        r03 = r02.f12305h;
        goto L12
    }

    public final AbstractC0172b n(Context r42) {
        if (this.f12423U != null) goto L9;
        if (O.f316e != null) goto L7;
        Context r43 = r42.getApplicationContext();
        O.f316e = new O(r43, (LocationManager) r43.getSystemService("location"));
    L7:
        this.f12423U = new C1166o(this, O.f316e);
    L9:
        return this.f12423U;
    }

    @Override // n.j
    public final boolean o(n.l r8, MenuItem r9) {
        Window.Callback r02 = this.f12436f.getCallback();
        if (r02 != null) goto L5;
    L22:
        return false;
    L5:
        if (this.f12417O == true) goto L22;
        n.l r82 = r8.k();
        C1169r[] r22 = this.f12415J;
        if (r22 == null) goto L9;
        int r32 = r22.length;
    L10:
        int r42 = 0;
    L11:
        if (r42 >= r32) goto L18;
        C1169r r52 = r22[r42];
        if (r52 == null) goto L17;
        if (r52.f12395h != r82) goto L17;
    L19:
        if (r52 == null) goto L22;
        return r02.onMenuItemSelected(r52.f12389a, r9);
    L17:
        r42 = r42 + 1;
        goto L11
    L18:
        r52 = null;
        goto L19
    L9:
        r32 = 0;
        goto L10
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View r17, String r18, Context r19, AttributeSet r20) {
        String r22 = r18;
        char r7 = 4;
        if (this.f12431c0 != null) goto L11;
        int[] r02 = AbstractC1133a.j;
        Context r9 = this.f12434e;
        String r10 = r9.obtainStyledAttributes(r02).getString(116);
        if (r10 != null) goto L144;
        this.f12431c0 = new C1173v();
        goto L11
    L144:
        this.f12431c0 = (C1173v) r9.getClassLoader().loadClass(r10).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + r10 + ". Falling back to default.", th);
        this.f12431c0 = new C1173v();
    L11:
        C1173v r03 = this.f12431c0;
        int r92 = w1.f13966a;
        r03.getClass();
        TypedArray r93 = r19.obtainStyledAttributes(r20, AbstractC1133a.f12227y, 0, 0);
        int r102 = r93.getResourceId(4, 0);
        if (r102 == 0) goto L14;
        Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
    L14:
        r93.recycle();
        if (r102 != 0) goto L17;
    L21:
        Context r14 = r19;
    L22:
        r18.getClass();
        View r94 = null;
        switch(r18.hashCode()) {
            case -1946472170: goto L77;
            case -1455429095: goto L73;
            case -1346021293: goto L69;
            case -938935918: goto L65;
            case -937446323: goto L62;
            case -658531749: goto L58;
            case -339785223: goto L54;
            case 776382189: goto L50;
            case 799298502: goto L46;
            case 1125864064: goto L42;
            case 1413872058: goto L38;
            case 1601505219: goto L34;
            case 1666676343: goto L30;
            case 2001146706: goto L26;
            default: goto L24;
        };
    L24:
        r7 = 65535;
    L80:
        switch(r7) {
            case 0: goto L95;
            case 1: goto L94;
            case 2: goto L93;
            case 3: goto L92;
            case 4: goto L91;
            case 5: goto L90;
            case 6: goto L89;
            case 7: goto L88;
            case 8: goto L87;
            case 9: goto L86;
            case 10: goto L85;
            case 11: goto L84;
            case 12: goto L83;
            case 13: goto L82;
            default: goto L81;
        };
    L81:
        View r72 = null;
    L96:
        if (r72 != null) goto L119;
        if (r19 == r14) goto L119;
        Object[] r32 = r03.f12463a;
        if (r22.equals("view") == false) goto L146;
        r22 = r20.getAttributeValue(null, "class");
    L146:
        r32[0] = r14;     // Catch: Throwable -> L110 Exception -> L117
        r32[1] = r20;     // Catch: Throwable -> L110 Exception -> L117
        if ((-1) != r22.indexOf(46)) goto L113;
        int r6 = 0;
    L104:
        String[] r73 = C1173v.g;     // Catch: Throwable -> L110 Exception -> L117
        if (r6 >= 3) goto L112;
        View r74 = r03.a(r14, r22, r73[r6]);     // Catch: Throwable -> L110 Exception -> L117
        if (r74 != null) goto L108;
        r6 = r6 + 1;
        goto L104
    L108:
        r32[0] = null;
        r32[1] = null;
        r94 = r74;
    L118:
        r72 = r94;
        goto L119
    L112:
        r32[0] = null;
        r32[1] = null;
        goto L118
    L113:
        View r04 = r03.a(r14, r22, null);     // Catch: Throwable -> L110 Exception -> L117
        r32[0] = null;
        r32[1] = null;
        r94 = r04;
    L117:
        r32[0] = null;
        r32[1] = null;
    L110:
        th = move-exception;
        r32[0] = null;
        r32[1] = null;
        throw th;
    L119:
        if (r72 == null) goto L143;
        Context r05 = r72.getContext();
        if ((r05 instanceof ContextWrapper) == false) goto L130;
        WeakHashMap r23 = N.f15274a;
        if (r72.hasOnClickListeners() == false) goto L130;
        TypedArray r06 = r05.obtainStyledAttributes(r20, C1173v.f12458c);
        String r24 = r06.getString(0);
        if (r24 == null) goto L128;
        r72.setOnClickListener(new ViewOnClickListenerC1172u(r72, r24));
    L128:
        r06.recycle();
    L130:
        if (Build.VERSION.SDK_INT > 28) goto L143;
        TypedArray r07 = r14.obtainStyledAttributes(r20, C1173v.f12459d);
        if (r07.hasValue(0) == false) goto L135;
        boolean r33 = r07.getBoolean(0, false);
        WeakHashMap r62 = N.f15274a;
        Context r25 = r14;
        new C1667z(com.neartrack.familygps.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 2).d(r72, Boolean.valueOf(r33));
    L136:
        r07.recycle();
        TypedArray r08 = r25.obtainStyledAttributes(r20, C1173v.f12460e);
        if (r08.hasValue(0) == false) goto L139;
        N.i(r72, r08.getString(0));
    L139:
        r08.recycle();
        TypedArray r09 = r25.obtainStyledAttributes(r20, C1173v.f12461f);
        if (r09.hasValue(0) == false) goto L142;
        boolean r26 = r09.getBoolean(0, false);
        WeakHashMap r34 = N.f15274a;
        new C1667z(com.neartrack.familygps.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).d(r72, Boolean.valueOf(r26));
    L142:
        r09.recycle();
        goto L143
    L135:
        r25 = r14;
    L143:
        return r72;
    L82:
        r72 = new C1460o(r14, r20);
        goto L96
    L83:
        r72 = new C1470t(r14, r20);
        goto L96
    L84:
        r72 = new C1462p(r14, r20);
        goto L96
    L85:
        r72 = new C1456m(r14, r20);
        goto L96
    L86:
        r72 = new C1476w(r14, r20, 0);
        goto L96
    L87:
        r72 = new C1455l0(r14, r20);
        goto L96
    L88:
        r72 = new C1407A(r14, r20);
        goto L96
    L89:
        r72 = new C1423Q(r14, r20);
        goto L96
    L90:
        r72 = new C1410D(r14, r20);
        goto L96
    L91:
        r72 = new C1474v(r14, r20, com.neartrack.familygps.R.attr.imageButtonStyle);
        goto L96
    L92:
        r72 = new C1439d0(r14, r20);
        goto L96
    L93:
        r72 = new C1478x(r14, r20);
        goto L96
    L94:
        r72 = new C1464q(r14, r20);
        goto L96
    L95:
        r72 = new C1408B(r14, r20);
        goto L96
    L26:
        if (r22.equals("Button") == false) goto L24;
        r7 = '\r';
        goto L80
    L30:
        if (r22.equals("EditText") == false) goto L24;
        r7 = '\f';
        goto L80
    L34:
        if (r22.equals("CheckBox") == false) goto L24;
        r7 = 11;
        goto L80
    L38:
        if (r22.equals("AutoCompleteTextView") == false) goto L24;
        r7 = '\n';
        goto L80
    L42:
        if (r22.equals("ImageView") == false) goto L24;
        r7 = '\t';
        goto L80
    L46:
        if (r22.equals("ToggleButton") == false) goto L24;
        r7 = '\b';
        goto L80
    L50:
        if (r22.equals("RadioButton") == false) goto L24;
        r7 = 7;
        goto L80
    L54:
        if (r22.equals("Spinner") == false) goto L24;
        r7 = 6;
        goto L80
    L58:
        if (r22.equals("SeekBar") == false) goto L24;
        r7 = 5;
        goto L80
    L62:
        if (r22.equals("ImageButton") == true) goto L80;
    L65:
        if (r22.equals("TextView") == false) goto L24;
        r7 = 3;
        goto L80
    L69:
        if (r22.equals("MultiAutoCompleteTextView") == false) goto L24;
        r7 = 2;
        goto L80
    L73:
        if (r22.equals("CheckedTextView") == false) goto L24;
        r7 = 1;
        goto L80
    L77:
        if (r22.equals("RatingBar") == false) goto L24;
        r7 = 0;
        goto L80
    L17:
        if ((r19 instanceof m.c) == true) goto L19;
    L20:
        r14 = new m.c(r19, r102);
        goto L22
    L19:
        if (((m.c) r19).f13261a == r102) goto L21;
        goto L20
    }

    @Override // n.j
    public final void p(n.l r6) {
        InterfaceC1459n0 r62 = this.f12440o;
        if (r62 == null) goto L57;
        ActionBarOverlayLayout r63 = (ActionBarOverlayLayout) r62;
        r63.k();
        Toolbar r64 = ((r1) r63.f8792e).f13903a;
        if (r64.getVisibility() != 0) goto L57;
        ActionMenuView r65 = r64.f8893a;
        if (r65 == null) goto L57;
        if (r65.f8817x == false) goto L57;
        if (ViewConfiguration.get(this.f12434e).hasPermanentMenuKey() == false) goto L20;
        ActionBarOverlayLayout r66 = (ActionBarOverlayLayout) this.f12440o;
        r66.k();
        ActionMenuView r67 = ((r1) r66.f8792e).f13903a.f8893a;
        if (r67 == null) goto L57;
        C1448i r68 = r67.f8818y;
        if (r68 == null) goto L57;
        if (r68.f13840z != null) goto L20;
        if (r68.e() == false) goto L57;
    L20:
        Window.Callback r69 = this.f12436f.getCallback();
        ActionBarOverlayLayout r22 = (ActionBarOverlayLayout) this.f12440o;
        r22.k();
        ActionMenuView r23 = ((r1) r22.f8792e).f13903a.f8893a;
        if (r23 == null) goto L27;
        C1448i r24 = r23.f8818y;
        if (r24 == null) goto L27;
        if (r24.e() == false) goto L27;
        boolean r25 = true;
    L29:
        if (r25 == false) goto L38;
        ActionBarOverlayLayout r12 = (ActionBarOverlayLayout) this.f12440o;
        r12.k();
        ActionMenuView r13 = ((r1) r12.f8792e).f13903a.f8893a;
        if (r13 == null) goto L36;
        C1448i r14 = r13.f8818y;
        if (r14 == null) goto L36;
        r14.c();
    L36:
        if (this.f12417O == true) goto L59;
        r69.onPanelClosed(108, q(0).f12395h);
        return;
    L59:
        return;
    L38:
        if (r69 != null) goto L40;
        return;
    L40:
        if (this.f12417O == false) goto L42;
        return;
    L42:
        if (this.f12425W == true) goto L44;
    L46:
        C1169r r15 = q(0);
        n.l r26 = r15.f12395h;
        if (r26 != null) goto L49;
        return;
    L49:
        if (r15.f12401o == false) goto L51;
        return;
    L51:
        if (r69.onPreparePanel(0, r15.g, r26) == false) goto L65;
        r69.onMenuOpened(108, r15.f12395h);
        ActionBarOverlayLayout r610 = (ActionBarOverlayLayout) this.f12440o;
        r610.k();
        ActionMenuView r611 = ((r1) r610.f8792e).f13903a.f8893a;
        if (r611 == null) goto L66;
        C1448i r612 = r611.f8818y;
        if (r612 == null) goto L67;
        r612.l();
        return;
    L67:
        return;
    L66:
        return;
    L65:
        return;
    L44:
        if ((1 & this.f12426X) == 0) goto L46;
        View r16 = this.f12436f.getDecorView();
        RunnableC1159h r27 = this.f12427Y;
        r16.removeCallbacks(r27);
        r27.run();
    L27:
        r25 = false;
    L57:
        C1169r r613 = q(0);
        r613.f12400n = true;
        h(r613, false);
        u(r613, null);
    }

    public final C1169r q(int r52) {
        C1169r[] r02 = this.f12415J;
        if (r02 != null) goto L5;
    L6:
        C1169r[] r22 = new C1169r[r52 + 1];
        if (r02 == null) goto L9;
        System.arraycopy(r02, 0, r22, 0, r02.length);
    L9:
        this.f12415J = r22;
        r02 = r22;
    L10:
        C1169r r23 = r02[r52];
        if (r23 != null) goto L14;
        C1169r r24 = new C1169r();
        r24.f12389a = r52;
        r24.f12400n = false;
        r02[r52] = r24;
        return r24;
    L14:
        return r23;
    L5:
        if (r02.length > r52) goto L10;
        goto L6
    }

    public final C1151A r() {
        k();
        if (this.f12409D == false) goto L14;
        if (this.f12438m != null) goto L14;
        Dialog r02 = this.f12432d;
        if ((r02 instanceof Dialog) == false) goto L10;
        this.f12438m = new C1151A(r02);
    L10:
        C1151A r03 = this.f12438m;
        if (r03 == null) goto L14;
        r03.a0(this.f12428Z);
    L14:
        return this.f12438m;
    }

    public final void s(int r32) {
        int r33 = 1 << r32;
        this.f12426X = r33 | this.f12426X;
        if (this.f12425W == true) goto L6;
        View r34 = this.f12436f.getDecorView();
        WeakHashMap r02 = N.f15274a;
        r34.postOnAnimation(this.f12427Y);
        this.f12425W = true;
        return;
    }

    public final boolean t() {
        boolean r02 = this.L;
        this.L = false;
        C1169r r22 = q(0);
        if (r22.f12399m == false) goto L7;
        if (r02 == true) goto L6;
        h(r22, true);
    L6:
        return true;
    L7:
        m.a r03 = this.f12443r;
        if (r03 == null) goto L11;
        r03.a();
        return true;
    L11:
        C1151A r04 = r();
        if (r04 == null) goto L26;
        InterfaceC1461o0 r05 = r04.f12307k;
        if (r05 == null) goto L26;
        m1 r23 = ((r1) r05).f13903a.f8887Q;
        if (r23 == null) goto L26;
        if (r23.f13869b == null) goto L26;
        m1 r06 = ((r1) r05).f13903a.f8887Q;
        if (r06 != null) goto L22;
        n.n r07 = null;
    L23:
        if (r07 == null) goto L25;
        r07.collapseActionView();
    L25:
        return true;
    L22:
        r07 = r06.f13869b;
    L26:
        return false;
    }

    public final void u(C1169r r14, KeyEvent r15) {
        if (r14.f12399m == false) goto L5;
        return;
    L5:
        if (this.f12417O == true) goto L99;
        int r02 = r14.f12389a;
        Context r12 = this.f12434e;
        if (r02 == 0) goto L10;
    L12:
        Window.Callback r22 = this.f12436f.getCallback();
        if (r22 != null) goto L15;
    L18:
        WindowManager r13 = (WindowManager) r12.getSystemService("window");
        if (r13 != null) goto L22;
        return;
    L22:
        if (w(r14, r15) == true) goto L24;
        return;
    L24:
        C1168q r152 = r14.f12393e;
        if (r152 != null) goto L27;
    L36:
        if (r152 != null) goto L46;
        Context r153 = m();
        TypedValue r52 = new TypedValue();
        Resources.Theme r6 = r153.getResources().newTheme();
        r6.setTo(r153.getTheme());
        r6.resolveAttribute(com.neartrack.familygps.R.attr.actionBarPopupTheme, r52, true);
        int r7 = r52.resourceId;
        if (r7 == 0) goto L40;
        r6.applyStyle(r7, true);
    L40:
        r6.resolveAttribute(com.neartrack.familygps.R.attr.panelMenuListTheme, r52, true);
        int r53 = r52.resourceId;
        if (r53 == 0) goto L43;
        r6.applyStyle(r53, true);
    L44:
        m.c r54 = new m.c(r153, 0);
        r54.getTheme().setTo(r6);
        r14.j = r54;
        TypedArray r154 = r54.obtainStyledAttributes(AbstractC1133a.j);
        r14.f12390b = r154.getResourceId(86, 0);
        r14.f12392d = r154.getResourceId(1, 0);
        r154.recycle();
        r14.f12393e = new C1168q(this, r14.j);
        r14.f12391c = 81;
    L50:
        View r155 = r14.g;
        if (r155 == null) goto L54;
        r14.f12394f = r155;
    L71:
        if (r14.f12394f != null) goto L74;
    L95:
        r14.f12400n = true;
        return;
    L74:
        if (r14.g != null) goto L81;
        n.h r156 = r14.f12396i;
        if (r156.f13512f != null) goto L80;
        r156.f13512f = new n.g(r156);
    L80:
        if (r156.f13512f.getCount() <= 0) goto L95;
    L81:
        ViewGroup.LayoutParams r157 = r14.f12394f.getLayoutParams();
        if (r157 != null) goto L84;
        r157 = new ViewGroup.LayoutParams(-2, -2);
    L84:
        r14.f12393e.setBackgroundResource(r14.f12390b);
        ViewParent r55 = r14.f12394f.getParent();
        if ((r55 instanceof ViewGroup) == false) goto L87;
        ((ViewGroup) r55).removeView(r14.f12394f);
    L87:
        r14.f12393e.addView(r14.f12394f, r157);
        if (r14.f12394f.hasFocus() == true) goto L90;
        r14.f12394f.requestFocus();
    L90:
        int r62 = -2;
    L91:
        r14.f12398l = false;
        WindowManager.LayoutParams r158 = new WindowManager.LayoutParams(r62, -2, 0, 0, 1002, 8519680, -3);
        r158.gravity = r14.f12391c;
        r158.windowAnimations = r14.f12392d;
        r13.addView(r14.f12393e, r158);
        r14.f12399m = true;
        if (r02 != 0) goto L97;
        y();
        return;
    L97:
        return;
    L54:
        if (r14.f12395h == null) goto L95;
        if (this.f12442q != null) goto L59;
        this.f12442q = new x2.i(this, 18);
    L59:
        x2.i r159 = this.f12442q;
        if (r14.f12396i != null) goto L62;
        n.h r56 = new n.h(r14.j);
        r14.f12396i = r56;
        r56.f13511e = r159;
        n.l r1510 = r14.f12395h;
        r1510.b(r56, r1510.f13520a);
    L62:
        n.h r1511 = r14.f12396i;
        C1168q r57 = r14.f12393e;
        if (r1511.f13510d != null) goto L68;
        r1511.f13510d = (ExpandedMenuView) r1511.f13508b.inflate(com.neartrack.familygps.R.layout.abc_expanded_menu_layout, r57, false);
        if (r1511.f13512f != null) goto L67;
        r1511.f13512f = new n.g(r1511);
    L67:
        r1511.f13510d.setAdapter(r1511.f13512f);
        r1511.f13510d.setOnItemClickListener(r1511);
    L68:
        ExpandedMenuView r1512 = r1511.f13510d;
        r14.f12394f = r1512;
        if (r1512 == null) goto L95;
    L43:
        r6.applyStyle(com.neartrack.familygps.R.style.Theme_AppCompat_CompactMenu, true);
        goto L44
    L46:
        if (r14.f12400n == false) goto L50;
        if (r152.getChildCount() <= 0) goto L50;
        r14.f12393e.removeAllViews();
        goto L50
    L27:
        if (r14.f12400n == true) goto L36;
        View r1513 = r14.g;
        if (r1513 == null) goto L90;
        ViewGroup.LayoutParams r1514 = r1513.getLayoutParams();
        if (r1514 == null) goto L90;
        if (r1514.width != (-1)) goto L90;
        r62 = -1;
        goto L91
    L15:
        if (r22.onMenuOpened(r02, r14.f12395h) == true) goto L18;
        h(r14, true);
        return;
    L10:
        if ((r12.getResources().getConfiguration().screenLayout & 15) != 4) goto L12;
        return;
    }

    public final boolean v(C1169r r32, int r42, KeyEvent r52) {
        if (r52.isSystem() == false) goto L6;
        return false;
    L6:
        if (r32.f12397k == false) goto L8;
    L9:
        n.l r33 = r32.f12395h;
        if (r33 != null) goto L12;
        return false;
    L12:
        return r33.performShortcut(r42, r52, 1);
    L8:
        if (w(r32, r52) == true) goto L9;
        return false;
    }

    public final boolean w(C1169r r13, KeyEvent r14) {
        if (this.f12417O == false) goto L6;
        return false;
    L6:
        if (r13.f12397k == false) goto L8;
        return true;
    L8:
        C1169r r02 = this.f12416K;
        if (r02 == null) goto L12;
        if (r02 == r13) goto L12;
        h(r02, false);
    L12:
        Window.Callback r03 = this.f12436f.getCallback();
        int r32 = r13.f12389a;
        if (r03 == null) goto L16;
        r13.g = r03.onCreatePanelView(r32);
    L16:
        if (r32 == 0) goto L20;
        if (r32 == 108) goto L20;
        boolean r52 = false;
    L21:
        if (r52 == false) goto L26;
        InterfaceC1459n0 r6 = this.f12440o;
        if (r6 == null) goto L26;
        ActionBarOverlayLayout r62 = (ActionBarOverlayLayout) r6;
        r62.k();
        ((r1) r62.f8792e).f13912l = true;
    L26:
        if (r13.g != null) goto L99;
        n.l r63 = r13.f12395h;
        if (r63 != null) goto L30;
    L31:
        if (r63 != null) goto L59;
        Context r64 = this.f12434e;
        if (r32 == 0) goto L36;
        if (r32 == 108) goto L36;
    L48:
        n.l r42 = new n.l(r64);
        r42.f13524e = this;
        n.l r65 = r13.f12395h;
        if (r42 == r65) goto L57;
        if (r65 == null) goto L53;
        r65.r(r13.f12396i);
    L53:
        r13.f12395h = r42;
        n.h r66 = r13.f12396i;
        if (r66 == null) goto L57;
        r42.b(r66, r42.f13520a);
    L57:
        if (r13.f12395h != null) goto L59;
        return false;
    L36:
        if (this.f12440o == null) goto L48;
        TypedValue r43 = new TypedValue();
        Resources.Theme r8 = r64.getTheme();
        r8.resolveAttribute(com.neartrack.familygps.R.attr.actionBarTheme, r43, true);
        if (r43.resourceId == 0) goto L40;
        Resources.Theme r9 = r64.getResources().newTheme();
        r9.setTo(r8);
        r9.applyStyle(r43.resourceId, true);
        r9.resolveAttribute(com.neartrack.familygps.R.attr.actionBarWidgetTheme, r43, true);
    L42:
        if (r43.resourceId == 0) goto L46;
        if (r9 != null) goto L45;
        r9 = r64.getResources().newTheme();
        r9.setTo(r8);
    L45:
        r9.applyStyle(r43.resourceId, true);
    L46:
        if (r9 == null) goto L48;
        m.c r44 = new m.c(r64, 0);
        r44.getTheme().setTo(r9);
        r64 = r44;
        goto L48
    L40:
        r8.resolveAttribute(com.neartrack.familygps.R.attr.actionBarWidgetTheme, r43, true);
        r9 = null;
    L59:
        if (r52 == false) goto L66;
        InterfaceC1459n0 r45 = this.f12440o;
        if (r45 == null) goto L66;
        if (this.f12441p != null) goto L65;
        this.f12441p = new C2.f(this, 15);
    L65:
        ((ActionBarOverlayLayout) r45).l(r13.f12395h, this.f12441p);
    L66:
        r13.f12395h.w();
        if (r03.onCreatePanelMenu(r32, r13.f12395h) == true) goto L79;
        n.l r142 = r13.f12395h;
        if (r142 == null) goto L74;
        if (r142 == null) goto L73;
        r142.r(r13.f12396i);
    L73:
        r13.f12395h = null;
    L74:
        if (r52 == false) goto L78;
        InterfaceC1459n0 r132 = this.f12440o;
        if (r132 == null) goto L78;
        ((ActionBarOverlayLayout) r132).l(null, this.f12441p);
    L78:
        return false;
    L79:
        r13.f12401o = false;
    L80:
        r13.f12395h.w();
        Bundle r33 = r13.f12402p;
        if (r33 == null) goto L84;
        r13.f12395h.s(r33);
        r13.f12402p = null;
    L84:
        if (r03.onPreparePanel(0, r13.g, r13.f12395h) == true) goto L91;
        if (r52 == false) goto L89;
        InterfaceC1459n0 r143 = this.f12440o;
        if (r143 == null) goto L89;
        ((ActionBarOverlayLayout) r143).l(null, this.f12441p);
    L89:
        r13.f12395h.v();
        return false;
    L91:
        if (r14 == null) goto L93;
        int r144 = r14.getDeviceId();
    L95:
        if (KeyCharacterMap.load(r144).getKeyboardType() == 1) goto L97;
        boolean r145 = true;
    L98:
        r13.f12395h.setQwertyMode(r145);
        r13.f12395h.v();
        goto L99
    L97:
        r145 = false;
        goto L98
    L93:
        r144 = -1;
        goto L95
    L30:
        if (r13.f12401o == false) goto L80;
    L99:
        r13.f12397k = true;
        r13.f12398l = false;
        this.f12416K = r13;
        return true;
    L20:
        r52 = true;
        goto L21
    }

    public final void x() {
        if (this.f12449x == true) goto L6;
        return;
    L6:
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    public final void y() {
        if (Build.VERSION.SDK_INT < 33) goto L22;
        boolean r12 = false;
        if (this.f12433d0 != null) goto L8;
    L13:
        if (r12 == true) goto L15;
    L17:
        if (r12 == true) goto L24;
        OnBackInvokedCallback r02 = this.f12435e0;
        if (r02 == null) goto L25;
        AbstractC1164m.c(this.f12433d0, r02);
        return;
    L25:
        return;
    L24:
        return;
    L15:
        if (this.f12435e0 != null) goto L17;
        this.f12435e0 = AbstractC1164m.b(this.f12433d0, this);
        return;
    L8:
        if (q(0).f12399m == false) goto L11;
    L9:
        r12 = true;
        goto L13
    L11:
        if (this.f12443r == null) goto L13;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String r22, Context r32, AttributeSet r42) {
        return onCreateView(null, r22, r32, r42);
    }
}
