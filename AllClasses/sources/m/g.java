package m;

import S0.r;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import l1.InterfaceMenuItemC1296a;
import n.n;
import n.o;
import n.s;
import r1.AbstractC1655m;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f13276A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f13277B;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f13278C;

    /* renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f13279D;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ h f13280E;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f13281a;

    /* renamed from: b, reason: collision with root package name */
    public int f13282b;

    /* renamed from: c, reason: collision with root package name */
    public int f13283c;

    /* renamed from: d, reason: collision with root package name */
    public int f13284d;

    /* renamed from: e, reason: collision with root package name */
    public int f13285e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13286f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13287h;

    /* renamed from: i, reason: collision with root package name */
    public int f13288i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f13289k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f13290l;

    /* renamed from: m, reason: collision with root package name */
    public int f13291m;

    /* renamed from: n, reason: collision with root package name */
    public char f13292n;

    /* renamed from: o, reason: collision with root package name */
    public int f13293o;

    /* renamed from: p, reason: collision with root package name */
    public char f13294p;

    /* renamed from: q, reason: collision with root package name */
    public int f13295q;

    /* renamed from: r, reason: collision with root package name */
    public int f13296r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f13297s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13298t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f13299u;

    /* renamed from: v, reason: collision with root package name */
    public int f13300v;

    /* renamed from: w, reason: collision with root package name */
    public int f13301w;

    /* renamed from: x, reason: collision with root package name */
    public String f13302x;

    /* renamed from: y, reason: collision with root package name */
    public String f13303y;

    /* renamed from: z, reason: collision with root package name */
    public o f13304z;

    public g(h r12, Menu r22) {
        this.f13280E = r12;
        this.f13278C = null;
        this.f13279D = null;
        this.f13281a = r22;
        this.f13282b = 0;
        this.f13283c = 0;
        this.f13284d = 0;
        this.f13285e = 0;
        this.f13286f = true;
        this.g = true;
    }

    public final Object a(String r32, Class[] r42, Object[] r52) {
        Constructor<?> r43 = Class.forName(r32, false, this.f13280E.f13309c.getClassLoader()).getConstructor(r42);     // Catch: Exception -> L4
        r43.setAccessible(true);     // Catch: Exception -> L4
        return r43.newInstance(r52);
    L4:
        e = move-exception;
        Log.w("SupportMenuInflater", "Cannot instantiate class: " + r32, e);
        return null;
    }

    public final void b(MenuItem r10) {
        MenuItem r02 = r10.setChecked(this.f13297s).setVisible(this.f13298t).setEnabled(this.f13299u);
        boolean r22 = false;
        if (this.f13296r < 1) goto L5;
        boolean r12 = true;
    L6:
        r02.setCheckable(r12).setTitleCondensed(this.f13290l).setIcon(this.f13291m);
        int r03 = this.f13300v;
        if (r03 < 0) goto L9;
        r10.setShowAsAction(r03);
    L9:
        String r04 = this.f13303y;
        h r13 = this.f13280E;
        if (r04 == null) goto L25;
        if (r13.f13309c.isRestricted() == true) goto L23;
        if (r13.f13310d != null) goto L16;
        r13.f13310d = h.a(r13.f13309c);
    L16:
        Object r42 = r13.f13310d;
        String r52 = this.f13303y;
        f r05 = new f();
        r05.f13274a = r42;
        Class<?> r43 = r42.getClass();
        r05.f13275b = r43.getMethod(r52, f.f13273c);     // Catch: Exception -> L19
        r10.setOnMenuItemClickListener(r05);
    L19:
        e = move-exception;
        StringBuilder r14 = r.v("Couldn't resolve menu item onClick handler ", r52, " in class ");
        r14.append(r43.getName());
        InflateException r06 = new InflateException(r14.toString());
        r06.initCause(e);
        throw r06;
    L23:
        throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
    L25:
        if (this.f13296r >= 2) goto L27;
    L41:
        String r07 = this.f13302x;
        if (r07 == null) goto L44;
        r10.setActionView((View) a(r07, h.f13305e, r13.f13307a));
        r22 = true;
    L44:
        int r08 = this.f13301w;
        if (r08 <= 0) goto L49;
        if (r22 == true) goto L48;
        r10.setActionView(r08);
        goto L49
    L48:
        Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
    L49:
        o r09 = this.f13304z;
        if (r09 != null) goto L52;
    L55:
        CharSequence r010 = this.f13276A;
        boolean r15 = r10 instanceof InterfaceMenuItemC1296a;
        if (r15 == false) goto L59;
        ((InterfaceMenuItemC1296a) r10).setContentDescription(r010);
    L61:
        CharSequence r011 = this.f13277B;
        if (r15 == false) goto L65;
        ((InterfaceMenuItemC1296a) r10).setTooltipText(r011);
    L67:
        char r012 = this.f13292n;
        int r32 = this.f13293o;
        if (r15 == false) goto L71;
        ((InterfaceMenuItemC1296a) r10).setAlphabeticShortcut(r012, r32);
    L73:
        char r013 = this.f13294p;
        int r33 = this.f13295q;
        if (r15 == false) goto L77;
        ((InterfaceMenuItemC1296a) r10).setNumericShortcut(r013, r33);
    L79:
        PorterDuff.Mode r014 = this.f13279D;
        if (r014 == null) goto L86;
        if (r15 == false) goto L84;
        ((InterfaceMenuItemC1296a) r10).setIconTintMode(r014);
        goto L86
    L84:
        if (Build.VERSION.SDK_INT < 26) goto L86;
        AbstractC1655m.j(r10, r014);
    L86:
        ColorStateList r015 = this.f13278C;
        if (r015 == null) goto L98;
        if (r15 == false) goto L91;
        ((InterfaceMenuItemC1296a) r10).setIconTintList(r015);
        return;
    L91:
        if (Build.VERSION.SDK_INT < 26) goto L100;
        AbstractC1655m.i(r10, r015);
        return;
    L100:
        return;
    L98:
        return;
    L77:
        if (Build.VERSION.SDK_INT < 26) goto L79;
        AbstractC1655m.k(r10, r013, r33);
        goto L79
    L71:
        if (Build.VERSION.SDK_INT < 26) goto L73;
        AbstractC1655m.g(r10, r012, r32);
        goto L73
    L65:
        if (Build.VERSION.SDK_INT < 26) goto L67;
        AbstractC1655m.m(r10, r011);
        goto L67
    L59:
        if (Build.VERSION.SDK_INT < 26) goto L61;
        AbstractC1655m.h(r10, r010);
        goto L61
    L52:
        if ((r10 instanceof InterfaceMenuItemC1296a) == false) goto L54;
        ((InterfaceMenuItemC1296a) r10).a(r09);
        goto L55
    L54:
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        goto L55
    L27:
        if ((r10 instanceof n) == false) goto L30;
        n r016 = (n) r10;
        r016.f13569x = (r016.f13569x & (-5)) | 4;
        goto L41
    L30:
        if ((r10 instanceof s) == false) goto L41;
        s r017 = (s) r10;
        Method r44 = r017.f13581d;     // Catch: Exception -> L36
        InterfaceMenuItemC1296a r53 = r017.f13580c;
        if (r44 != null) goto L38;
        r017.f13581d = r53.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});     // Catch: Exception -> L36
    L38:
        r017.f13581d.invoke(r53, new Object[]{Boolean.TRUE});     // Catch: Exception -> L36
    L36:
        e = move-exception;
        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
        goto L41
    L5:
        r12 = false;
        goto L6
    }
}
