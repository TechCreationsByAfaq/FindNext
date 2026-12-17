package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public final class E extends l implements SubMenu {

    /* renamed from: A, reason: collision with root package name */
    public final n f13457A;

    /* renamed from: z, reason: collision with root package name */
    public final l f13458z;

    public E(Context r12, l r22, n r32) {
        super(r12);
        this.f13458z = r22;
        this.f13457A = r32;
    }

    @Override // n.l
    public final boolean d(n r22) {
        return this.f13458z.d(r22);
    }

    @Override // n.l
    public final boolean e(l r22, MenuItem r32) {
        if (super.e(r22, r32) == false) goto L5;
    L8:
        return true;
    L5:
        if (this.f13458z.e(r22, r32) == true) goto L8;
        return false;
    }

    @Override // n.l
    public final boolean f(n r22) {
        return this.f13458z.f(r22);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f13457A;
    }

    @Override // n.l
    public final String j() {
        n r02 = this.f13457A;
        if (r02 == null) goto L5;
        int r03 = r02.f13548a;
    L6:
        if (r03 != 0) goto L10;
        return null;
    L10:
        return f5.f.q(r03, "android:menu:actionviewstates:");
    L5:
        r03 = 0;
        goto L6
    }

    @Override // n.l
    public final l k() {
        return this.f13458z.k();
    }

    @Override // n.l
    public final boolean m() {
        return this.f13458z.m();
    }

    @Override // n.l
    public final boolean n() {
        return this.f13458z.n();
    }

    @Override // n.l
    public final boolean o() {
        return this.f13458z.o();
    }

    @Override // n.l, android.view.Menu
    public final void setGroupDividerEnabled(boolean r22) {
        this.f13458z.setGroupDividerEnabled(r22);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable r7) {
        u(0, null, 0, r7, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence r7) {
        u(0, r7, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View r7) {
        u(0, null, 0, null, r7);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable r22) {
        this.f13457A.setIcon(r22);
        return this;
    }

    @Override // n.l, android.view.Menu
    public final void setQwertyMode(boolean r22) {
        this.f13458z.setQwertyMode(r22);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int r7) {
        u(0, null, r7, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int r7) {
        u(r7, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int r22) {
        this.f13457A.setIcon(r22);
        return this;
    }
}
