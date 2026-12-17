package b1;

import A.e0;
import A.x0;
import B.C0045n;
import B3.RunnableC0079d;
import D0.AbstractC0124f;
import D0.F;
import D0.j0;
import D0.k0;
import D0.l0;
import E0.A1;
import E0.B;
import E0.Y;
import G.A0;
import N5.q;
import S.C0484n;
import S.InterfaceC0476j;
import T3.A;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.Q;
import c0.u;
import c0.v;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.LinkedHashMap;
import k0.C1243c;
import p5.AbstractC1544j;
import r.w;
import r1.InterfaceC1657o;
import x0.t;

/* loaded from: classes.dex */
public abstract class i extends ViewGroup implements InterfaceC1657o, InterfaceC0476j, k0 {

    /* renamed from: A, reason: collision with root package name */
    public final F f9489A;

    /* renamed from: a, reason: collision with root package name */
    public final w0.d f9490a;

    /* renamed from: b, reason: collision with root package name */
    public final View f9491b;

    /* renamed from: c, reason: collision with root package name */
    public final j0 f9492c;

    /* renamed from: d, reason: collision with root package name */
    public B5.a f9493d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9494e;

    /* renamed from: f, reason: collision with root package name */
    public B5.a f9495f;

    /* renamed from: l, reason: collision with root package name */
    public B5.a f9496l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1006q f9497m;

    /* renamed from: n, reason: collision with root package name */
    public B5.c f9498n;

    /* renamed from: o, reason: collision with root package name */
    public Y0.b f9499o;

    /* renamed from: p, reason: collision with root package name */
    public B5.c f9500p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC0703t f9501q;

    /* renamed from: r, reason: collision with root package name */
    public V1.e f9502r;

    /* renamed from: s, reason: collision with root package name */
    public final h f9503s;

    /* renamed from: t, reason: collision with root package name */
    public final h f9504t;

    /* renamed from: u, reason: collision with root package name */
    public B5.c f9505u;

    /* renamed from: v, reason: collision with root package name */
    public final int[] f9506v;

    /* renamed from: w, reason: collision with root package name */
    public int f9507w;

    /* renamed from: x, reason: collision with root package name */
    public int f9508x;

    /* renamed from: y, reason: collision with root package name */
    public final A0 f9509y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f9510z;

    public i(Context r42, C0484n r52, int r6, w0.d r7, View r8, j0 r9) {
        int r62 = 2;
        int r12 = 0;
        super(r42);
        this.f9490a = r7;
        this.f9491b = r8;
        this.f9492c = r9;
        LinkedHashMap r43 = A1.f1719a;
        setTag(R.id.androidx_compose_ui_view_composition_context, r52);
        setSaveFromParentEnabled(false);
        addView(r8);
        this.f9493d = g.f9485d;
        this.f9495f = g.f9484c;
        this.f9496l = g.f9483b;
        C1003n r44 = C1003n.f11167a;
        this.f9497m = r44;
        this.f9499o = AbstractC0984a.a();
        o r82 = (o) this;
        this.f9503s = new h(r82, 1);
        this.f9504t = new h(r82, r12);
        this.f9506v = new int[2];
        this.f9507w = Integer.MIN_VALUE;
        this.f9508x = Integer.MIN_VALUE;
        this.f9509y = new A0();
        F r53 = new F(3);
        r53.f1071o = r82;
        InterfaceC1006q r45 = K0.k.a(androidx.compose.ui.input.nestedscroll.a.a(r44, j.f9511a, r7), true, C0727a.f9465d);
        t r72 = new t();
        r72.f16773a = new c(r82, 1);
        q r92 = new q();
        q r02 = r72.f16774b;
        if (r02 == null) goto L6;
        r02.f4347b = null;
    L6:
        r72.f16774b = r92;
        r92.f4347b = r72;
        setOnRequestDisallowInterceptTouchEvent$ui_release(r92);
        InterfaceC1006q r46 = androidx.compose.ui.layout.a.d(androidx.compose.ui.draw.a.a(r45.e(r72), new e0(r82, r53, r82, 8)), new b(r82, r53, r62));
        r53.Z(this.f9497m.e(r46));
        this.f9498n = new x0(28, r53, r46);
        r53.W(this.f9499o);
        this.f9500p = new C0045n(r53, 26);
        r53.f1059I = new b(r82, r53, r12);
        r53.f1060J = new c(r82, 0);
        r53.Y(new d(r82, r53, r12));
        this.f9489A = r53;
    }

    private final l0 getSnapshotObserver() {
        if (isAttachedToWindow() == true) goto L5;
        D5.b.P("Expected AndroidViewHolder to be attached when observing reads.");
        throw null;
    L5:
        return ((B) this.f9492c).getSnapshotObserver();
    }

