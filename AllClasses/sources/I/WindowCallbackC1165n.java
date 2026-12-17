package i;

import B3.C0092q;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import c5.p0;
import com.neartrack.familygps.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import r1.AbstractC1641B;
import r1.N;
import r1.V;

/* renamed from: i.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class WindowCallbackC1165n implements Window.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final Window.Callback f12379a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12380b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12381c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C1170s f12383e;

    public WindowCallbackC1165n(LayoutInflaterFactory2C1170s r12, Window.Callback r22) {
        this.f12383e = r12;
        if (r22 == null) goto L7;
        this.f12379a = r22;
        return;
    L7:
        throw new IllegalArgumentException("Window callback may not be null");
    }

    public final void a(Window.Callback r32) {
        this.f12380b = true;     // Catch: Throwable -> L6
        r32.onContentChanged();     // Catch: Throwable -> L6
        this.f12380b = false;
        return;
    L6:
        th = move-exception;
        this.f12380b = false;
        throw th;
    }

    public final boolean b(int r22, Menu r32) {
        return this.f12379a.onMenuOpened(r22, r32);
    }

    public final void c(int r22, Menu r32) {
        this.f12379a.onPanelClosed(r22, r32);
    }

    public final void d(List r22, Menu r32, int r42) {
        m.l.a(this.f12379a, r22, r32, r42);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent r22) {
        return this.f12379a.dispatchGenericMotionEvent(r22);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent r32) {
        boolean r02 = this.f12381c;
        Window.Callback r12 = this.f12379a;
        if (r02 == false) goto L7;
        return r12.dispatchKeyEvent(r32);
    L7:
        if (this.f12383e.i(r32) == false) goto L9;
    L12:
        return true;
    L9:
        if (r12.dispatchKeyEvent(r32) == true) goto L12;
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent r7) {
        if (this.f12379a.dispatchKeyShortcutEvent(r7) == true) goto L35;
        int r02 = r7.getKeyCode();
        LayoutInflaterFactory2C1170s r22 = this.f12383e;
        C1151A r32 = r22.r();
        if (r32 == null) goto L18;
        C1177z r33 = r32.f12311o;
        if (r33 != null) goto L9;
    L8:
        boolean r03 = false;
    L16:
        if (r03 == false) goto L18;
    L17:
        boolean r72 = true;
    L31:
        if (r72 == false) goto L34;
        return true;
    L34:
        return false;
    L9:
        n.l r34 = r33.f12470d;
        if (r34 == null) goto L8;
        if (KeyCharacterMap.load(r7.getDeviceId()).getKeyboardType() == 1) goto L14;
        boolean r52 = true;
    L15:
        r34.setQwertyMode(r52);
        r03 = r34.performShortcut(r02, r7, 0);
        goto L16
    L14:
        r52 = false;
    L18:
        C1169r r04 = r22.f12416K;
        if (r04 == null) goto L26;
        if (r22.v(r04, r7.getKeyCode(), r7) == false) goto L26;
        C1169r r73 = r22.f12416K;
        if (r73 == null) goto L17;
        r73.f12398l = true;
    L26:
        if (r22.f12416K != null) goto L30;
        C1169r r05 = r22.q(0);
        r22.w(r05, r7);
        boolean r74 = r22.v(r05, r7.getKeyCode(), r7);
        r05.f12397k = false;
        if (r74 == true) goto L17;
    L30:
        r72 = false;
        goto L31
    L35:
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r22) {
        return this.f12379a.dispatchPopulateAccessibilityEvent(r22);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent r22) {
        return this.f12379a.dispatchTouchEvent(r22);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent r22) {
        return this.f12379a.dispatchTrackballEvent(r22);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode r22) {
        this.f12379a.onActionModeFinished(r22);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode r22) {
        this.f12379a.onActionModeStarted(r22);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f12379a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f12380b == false) goto L6;
        this.f12379a.onContentChanged();
        return;
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int r22, Menu r32) {
        if (r22 != 0) goto L8;
        if ((r32 instanceof n.l) == true) goto L8;
        return false;
    L8:
        return this.f12379a.onCreatePanelMenu(r22, r32);
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int r22) {
        return this.f12379a.onCreatePanelView(r22);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f12379a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int r22, MenuItem r32) {
        return this.f12379a.onMenuItemSelected(r22, r32);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int r32, Menu r42) {
        b(r32, r42);
        LayoutInflaterFactory2C1170s r12 = this.f12383e;
        if (r32 != 108) goto L14;
        C1151A r33 = r12.r();
        if (r33 != null) goto L7;
    L15:
        return true;
    L7:
        if (true == r33.f12314r) goto L15;
        r33.f12314r = true;
        ArrayList r34 = r33.f12315s;
        if (r34.size() <= 0) goto L15;
        r34.get(0).getClass();
        throw new ClassCastException();
    L14:
        r12.getClass();
        goto L15
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int r32, Menu r42) {
        if (this.f12382d == false) goto L6;
        this.f12379a.onPanelClosed(r32, r42);
        return;
    L6:
        c(r32, r42);
        LayoutInflaterFactory2C1170s r12 = this.f12383e;
        if (r32 != 108) goto L18;
        C1151A r33 = r12.r();
        if (r33 != null) goto L11;
        return;
    L11:
        if (r33.f12314r == false) goto L27;
        r33.f12314r = false;
        ArrayList r34 = r33.f12315s;
        if (r34.size() <= 0) goto L28;
        r34.get(0).getClass();
        throw new ClassCastException();
    L28:
        return;
    L27:
        return;
    L18:
        if (r32 != 0) goto L22;
        C1169r r35 = r12.q(r32);
        if (r35.f12399m == false) goto L25;
        r12.h(r35, false);
        return;
    L25:
        return;
    L22:
        r12.getClass();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean r22) {
        m.m.a(this.f12379a, r22);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int r42, View r52, Menu r6) {
        if ((r6 instanceof n.l) == false) goto L5;
        n.l r02 = (n.l) r6;
    L7:
        if (r42 != 0) goto L10;
        if (r02 != null) goto L10;
        return false;
    L10:
        if (r02 == null) goto L12;
        r02.f13541x = true;
    L12:
        boolean r43 = this.f12379a.onPreparePanel(r42, r52, r6);
        if (r02 == null) goto L15;
        r02.f13541x = false;
    L15:
        return r43;
    L5:
        r02 = null;
        goto L7
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List r32, Menu r42, int r52) {
        n.l r02 = this.f12383e.q(0).f12395h;
        if (r02 == null) goto L5;
        d(r32, r02, r52);
        return;
    L5:
        d(r32, r42, r52);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent r22) {
        return m.k.a(this.f12379a, r22);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams r22) {
        this.f12379a.onWindowAttributesChanged(r22);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean r22) {
        this.f12379a.onWindowFocusChanged(r22);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback r9, int r10) {
        boolean r02 = false;
        int r12 = 1;
        LayoutInflaterFactory2C1170s r22 = this.f12383e;
        if (r22.f12448w == false) goto L74;
        if (r10 != 0) goto L74;
        C0092q r102 = new C0092q(r22.f12434e, r9);
        m.a r92 = r22.f12443r;
        if (r92 == null) goto L9;
        r92.a();
    L9:
        p0 r93 = new p0(8, r22, r102, r02);
        C1151A r32 = r22.r();
        if (r32 == null) goto L25;
        C1177z r52 = r32.f12311o;
        if (r52 == null) goto L14;
        r52.a();
    L14:
        r32.f12306i.setHideOnContentScrollEnabled(false);
        r32.f12308l.e();
        C1177z r53 = new C1177z(r32, r32.f12308l.getContext(), r93);
        n.l r6 = r53.f12470d;
        r6.w();
        boolean r7 = ((C0092q) r53.f12471e.f10032b).G(r53, r6);     // Catch: Throwable -> L21
        r6.v();
        if (r7 == false) goto L19;
        r32.f12311o = r53;
        r53.g();
        r32.f12308l.c(r53);
        r32.Y(true);
    L20:
        r22.f12443r = r53;
        goto L25
    L19:
        r53 = null;
    L21:
        th = move-exception;
        r6.v();
        throw th;
    L25:
        if (r22.f12443r != null) goto L69;
        V r33 = r22.f12447v;
        if (r33 == null) goto L29;
        r33.b();
    L29:
        m.a r34 = r22.f12443r;
        if (r34 == null) goto L33;
        r34.a();
    L33:
        if (r22.f12444s != null) goto L44;
        if (r22.f12412G == false) goto L40;
        TypedValue r35 = new TypedValue();
        Context r54 = r22.f12434e;
        Resources.Theme r62 = r54.getTheme();
        r62.resolveAttribute(R.attr.actionBarTheme, r35, true);
        if (r35.resourceId == 0) goto L39;
        Resources.Theme r72 = r54.getResources().newTheme();
        r72.setTo(r62);
        r72.applyStyle(r35.resourceId, true);
        m.c r63 = new m.c(r54, 0);
        r63.getTheme().setTo(r72);
        r54 = r63;
    L39:
        r22.f12444s = new ActionBarContextView(r54, null);
        PopupWindow r64 = new PopupWindow(r54, null, R.attr.actionModePopupWindowStyle);
        r22.f12445t = r64;
        x1.l.d(r64, 2);
        r22.f12445t.setContentView(r22.f12444s);
        r22.f12445t.setWidth(-1);
        r54.getTheme().resolveAttribute(R.attr.actionBarSize, r35, true);
        r22.f12444s.setContentHeight(TypedValue.complexToDimensionPixelSize(r35.data, r54.getResources().getDisplayMetrics()));
        r22.f12445t.setHeight(-2);
        r22.f12446u = new RunnableC1159h(r22, r12);
        goto L44
    L40:
        ViewStubCompat r36 = (ViewStubCompat) r22.f12450y.findViewById(R.id.action_mode_bar_stub);
        if (r36 == null) goto L44;
        r36.setLayoutInflater(LayoutInflater.from(r22.m()));
        r22.f12444s = (ActionBarContextView) r36.a();
    L44:
        if (r22.f12444s == null) goto L68;
        V r37 = r22.f12447v;
        if (r37 == null) goto L48;
        r37.b();
    L48:
        r22.f12444s.e();
        Context r55 = r22.f12444s.getContext();
        ActionBarContextView r65 = r22.f12444s;
        m.d r38 = new m.d();
        r38.f13265c = r55;
        r38.f13266d = r65;
        r38.f13267e = r93;
        n.l r94 = new n.l(r65.getContext());
        r94.f13529l = 1;
        r38.f13270m = r94;
        r94.f13524e = r38;
        if (r102.G(r38, r94) == false) goto L67;
        r38.g();
        r22.f12444s.c(r38);
        r22.f12443r = r38;
        if (r22.f12449x == false) goto L57;
        ViewGroup r95 = r22.f12450y;
        if (r95 == null) goto L57;
        WeakHashMap r39 = N.f15274a;
        if (r95.isLaidOut() == false) goto L57;
        boolean r96 = true;
    L59:
        if (r96 == false) goto L61;
        r22.f12444s.setAlpha(0.0f);
        V r97 = N.a(r22.f12444s);
        r97.a(1.0f);
        r22.f12447v = r97;
        r97.d(new C1160i(r22, r12));
    L65:
        if (r22.f12445t == null) goto L68;
        r22.f12436f.getDecorView().post(r22.f12446u);
        goto L68
    L61:
        r22.f12444s.setAlpha(1.0f);
        r22.f12444s.setVisibility(0);
        if ((r22.f12444s.getParent() instanceof View) == false) goto L65;
        View r98 = (View) r22.f12444s.getParent();
        WeakHashMap r03 = N.f15274a;
        AbstractC1641B.c(r98);
    L57:
        r96 = false;
        goto L59
    L67:
        r22.f12443r = null;
    L68:
        r22.y();
        r22.f12443r = r22.f12443r;
    L69:
        r22.y();
        m.a r99 = r22.f12443r;
        if (r99 != null) goto L72;
        return null;
    L72:
        return r102.A(r99);
    L74:
        return m.k.b(this.f12379a, r9, r10);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f12379a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback r12) {
        return null;
    }
}
