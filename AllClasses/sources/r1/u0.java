package r1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j1.C1226c;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: b, reason: collision with root package name */
    public static final u0 f15354b = null;

    /* renamed from: a, reason: collision with root package name */
    public final r0 f15355a;

    static {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        f15354b = q0.f15346q;
        return;
    L5:
        f15354b = r0.f15347b;
    }

    public u0(WindowInsets r32) {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 < 30) goto L6;
        this.f15355a = new q0(this, r32);
        return;
    L6:
        if (r02 < 29) goto L9;
        this.f15355a = new p0(this, r32);
        return;
    L9:
        if (r02 < 28) goto L11;
        this.f15355a = new o0(this, r32);
        return;
    L11:
        this.f15355a = new n0(this, r32);
    }

    public static C1226c a(C1226c r52, int r6, int r7, int r8, int r9) {
        int r02 = Math.max(0, r52.f12668a - r6);
        int r22 = Math.max(0, r52.f12669b - r7);
        int r32 = Math.max(0, r52.f12670c - r8);
        int r12 = Math.max(0, r52.f12671d - r9);
        if (r02 != r6) goto L9;
        if (r22 != r7) goto L9;
        if (r32 != r8) goto L9;
        if (r12 != r9) goto L9;
        return r52;
    L9:
        return C1226c.b(r02, r22, r32, r12);
    }

    public static u0 c(View r22, WindowInsets r32) {
        r32.getClass();
        u0 r02 = new u0(r32);
        if (r22 != null) goto L5;
    L7:
        return r02;
    L5:
        if (r22.isAttachedToWindow() == false) goto L7;
        WeakHashMap r33 = N.f15274a;
        u0 r34 = E.a(r22);
        r0 r12 = r02.f15355a;
        r12.r(r34);
        r12.d(r22.getRootView());
        goto L7
    }

    public final WindowInsets b() {
        r0 r02 = this.f15355a;
        if ((r02 instanceof m0) == true) goto L7;
        return null;
    L7:
        return ((m0) r02).f15338c;
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof u0) == true) goto L9;
        return false;
    L9:
        r0 r23 = ((u0) r22).f15355a;
        return Objects.equals(this.f15355a, r23);
    }

    public final int hashCode() {
        r0 r02 = this.f15355a;
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.hashCode();
    }

    public u0() {
        this.f15355a = new r0(this);
    }
}
