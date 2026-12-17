package r1;

import A.y0;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.neartrack.familygps.R;

/* loaded from: classes.dex */
public final class b0 extends e0 {

    /* renamed from: d, reason: collision with root package name */
    public static final PathInterpolator f15295d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final N1.a f15296e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final DecelerateInterpolator f15297f = null;

    static {
        f15295d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        f15296e = new N1.a(N1.a.f4123c);
        f15297f = new DecelerateInterpolator();
    }

    public static void d(View r22, f0 r32) {
        A.W r02 = i(r22);
        if (r02 == null) goto L8;
        r02.b(r32);
        if (r02.f79b != 0) goto L8;
        return;
    L8:
        if ((r22 instanceof ViewGroup) == false) goto L13;
        ViewGroup r23 = (ViewGroup) r22;
        int r03 = 0;
    L11:
        if (r03 >= r23.getChildCount()) goto L15;
        d(r23.getChildAt(r03), r32);
        r03 = r03 + 1;
        goto L11
    L15:
        return;
    }

    public static void e(View r22, WindowInsets r32, boolean r42) {
        A.W r02 = i(r22);
        int r12 = 0;
        if (r02 == null) goto L11;
        r02.f78a = r32;
        if (r42 == true) goto L11;
        r42 = true;
        r02.f81d = true;
        r02.f82e = true;
        if (r02.f79b == 0) goto L11;
        r42 = false;
    L11:
        if ((r22 instanceof ViewGroup) == false) goto L16;
        ViewGroup r23 = (ViewGroup) r22;
    L14:
        if (r12 >= r23.getChildCount()) goto L18;
        e(r23.getChildAt(r12), r32, r42);
        r12 = r12 + 1;
        goto L14
    L18:
        return;
    }

    public static void f(View r22, u0 r32) {
        A.W r02 = i(r22);
        if (r02 == null) goto L11;
        y0 r12 = r02.f80c;
        y0.a(r12, r32);
        if (r12.f239s == false) goto L8;
        r32 = u0.f15354b;
    L8:
        if (r02.f79b != 0) goto L11;
        return;
    L11:
        if ((r22 instanceof ViewGroup) == false) goto L16;
        ViewGroup r23 = (ViewGroup) r22;
        int r03 = 0;
    L14:
        if (r03 >= r23.getChildCount()) goto L18;
        f(r23.getChildAt(r03), r32);
        r03 = r03 + 1;
        goto L14
    L18:
        return;
    }

    public static void g(View r22) {
        A.W r02 = i(r22);
        int r12 = 0;
        if (r02 == null) goto L8;
        r02.f81d = false;
        if (r02.f79b != 0) goto L8;
        return;
    L8:
        if ((r22 instanceof ViewGroup) == false) goto L13;
        ViewGroup r23 = (ViewGroup) r22;
    L11:
        if (r12 >= r23.getChildCount()) goto L15;
        g(r23.getChildAt(r12));
        r12 = r12 + 1;
        goto L11
    L15:
        return;
    }

    public static WindowInsets h(View r12, WindowInsets r22) {
        if (r12.getTag(R.id.tag_on_apply_window_listener) == null) goto L6;
        return r22;
    L6:
        return r12.onApplyWindowInsets(r22);
    }

    public static A.W i(View r12) {
        Object r13 = r12.getTag(R.id.tag_window_insets_animation_callback);
        if ((r13 instanceof a0) == true) goto L7;
        return null;
    L7:
        return ((a0) r13).f15290a;
    }
}
