package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.neartrack.familygps.R;
import g1.AbstractC1126h;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import k1.AbstractC1247a;
import org.xmlpull.v1.XmlPullParserException;
import r.AbstractC1605n;
import r.C1590H;
import r.C1591I;
import r.C1604m;
import s.AbstractC1670a;

/* loaded from: classes.dex */
public final class Q0 {

    /* renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f13733h = null;

    /* renamed from: i, reason: collision with root package name */
    public static Q0 f13734i;
    public static final O0 j = null;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f13735a;

    /* renamed from: b, reason: collision with root package name */
    public C1590H f13736b;

    /* renamed from: c, reason: collision with root package name */
    public C1591I f13737c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakHashMap f13738d;

    /* renamed from: e, reason: collision with root package name */
    public TypedValue f13739e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13740f;
    public B3.E g;

    static {
        f13733h = PorterDuff.Mode.SRC_IN;
        j = new O0(6);
    }

    public Q0() {
        this.f13738d = new WeakHashMap(0);
    }

    public static synchronized Q0 d() {
        monitor-enter(Q0.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f13734i != null) goto L9;
        Q0 r12 = new Q0();     // Catch: Throwable -> L7
        f13734i = r12;     // Catch: Throwable -> L7
        j(r12);     // Catch: Throwable -> L7
    L9:
        Q0 r13 = f13734i;     // Catch: Throwable -> L7
        monitor-exit(Q0.class);
        return r13;
    }

    public static synchronized PorterDuffColorFilter h(int r42, PorterDuff.Mode r52) {
        monitor-enter(Q0.class);
        O0 r12 = j;     // Catch: Throwable -> L8
        r12.getClass();     // Catch: Throwable -> L8
        int r32 = (31 + r42) * 31;     // Catch: Throwable -> L8
        PorterDuffColorFilter r22 = (PorterDuffColorFilter) r12.get(Integer.valueOf(r52.hashCode() + r32));     // Catch: Throwable -> L8
        if (r22 != null) goto L10;
        r22 = new PorterDuffColorFilter(r42, r52);     // Catch: Throwable -> L8
        PorterDuffColorFilter r43 = (PorterDuffColorFilter) r12.put(Integer.valueOf(r52.hashCode() + r32), r22);     // Catch: Throwable -> L8
    L10:
        monitor-exit(Q0.class);
        return r22;
    L8:
        th = move-exception;
        throw th;
    }

    public static void j(Q0 r22) {
        if (Build.VERSION.SDK_INT >= 24) goto L6;
        r22.a("vector", new P0(3));
        r22.a("animated-vector", new P0(2));
        r22.a("animated-selector", new P0(1));
        r22.a("drawable", new P0(0));
        return;
    }

    public final void a(String r32, P0 r42) {
        if (this.f13736b != null) goto L5;
        this.f13736b = new C1590H(0);
    L5:
        this.f13736b.put(r32, r42);
    }

