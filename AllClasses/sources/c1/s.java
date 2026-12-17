package c1;

import A.C0016j;
import B0.InterfaceC0066p;
import B3.C0091p;
import E0.AbstractC0169a;
import E0.j1;
import S.C;
import S.C0464d;
import S.C0467e0;
import S.C0481l0;
import S.C0488p;
import S.Q;
import S0.E;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.neartrack.familygps.R;
import java.util.UUID;
import k0.C1243c;

/* loaded from: classes.dex */
public final class s extends AbstractC0169a {

    /* renamed from: A, reason: collision with root package name */
    public final Rect f9791A;

    /* renamed from: B, reason: collision with root package name */
    public final c0.v f9792B;

    /* renamed from: C, reason: collision with root package name */
    public Object f9793C;

    /* renamed from: D, reason: collision with root package name */
    public final C0467e0 f9794D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f9795E;

    /* renamed from: F, reason: collision with root package name */
    public final int[] f9796F;

    /* renamed from: n, reason: collision with root package name */
    public B5.a f9797n;

    /* renamed from: o, reason: collision with root package name */
    public w f9798o;

    /* renamed from: p, reason: collision with root package name */
    public String f9799p;

    /* renamed from: q, reason: collision with root package name */
    public final View f9800q;

    /* renamed from: r, reason: collision with root package name */
    public final u f9801r;

    /* renamed from: s, reason: collision with root package name */
    public final WindowManager f9802s;

    /* renamed from: t, reason: collision with root package name */
    public final WindowManager.LayoutParams f9803t;

    /* renamed from: u, reason: collision with root package name */
    public v f9804u;

    /* renamed from: v, reason: collision with root package name */
    public Y0.k f9805v;

    /* renamed from: w, reason: collision with root package name */
    public final C0467e0 f9806w;

    /* renamed from: x, reason: collision with root package name */
    public final C0467e0 f9807x;

    /* renamed from: y, reason: collision with root package name */
    public Y0.i f9808y;

    /* renamed from: z, reason: collision with root package name */
    public final C f9809z;

    public s(B5.a r32, w r42, String r52, View r6, Y0.b r7, v r8, UUID r9) {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        u r02 = new t();
    L6:
        super(r6.getContext());
        this.f9797n = r32;
        this.f9798o = r42;
        this.f9799p = r52;
        this.f9800q = r6;
        this.f9801r = r02;
        Object r33 = r6.getContext().getSystemService("window");
        kotlin.jvm.internal.l.e(r33, "null cannot be cast to non-null type android.view.WindowManager");
        this.f9802s = (WindowManager) r33;
        WindowManager.LayoutParams r34 = new WindowManager.LayoutParams();
        r34.gravity = 8388659;
        w r43 = this.f9798o;
        boolean r53 = j.b(r6);
        boolean r03 = r43.f9811b;
        int r44 = r43.f9810a;
        if (r03 == false) goto L10;
        if (r53 == false) goto L10;
        r44 = r44 | 8192;
    L13:
        r34.flags = r44;
        r34.type = 1002;
        r34.token = r6.getApplicationWindowToken();
        r34.width = -2;
        r34.height = -2;
        r34.format = -3;
        r34.setTitle(r6.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f9803t = r34;
        this.f9804u = r8;
        this.f9805v = Y0.k.f7360a;
        Q r35 = Q.f6396f;
        this.f9806w = C0464d.M(null, r35);
        this.f9807x = C0464d.M(null, r35);
        this.f9809z = C0464d.E(new E(this, 4));
        this.f9791A = new Rect();
        this.f9792B = new c0.v(new h(this, 2));
        setId(android.R.id.content);
        androidx.lifecycle.Q.g(this, androidx.lifecycle.Q.d(r6));
        setTag(R.id.view_tree_view_model_store_owner, androidx.lifecycle.Q.e(r6));
        setTag(R.id.view_tree_saved_state_registry_owner, K2.h.x(r6));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + r9);
        setClipChildren(false);
        setElevation(r7.t((float) 8));
        setOutlineProvider(new j1(2));
        this.f9794D = C0464d.M(n.f9776a, r35);
        this.f9796F = new int[2];
        return;
    L10:
        if (r03 == false) goto L13;
        if (r53 == true) goto L13;
        r44 = r44 & (-8193);
        goto L13
    L5:
        r02 = new u();
        goto L6
    }