    public static final /* synthetic */ l0 j(o r02) {
        return r02.getSnapshotObserver();
    }

    public static final int k(o r12, int r22, int r32, int r42) {
        if (r42 >= 0) goto L16;
        if (r22 == r32) goto L16;
        if (r42 != (-2)) goto L11;
        if (r32 == Integer.MAX_VALUE) goto L11;
        return View.MeasureSpec.makeMeasureSpec(r32, Integer.MIN_VALUE);
    L11:
        if (r42 != (-1)) goto L19;
        if (r32 == Integer.MAX_VALUE) goto L19;
        return View.MeasureSpec.makeMeasureSpec(r32, 1073741824);
    L19:
        return View.MeasureSpec.makeMeasureSpec(0, 0);
    L16:
        return View.MeasureSpec.makeMeasureSpec(AbstractC0984a.w(r42, r22, r32), 1073741824);
    }

    @Override // r1.InterfaceC1656n
    public final void a(View r12, View r22, int r32, int r42) {
        A0 r23 = this.f9509y;
        if (r42 != 1) goto L5;
        r23.f2318b = r32;
        return;
    L5:
        r23.f2317a = r32;
    }

    @Override // r1.InterfaceC1656n
    public final void b(View r32, int r42) {
        A0 r33 = this.f9509y;
        if (r42 != 1) goto L5;
        r33.f2318b = 0;
        return;
    L5:
        r33.f2317a = 0;
    }

    @Override // r1.InterfaceC1657o
    public final void c(NestedScrollView r7, int r8, int r9, int r10, int r11, int r12, int[] r13) {
        if (this.f9491b.isNestedScrollingEnabled() == true) goto L5;
        return;
    L5:
        float r72 = r8;
        float r82 = -1;
        long r22 = I2.b.j(r72 * r82, r9 * r82);
        long r42 = I2.b.j(r10 * r82, r11 * r82);
        if (r12 != 0) goto L8;
        int r14 = 1;
    L9:
        w0.g r83 = this.f9490a.f16321a;
        w0.g r92 = null;
        if (r83 != null) goto L12;
    L14:
        w0.g r02 = r92;
        if (r02 == null) goto L17;
        long r84 = r02.C(r14, r22, r42);
    L18:
        r13[0] = Y.m(C1243c.d(r84));
        r13[1] = Y.m(C1243c.e(r84));
        return;
    L17:
        r84 = 0;
        goto L18
    L12:
        if (r83.f11180r == false) goto L14;
        r92 = (w0.g) AbstractC0124f.k(r83);
        goto L14
    L8:
        r14 = 2;
        goto L9
    }

    @Override // r1.InterfaceC1656n
    public final void d(int r52, int r6, int[] r7, int r8) {
        if (this.f9491b.isNestedScrollingEnabled() == true) goto L5;
        return;
    L5:
        float r02 = -1;
        long r53 = I2.b.j(r52 * r02, r6 * r02);
        if (r8 != 0) goto L8;
        int r82 = 1;
    L9:
        w0.g r12 = this.f9490a.f16321a;
        w0.g r22 = null;
        if (r12 != null) goto L12;
    L14:
        if (r22 == null) goto L16;
        long r54 = r22.Y(r82, r53);
    L17:
        r7[0] = Y.m(C1243c.d(r54));
        r7[1] = Y.m(C1243c.e(r54));
        return;
    L16:
        r54 = 0;
        goto L17
    L12:
        if (r12.f11180r == false) goto L14;
        r22 = (w0.g) AbstractC0124f.k(r12);
        goto L14
    L8:
        r82 = 2;
        goto L9
    }

    @Override // S.InterfaceC0476j
    public final void e() {
        View r02 = this.f9491b;
        if (r02.getParent() == this) goto L5;
        addView(r02);
        return;
    L5:
        this.f9495f.invoke();
    }

    @Override // r1.InterfaceC1656n
    public final void f(NestedScrollView r7, int r8, int r9, int r10, int r11, int r12) {
        if (this.f9491b.isNestedScrollingEnabled() == true) goto L5;
        return;
    L5:
        float r72 = r8;
        float r82 = -1;
        long r22 = I2.b.j(r72 * r82, r9 * r82);
        long r42 = I2.b.j(r10 * r82, r11 * r82);
        if (r12 != 0) goto L9;
        int r73 = 1;
    L8:
        int r13 = r73;
        w0.g r74 = this.f9490a.f16321a;
        w0.g r83 = null;
        if (r74 != null) goto L13;
    L15:
        w0.g r02 = r83;
        if (r02 == null) goto L19;
        r02.C(r13, r22, r42);
        return;
    L19:
        return;
    L13:
        if (r74.f11180r == false) goto L15;
        r83 = (w0.g) AbstractC0124f.k(r74);
        goto L15
    L9:
        r73 = 2;
        goto L8
    }

