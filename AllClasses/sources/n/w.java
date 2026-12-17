package n;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.neartrack.familygps.R;
import java.util.WeakHashMap;
import r1.N;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13584a;

    /* renamed from: b, reason: collision with root package name */
    public final l f13585b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13586c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13587d;

    /* renamed from: e, reason: collision with root package name */
    public View f13588e;

    /* renamed from: f, reason: collision with root package name */
    public int f13589f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public x f13590h;

    /* renamed from: i, reason: collision with root package name */
    public t f13591i;
    public u j;

    /* renamed from: k, reason: collision with root package name */
    public final u f13592k;

    public w(int r22, Context r32, View r42, l r52, boolean r6) {
        this.f13589f = 8388611;
        this.f13592k = new u(this);
        this.f13584a = r32;
        this.f13585b = r52;
        this.f13588e = r42;
        this.f13586c = r6;
        this.f13587d = r22;
    }

    public final t a() {
        if (this.f13591i != null) goto L10;
        Context r12 = this.f13584a;
        Display r02 = ((WindowManager) r12.getSystemService("window")).getDefaultDisplay();
        Point r22 = new Point();
        v.a(r02, r22);
        if (Math.min(r22.x, r22.y) < r12.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) goto L7;
        t r03 = new f(r12, this.f13588e, this.f13587d, this.f13586c);
    L8:
        r03.l(this.f13585b);
        r03.r(this.f13592k);
        r03.n(this.f13588e);
        r03.j(this.f13590h);
        r03.o(this.g);
        r03.p(this.f13589f);
        this.f13591i = r03;
        goto L10
    L7:
        View r8 = this.f13588e;
        Context r7 = this.f13584a;
        boolean r10 = this.f13586c;
        l r9 = this.f13585b;
        r03 = new D(this.f13587d, r7, r8, r9, r10);
    L10:
        return this.f13591i;
    }

    public final boolean b() {
        t r02 = this.f13591i;
        if (r02 != null) goto L5;
    L7:
        return false;
    L5:
        if (r02.c() == false) goto L7;
        return true;
    }

    public void c() {
        this.f13591i = null;
        u r02 = this.j;
        if (r02 == null) goto L6;
        r02.onDismiss();
        return;
    }

    public final void d(int r42, int r52, boolean r6, boolean r7) {
        t r02 = a();
        r02.s(r7);
        if (r6 == false) goto L8;
        int r62 = this.f13589f;
        View r72 = this.f13588e;
        WeakHashMap r12 = N.f15274a;
        if ((Gravity.getAbsoluteGravity(r62, r72.getLayoutDirection()) & 7) != 5) goto L7;
        r42 = r42 - this.f13588e.getWidth();
    L7:
        r02.q(r42);
        r02.t(r52);
        int r63 = (int) ((this.f13584a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
        r02.f13582a = new Rect(r42 - r63, r52 - r63, r42 + r63, r52 + r63);
    L8:
        r02.a();
    }
}
