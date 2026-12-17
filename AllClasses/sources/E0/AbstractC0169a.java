package E0;

import A.C0016j;
import B3.C0098x;
import C.C0109k;
import L5.C0292e0;
import S.C0488p;
import S.C0494s0;
import S.EnumC0483m0;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.InterfaceC0703t;
import com.neartrack.familygps.R;
import e0.C0991b;
import e0.InterfaceC1007r;
import java.lang.ref.WeakReference;
import o5.C1511k;
import s5.C1697k;
import s5.InterfaceC1696j;

/* renamed from: E0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0169a extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f1997a;

    /* renamed from: b, reason: collision with root package name */
    public IBinder f1998b;

    /* renamed from: c, reason: collision with root package name */
    public E1 f1999c;

    /* renamed from: d, reason: collision with root package name */
    public S.r f2000d;

    /* renamed from: e, reason: collision with root package name */
    public C0109k f2001e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2002f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f2003l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2004m;

    public AbstractC0169a(Context r42) {
        super(r42, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        E r43 = new E(this, 1);
        addOnAttachStateChangeListener(r43);
        C0098x r02 = new C0098x(1);
        K2.h.z(this).f501a.add(r02);
        this.f2001e = new C0109k(this, r43, r02, 6);
    }

    private final void setParentContext(S.r r22) {
        if (this.f2000d == r22) goto L13;
        this.f2000d = r22;
        if (r22 == null) goto L7;
        this.f1997a = null;
    L7:
        E1 r23 = this.f1999c;
        if (r23 == null) goto L14;
        r23.a();
        this.f1999c = null;
        if (isAttachedToWindow() == false) goto L15;
        c();
        return;
    L15:
        return;
    L14:
        return;
    }

    private final void setPreviousAttachedWindowToken(IBinder r22) {
        if (this.f1998b == r22) goto L6;
        this.f1998b = r22;
        this.f1997a = null;
        return;
    }

    public abstract void a(int r12, C0488p r22);

    @Override // android.view.ViewGroup
    public final void addView(View r12) {
        b();
        super.addView(r12);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View r12, int r22, ViewGroup.LayoutParams r32) {
        b();
        return super.addViewInLayout(r12, r22, r32);
    }

    public final void b() {
        if (this.f2003l == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f1999c == null) goto L11;
        return;
    L11:
        this.f2003l = true;     // Catch: Throwable -> L7
        this.f1999c = G1.a(this, f(), new a0.a(-656146368, new C0016j(this, 6), true));     // Catch: Throwable -> L7
        this.f2003l = false;
        return;
    L7:
        th = move-exception;
        this.f2003l = false;
        throw th;
    }

    public void d(boolean r32, int r42, int r52, int r6, int r7) {
        View r33 = getChildAt(0);
        if (r33 == null) goto L6;
        r33.layout(getPaddingLeft(), getPaddingTop(), (r6 - r42) - getPaddingRight(), (r7 - r52) - getPaddingBottom());
        return;
    }

    public void e(int r6, int r7) {
        View r12 = getChildAt(0);
        if (r12 != null) goto L6;
        super.onMeasure(r6, r7);
        return;
    L6:
        int r22 = Math.max(0, (View.MeasureSpec.getSize(r6) - getPaddingLeft()) - getPaddingRight());
        int r02 = Math.max(0, (View.MeasureSpec.getSize(r7) - getPaddingTop()) - getPaddingBottom());
        r12.measure(View.MeasureSpec.makeMeasureSpec(r22, View.MeasureSpec.getMode(r6)), View.MeasureSpec.makeMeasureSpec(r02, View.MeasureSpec.getMode(r7)));
        int r62 = r12.getMeasuredWidth();
        int r72 = getPaddingLeft() + r62;
        int r63 = getPaddingRight() + r72;
        int r73 = r12.getMeasuredHeight();
        int r03 = getPaddingTop() + r73;
        setMeasuredDimension(r63, getPaddingBottom() + r03);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [S.r] */
    /* JADX WARN: Type inference failed for: r1v1, types: [S.r] */
    /* JADX WARN: Type inference failed for: r1v17, types: [S.s0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [S.r] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [E0.n0] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public final S.r f() {
        int r02 = 2;
        C0494s0 r12 = this.f2000d;
        if (r12 != 0) goto L90;
        r12 = A1.b(this);
        if (r12 != 0) goto L12;
        ViewParent r22 = getParent();
        r12 = r12;
    L8:
        if (r12 != 0) goto L12;
        if ((r22 instanceof View) == false) goto L12;
        S.r r13 = A1.b((View) r22);
        r22 = r22.getParent();
        r12 = r13;
    L12:
        Object r23 = null;
        if (r12 != 0) goto L15;
        r12 = 0;
    L24:
        if (r12 != 0) goto L90;
        WeakReference r14 = this.f1997a;
        if (r14 == null) goto L34;
        S.r r15 = (S.r) r14.get();
        if (r15 == null) goto L34;
        boolean r32 = r15 instanceof C0494s0;
        r12 = r15;
        if (r32 == false) goto L35;
        int r33 = ((EnumC0483m0) ((C0494s0) r15).f6565r.getValue()).compareTo(EnumC0483m0.f6465b);
        r12 = r15;
        if (r33 <= 0) goto L34;
    L35:
        if (r12 != 0) goto L90;
        if (isAttachedToWindow() == false) goto L88;
        Object r16 = getParent();
        View r9 = this;
    L40:
        if ((r16 instanceof View) == false) goto L45;
        View r17 = (View) r16;
        if (r17.getId() == 16908290) goto L45;
        r9 = r17;
        r16 = r17.getParent();
    L45:
        S.r r18 = A1.b(r9);
        if (r18 != null) goto L79;
        ((r1) t1.f2122a.get()).getClass();
        C1697k r19 = C1697k.f15469a;
        C1511k r34 = C0199l0.f2058p;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L50;
        InterfaceC1696j r35 = (InterfaceC1696j) C0199l0.f2058p.getValue();
    L52:
        InterfaceC1696j r36 = r35.plus(r19);
        S.S r42 = (S.S) r36.get(S.Q.f6392b);
        if (r42 == null) goto L62;
        C0203n0 r52 = new C0203n0(r42);
        S.N r43 = (S.N) r52.f2100c;
        Object r6 = r43.f6372c;
        monitor-enter(r6);
        r43.f6371b = false;     // Catch: Throwable -> L59
        ?? r53 = r52;
        monitor-exit(r6);
    L63:
        kotlin.jvm.internal.x r7 = new kotlin.jvm.internal.x();
        InterfaceC1696j r44 = (InterfaceC1007r) r36.get(C0991b.f11155u);
        if (r44 != null) goto L66;
        r44 = new O0();
        r7.f12981a = r44;
    L66:
        if (r53 == 0) goto L68;
        r19 = r53;
    L68:
        InterfaceC1696j r110 = r36.plus(r19).plus(r44);
        C0494s0 r11 = new C0494s0(r110);
        r11.B();
        Q5.c r45 = L5.F.b(r110);
        InterfaceC0703t r111 = androidx.lifecycle.Q.d(r9);
        if (r111 == null) goto L71;
        C0705v r112 = r111.h();
    L72:
        if (r112 == null) goto L74;
        r9.addOnAttachStateChangeListener(new u1(r9, r11));
        r112.a(new y1(r45, r53, r11, r7, r9));
        r9.setTag(R.id.androidx_compose_ui_view_composition_context, r11);
        C0292e0 r113 = C0292e0.f3593a;
        Handler r37 = r9.getHandler();
        int r54 = M5.e.f4069a;
        r9.addOnAttachStateChangeListener(new E(L5.F.x(r113, new M5.d(r37, "windowRecomposer cleanup", false).f4068d, new s1(r11, r9, null), 2), r02));
        r12 = r11;
    L82:
        if (((EnumC0483m0) r12.f6565r.getValue()).compareTo(EnumC0483m0.f6465b) <= 0) goto L84;
        r23 = r12;
    L84:
        if (r23 == null) goto L90;
        this.f1997a = new WeakReference(r23);
        goto L90
    L74:
        D5.b.Q("ViewTreeLifecycleOwner not found from " + r9);
        throw null;
    L71:
        r112 = null;
    L59:
        th = move-exception;
        throw th;
    L62:
        r53 = 0;
        goto L63
    L50:
        r35 = (InterfaceC1696j) C0199l0.f2059q.get();
        if (r35 != null) goto L52;
        throw new IllegalStateException("no AndroidUiDispatcher for this thread");
    L79:
        if ((r18 instanceof C0494s0) == false) goto L87;
        r12 = (C0494s0) r18;
        goto L82
    L87:
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    L88:
        D5.b.P("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
        throw null;
    L34:
        r12 = 0;
        goto L35
    L15:
        if ((r12 instanceof C0494s0) == true) goto L17;
    L20:
        Object r38 = r12;
    L21:
        if (r38 == null) goto L24;
        this.f1997a = new WeakReference(r38);
        goto L24
    L17:
        if (((EnumC0483m0) r12.f6565r.getValue()).compareTo(EnumC0483m0.f6465b) > 0) goto L20;
        r38 = null;
    L90:
        return r12;
    }

    public final boolean getHasComposition() {
        if (this.f1999c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f2002f;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        if (this.f2004m == true) goto L5;
    L8:
        return true;
    L5:
        if (super.isTransitionGroup() == true) goto L8;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow() == false) goto L6;
        c();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
        d(r12, r22, r32, r42, r52);
    }

    @Override // android.view.View
    public final void onMeasure(int r12, int r22) {
        c();
        e(r12, r22);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int r22) {
        View r02 = getChildAt(0);
        if (r02 == null) goto L7;
        r02.setLayoutDirection(r22);
        return;
    }

    public final void setParentCompositionContext(S.r r12) {
        setParentContext(r12);
    }

    public final void setShowLayoutBounds(boolean r22) {
        this.f2002f = r22;
        KeyEvent.Callback r02 = getChildAt(0);
        if (r02 == null) goto L6;
        ((B) ((D0.j0) r02)).setShowLayoutBounds(r22);
        return;
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean r12) {
        super.setTransitionGroup(r12);
        this.f2004m = true;
    }

    public final void setViewCompositionStrategy(h1 r42) {
        C0109k r02 = this.f2001e;
        if (r02 == null) goto L5;
        r02.invoke();
    L5:
        ((Y) r42).getClass();
        E r43 = new E(this, 1);
        addOnAttachStateChangeListener(r43);
        C0098x r03 = new C0098x(1);
        K2.h.z(this).f501a.add(r03);
        this.f2001e = new C0109k(this, r43, r03, 6);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View r12, int r22) {
        b();
        super.addView(r12, r22);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View r12, int r22, ViewGroup.LayoutParams r32, boolean r42) {
        b();
        return super.addViewInLayout(r12, r22, r32, r42);
    }

    @Override // android.view.ViewGroup
    public final void addView(View r12, int r22, int r32) {
        b();
        super.addView(r12, r22, r32);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View r12, ViewGroup.LayoutParams r22) {
        b();
        super.addView(r12, r22);
    }

    @Override // android.view.ViewGroup
    public final void addView(View r12, int r22, ViewGroup.LayoutParams r32) {
        b();
        super.addView(r12, r22, r32);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