    @Override // S.InterfaceC0476j
    public final void g() {
        this.f9496l.invoke();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region r10) {
        if (r10 != null) goto L5;
        return true;
    L5:
        int[] r12 = this.f9506v;
        getLocationInWindow(r12);
        int r42 = r12[0];
        int r52 = r12[1];
        int r6 = getWidth() + r42;
        int r13 = r12[1];
        r10.op(r42, r52, r6, getHeight() + r13, Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final Y0.b getDensity() {
        return this.f9499o;
    }

    public final View getInteropView() {
        return this.f9491b;
    }

    public final F getLayoutNode() {
        return this.f9489A;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams r02 = this.f9491b.getLayoutParams();
        if (r02 == null) goto L5;
        return r02;
    L5:
        return new ViewGroup.LayoutParams(-1, -1);
    }

    public final InterfaceC0703t getLifecycleOwner() {
        return this.f9501q;
    }

    public final InterfaceC1006q getModifier() {
        return this.f9497m;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        A0 r02 = this.f9509y;
        int r12 = r02.f2317a;
        return r02.f2318b | r12;
    }

    public final B5.c getOnDensityChanged$ui_release() {
        return this.f9500p;
    }

    public final B5.c getOnModifierChanged$ui_release() {
        return this.f9498n;
    }

    public final B5.c getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f9505u;
    }

    public final B5.a getRelease() {
        return this.f9496l;
    }

    public final B5.a getReset() {
        return this.f9495f;
    }

    public final V1.e getSavedStateRegistryOwner() {
        return this.f9502r;
    }

    public final B5.a getUpdate() {
        return this.f9493d;
    }

    public final View getView() {
        return this.f9491b;
    }

    @Override // S.InterfaceC0476j
    public final void h() {
        this.f9495f.invoke();
        removeAllViewsInLayout();
    }

    @Override // r1.InterfaceC1656n
    public final boolean i(View r12, View r22, int r32, int r42) {
        if ((r32 & 2) == 0) goto L5;
        return true;
    L5:
        if ((r32 & 1) != 0) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] r22, Rect r32) {
        super.invalidateChildInParent(r22, r32);
        if (this.f9510z == false) goto L5;
        RunnableC0079d r23 = new RunnableC0079d(this.f9504t, 14);
        this.f9491b.postOnAnimation(r23);
        return null;
    L5:
        this.f9489A.z();
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f9491b.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9503s.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View r22, View r32) {
        super.onDescendantInvalidated(r22, r32);
        if (this.f9510z == false) goto L5;
        RunnableC0079d r23 = new RunnableC0079d(this.f9504t, 14);
        this.f9491b.postOnAnimation(r23);
        return;
    L5:
        this.f9489A.z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v r02 = getSnapshotObserver().f1288a;
        U.d r22 = r02.f9726f;
        monitor-enter(r22);
        U.d r03 = r02.f9726f;     // Catch: Throwable -> L31
        int r32 = r03.f6956c;     // Catch: Throwable -> L31
        int r52 = 0;
        int r6 = 0;
    L5:
        if (r52 >= r32) goto L34;
        u r7 = (u) r03.f6954a[r52];     // Catch: Throwable -> L31
        w r8 = (w) r7.f9716f.g(this);     // Catch: Throwable -> L31
        if (r8 != null) goto L9;
    L8:
        int r16 = r52;
    L24:
        if (r7.f9716f.f15093e == 0) goto L26;
        boolean r42 = true;
    L27:
        if (r42 == true) goto L29;
        r6 = r6 + 1;     // Catch: Throwable -> L31
    L33:
        r52 = r16 + 1;     // Catch: Throwable -> L31
        goto L5
    L29:
        if (r6 <= 0) goto L33;
        Object[] r43 = r03.f6954a;     // Catch: Throwable -> L31
        r43[r16 - r6] = r43[r16];     // Catch: Throwable -> L31
        goto L33
    L26:
        r42 = false;
        goto L27
    L9:
        Object[] r9 = r8.f15078b;     // Catch: Throwable -> L31
        int[] r10 = r8.f15079c;     // Catch: Throwable -> L31
        long[] r82 = r8.f15077a;     // Catch: Throwable -> L31
        int r11 = r82.length - 2;
        if (r11 < 0) goto L8;
        int r12 = 0;
    L12:
        long r13 = r82[r12];     // Catch: Throwable -> L31
        r16 = r52;
        if (((((~r13) << 7) & r13) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L21;
        int r53 = 8;
        int r44 = 8 - ((~(r12 - r11)) >>> 31);     // Catch: Throwable -> L31
        int r15 = 0;
    L15:
        if (r15 >= r44) goto L20;
        if ((r13 & 255) >= 128) goto L19;
        int r18 = (r12 << 3) + r15;     // Catch: Throwable -> L31
        Object r54 = r9[r18];     // Catch: Throwable -> L31
        int r182 = r10[r18];     // Catch: Throwable -> L31
        r7.d(this, r54);     // Catch: Throwable -> L31
        r53 = 8;
    L19:
        r13 = r13 >> r53;     // Catch: Throwable -> L31
        r15 = r15 + 1;     // Catch: Throwable -> L31
        goto L15
    L20:
        if (r44 != r53) goto L24;
    L21:
        if (r12 == r11) goto L24;
        r12 = r12 + 1;     // Catch: Throwable -> L31
        r52 = r16;
        goto L12
    L34:
        int r55 = r32 - r6;     // Catch: Throwable -> L31
        AbstractC1544j.c0(r03.f6954a, r55, r32);     // Catch: Throwable -> L31
        r03.f6956c = r55;     // Catch: Throwable -> L31
        monitor-exit(r22);
        return;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
        View r13 = this.f9491b;
        r13.layout(0, 0, r42 - r22, r52 - r32);
    }

    @Override // android.view.View
    public final void onMeasure(int r42, int r52) {
        View r02 = this.f9491b;
        if (r02.getParent() == this) goto L7;
        setMeasuredDimension(View.MeasureSpec.getSize(r42), View.MeasureSpec.getSize(r52));
        return;
    L7:
        if (r02.getVisibility() != 8) goto L10;
        setMeasuredDimension(0, 0);
        return;
    L10:
        r02.measure(r42, r52);
        setMeasuredDimension(r02.getMeasuredWidth(), r02.getMeasuredHeight());
        this.f9507w = r42;
        this.f9508x = r52;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View r8, float r9, float r10, boolean r11) {
        if (this.f9491b.isNestedScrollingEnabled() == true) goto L5;
        return false;
    L5:
        long r42 = A.k(r9 * (-1.0f), r10 * (-1.0f));
        L5.F.x(this.f9490a.c(), null, new e(r11, this, r42, null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View r42, float r52, float r6) {
        if (this.f9491b.isNestedScrollingEnabled() == true) goto L5;
        return false;
    L5:
        long r43 = A.k(r52 * (-1.0f), r6 * (-1.0f));
        L5.F.x(this.f9490a.c(), null, new f(this, r43, null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r12) {
        super.onWindowVisibilityChanged(r12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r32) {
        B5.c r02 = this.f9505u;
        if (r02 == null) goto L5;
        r02.invoke(Boolean.valueOf(r32));
    L5:
        super.requestDisallowInterceptTouchEvent(r32);
    }

    public final void setDensity(Y0.b r22) {
        if (r22 == this.f9499o) goto L8;
        this.f9499o = r22;
        B5.c r02 = this.f9500p;
        if (r02 == null) goto L9;
        r02.invoke(r22);
        return;
    L9:
        return;
    }

    public final void setLifecycleOwner(InterfaceC0703t r22) {
        if (r22 == this.f9501q) goto L6;
        this.f9501q = r22;
        Q.g(this, r22);
        return;
    }

    public final void setModifier(InterfaceC1006q r22) {
        if (r22 == this.f9497m) goto L8;
        this.f9497m = r22;
        B5.c r02 = this.f9498n;
        if (r02 == null) goto L9;
        r02.invoke(r22);
        return;
    L9:
        return;
    }

    public final void setOnDensityChanged$ui_release(B5.c r12) {
        this.f9500p = r12;
    }

    public final void setOnModifierChanged$ui_release(B5.c r12) {
        this.f9498n = r12;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(B5.c r12) {
        this.f9505u = r12;
    }

    public final void setRelease(B5.a r12) {
        this.f9496l = r12;
    }

    public final void setReset(B5.a r12) {
        this.f9495f = r12;
    }

    public final void setSavedStateRegistryOwner(V1.e r22) {
        if (r22 == this.f9502r) goto L6;
        this.f9502r = r22;
        setTag(R.id.view_tree_saved_state_registry_owner, r22);
        return;
    }

    public final void setUpdate(B5.a r12) {
        this.f9493d = r12;
        this.f9494e = true;
        this.f9503s.invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // D0.k0
    public final boolean u() {
        return isAttachedToWindow();
    }
}
