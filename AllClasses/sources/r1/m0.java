package r1;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j1.C1226c;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class m0 extends r0 {

    /* renamed from: h, reason: collision with root package name */
    public static boolean f15334h = false;

    /* renamed from: i, reason: collision with root package name */
    public static Method f15335i;
    public static Class j;

    /* renamed from: k, reason: collision with root package name */
    public static Field f15336k;

    /* renamed from: l, reason: collision with root package name */
    public static Field f15337l;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f15338c;

    /* renamed from: d, reason: collision with root package name */
    public C1226c[] f15339d;

    /* renamed from: e, reason: collision with root package name */
    public C1226c f15340e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f15341f;
    public C1226c g;

    public m0(u0 r12, WindowInsets r22) {
        super(r12);
        this.f15340e = null;
        this.f15338c = r22;
    }

    private C1226c t(int r42, boolean r52) {
        C1226c r02 = C1226c.f12667e;
        int r12 = 1;
    L4:
        if (r12 > 256) goto L10;
        if ((r42 & r12) == 0) goto L9;
        r02 = C1226c.a(r02, u(r12, r52));
    L9:
        r12 = r12 << 1;
        goto L4
    L10:
        return r02;
    }

    private C1226c v() {
        u0 r02 = this.f15341f;
        if (r02 == null) goto L7;
        return r02.f15355a.i();
    L7:
        return C1226c.f12667e;
    }

    private C1226c w(View r6) {
        if (Build.VERSION.SDK_INT >= 30) goto L28;
        if (f15334h == true) goto L7;
        y();
    L7:
        Method r12 = f15335i;
        if (r12 != null) goto L10;
    L26:
        return null;
    L10:
        if (j == null) goto L26;
        if (f15336k == null) goto L26;
        Object r62 = r12.invoke(r6, new Object[0]);     // Catch: ReflectiveOperationException -> L19
        if (r62 != null) goto L21;
        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());     // Catch: ReflectiveOperationException -> L19
        return null;
    L21:
        Rect r63 = (Rect) f15336k.get(f15337l.get(r62));     // Catch: ReflectiveOperationException -> L19
        if (r63 != null) goto L24;
        return null;
    L24:
        return C1226c.b(r63.left, r63.top, r63.right, r63.bottom);
    L19:
        e = move-exception;
        Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        goto L26
    L28:
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    private static void y() {
        f15335i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);     // Catch: ReflectiveOperationException -> L5
        Class<?> r12 = Class.forName("android.view.View$AttachInfo");     // Catch: ReflectiveOperationException -> L5
        j = r12;     // Catch: ReflectiveOperationException -> L5
        f15336k = r12.getDeclaredField("mVisibleInsets");     // Catch: ReflectiveOperationException -> L5
        f15337l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");     // Catch: ReflectiveOperationException -> L5
        f15336k.setAccessible(true);     // Catch: ReflectiveOperationException -> L5
        f15337l.setAccessible(true);     // Catch: ReflectiveOperationException -> L5
    L7:
        f15334h = true;
        return;
    L5:
        e = move-exception;
        Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        goto L7
    }

    @Override // r1.r0
    public void d(View r12) {
        C1226c r13 = w(r12);
        if (r13 != null) goto L5;
        r13 = C1226c.f12667e;
    L5:
        z(r13);
    }

    @Override // r1.r0
    public boolean equals(Object r22) {
        if (super.equals(r22) == true) goto L7;
        return false;
    L7:
        return Objects.equals(this.g, ((m0) r22).g);
    }

    @Override // r1.r0
    public C1226c f(int r22) {
        return t(r22, false);
    }

    @Override // r1.r0
    public C1226c g(int r22) {
        return t(r22, true);
    }

    @Override // r1.r0
    public final C1226c k() {
        if (this.f15340e != null) goto L6;
        WindowInsets r02 = this.f15338c;
        this.f15340e = C1226c.b(r02.getSystemWindowInsetLeft(), r02.getSystemWindowInsetTop(), r02.getSystemWindowInsetRight(), r02.getSystemWindowInsetBottom());
    L6:
        return this.f15340e;
    }

    @Override // r1.r0
    public u0 m(int r42, int r52, int r6, int r7) {
        u0 r02 = u0.c(null, this.f15338c);
        int r12 = Build.VERSION.SDK_INT;
        if (r12 < 30) goto L6;
        l0 r13 = new k0(r02);
    L9:
        r13.g(u0.a(k(), r42, r52, r6, r7));
        r13.e(u0.a(i(), r42, r52, r6, r7));
        return r13.b();
    L6:
        if (r12 < 29) goto L8;
        r13 = new j0(r02);
        goto L9
    L8:
        r13 = new h0(r02);
        goto L9
    }

    @Override // r1.r0
    public boolean o() {
        return this.f15338c.isRound();
    }

    @Override // r1.r0
    public boolean p(int r42) {
        int r12 = 1;
    L4:
        if (r12 > 256) goto L13;
        if ((r42 & r12) == 0) goto L12;
        if (x(r12) == true) goto L12;
        return false;
    L12:
        r12 = r12 << 1;
        goto L4
    L13:
        return true;
    }

    @Override // r1.r0
    public void q(C1226c[] r12) {
        this.f15339d = r12;
    }

    @Override // r1.r0
    public void r(u0 r12) {
        this.f15341f = r12;
    }

    public C1226c u(int r6, boolean r7) {
        int r12 = 0;
        if (r6 == 1) goto L72;
        C1226c r22 = null;
        if (r6 == 2) goto L61;
        C1226c r02 = C1226c.f12667e;
        if (r6 != 8) goto L9;
        C1226c[] r62 = this.f15339d;
        if (r62 == null) goto L46;
        r22 = r62[D5.b.D(8)];
    L46:
        if (r22 == null) goto L48;
        return r22;
    L48:
        C1226c r63 = k();
        C1226c r72 = v();
        int r64 = r63.f12671d;
        if (r64 > r72.f12671d) goto L51;
        C1226c r65 = this.g;
        if (r65 != null) goto L55;
    L60:
        return r02;
    L55:
        if (r65.equals(r02) == true) goto L60;
        int r66 = this.g.f12671d;
        if (r66 <= r72.f12671d) goto L60;
        return C1226c.b(0, 0, 0, r66);
    L51:
        return C1226c.b(0, 0, 0, r64);
    L9:
        if (r6 == 16) goto L42;
        if (r6 == 32) goto L40;
        if (r6 == 64) goto L38;
        if (r6 == 128) goto L17;
        return r02;
    L17:
        u0 r67 = this.f15341f;
        if (r67 == null) goto L20;
        C1653k r68 = r67.f15355a.e();
    L21:
        if (r68 == null) goto L36;
        int r73 = Build.VERSION.SDK_INT;
        if (r73 < 28) goto L25;
        int r23 = AbstractC1651i.d(r68.f15331a);
    L26:
        if (r73 < 28) goto L28;
        int r32 = AbstractC1651i.f(r68.f15331a);
    L29:
        if (r73 < 28) goto L31;
        int r42 = AbstractC1651i.e(r68.f15331a);
    L32:
        if (r73 < 28) goto L35;
        r12 = AbstractC1651i.c(r68.f15331a);
    L35:
        return C1226c.b(r23, r32, r42, r12);
    L31:
        r42 = 0;
        goto L32
    L28:
        r32 = 0;
        goto L29
    L25:
        r23 = 0;
        goto L26
    L36:
        return r02;
    L20:
        r68 = e();
        goto L21
    L38:
        return l();
    L40:
        return h();
    L42:
        return j();
    L61:
        if (r7 == false) goto L64;
        C1226c r69 = v();
        C1226c r74 = i();
        return C1226c.b(Math.max(r69.f12668a, r74.f12668a), 0, Math.max(r69.f12670c, r74.f12670c), Math.max(r69.f12671d, r74.f12671d));
    L64:
        C1226c r610 = k();
        u0 r75 = this.f15341f;
        if (r75 == null) goto L67;
        r22 = r75.f15355a.i();
    L67:
        int r76 = r610.f12671d;
        if (r22 == null) goto L71;
        r76 = Math.min(r76, r22.f12671d);
    L71:
        return C1226c.b(r610.f12668a, 0, r610.f12670c, r76);
    L72:
        if (r7 == false) goto L76;
        return C1226c.b(0, Math.max(v().f12669b, k().f12669b), 0, 0);
    L76:
        return C1226c.b(0, k().f12669b, 0, 0);
    }

    public boolean x(int r42) {
        if (r42 == 1) goto L15;
        if (r42 == 2) goto L15;
        if (r42 != 4) goto L9;
        return false;
    L9:
        if (r42 == 8) goto L15;
        if (r42 == 128) goto L15;
        return true;
    L15:
        return !u(r42, false).equals(C1226c.f12667e);
    }

    public void z(C1226c r12) {
        this.g = r12;
    }
}
