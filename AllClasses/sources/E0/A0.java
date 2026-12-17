package E0;

import S.C0464d;
import S.C0479k0;
import S.C0481l0;
import S.C0488p;
import S.C0501x;

/* loaded from: classes.dex */
public abstract class A0 {

    /* renamed from: a, reason: collision with root package name */
    public static final S.R0 f1701a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final S.R0 f1702b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final S.R0 f1703c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final S.R0 f1704d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final S.R0 f1705e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final S.R0 f1706f = null;
    public static final S.R0 g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final S.R0 f1707h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final S.R0 f1708i = null;
    public static final S.R0 j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final S.R0 f1709k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final S.R0 f1710l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final S.R0 f1711m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final S.R0 f1712n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final S.R0 f1713o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final S.R0 f1714p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final S.R0 f1715q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final S.R0 f1716r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final S.R0 f1717s = null;

    /* renamed from: t, reason: collision with root package name */
    public static final C0501x f1718t = null;

    static {
        f1701a = new S.R0(Z.f1982n);
        f1702b = new S.R0(Z.f1983o);
        f1703c = new S.R0(Z.f1984p);
        f1704d = new S.R0(Z.f1985q);
        f1705e = new S.R0(Z.f1990v);
        f1706f = new S.R0(Z.f1986r);
        g = new S.R0(Z.f1987s);
        f1707h = new S.R0(Z.f1989u);
        f1708i = new S.R0(Z.f1988t);
        j = new S.R0(Z.f1991w);
        f1709k = new S.R0(Z.f1992x);
        f1710l = new S.R0(Z.f1993y);
        f1711m = new S.R0(Z.f1968C);
        f1712n = new S.R0(Z.f1967B);
        f1713o = new S.R0(Z.f1969D);
        f1714p = new S.R0(Z.f1970E);
        f1715q = new S.R0(Z.f1971F);
        f1716r = new S.R0(Z.f1972G);
        f1717s = new S.R0(Z.f1994z);
        f1718t = new C0501x(Z.f1966A);
    }

    public static final void a(D0.j0 r22, C0205o0 r23, a0.a r24, C0488p r25, int r26) {
        r25.U(874662829);
        if (r25.f(r22) == false) goto L5;
        int r10 = 4;
    L6:
        int r102 = r26 | r10;
        if (r25.f(r23) == false) goto L9;
        int r11 = 32;
    L10:
        int r103 = r102 | r11;
        if (r25.h(r24) == false) goto L13;
        int r112 = 256;
    L14:
        int r104 = r103 | r112;
        if ((r104 & 147) == 146) goto L17;
    L20:
        B r113 = (B) r22;
        C0479k0 r12 = f1701a.a(r113.getAccessibilityManager());
        C0479k0 r13 = f1702b.a(r113.getAutofill());
        C0479k0 r14 = f1703c.a(r113.getAutofillTree());
        C0479k0 r7 = f1704d.a(r113.m1getClipboardManager());
        C0479k0 r42 = f1706f.a(r113.getDensity());
        C0479k0 r9 = g.a(r113.getFocusOwner());
        C0479k0 r52 = f1707h.a(r113.getFontLoader());
        r52.f6455f = false;
        C0479k0 r8 = f1708i.a(r113.getFontFamilyResolver());
        r8.f6455f = false;
        C0464d.b(new C0479k0[]{r12, r13, r14, r7, r42, r9, r52, r8, j.a(r113.getHapticFeedBack()), f1709k.a(r113.getInputModeManager()), f1710l.a(r113.getLayoutDirection()), f1711m.a(r113.getTextInputService()), f1712n.a(r113.getSoftwareKeyboardController()), f1713o.a(r113.getTextToolbar()), f1714p.a(r23), f1715q.a(r113.getViewConfiguration()), f1716r.a(r113.getWindowInfo()), f1717s.a(r113.getPointerIconService()), f1705e.a(r113.getGraphicsContext())}, r24, r25, ((r104 >> 3) & 112) | 8);
    L21:
        C0481l0 r6 = r25.s();
        if (r6 == null) goto L25;
        r6.f6460d = new C0173b0(r22, r23, r24, r26, 1);
        return;
    L25:
        return;
    L17:
        if (r25.z() == false) goto L20;
        r25.N();
        goto L21
    L13:
        r112 = 128;
        goto L14
    L9:
        r11 = 16;
        goto L10
    L5:
        r10 = 2;
        goto L6
    }

    public static final void b(String r32) {
        throw new IllegalStateException(("CompositionLocal " + r32 + " not present").toString());
    }
}
