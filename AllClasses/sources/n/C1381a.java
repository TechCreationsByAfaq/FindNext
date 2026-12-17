package n;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import g1.AbstractC1126h;
import k1.AbstractC1247a;
import l1.InterfaceMenuItemC1296a;

/* renamed from: n.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1381a implements InterfaceMenuItemC1296a {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f13459a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f13460b;

    /* renamed from: c, reason: collision with root package name */
    public Intent f13461c;

    /* renamed from: d, reason: collision with root package name */
    public char f13462d;

    /* renamed from: e, reason: collision with root package name */
    public int f13463e;

    /* renamed from: f, reason: collision with root package name */
    public char f13464f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f13465h;

    /* renamed from: i, reason: collision with root package name */
    public Context f13466i;
    public CharSequence j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f13467k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f13468l;

    /* renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f13469m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f13470n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f13471o;

    /* renamed from: p, reason: collision with root package name */
    public int f13472p;

    @Override // l1.InterfaceMenuItemC1296a
    public final InterfaceMenuItemC1296a a(o r12) {
        throw new UnsupportedOperationException();
    }

    @Override // l1.InterfaceMenuItemC1296a
    public final o b() {
        return null;
    }

    public final void c() {
        Drawable r02 = this.f13465h;
        if (r02 != null) goto L5;
        return;
    L5:
        if (this.f13470n == false) goto L7;
    L8:
        this.f13465h = r02;
        Drawable r03 = r02.mutate();
        this.f13465h = r03;
        if (this.f13470n == false) goto L12;
        AbstractC1247a.h(r03, this.f13468l);
    L12:
        if (this.f13471o == false) goto L17;
        AbstractC1247a.i(this.f13465h, this.f13469m);
        return;
    L17:
        return;
    L7:
        if (this.f13471o == true) goto L8;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f13464f;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f13465h;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f13468l;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f13469m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f13461c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f13463e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f13462d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f13459a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence r02 = this.f13460b;
        if (r02 == null) goto L6;
        return r02;
    L6:
        return this.f13459a;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f13467k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.f13472p & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.f13472p & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.f13472p & 16) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        if ((this.f13472p & 8) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider r12) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View r12) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char r12) {
        this.f13464f = Character.toLowerCase(r12);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean r22) {
        int r02 = this.f13472p & (-2);
        this.f13472p = (r22 ? 1 : 0) | r02;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean r22) {
        int r02 = this.f13472p & (-3);
        if (r22 == false) goto L5;
        int r23 = 2;
    L6:
        this.f13472p = r23 | r02;
        return this;
    L5:
        r23 = 0;
        goto L6
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence r12) {
        this.j = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean r22) {
        int r02 = this.f13472p & (-17);
        if (r22 == false) goto L5;
        int r23 = 16;
    L6:
        this.f13472p = r23 | r02;
        return this;
    L5:
        r23 = 0;
        goto L6
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable r12) {
        this.f13465h = r12;
        c();
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList r12) {
        this.f13468l = r12;
        this.f13470n = true;
        c();
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode r12) {
        this.f13469m = r12;
        this.f13471o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent r12) {
        this.f13461c = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char r12) {
        this.f13462d = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener r12) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char r12, char r22) {
        this.f13462d = r12;
        this.f13464f = Character.toLowerCase(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence r12) {
        this.f13459a = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence r12) {
        this.f13460b = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence r12) {
        this.f13467k = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean r32) {
        int r12 = 8;
        int r02 = this.f13472p & 8;
        if (r32 == false) goto L5;
        r12 = 0;
    L5:
        this.f13472p = r02 | r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int r12) {
        throw new UnsupportedOperationException();
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char r12, int r22) {
        this.f13464f = Character.toLowerCase(r12);
        this.g = KeyEvent.normalizeMetaState(r22);
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final InterfaceMenuItemC1296a setContentDescription(CharSequence r12) {
        this.j = r12;
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char r12, int r22) {
        this.f13462d = r12;
        this.f13463e = KeyEvent.normalizeMetaState(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int r22) {
        this.f13459a = this.f13466i.getResources().getString(r22);
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final InterfaceMenuItemC1296a setTooltipText(CharSequence r12) {
        this.f13467k = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int r22) {
        this.f13465h = AbstractC1126h.getDrawable(this.f13466i, r22);
        c();
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setShortcut(char r12, char r22, int r32, int r42) {
        this.f13462d = r12;
        this.f13463e = KeyEvent.normalizeMetaState(r32);
        this.f13464f = Character.toLowerCase(r22);
        this.g = KeyEvent.normalizeMetaState(r42);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener r12) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int r12) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int r12) {
        return this;
    }
}