    public final synchronized void b(Context r32, long r42, Drawable r6) {
        monitor-enter(this);
        Drawable.ConstantState r62 = r6.getConstantState();     // Catch: Throwable -> L8
        if (r62 == null) goto L13;
        C1604m r02 = (C1604m) this.f13738d.get(r32);     // Catch: Throwable -> L8
        if (r02 != null) goto L10;
        r02 = new C1604m(null);     // Catch: Throwable -> L8
        this.f13738d.put(r32, r02);     // Catch: Throwable -> L8
    L10:
        r02.g(r42, new WeakReference(r62));     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L13:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final Drawable c(Context r9, int r10) {
        if (this.f13739e != null) goto L5;
        this.f13739e = new TypedValue();
    L5:
        TypedValue r12 = this.f13739e;
        r9.getResources().getValue(r10, r12, true);
        long r22 = (r12.assetCookie << 32) | r12.data;
        Drawable r42 = e(r9, r22);
        if (r42 == null) goto L8;
        return r42;
    L8:
        LayerDrawable r52 = null;
        if (this.g != null) goto L12;
    L23:
        if (r52 == null) goto L25;
        r52.setChangingConfigurations(r12.changingConfigurations);
        b(r9, r22, r52);
    L25:
        return r52;
    L12:
        if (r10 != R.drawable.abc_cab_background_top_material) goto L15;
        r52 = new LayerDrawable(new Drawable[]{f(r9, R.drawable.abc_cab_background_internal_bg), f(r9, R.drawable.abc_cab_background_top_mtrl_alpha)});
        goto L23
    L15:
        if (r10 != R.drawable.abc_ratingbar_material) goto L18;
        r52 = B3.E.h(this, r9, R.dimen.abc_star_big);
        goto L23
    L18:
        if (r10 != R.drawable.abc_ratingbar_indicator_material) goto L21;
        r52 = B3.E.h(this, r9, R.dimen.abc_star_medium);
        goto L23
    L21:
        if (r10 != R.drawable.abc_ratingbar_small_material) goto L23;
        r52 = B3.E.h(this, r9, R.dimen.abc_star_small);
        goto L23
    }

    public final synchronized Drawable e(Context r52, long r6) {
        monitor-enter(this);
        C1604m r02 = (C1604m) this.f13738d.get(r52);     // Catch: Throwable -> L20
        if (r02 != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        int r22 = AbstractC1670a.b(r02.f15035b, r02.f15037d, r6);     // Catch: Throwable -> L20
        if (r22 < 0) goto L12;
        Object r23 = r02.f15036c[r22];     // Catch: Throwable -> L20
        if (r23 == AbstractC1605n.f15038a) goto L12;
    L13:
        WeakReference r24 = (WeakReference) r23;     // Catch: Throwable -> L20
        if (r24 == null) goto L23;
        Drawable.ConstantState r25 = (Drawable.ConstantState) r24.get();     // Catch: Throwable -> L20
        if (r25 == null) goto L22;
        Drawable r53 = r25.newDrawable(r52.getResources());     // Catch: Throwable -> L20
        monitor-exit(this);
        return r53;
    L22:
        r02.h(r6);     // Catch: Throwable -> L20
    L23:
        monitor-exit(this);
        return null;
    L12:
        r23 = null;
    L20:
        th = move-exception;
        throw th;
    }

    public final synchronized Drawable f(Context r22, int r32) {
        monitor-enter(this);
        Drawable r23 = g(r22, r32, false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r23;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized Drawable g(Context r32, int r42, boolean r52) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.f13740f == true) goto L12;
        this.f13740f = true;     // Catch: Throwable -> L15
        Drawable r02 = f(r32, R.drawable.abc_vector_test);     // Catch: Throwable -> L15
        if (r02 == null) goto L26;
        if ((r02 instanceof Y1.q) == true) goto L12;
        if ("android.graphics.drawable.VectorDrawable".equals(r02.getClass().getName()) == true) goto L12;
    L26:
        this.f13740f = false;     // Catch: Throwable -> L15
        throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");     // Catch: Throwable -> L15
    L12:
        Drawable r03 = k(r32, r42);     // Catch: Throwable -> L15
        if (r03 != null) goto L17;
        r03 = c(r32, r42);     // Catch: Throwable -> L15
    L17:
        if (r03 != null) goto L19;
        r03 = AbstractC1126h.getDrawable(r32, r42);     // Catch: Throwable -> L15
    L19:
        if (r03 == null) goto L21;
        r03 = m(r32, r42, r52, r03);     // Catch: Throwable -> L15
    L21:
        if (r03 == null) goto L23;
        AbstractC1463p0.a(r03);     // Catch: Throwable -> L15
    L23:
        monitor-exit(this);
        return r03;
    }

    public final synchronized ColorStateList i(Context r42, int r52) {
        monitor-enter(this);
        WeakHashMap r02 = this.f13735a;     // Catch: Throwable -> L23
        ColorStateList r12 = null;
        if (r02 == null) goto L8;
        C1591I r03 = (C1591I) r02.get(r42);     // Catch: Throwable -> L23
        if (r03 == null) goto L8;
        ColorStateList r04 = (ColorStateList) r03.d(r52);     // Catch: Throwable -> L23
    L9:
        if (r04 != null) goto L25;
        B3.E r05 = this.g;     // Catch: Throwable -> L23
        if (r05 == null) goto L14;
        r12 = r05.i(r42, r52);     // Catch: Throwable -> L23
    L14:
        if (r12 != null) goto L16;
    L22:
        r04 = r12;
        goto L25
    L16:
        if (this.f13735a != null) goto L18;
        this.f13735a = new WeakHashMap();     // Catch: Throwable -> L23
    L18:
        C1591I r06 = (C1591I) this.f13735a.get(r42);     // Catch: Throwable -> L23
        if (r06 != null) goto L21;
        r06 = new C1591I(0);     // Catch: Throwable -> L23
        this.f13735a.put(r42, r06);     // Catch: Throwable -> L23
    L21:
        r06.a(r52, r12);     // Catch: Throwable -> L23
    L25:
        monitor-exit(this);
        return r04;
    L8:
        r04 = null;
    L23:
        th = move-exception;
        throw th;
    }

    public final Drawable k(Context r11, int r12) {
        C1590H r02 = this.f13736b;
        if (r02 != null) goto L5;
    L44:
        return null;
    L5:
        if (r02.isEmpty() == true) goto L44;
        C1591I r03 = this.f13737c;
        if (r03 == null) goto L14;
        String r04 = (String) r03.d(r12);
        if ("appcompat_skip_skip".equals(r04) == true) goto L13;
        if (r04 == null) goto L16;
        if (this.f13736b.get(r04) == null) goto L13;
    L16:
        if (this.f13739e != null) goto L18;
        this.f13739e = new TypedValue();
    L18:
        TypedValue r05 = this.f13739e;
        Resources r13 = r11.getResources();
        r13.getValue(r12, r05, true);
        long r42 = (r05.assetCookie << 32) | r05.data;
        Drawable r6 = e(r11, r42);
        if (r6 == null) goto L21;
        return r6;
    L21:
        CharSequence r7 = r05.string;
        if (r7 != null) goto L24;
    L41:
        if (r6 != null) goto L43;
        this.f13737c.a(r12, "appcompat_skip_skip");
    L43:
        return r6;
    L24:
        if (r7.toString().endsWith(".xml") == false) goto L41;
        XmlResourceParser r14 = r13.getXml(r12);     // Catch: Exception -> L34
        AttributeSet r72 = Xml.asAttributeSet(r14);     // Catch: Exception -> L34
    L26:
        int r8 = r14.next();     // Catch: Exception -> L34
        if (r8 == 2) goto L30;
        if (r8 != 1) goto L26;
    L30:
        if (r8 != 2) goto L39;
        String r32 = r14.getName();     // Catch: Exception -> L34
        this.f13737c.a(r12, r32);     // Catch: Exception -> L34
        P0 r33 = (P0) this.f13736b.get(r32);     // Catch: Exception -> L34
        if (r33 == null) goto L36;
        r6 = r33.a(r11, r14, r72, r11.getTheme());     // Catch: Exception -> L34
    L36:
        if (r6 == null) goto L41;
        r6.setChangingConfigurations(r05.changingConfigurations);     // Catch: Exception -> L34
        b(r11, r42, r6);     // Catch: Exception -> L34
        goto L41
    L39:
        throw new XmlPullParserException("No start tag found");     // Catch: Exception -> L34
    L34:
        e = move-exception;
        Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
    L13:
        return null;
    L14:
        this.f13737c = new C1591I(0);
        goto L16
    }

    public final synchronized void l(B3.E r12) {
        monitor-enter(this);
        this.g = r12;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final Drawable m(Context r10, int r11, boolean r12, Drawable r13) {
        int r02 = R.attr.colorControlNormal;
        int r14 = R.attr.colorControlActivated;
        ColorStateList r22 = i(r10, r11);
        PorterDuff.Mode r32 = null;
        if (r22 == null) goto L13;
        int[] r102 = AbstractC1463p0.f13886a;
        Drawable r132 = r13.mutate();
        AbstractC1247a.h(r132, r22);
        if (this.g != null) goto L8;
    L10:
        if (r32 == null) goto L61;
        AbstractC1247a.i(r132, r32);
        return r132;
    L61:
        return r132;
    L8:
        if (r11 != R.drawable.abc_switch_thumb_material) goto L10;
        r32 = PorterDuff.Mode.MULTIPLY;
        goto L10
    L13:
        if (this.g != null) goto L15;
    L24:
        B3.E r23 = this.g;
        boolean r42 = false;
        if (r23 == null) goto L55;
        PorterDuff.Mode r52 = C1466r.f13896b;
        if (B3.E.d((int[]) r23.f524a, r11) == false) goto L31;
    L28:
        boolean r15 = true;
    L29:
        int r112 = -1;
    L43:
        if (r15 == false) goto L55;
        int[] r16 = AbstractC1463p0.f13886a;
        Drawable r17 = r13.mutate();
        int r103 = h1.c(r10, r02);
        monitor-enter(C1466r.class);
        PorterDuffColorFilter r104 = h(r103, r52);     // Catch: Throwable -> L52
        monitor-exit(C1466r.class);
        r17.setColorFilter(r104);
        if (r112 == (-1)) goto L51;
        r17.setAlpha(r112);
    L51:
        r42 = true;
    L52:
        th = move-exception;
        throw th;
    L31:
        if (B3.E.d((int[]) r23.f526c, r11) == false) goto L33;
    L32:
        r02 = r14;
        goto L28
    L33:
        boolean r03 = B3.E.d((int[]) r23.f527d, r11);
        r14 = android.R.attr.colorBackground;
        if (r03 == false) goto L37;
        r52 = PorterDuff.Mode.MULTIPLY;
        goto L32
    L37:
        if (r11 != R.drawable.abc_list_divider_mtrl_alpha) goto L40;
        r112 = Math.round(40.8f);
        r02 = android.R.attr.colorForeground;
        r15 = true;
        goto L43
    L40:
        if (r11 == R.drawable.abc_dialog_material_background) goto L32;
        r02 = 0;
        r15 = false;
    L55:
        if (r42 == true) goto L65;
        if (r12 == true) goto L58;
        return r13;
    L58:
        return null;
    L65:
        return r13;
    L15:
        if (r11 != R.drawable.abc_seekbar_track_material) goto L18;
        LayerDrawable r113 = (LayerDrawable) r13;
        Drawable r122 = r113.findDrawableByLayerId(android.R.id.background);
        int r24 = h1.c(r10, R.attr.colorControlNormal);
        PorterDuff.Mode r33 = C1466r.f13896b;
        B3.E.o(r122, r24, r33);
        B3.E.o(r113.findDrawableByLayerId(android.R.id.secondaryProgress), h1.c(r10, R.attr.colorControlNormal), r33);
        B3.E.o(r113.findDrawableByLayerId(android.R.id.progress), h1.c(r10, R.attr.colorControlActivated), r33);
        return r13;
    L18:
        if (r11 != R.drawable.abc_ratingbar_material) goto L20;
    L23:
        LayerDrawable r114 = (LayerDrawable) r13;
        Drawable r123 = r114.findDrawableByLayerId(android.R.id.background);
        int r04 = h1.b(r10, R.attr.colorControlNormal);
        PorterDuff.Mode r25 = C1466r.f13896b;
        B3.E.o(r123, r04, r25);
        B3.E.o(r114.findDrawableByLayerId(android.R.id.secondaryProgress), h1.c(r10, R.attr.colorControlActivated), r25);
        B3.E.o(r114.findDrawableByLayerId(android.R.id.progress), h1.c(r10, R.attr.colorControlActivated), r25);
        return r13;
    L20:
        if (r11 == R.drawable.abc_ratingbar_indicator_material) goto L23;
        if (r11 != R.drawable.abc_ratingbar_small_material) goto L24;
        goto L23
    }
}
