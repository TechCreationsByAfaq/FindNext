package x1;

import B3.RunnableC0078c;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import o.C1475v0;
import r1.N;

/* loaded from: classes.dex */
public final class g implements View.OnTouchListener {

    /* renamed from: w, reason: collision with root package name */
    public static final int f16801w = 0;

    /* renamed from: a, reason: collision with root package name */
    public final a f16802a;

    /* renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f16803b;

    /* renamed from: c, reason: collision with root package name */
    public final ListView f16804c;

    /* renamed from: d, reason: collision with root package name */
    public RunnableC0078c f16805d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f16806e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f16807f;

    /* renamed from: l, reason: collision with root package name */
    public final int f16808l;

    /* renamed from: m, reason: collision with root package name */
    public final int f16809m;

    /* renamed from: n, reason: collision with root package name */
    public final float[] f16810n;

    /* renamed from: o, reason: collision with root package name */
    public final float[] f16811o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f16812p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f16813q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16814r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f16815s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16816t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f16817u;

    /* renamed from: v, reason: collision with root package name */
    public final C1475v0 f16818v;

    static {
        f16801w = ViewConfiguration.getTapTimeout();
    }

    public g(C1475v0 r13) {
        a r12 = new a();
        r12.f16797e = Long.MIN_VALUE;
        r12.g = -1;
        r12.f16798f = 0;
        this.f16802a = r12;
        this.f16803b = new AccelerateInterpolator();
        float[] r22 = {0.0f, 0.0f};
        this.f16806e = r22;
        float[] r42 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f16807f = r42;
        float[] r52 = {0.0f, 0.0f};
        this.f16810n = r52;
        float[] r6 = {0.0f, 0.0f};
        this.f16811o = r6;
        float[] r02 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f16812p = r02;
        this.f16804c = r13;
        float r8 = ((int) ((1575.0f * Resources.getSystem().getDisplayMetrics().density) + 0.5f)) / 1000.0f;
        r02[0] = r8;
        r02[1] = r8;
        float r03 = ((int) ((r7 * 315.0f) + 0.5f)) / 1000.0f;
        r6[0] = r03;
        r6[1] = r03;
        this.f16808l = 1;
        r42[0] = Float.MAX_VALUE;
        r42[1] = Float.MAX_VALUE;
        r22[0] = 0.2f;
        r22[1] = 0.2f;
        r52[0] = 0.001f;
        r52[1] = 0.001f;
        this.f16809m = f16801w;
        r12.f16793a = 500;
        r12.f16794b = 500;
        this.f16818v = r13;
    }

    public static float b(float r12, float r22, float r32) {
        if (r12 <= r32) goto L6;
        return r32;
    L6:
        if (r12 >= r22) goto L8;
        return r22;
    L8:
        return r12;
    }

    public final float a(int r42, float r52, float r6, float r7) {
        float r02 = b(this.f16806e[r42] * r6, 0.0f, this.f16807f[r42]);
        float r53 = c(r6 - r52, r02) - c(r52, r02);
        AccelerateInterpolator r03 = this.f16803b;
        if (r53 >= 0.0f) goto L6;
        float r54 = -r03.getInterpolation(-r53);
    L8:
        float r55 = b(r54, -1.0f, 1.0f);
    L11:
        if (r55 != 0.0f) goto L13;
        return 0.0f;
    L13:
        float r04 = this.f16810n[r42];
        float r12 = this.f16811o[r42];
        float r43 = this.f16812p[r42];
        float r05 = r04 * r7;
        if (r55 <= 0.0f) goto L18;
        return b(r55 * r05, r12, r43);
    L18:
        return -b((-r55) * r05, r12, r43);
    L6:
        if (r53 <= 0.0f) goto L9;
        r54 = r03.getInterpolation(r53);
        goto L8
    L9:
        r55 = 0.0f;
        goto L11
    }

    public final float c(float r6, float r7) {
        if (r7 != 0.0f) goto L5;
        return 0.0f;
    L5:
        int r12 = this.f16808l;
        if (r12 == 0) goto L16;
        if (r12 == 1) goto L16;
        if (r12 == 2) goto L12;
    L25:
        return 0.0f;
    L12:
        if (r6 >= 0.0f) goto L25;
        return r6 / (-r7);
    L16:
        if (r6 >= r7) goto L25;
        if (r6 < 0.0f) goto L22;
        return 1.0f - (r6 / r7);
    L22:
        if (this.f16816t == false) goto L25;
        if (r12 != 1) goto L25;
        return 1.0f;
    }

    public final void d() {
        int r12 = 0;
        if (this.f16814r == false) goto L5;
        this.f16816t = false;
        return;
    L5:
        a r02 = this.f16802a;
        long r22 = AnimationUtils.currentAnimationTimeMillis();
        int r42 = (int) (r22 - r02.f16797e);
        int r52 = r02.f16794b;
        if (r42 <= r52) goto L8;
        r12 = r52;
    L11:
        r02.f16800i = r12;
        r02.f16799h = r02.a(r22);
        r02.g = r22;
        return;
    L8:
        if (r42 < 0) goto L11;
        r12 = r42;
        goto L11
    }

    public final boolean e() {
        a r02 = this.f16802a;
        float r12 = r02.f16796d;
        int r13 = (int) (r12 / Math.abs(r12));
        Math.abs(r02.f16795c);
        if (r13 == 0) goto L20;
        C1475v0 r22 = this.f16818v;
        int r32 = r22.getCount();
        if (r32 == 0) goto L22;
        int r42 = r22.getChildCount();
        int r52 = r22.getFirstVisiblePosition();
        int r6 = r52 + r42;
        if (r13 <= 0) goto L13;
        if (r6 < r32) goto L19;
        if (r22.getChildAt(r42 - 1).getBottom() > r22.getHeight()) goto L19;
        return false;
    L19:
        return true;
    L13:
        if (r13 >= 0) goto L21;
        if (r52 > 0) goto L19;
        if (r22.getChildAt(0).getTop() < 0) goto L19;
        return false;
    L21:
        return false;
    L22:
        return false;
    L20:
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r8, MotionEvent r9) {
        if (this.f16817u == true) goto L5;
        return false;
    L5:
        int r02 = r9.getActionMasked();
        if (r02 == 0) goto L14;
        if (r02 != 1) goto L9;
    L13:
        d();
    L29:
        return false;
    L9:
        if (r02 != 2) goto L11;
    L15:
        float r03 = r9.getX();
        float r32 = r8.getWidth();
        ListView r42 = this.f16804c;
        float r04 = a(0, r03, r32, r42.getWidth());
        float r82 = a(1, r9.getY(), r8.getHeight(), r42.getHeight());
        a r92 = this.f16802a;
        r92.f16795c = r04;
        r92.f16796d = r82;
        if (this.f16816t == true) goto L29;
        if (e() == false) goto L29;
        if (this.f16805d != null) goto L22;
        this.f16805d = new RunnableC0078c(this, 27);
    L22:
        this.f16816t = true;
        this.f16814r = true;
        if (this.f16813q == true) goto L27;
        int r83 = this.f16809m;
        if (r83 <= 0) goto L27;
        RunnableC0078c r93 = this.f16805d;
        long r52 = r83;
        WeakHashMap r84 = N.f15274a;
        r42.postOnAnimationDelayed(r93, r52);
    L28:
        this.f16813q = true;
    L27:
        this.f16805d.run();
        goto L28
    L11:
        if (r02 == 3) goto L13;
    L14:
        this.f16815s = true;
        this.f16813q = false;
        goto L15
    }
}
