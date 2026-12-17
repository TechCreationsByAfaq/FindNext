package K0;

import java.util.ArrayList;
import java.util.List;
import o5.C1514n;
import o5.InterfaceC1503c;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final q f3382b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final q f3383c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final q f3384d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final q f3385e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final q f3386f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final q f3387l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final q f3388m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final q f3389n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final q f3390o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final q f3391p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final q f3392q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final q f3393r = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3394a;

    static {
        f3382b = new q(2, 0);
        f3383c = new q(2, 1);
        f3384d = new q(2, 2);
        f3385e = new q(2, 3);
        f3386f = new q(2, 4);
        f3387l = new q(2, 5);
        f3388m = new q(2, 6);
        f3389n = new q(2, 7);
        f3390o = new q(2, 8);
        f3391p = new q(2, 9);
        f3392q = new q(2, 10);
        f3393r = new q(2, 11);
    }

    public /* synthetic */ q(int r12, int r22) {
        this.f3394a = r22;
        super(r12);
    }

    @Override // B5.e
    public final Object invoke(Object r32, Object r42) {
        switch(this.f3394a) {
            case 0: goto L38;
            case 1: goto L36;
            case 2: goto L34;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L26;
            case 7: goto L22;
            case 8: goto L20;
            case 9: goto L18;
            case 10: goto L7;
            default: goto L4;
        };
    L4:
        if (r32 == null) goto L6;
        return r32;
    L6:
        return r42;
    L7:
        a r33 = (a) r32;
        a r43 = (a) r42;
        if (r33 == null) goto L11;
        String r12 = r33.f3330a;
        if (r12 == null) goto L11;
    L12:
        if (r33 == null) goto L15;
        InterfaceC1503c r34 = r33.f3331b;
        if (r34 == null) goto L15;
    L17:
        return new a(r12, r34);
    L15:
        r34 = r43.f3331b;
    L11:
        r12 = r43.f3330a;
        goto L12
    L18:
        Boolean r35 = (Boolean) r32;
        ((Boolean) r42).booleanValue();
        return r35;
    L20:
        Float r36 = (Float) r32;
        ((Number) r42).floatValue();
        return r36;
    L22:
        List r37 = (List) r32;
        List r44 = (List) r42;
        if (r37 == null) goto L43;
        ArrayList r38 = AbstractC1545k.L0(r37);
        r38.addAll(r44);
        return r38;
    L43:
        return r44;
    L26:
        String r45 = (String) r42;
        return (String) r32;
    L28:
        g r39 = (g) r32;
        int r46 = ((g) r42).f3338a;
        return r39;
    L30:
        String r310 = (String) r32;
        String r47 = (String) r42;
        throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
    L32:
        C1514n r311 = (C1514n) r32;
        C1514n r48 = (C1514n) r42;
        throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
    L34:
        C1514n r312 = (C1514n) r32;
        C1514n r49 = (C1514n) r42;
        throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
    L36:
        C1514n r410 = (C1514n) r42;
        return (C1514n) r32;
    L38:
        List r313 = (List) r32;
        List r411 = (List) r42;
        if (r313 == null) goto L44;
        ArrayList r314 = AbstractC1545k.L0(r313);
        r314.addAll(r411);
        return r314;
    L44:
        return r411;
    }
}
