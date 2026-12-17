package n;

import E0.AbstractC0172b;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import l1.InterfaceMenuItemC1296a;
import r.C1590H;

/* loaded from: classes.dex */
public class B extends AbstractC0172b implements Menu {

    /* renamed from: c, reason: collision with root package name */
    public final l f13437c;

    public B(Context r12, l r22) {
        super(r12);
        if (r22 == null) goto L7;
        this.f13437c = r22;
        return;
    L7:
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence r32) {
        return g(this.f13437c.a(0, 0, 0, r32));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int r13, int r14, int r15, ComponentName r16, Intent[] r17, Intent r18, int r19, MenuItem[] r20) {
        if (r20 == null) goto L5;
        MenuItem[] r22 = new MenuItem[r20.length];
    L6:
        int r32 = this.f13437c.addIntentOptions(r13, r14, r15, r16, r17, r18, r19, r22);
        if (r22 == null) goto L11;
        int r42 = r22.length;
        int r52 = 0;
    L9:
        if (r52 >= r42) goto L11;
        r20[r52] = g(r22[r52]);
        r52 = r52 + 1;
    L11:
        return r32;
    L5:
        r22 = null;
        goto L6
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence r32) {
        return this.f13437c.addSubMenu(0, 0, 0, r32);
    }

    @Override // android.view.Menu
    public final void clear() {
        C1590H r02 = (C1590H) this.f2009b;
        if (r02 == null) goto L5;
        r02.clear();
    L5:
        this.f13437c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f13437c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int r22) {
        return g(this.f13437c.findItem(r22));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int r22) {
        return g(this.f13437c.getItem(r22));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f13437c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int r22, KeyEvent r32) {
        return this.f13437c.isShortcutKey(r22, r32);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int r22, int r32) {
        return this.f13437c.performIdentifierAction(r22, r32);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int r22, KeyEvent r32, int r42) {
        return this.f13437c.performShortcut(r22, r32, r42);
    }

    @Override // android.view.Menu
    public final void removeGroup(int r42) {
        if (((C1590H) this.f2009b) == null) goto L12;
        int r02 = 0;
    L6:
        C1590H r12 = (C1590H) this.f2009b;
        if (r02 >= r12.f15007c) goto L12;
        if (((InterfaceMenuItemC1296a) r12.g(r02)).getGroupId() != r42) goto L11;
        ((C1590H) this.f2009b).h(r02);
        r02 = r02 - 1;
    L11:
        r02 = r02 + 1;
    L12:
        this.f13437c.removeGroup(r42);
    }

    @Override // android.view.Menu
    public final void removeItem(int r42) {
        if (((C1590H) this.f2009b) == null) goto L12;
        int r02 = 0;
    L6:
        C1590H r12 = (C1590H) this.f2009b;
        if (r02 >= r12.f15007c) goto L12;
        if (((InterfaceMenuItemC1296a) r12.g(r02)).getItemId() == r42) goto L10;
        r02 = r02 + 1;
        goto L6
    L10:
        ((C1590H) this.f2009b).h(r02);
    L12:
        this.f13437c.removeItem(r42);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int r22, boolean r32, boolean r42) {
        this.f13437c.setGroupCheckable(r22, r32, r42);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int r22, boolean r32) {
        this.f13437c.setGroupEnabled(r22, r32);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int r22, boolean r32) {
        this.f13437c.setGroupVisible(r22, r32);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean r22) {
        this.f13437c.setQwertyMode(r22);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f13437c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int r22) {
        return this.f13437c.addSubMenu(r22);
    }

    @Override // android.view.Menu
    public final MenuItem add(int r22) {
        return g(this.f13437c.add(r22));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int r22, int r32, int r42, CharSequence r52) {
        return this.f13437c.addSubMenu(r22, r32, r42, r52);
    }

    @Override // android.view.Menu
    public final MenuItem add(int r22, int r32, int r42, CharSequence r52) {
        return g(this.f13437c.a(r22, r32, r42, r52));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int r22, int r32, int r42, int r52) {
        return this.f13437c.addSubMenu(r22, r32, r42, r52);
    }

    @Override // android.view.Menu
    public final MenuItem add(int r22, int r32, int r42, int r52) {
        return g(this.f13437c.add(r22, r32, r42, r52));
    }
}
