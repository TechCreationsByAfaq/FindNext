package E0;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import i.C1167p;
import i.LayoutInflaterFactory2C1170s;
import l1.InterfaceMenuItemC1296a;
import r.C1590H;

/* renamed from: E0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0172b {

    /* renamed from: a, reason: collision with root package name */
    public Object f2008a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2009b;

    public AbstractC0172b(Context r12) {
        this.f2008a = r12;
    }

    public void c() {
        C1167p r02 = (C1167p) this.f2008a;
        if (r02 == null) goto L10;
        ((LayoutInflaterFactory2C1170s) this.f2009b).f12434e.unregisterReceiver(r02);     // Catch: IllegalArgumentException -> L7
    L5:
        this.f2008a = null;
        return;
    }

    public abstract IntentFilter d();

    public abstract int[] e(int r12);

    public abstract int f();

    public MenuItem g(MenuItem r32) {
        if ((r32 instanceof InterfaceMenuItemC1296a) == false) goto L11;
        InterfaceMenuItemC1296a r33 = (InterfaceMenuItemC1296a) r32;
        if (((C1590H) this.f2009b) != null) goto L7;
        this.f2009b = new C1590H(0);
    L7:
        MenuItem r02 = (MenuItem) ((C1590H) this.f2009b).get(r33);
        if (r02 != null) goto L12;
        n.s r03 = new n.s((Context) this.f2008a, r33);
        ((C1590H) this.f2009b).put(r33, r03);
        return r03;
    L12:
        return r02;
    L11:
        return r32;
    }

    public int[] h(int r32, int r42) {
        if (r32 < 0) goto L8;
        if (r42 < 0) goto L10;
        if (r32 == r42) goto L11;
        int[] r12 = (int[]) this.f2009b;
        r12[0] = r32;
        r12[1] = r42;
        return r12;
    L11:
        return null;
    L10:
        return null;
    L8:
        return null;
    }

    public String i() {
        String r02 = (String) this.f2008a;
        if (r02 == null) goto L5;
        return r02;
    L5:
        kotlin.jvm.internal.l.l("text");
        throw null;
    }

    public abstract void j();

    public abstract int[] k(int r12);

    public void l() {
        c();
        IntentFilter r02 = d();
        if (r02.countActions() != 0) goto L6;
        return;
    L6:
        if (((C1167p) this.f2008a) != null) goto L8;
        this.f2008a = new C1167p(this);
    L8:
        ((LayoutInflaterFactory2C1170s) this.f2009b).f12434e.registerReceiver((C1167p) this.f2008a, r02);
    }

    public AbstractC0172b() {
        this.f2009b = new int[2];
    }

    public AbstractC0172b(LayoutInflaterFactory2C1170s r12) {
        this.f2009b = r12;
    }
}