    public static final /* synthetic */ InterfaceC0066p g(s r02) {
        return r02.getParentLayoutCoordinates();
    }

    private final B5.e getContent() {
        return (B5.e) this.f9794D.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final InterfaceC0066p getParentLayoutCoordinates() {
        return (InterfaceC0066p) this.f9807x.getValue();
    }

    private final void setContent(B5.e r22) {
        this.f9794D.setValue(r22);
    }

    private final void setParentLayoutCoordinates(InterfaceC0066p r22) {
        this.f9807x.setValue(r22);
    }

    @Override // E0.AbstractC0169a
    public final void a(int r32, C0488p r42) {
        r42.U(-857613600);
        if (r42.h(this) == false) goto L5;
        int r02 = 4;
    L7:
        if (((r02 | r32) & 3) == 2) goto L9;
    L12:
        getContent().invoke(r42, 0);
    L13:
        C0481l0 r43 = r42.s();
        if (r43 == null) goto L17;
        r43.f6460d = new C0016j(this, r32, 16);
        return;
    L17:
        return;
    L9:
        if (r42.z() == false) goto L12;
        r42.N();
        goto L13
    L5:
        r02 = 2;
        goto L7
    }

    @Override // E0.AbstractC0169a
    public final void d(boolean r12, int r22, int r32, int r42, int r52) {
        super.d(r12, r22, r32, r42, r52);
        this.f9798o.getClass();
        View r13 = getChildAt(0);
        if (r13 != null) goto L5;
        return;
    L5:
        WindowManager.LayoutParams r23 = this.f9803t;
        r23.width = r13.getMeasuredWidth();
        r23.height = r13.getMeasuredHeight();
        this.f9801r.getClass();
        this.f9802s.updateViewLayout(this, r23);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent r32) {
        if (r32.getKeyCode() != 4) goto L31;
        if (this.f9798o.f9812c == false) goto L31;
        if (getKeyDispatcherState() != null) goto L11;
        return super.dispatchKeyEvent(r32);
    L11:
        if (r32.getAction() != 0) goto L19;
        if (r32.getRepeatCount() != 0) goto L19;
        KeyEvent.DispatcherState r02 = getKeyDispatcherState();
        if (r02 == null) goto L17;
        r02.startTracking(r32, this);
    L17:
        return true;
    L19:
        if (r32.getAction() != 1) goto L31;
        KeyEvent.DispatcherState r03 = getKeyDispatcherState();
        if (r03 == null) goto L31;
        if (r03.isTracking(r32) == false) goto L31;
        if (r32.isCanceled() == true) goto L31;
        B5.a r33 = this.f9797n;
        if (r33 == null) goto L29;
        r33.invoke();
    L29:
        return true;
    L31:
        return super.dispatchKeyEvent(r32);
    }

    @Override // E0.AbstractC0169a
    public final void e(int r22, int r32) {
        this.f9798o.getClass();
        super.e(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f9809z.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f9803t;
    }

    public final Y0.k getParentLayoutDirection() {
        return this.f9805v;
    }

    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final Y0.j m2getPopupContentSizebOM6tXw() {
        return (Y0.j) this.f9806w.getValue();
    }

    public final v getPositionProvider() {
        return this.f9804u;
    }

    @Override // E0.AbstractC0169a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f9795E;
    }

    public final String getTestTag() {
        return this.f9799p;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void h(S.r r12, B5.e r22) {
        setParentCompositionContext(r12);
        setContent(r22);
        this.f9795E = true;
    }

    public final void i(B5.a r22, w r32, String r42, Y0.k r52) {
        this.f9797n = r22;
        this.f9799p = r42;
        if (kotlin.jvm.internal.l.c(this.f9798o, r32) == true) goto L13;
        r32.getClass();
        WindowManager.LayoutParams r23 = this.f9803t;
        this.f9798o = r32;
        boolean r43 = j.b(this.f9800q);
        boolean r02 = r32.f9811b;
        int r33 = r32.f9810a;
        if (r02 == false) goto L9;
        if (r43 == false) goto L9;
        r33 = r33 | 8192;
    L12:
        r23.flags = r33;
        this.f9801r.getClass();
        this.f9802s.updateViewLayout(this, r23);
    L9:
        if (r02 == false) goto L12;
        if (r43 == true) goto L12;
        r33 = r33 & (-8193);
    L13:
        int r24 = r52.ordinal();
        if (r24 == 0) goto L20;
        int r34 = 1;
        if (r24 != 1) goto L19;
    L21:
        super.setLayoutDirection(r34);
        return;
    L19:
        throw new I0.f();
    L20:
        r34 = 0;
        goto L21
    }

    public final void j() {
        InterfaceC0066p r02 = getParentLayoutCoordinates();
        if (r02 != null) goto L5;
        return;
    L5:
        if (r02.E() == true) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L16;
        long r12 = r02.N();
        long r32 = r02.h(0);
        long r33 = D5.b.a(Math.round(C1243c.d(r32)), Math.round(C1243c.e(r32)));
        int r6 = (int) (r33 >> 32);
        int r34 = (int) (r33 & 4294967295L);
        Y0.i r03 = new Y0.i(r6, r34, ((int) (r12 >> 32)) + r6, ((int) (r12 & 4294967295L)) + r34);
        if (r03.equals(this.f9808y) == true) goto L15;
        this.f9808y = r03;
        l();
        return;
    L15:
        return;
    }

    public final void k(InterfaceC0066p r12) {
        setParentLayoutCoordinates(r12);
        j();
    }

    public final void l() {
        Y0.i r32 = this.f9808y;
        if (r32 != null) goto L5;
        return;
    L5:
        Y0.j r02 = m2getPopupContentSizebOM6tXw();
        if (r02 == null) goto L12;
        u r8 = this.f9801r;
        r8.getClass();
        View r12 = this.f9800q;
        Rect r22 = this.f9791A;
        r12.getWindowVisibleDisplayFrame(r22);
        int r13 = r22.left;
        int r42 = r22.top;
        int r52 = r22.right;
        long r9 = I2.b.g(r52 - r13, r22.bottom - r42);
        kotlin.jvm.internal.w r11 = new kotlin.jvm.internal.w();
        r11.f12980a = 0;
        C0784b r122 = C0784b.f9746l;
        r r132 = new r(r11, this, r32, r9, r02.f7359a);
        this.f9792B.c(this, r122, r132);
        WindowManager.LayoutParams r03 = this.f9803t;
        long r14 = r11.f12980a;
        r03.x = (int) (r14 >> 32);
        r03.y = (int) (r14 & 4294967295L);
        if (this.f9798o.f9814e == false) goto L10;
        r8.a(this, (int) (r9 >> 32), (int) (r9 & 4294967295L));
    L10:
        this.f9802s.updateViewLayout(this, r03);
        return;
    }

    @Override // E0.AbstractC0169a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9792B.d();
        if (this.f9798o.f9812c == true) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT >= 33) goto L8;
        return;
    L8:
        if (this.f9793C != null) goto L10;
        this.f9793C = k.a(this.f9797n);
    L10:
        k.b(this, this.f9793C);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c0.v r02 = this.f9792B;
        C0091p r12 = r02.g;
        if (r12 == null) goto L5;
        r12.d();
    L5:
        r02.b();
        if (Build.VERSION.SDK_INT < 33) goto L8;
        k.c(this, this.f9793C);
    L8:
        this.f9793C = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r52) {
        if (this.f9798o.f9813d == true) goto L7;
        return super.onTouchEvent(r52);
    L7:
        if (r52 != null) goto L9;
    L22:
        if (r52 == null) goto L30;
        if (r52.getAction() != 4) goto L30;
        B5.a r53 = this.f9797n;
        if (r53 == null) goto L28;
        r53.invoke();
    L28:
        return true;
    L30:
        return super.onTouchEvent(r52);
    L9:
        if (r52.getAction() != 0) goto L22;
        if (r52.getX() >= 0.0f) goto L13;
    L18:
        B5.a r54 = this.f9797n;
        if (r54 == null) goto L21;
        r54.invoke();
    L21:
        return true;
    L13:
        if (r52.getX() >= getWidth()) goto L18;
        if (r52.getY() < 0.0f) goto L18;
        if (r52.getY() < getHeight()) goto L22;
        goto L18
    }

    public final void setParentLayoutDirection(Y0.k r12) {
        this.f9805v = r12;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m3setPopupContentSizefhxjrPA(Y0.j r22) {
        this.f9806w.setValue(r22);
    }

    public final void setPositionProvider(v r12) {
        this.f9804u = r12;
    }

    public final void setTestTag(String r12) {
        this.f9799p = r12;
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public AbstractC0169a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int r12) {
    }
}
