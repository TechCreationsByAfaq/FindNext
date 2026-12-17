package k;

import B3.RunnableC0078c;
import Y1.q;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.StateSet;
import i1.AbstractC1185b;
import k1.AbstractC1247a;
import k1.AbstractC1248b;
import o.Q0;
import org.xmlpull.v1.XmlPullParserException;
import s5.AbstractC1693g;

/* renamed from: k.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1240e extends Drawable implements Drawable.Callback {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f12847y = 0;

    /* renamed from: a, reason: collision with root package name */
    public C1237b f12848a;

    /* renamed from: b, reason: collision with root package name */
    public Rect f12849b;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f12850c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f12851d;

    /* renamed from: e, reason: collision with root package name */
    public int f12852e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12853f;

    /* renamed from: l, reason: collision with root package name */
    public int f12854l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12855m;

    /* renamed from: n, reason: collision with root package name */
    public RunnableC0078c f12856n;

    /* renamed from: o, reason: collision with root package name */
    public long f12857o;

    /* renamed from: p, reason: collision with root package name */
    public long f12858p;

    /* renamed from: q, reason: collision with root package name */
    public Y1.b f12859q;

    /* renamed from: r, reason: collision with root package name */
    public C1237b f12860r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f12861s;

    /* renamed from: t, reason: collision with root package name */
    public C1237b f12862t;

    /* renamed from: u, reason: collision with root package name */
    public AbstractC1693g f12863u;

    /* renamed from: v, reason: collision with root package name */
    public int f12864v;

    /* renamed from: w, reason: collision with root package name */
    public int f12865w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f12866x;

    public C1240e(C1237b r22, Resources r32) {
        this.f12852e = 255;
        this.f12854l = -1;
        this.f12864v = -1;
        this.f12865w = -1;
        i(new C1237b(r22, this, r32));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static C1240e c(Context r20, Resources r21, XmlResourceParser r22, AttributeSet r23, Resources.Theme r24) {
        Context r02 = r20;
        Resources r12 = r21;
        XmlResourceParser r25 = r22;
        String r52 = r22.getName();
        if (r52.equals("animated-selector") == false) goto L101;
        C1240e r53 = new C1240e(null, null);
        TypedArray r7 = AbstractC1185b.g(r12, r24, r23, l.c.f12983a);
        int r8 = 1;
        r53.setVisible(r7.getBoolean(1, true), true);
        C1237b r9 = r53.f12862t;
        r9.f12822d |= l.b.b(r7);
        int r11 = 2;
        r9.f12826i = r7.getBoolean(2, r9.f12826i);
        int r122 = 3;
        r9.f12828l = r7.getBoolean(3, r9.f12828l);
        r9.f12841y = r7.getInt(4, r9.f12841y);
        r9.f12842z = r7.getInt(5, r9.f12842z);
        boolean r10 = false;
        r53.setDither(r7.getBoolean(0, r9.f12839w));
        C1237b r92 = r53.f12848a;
        if (r12 == null) goto L12;
        r92.f12820b = r12;
        int r14 = r21.getDisplayMetrics().densityDpi;
        if (r14 != 0) goto L9;
        r14 = 160;
    L9:
        int r15 = r92.f12821c;
        r92.f12821c = r14;
        if (r15 == r14) goto L13;
        r92.f12829m = false;
        r92.j = false;
    L13:
        r7.recycle();
        int r72 = r22.getDepth() + 1;
    L14:
        int r93 = r22.next();
        if (r93 == r8) goto L98;
        int r142 = r22.getDepth();
        if (r142 >= r72) goto L19;
        if (r93 == r122) goto L98;
    L19:
        if (r93 != r11) goto L14;
        if (r142 > r72) goto L14;
        if (r22.getName().equals("item") == false) goto L63;
        TypedArray r94 = AbstractC1185b.g(r12, r24, r23, l.c.f12984b);
        int r152 = r94.getResourceId(r10 ? 1 : 0, r10 ? 1 : 0);
        int r143 = r94.getResourceId(r8, -1);
        if (r143 <= 0) goto L28;
        Drawable r6 = Q0.d().f(r02, r143);
    L29:
        r94.recycle();
        int r95 = r23.getAttributeCount();
        int[] r144 = new int[r95];
        int r82 = r10 ? 1 : 0;
        int r123 = r82;
    L30:
        if (r123 >= r95) goto L43;
        int r112 = r23.getAttributeNameResource(r123);
        if (r112 == 0) goto L42;
        if (r112 == 16842960) goto L42;
        if (r112 == 16843161) goto L42;
        int r13 = r82 + 1;
        if (r23.getAttributeBooleanValue(r123, r10) == true) goto L41;
        r112 = -r112;
    L41:
        r144[r82] = r112;
        r82 = r13;
    L42:
        r123 = r123 + 1;
        goto L30
    L43:
        int[] r83 = StateSet.trimStateSet(r144, r82);
        if (r6 != null) goto L56;
    L45:
        int r62 = r22.next();
        if (r62 == 4) goto L45;
        if (r62 != 2) goto L55;
        if (r22.getName().equals("vector") == false) goto L53;
        r6 = new q();
        r6.inflate(r12, r25, r23, r24);
        goto L56
    L53:
        r6 = l.b.a(r21, r22, r23, r24);
        goto L56
    L55:
        throw new XmlPullParserException(r22.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    L56:
        if (r6 == null) goto L61;
        C1237b r96 = r53.f12862t;
        int r63 = r96.a(r6);
        r96.f12816H[r63] = r83;
        r96.f12818J.f(r63, Integer.valueOf(r152));
    L58:
        r8 = 1;
    L59:
        r11 = 2;
        r122 = 3;
        goto L14
    L61:
        throw new XmlPullParserException(r22.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    L28:
        r6 = null;
        goto L29
    L63:
        if (r22.getName().equals("transition") == false) goto L97;
        TypedArray r64 = AbstractC1185b.g(r12, r24, r23, l.c.f12985c);
        int r97 = r64.getResourceId(2, -1);
        int r113 = r64.getResourceId(1, -1);
        int r124 = r64.getResourceId(r10 ? 1 : 0, -1);
        if (r124 <= 0) goto L68;
        Drawable r125 = Q0.d().f(r02, r124);
    L69:
        boolean r153 = r64.getBoolean(3, r10);
        r64.recycle();
        if (r125 != null) goto L82;
    L71:
        int r126 = r22.next();
        if (r126 == 4) goto L71;
        if (r126 != 2) goto L81;
        if (r22.getName().equals("animated-vector") == false) goto L79;
        r125 = new Y1.e(r02);
        r125.inflate(r12, r25, r23, r24);
        goto L82
    L79:
        r125 = l.b.a(r21, r22, r23, r24);
        goto L82
    L81:
        throw new XmlPullParserException(r22.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
    L82:
        if (r125 == null) goto L96;
        if (r97 == (-1)) goto L94;
        if (r113 == (-1)) goto L94;
        C1237b r65 = r53.f12862t;
        int r84 = r65.a(r125);
        long r132 = r97;
        long r114 = r113;
        long r98 = (r132 << 32) | r114;
        if (r153 == false) goto L88;
        long r16 = 8589934592L;
    L89:
        long r17 = r84;
        r65.f12817I.a(r98, Long.valueOf(r17 | r16));
        if (r153 == false) goto L92;
        r65.f12817I.a((r114 << 32) | r132, Long.valueOf((r17 | 4294967296L) | r16));
    L92:
        r02 = r20;
        r12 = r21;
        r25 = r22;
        r8 = 1;
        r10 = false;
        goto L59
    L88:
        r16 = 0;
    L94:
        throw new XmlPullParserException(r22.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    L96:
        throw new XmlPullParserException(r22.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
    L68:
        r125 = null;
        goto L69
    L97:
        r02 = r20;
        r12 = r21;
        r25 = r22;
    L98:
        r53.onStateChange(r53.getState());
        return r53;
    L12:
        r92.getClass();
        goto L13
    L101:
        throw new XmlPullParserException(r22.getPositionDescription() + ": invalid animated-selector tag " + r52);
    }

    public final void a(boolean r14) {
        boolean r02 = true;
        this.f12853f = true;
        long r12 = SystemClock.uptimeMillis();
        Drawable r32 = this.f12850c;
        if (r32 == null) goto L10;
        long r9 = this.f12857o;
        if (r9 != 0) goto L7;
    L11:
        boolean r33 = false;
    L12:
        Drawable r92 = this.f12851d;
        if (r92 == null) goto L20;
        long r10 = this.f12858p;
        if (r10 != 0) goto L17;
    L21:
        r02 = r33;
    L22:
        if (r14 == false) goto L26;
        if (r02 == false) goto L27;
        scheduleSelf(this.f12856n, r12 + 16);
        return;
    L27:
        return;
    L26:
        return;
    L17:
        if (r10 > r12) goto L19;
        r92.setVisible(false, false);
        this.f12851d = null;
        this.f12858p = 0;
        goto L21
    L19:
        r92.setAlpha(((((int) ((r10 - r12) * 255)) / this.f12848a.f12842z) * this.f12852e) / 255);
        goto L22
    L20:
        this.f12858p = 0;
        goto L21
    L7:
        if (r9 > r12) goto L9;
        r32.setAlpha(this.f12852e);
        this.f12857o = 0;
        goto L11
    L9:
        r32.setAlpha(((255 - (((int) ((r9 - r12) * 255)) / this.f12848a.f12841y)) * this.f12852e) / 255);
        r33 = true;
        goto L12
    L10:
        this.f12857o = 0;
        goto L11
    }

    @Override // android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme r12) {
        b(r12);
        onStateChange(getState());
    }

    public final void b(Resources.Theme r8) {
        C1237b r02 = this.f12848a;
        if (r8 == null) goto L20;
        r02.c();
        int r12 = r02.f12825h;
        Drawable[] r22 = r02.g;
        int r42 = 0;
    L5:
        if (r42 >= r12) goto L12;
        Drawable r52 = r22[r42];
        if (r52 == null) goto L11;
        if (AbstractC1247a.b(r52) == false) goto L11;
        AbstractC1247a.a(r22[r42], r8);
        r02.f12823e |= r22[r42].getChangingConfigurations();
    L11:
        r42 = r42 + 1;
        goto L5
    L12:
        Resources r82 = r8.getResources();
        if (r82 == null) goto L26;
        r02.f12820b = r82;
        int r83 = r82.getDisplayMetrics().densityDpi;
        if (r83 != 0) goto L17;
        r83 = 160;
    L17:
        int r13 = r02.f12821c;
        r02.f12821c = r83;
        if (r13 == r83) goto L27;
        r02.f12829m = false;
        r02.j = false;
        return;
    L27:
        return;
    L26:
        return;
    L20:
        r02.getClass();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.f12848a.canApplyTheme();
    }

    public final void d(Drawable r6) {
        if (this.f12859q != null) goto L5;
        this.f12859q = new Y1.b();
    L5:
        Y1.b r02 = this.f12859q;
        r02.f7379b = r6.getCallback();
        r6.setCallback(r02);
    L11:
        th = move-exception;
        Y1.b r22 = this.f12859q;
        Drawable.Callback r32 = (Drawable.Callback) r22.f7379b;
        r22.f7379b = null;
        r6.setCallback(r32);
        throw th;
    L7:
        if (this.f12848a.f12841y <= 0) goto L9;
    L13:
        C1237b r12 = this.f12848a;     // Catch: Throwable -> L11
        if (r12.f12811C == false) goto L17;
        r6.setColorFilter(r12.f12810B);     // Catch: Throwable -> L11
    L22:
        r6.setVisible(isVisible(), true);     // Catch: Throwable -> L11
        r6.setDither(this.f12848a.f12839w);     // Catch: Throwable -> L11
        r6.setState(getState());     // Catch: Throwable -> L11
        r6.setLevel(getLevel());     // Catch: Throwable -> L11
        r6.setBounds(getBounds());     // Catch: Throwable -> L11
        AbstractC1248b.b(r6, AbstractC1248b.a(this));     // Catch: Throwable -> L11
        r6.setAutoMirrored(this.f12848a.f12809A);     // Catch: Throwable -> L11
        Rect r13 = this.f12849b;     // Catch: Throwable -> L11
        if (r13 == null) goto L25;
        AbstractC1247a.f(r6, r13.left, r13.top, r13.right, r13.bottom);     // Catch: Throwable -> L11
    L25:
        Y1.b r14 = this.f12859q;
        Drawable.Callback r23 = (Drawable.Callback) r14.f7379b;
        r14.f7379b = null;
        r6.setCallback(r23);
        return;
    L17:
        if (r12.f12814F == false) goto L19;
        AbstractC1247a.h(r6, r12.f12812D);     // Catch: Throwable -> L11
    L19:
        C1237b r15 = this.f12848a;     // Catch: Throwable -> L11
        if (r15.f12815G == false) goto L22;
        AbstractC1247a.i(r6, r15.f12813E);     // Catch: Throwable -> L11
        goto L22
    L9:
        if (this.f12853f == false) goto L13;
        r6.setAlpha(this.f12852e);     // Catch: Throwable -> L11
        goto L13
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r22) {
        Drawable r02 = this.f12850c;
        if (r02 == null) goto L5;
        r02.draw(r22);
    L5:
        Drawable r03 = this.f12851d;
        if (r03 == null) goto L9;
        r03.draw(r22);
        return;
    }

    public final void e() {
        Drawable r02 = this.f12851d;
        boolean r12 = true;
        if (r02 == null) goto L5;
        r02.jumpToCurrentState();
        this.f12851d = null;
        boolean r03 = true;
    L6:
        Drawable r22 = this.f12850c;
        if (r22 == null) goto L12;
        r22.jumpToCurrentState();
        if (this.f12853f == false) goto L12;
        this.f12850c.setAlpha(this.f12852e);
    L12:
        if (this.f12858p == 0) goto L15;
        this.f12858p = 0;
        r03 = true;
    L15:
        if (this.f12857o == 0) goto L17;
        this.f12857o = 0;
    L18:
        if (r12 == false) goto L21;
        invalidateSelf();
        return;
    L21:
        return;
    L17:
        r12 = r03;
        goto L18
    L5:
        r03 = false;
        goto L6
    }

    public final Drawable f() {
        if (this.f12855m == false) goto L5;
    L7:
        return this;
    L5:
        if (super.mutate() != this) goto L7;
        C1237b r02 = new C1237b(this.f12862t, this, null);
        r02.f12817I = r02.f12817I.b();
        r02.f12818J = r02.f12818J.b();
        i(r02);
        this.f12855m = true;
        goto L7
    }

    public final Drawable g() {
        if (this.f12861s == true) goto L5;
        f();
        C1237b r02 = this.f12860r;
        r02.f12817I = r02.f12817I.b();
        r02.f12818J = r02.f12818J.b();
        this.f12861s = true;
    L5:
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f12852e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f12848a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        C1237b r02 = this.f12848a;
        if (r02.f12837u == false) goto L5;
        boolean r03 = r02.f12838v;
    L12:
        if (r03 == false) goto L15;
        this.f12848a.f12822d = getChangingConfigurations();
        return this.f12848a;
    L15:
        return null;
    L5:
        r02.c();
        r02.f12837u = true;
        int r22 = r02.f12825h;
        Drawable[] r32 = r02.g;
        int r52 = 0;
    L6:
        if (r52 >= r22) goto L11;
        if (r32[r52].getConstantState() == null) goto L9;
        r52 = r52 + 1;
        goto L6
    L9:
        r02.f12838v = false;
        r03 = false;
        goto L12
    L11:
        r02.f12838v = true;
        r03 = true;
        goto L12
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f12850c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect r22) {
        Rect r02 = this.f12849b;
        if (r02 == null) goto L5;
        r22.set(r02);
        return;
    L5:
        super.getHotspotBounds(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        C1237b r02 = this.f12848a;
        if (r02.f12828l == true) goto L5;
        Drawable r03 = this.f12850c;
        if (r03 != null) goto L14;
        return -1;
    L14:
        return r03.getIntrinsicHeight();
    L5:
        if (r02.f12829m == true) goto L8;
        r02.b();
    L8:
        return r02.f12831o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        C1237b r02 = this.f12848a;
        if (r02.f12828l == true) goto L5;
        Drawable r03 = this.f12850c;
        if (r03 != null) goto L14;
        return -1;
    L14:
        return r03.getIntrinsicWidth();
    L5:
        if (r02.f12829m == true) goto L8;
        r02.b();
    L8:
        return r02.f12830n;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        C1237b r02 = this.f12848a;
        if (r02.f12828l == true) goto L5;
        Drawable r03 = this.f12850c;
        if (r03 != null) goto L14;
        return 0;
    L14:
        return r03.getMinimumHeight();
    L5:
        if (r02.f12829m == true) goto L8;
        r02.b();
    L8:
        return r02.f12833q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        C1237b r02 = this.f12848a;
        if (r02.f12828l == true) goto L5;
        Drawable r03 = this.f12850c;
        if (r03 != null) goto L14;
        return 0;
    L14:
        return r03.getMinimumWidth();
    L5:
        if (r02.f12829m == true) goto L8;
        r02.b();
    L8:
        return r02.f12832p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable r02 = this.f12850c;
        int r12 = -2;
        if (r02 != null) goto L5;
        return -2;
    L5:
        if (r02.isVisible() == false) goto L21;
        C1237b r03 = this.f12848a;
        if (r03.f12834r == true) goto L20;
        r03.c();
        int r22 = r03.f12825h;
        Drawable[] r32 = r03.g;
        if (r22 <= 0) goto L13;
        r12 = r32[0].getOpacity();
    L13:
        int r52 = 1;
    L14:
        if (r52 >= r22) goto L16;
        r12 = Drawable.resolveOpacity(r12, r32[r52].getOpacity());
        r52 = r52 + 1;
        goto L14
    L16:
        r03.f12835s = r12;
        r03.f12834r = true;
        return r12;
    L20:
        return r03.f12835s;
    L21:
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline r22) {
        Drawable r02 = this.f12850c;
        if (r02 == null) goto L6;
        r02.getOutline(r22);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect r11) {
        C1237b r02 = this.f12848a;
        boolean r32 = false;
        Rect r42 = null;
        if (r02.f12826i == true) goto L31;
        Rect r12 = r02.f12827k;
        if (r12 == null) goto L8;
    L30:
        r42 = r12;
        goto L31
    L8:
        if (r02.j == true) goto L30;
        r02.c();
        Rect r13 = new Rect();
        int r52 = r02.f12825h;
        Drawable[] r6 = r02.g;
        int r7 = 0;
    L11:
        if (r7 >= r52) goto L29;
        if (r6[r7].getPadding(r13) == false) goto L28;
        if (r42 != null) goto L16;
        r42 = new Rect(0, 0, 0, 0);
    L16:
        int r8 = r13.left;
        if (r8 <= r42.left) goto L19;
        r42.left = r8;
    L19:
        int r82 = r13.top;
        if (r82 <= r42.top) goto L22;
        r42.top = r82;
    L22:
        int r83 = r13.right;
        if (r83 <= r42.right) goto L25;
        r42.right = r83;
    L25:
        int r84 = r13.bottom;
        if (r84 <= r42.bottom) goto L28;
        r42.bottom = r84;
    L28:
        r7 = r7 + 1;
        goto L11
    L29:
        r02.j = true;
        r02.f12827k = r42;
    L31:
        if (r42 == null) goto L35;
        r11.set(r42);
        if ((((r42.left | r42.top) | r42.bottom) | r42.right) == 0) goto L40;
        r32 = true;
    L40:
        if (this.f12848a.f12809A == true) goto L42;
    L44:
        return r32;
    L42:
        if (AbstractC1248b.a(this) != 1) goto L44;
        int r03 = r11.left;
        r11.left = r11.right;
        r11.right = r03;
        goto L44
    L35:
        Drawable r04 = this.f12850c;
        if (r04 == null) goto L38;
        r32 = r04.getPadding(r11);
        goto L40
    L38:
        r32 = super.getPadding(r11);
        goto L40
    }

    public final boolean h(int r10) {
        if (r10 != this.f12854l) goto L5;
        return false;
    L5:
        long r22 = SystemClock.uptimeMillis();
        if (this.f12848a.f12842z <= 0) goto L14;
        Drawable r02 = this.f12851d;
        if (r02 == null) goto L10;
        r02.setVisible(false, false);
    L10:
        Drawable r03 = this.f12850c;
        if (r03 == null) goto L13;
        this.f12851d = r03;
        this.f12858p = this.f12848a.f12842z + r22;
    L17:
        if (r10 < 0) goto L26;
        C1237b r04 = this.f12848a;
        if (r10 >= r04.f12825h) goto L26;
        Drawable r05 = r04.d(r10);
        this.f12850c = r05;
        this.f12854l = r10;
        if (r05 == null) goto L28;
        int r102 = this.f12848a.f12841y;
        if (r102 <= 0) goto L25;
        this.f12857o = r22 + r102;
    L25:
        d(r05);
    L28:
        if (this.f12857o == 0) goto L30;
    L31:
        RunnableC0078c r103 = this.f12856n;
        if (r103 != null) goto L34;
        this.f12856n = new RunnableC0078c(this, 24);
    L35:
        a(true);
    L36:
        invalidateSelf();
        return true;
    L34:
        unscheduleSelf(r103);
        goto L35
    L30:
        if (this.f12858p == 0) goto L36;
    L26:
        this.f12850c = null;
        this.f12854l = -1;
        goto L28
    L13:
        this.f12851d = null;
        this.f12858p = 0;
        goto L17
    L14:
        Drawable r06 = this.f12850c;
        if (r06 == null) goto L17;
        r06.setVisible(false, false);
        goto L17
    }

    public final void i(C1237b r22) {
        this.f12848a = r22;
        int r02 = this.f12854l;
        if (r02 < 0) goto L7;
        Drawable r03 = r22.d(r02);
        this.f12850c = r03;
        if (r03 == null) goto L7;
        d(r03);
    L7:
        this.f12851d = null;
        this.f12860r = r22;
        this.f12862t = r22;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable r32) {
        C1237b r02 = this.f12848a;
        if (r02 == null) goto L6;
        r02.f12834r = false;
        r02.f12836t = false;
    L6:
        if (r32 == this.f12850c) goto L8;
        return;
    L8:
        if (getCallback() == null) goto L12;
        getCallback().invalidateDrawable(this);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f12848a.f12809A;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    public final boolean j(boolean r32, boolean r42) {
        boolean r02 = super.setVisible(r32, r42);
        Drawable r12 = this.f12851d;
        if (r12 == null) goto L5;
        r12.setVisible(r32, r42);
    L5:
        Drawable r13 = this.f12850c;
        if (r13 == null) goto L8;
        r13.setVisible(r32, r42);
    L8:
        return r02;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        e();
        AbstractC1693g r02 = this.f12863u;
        if (r02 == null) goto L6;
        r02.R();
        this.f12863u = null;
        h(this.f12864v);
        this.f12864v = -1;
        this.f12865w = -1;
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (this.f12866x == true) goto L5;
        g();
        C1237b r02 = this.f12862t;
        r02.f12817I = r02.f12817I.b();
        r02.f12818J = r02.f12818J.b();
        this.f12866x = true;
    L5:
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r22) {
        Drawable r02 = this.f12851d;
        if (r02 == null) goto L5;
        r02.setBounds(r22);
    L5:
        Drawable r03 = this.f12850c;
        if (r03 == null) goto L9;
        r03.setBounds(r22);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int r8) {
        C1237b r02 = this.f12848a;
        int r12 = this.f12854l;
        int r22 = r02.f12825h;
        Drawable[] r32 = r02.g;
        int r42 = 0;
        boolean r52 = false;
    L3:
        if (r42 >= r22) goto L10;
        Drawable r6 = r32[r42];
        if (r6 == null) goto L9;
        boolean r62 = AbstractC1248b.b(r6, r8);
        if (r42 != r12) goto L9;
        r52 = r62;
    L9:
        r42 = r42 + 1;
        goto L3
    L10:
        r02.f12840x = r8;
        return r52;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int r22) {
        Drawable r02 = this.f12851d;
        if (r02 != null) goto L5;
        Drawable r03 = this.f12850c;
        if (r03 != null) goto L9;
        return false;
    L9:
        return r03.setLevel(r22);
    L5:
        return r02.setLevel(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r15) {
        C1237b r02 = this.f12862t;
        int r12 = r02.f(r15);
        if (r12 >= 0) goto L6;
        r12 = r02.f(StateSet.WILD_CARD);
    L6:
        int r03 = this.f12854l;
        boolean r22 = false;
        if (r12 == r03) goto L46;
        AbstractC1693g r32 = this.f12863u;
        if (r32 != null) goto L11;
    L19:
        this.f12863u = null;
        this.f12865w = -1;
        this.f12864v = -1;
        C1237b r33 = this.f12862t;
        int r52 = r33.e(r03);
        int r6 = r33.e(r12);
        if (r6 == 0) goto L44;
        if (r52 == 0) goto L44;
        long r53 = r6 | (r52 << 32);
        int r7 = (int) ((Long) r33.f12817I.d(r53)).longValue();
        if (r7 < 0) goto L44;
        if ((((Long) r33.f12817I.d(r53)).longValue() & 8589934592L) == 0) goto L29;
        boolean r8 = true;
    L30:
        h(r7);
        Object r72 = this.f12850c;
        if ((r72 instanceof AnimationDrawable) == false) goto L37;
        if ((((Long) r33.f12817I.d(r53)).longValue() & 4294967296L) == 0) goto L35;
        r22 = true;
    L35:
        AbstractC1693g r34 = new C1238c((AnimationDrawable) r72, r22, r8);
    L42:
        r34.Q();
        this.f12863u = r34;
        this.f12865w = r03;
        this.f12864v = r12;
    L45:
        r22 = true;
        goto L46
    L37:
        if ((r72 instanceof Y1.e) == false) goto L40;
        r34 = new C1236a((Y1.e) r72, 1);
        goto L42
    L40:
        if ((r72 instanceof Animatable) == false) goto L44;
        r34 = new C1236a((Animatable) r72, 0);
        goto L42
    L29:
        r8 = false;
    L44:
        if (h(r12) == false) goto L46;
    L11:
        if (r12 == this.f12864v) goto L45;
        if (r12 == this.f12865w) goto L16;
    L18:
        r03 = this.f12864v;
        r32.R();
        goto L19
    L16:
        if (r32.m() == false) goto L18;
        r32.O();
        this.f12864v = this.f12865w;
        this.f12865w = r12;
    L46:
        Drawable r04 = this.f12850c;
        if (r04 != null) goto L49;
        return r22;
    L49:
        return r22 | r04.setState(r15);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable r22, Runnable r32, long r42) {
        if (r22 == this.f12850c) goto L5;
        return;
    L5:
        if (getCallback() == null) goto L9;
        getCallback().scheduleDrawable(this, r32, r42);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r6) {
        if (this.f12853f == true) goto L5;
    L6:
        this.f12853f = true;
        this.f12852e = r6;
        Drawable r02 = this.f12850c;
        if (r02 != null) goto L9;
        return;
    L9:
        if (this.f12857o != 0) goto L11;
        r02.setAlpha(r6);
        return;
    L11:
        a(false);
        return;
    L5:
        if (this.f12852e != r6) goto L6;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean r32) {
        C1237b r02 = this.f12848a;
        if (r02.f12809A == r32) goto L8;
        r02.f12809A = r32;
        Drawable r03 = this.f12850c;
        if (r03 == null) goto L9;
        r03.setAutoMirrored(r32);
        return;
    L9:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r32) {
        C1237b r02 = this.f12848a;
        r02.f12811C = true;
        if (r02.f12810B == r32) goto L8;
        r02.f12810B = r32;
        Drawable r03 = this.f12850c;
        if (r03 == null) goto L9;
        r03.setColorFilter(r32);
        return;
    L9:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean r32) {
        C1237b r02 = this.f12848a;
        if (r02.f12839w == r32) goto L8;
        r02.f12839w = r32;
        Drawable r03 = this.f12850c;
        if (r03 == null) goto L9;
        r03.setDither(r32);
        return;
    L9:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float r22, float r32) {
        Drawable r02 = this.f12850c;
        if (r02 == null) goto L6;
        AbstractC1247a.e(r02, r22, r32);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int r22, int r32, int r42, int r52) {
        Rect r02 = this.f12849b;
        if (r02 != null) goto L5;
        this.f12849b = new Rect(r22, r32, r42, r52);
    L6:
        Drawable r03 = this.f12850c;
        if (r03 == null) goto L10;
        AbstractC1247a.f(r03, r22, r32, r42, r52);
        return;
    L10:
        return;
    L5:
        r02.set(r22, r32, r42, r52);
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int r12) {
        setTintList(ColorStateList.valueOf(r12));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList r32) {
        C1237b r02 = this.f12848a;
        r02.f12814F = true;
        if (r02.f12812D == r32) goto L6;
        r02.f12812D = r32;
        AbstractC1247a.h(this.f12850c, r32);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode r32) {
        C1237b r02 = this.f12848a;
        r02.f12815G = true;
        if (r02.f12813E == r32) goto L6;
        r02.f12813E = r32;
        AbstractC1247a.i(this.f12850c, r32);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r32, boolean r42) {
        boolean r02 = j(r32, r42);
        AbstractC1693g r12 = this.f12863u;
        if (r12 == null) goto L9;
        if (r02 == true) goto L6;
        if (r42 == false) goto L9;
    L6:
        if (r32 == false) goto L8;
        r12.Q();
        goto L9
    L8:
        jumpToCurrentState();
    L9:
        return r02;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable r22, Runnable r32) {
        if (r22 == this.f12850c) goto L5;
        return;
    L5:
        if (getCallback() == null) goto L9;
        getCallback().unscheduleDrawable(this, r32);
        return;
    }
}
