package A;

import android.os.Build;
import android.view.View;
import c0.C0777b;
import com.neartrack.familygps.R;
import j1.C1226c;
import java.util.WeakHashMap;
import r.C1585C;
import r1.AbstractC1652j;
import r1.C1653k;

/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: v, reason: collision with root package name */
    public static final WeakHashMap f222v = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0003a f223a;

    /* renamed from: b, reason: collision with root package name */
    public final C0003a f224b;

    /* renamed from: c, reason: collision with root package name */
    public final C0003a f225c;

    /* renamed from: d, reason: collision with root package name */
    public final C0003a f226d;

    /* renamed from: e, reason: collision with root package name */
    public final C0003a f227e;

    /* renamed from: f, reason: collision with root package name */
    public final C0003a f228f;
    public final C0003a g;

    /* renamed from: h, reason: collision with root package name */
    public final C0003a f229h;

    /* renamed from: i, reason: collision with root package name */
    public final C0003a f230i;
    public final t0 j;

    /* renamed from: k, reason: collision with root package name */
    public final r0 f231k;

    /* renamed from: l, reason: collision with root package name */
    public final t0 f232l;

    /* renamed from: m, reason: collision with root package name */
    public final t0 f233m;

    /* renamed from: n, reason: collision with root package name */
    public final t0 f234n;

    /* renamed from: o, reason: collision with root package name */
    public final t0 f235o;

    /* renamed from: p, reason: collision with root package name */
    public final t0 f236p;

    /* renamed from: q, reason: collision with root package name */
    public final t0 f237q;

    /* renamed from: r, reason: collision with root package name */
    public final t0 f238r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f239s;

    /* renamed from: t, reason: collision with root package name */
    public int f240t;

    /* renamed from: u, reason: collision with root package name */
    public final W f241u;

    static {
        f222v = new WeakHashMap();
    }

    public y0(View r17) {
        this.f223a = T.d(4, "captionBar");
        C0003a r12 = T.d(128, "displayCutout");
        this.f224b = r12;
        C0003a r32 = T.d(8, "ime");
        this.f225c = r32;
        C0003a r52 = T.d(32, "mandatorySystemGestures");
        this.f226d = r52;
        this.f227e = T.d(2, "navigationBars");
        boolean r8 = true;
        this.f228f = T.d(1, "statusBars");
        C0003a r6 = T.d(7, "systemBars");
        this.g = r6;
        C0003a r10 = T.d(16, "systemGestures");
        this.f229h = r10;
        C0003a r11 = T.d(64, "tappableElement");
        this.f230i = r11;
        t0 r14 = new t0(AbstractC0005b.l(C1226c.f12667e), "waterfall");
        this.j = r14;
        this.f231k = new r0(new r0(r6, r32), r12);
        new r0(new r0(new r0(r11, r52), r10), r14);
        this.f232l = T.e(4, "captionBarIgnoringVisibility");
        this.f233m = T.e(2, "navigationBarsIgnoringVisibility");
        this.f234n = T.e(1, "statusBarsIgnoringVisibility");
        this.f235o = T.e(7, "systemBarsIgnoringVisibility");
        this.f236p = T.e(64, "tappableElementIgnoringVisibility");
        this.f237q = T.e(8, "imeAnimationTarget");
        this.f238r = T.e(8, "imeAnimationSource");
        Object r13 = r17.getParent();
        Boolean r33 = null;
        if ((r13 instanceof View) == false) goto L5;
        View r15 = (View) r13;
    L6:
        if (r15 == null) goto L8;
        Object r16 = r15.getTag(R.id.consume_window_insets_tag);
    L10:
        if ((r16 instanceof Boolean) == false) goto L12;
        r33 = (Boolean) r16;
    L12:
        if (r33 == null) goto L14;
        r8 = r33.booleanValue();
    L14:
        this.f239s = r8;
        this.f241u = new W(this);
        return;
    L8:
        r16 = null;
        goto L10
    L5:
        r15 = null;
        goto L6
    }

    public static void a(y0 r52, r1.u0 r6) {
        boolean r12 = false;
        r52.f223a.f(r6, 0);
        r52.f225c.f(r6, 0);
        r52.f224b.f(r6, 0);
        r52.f227e.f(r6, 0);
        r52.f228f.f(r6, 0);
        r52.g.f(r6, 0);
        r52.f229h.f(r6, 0);
        r52.f230i.f(r6, 0);
        r52.f226d.f(r6, 0);
        r52.f232l.f(AbstractC0005b.l(r6.f15355a.g(4)));
        r52.f233m.f(AbstractC0005b.l(r6.f15355a.g(2)));
        r52.f234n.f(AbstractC0005b.l(r6.f15355a.g(1)));
        r52.f235o.f(AbstractC0005b.l(r6.f15355a.g(7)));
        r52.f236p.f(AbstractC0005b.l(r6.f15355a.g(64)));
        C1653k r62 = r6.f15355a.e();
        if (r62 != null) goto L5;
    L9:
        Object r53 = c0.m.f9689b;
        monitor-enter(r53);
        C1585C r63 = ((C0777b) c0.m.f9695i.get()).f9658h;     // Catch: Throwable -> L16
        if (r63 == null) goto L18;
        if (r63.h() != true) goto L18;
        r12 = true;
    L18:
        monitor-exit(r53);
        if (r12 == false) goto L26;
        c0.m.a();
        return;
    L26:
        return;
    L16:
        th = move-exception;
        throw th;
    L5:
        if (Build.VERSION.SDK_INT < 30) goto L7;
        C1226c r64 = C1226c.c(AbstractC1652j.b(r62.f15331a));
    L8:
        r52.j.f(AbstractC0005b.l(r64));
        goto L9
    L7:
        r64 = C1226c.f12667e;
        goto L8
    }
}
