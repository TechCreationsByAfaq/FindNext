package n;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import k1.AbstractC1247a;
import l1.InterfaceMenuItemC1296a;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class n implements InterfaceMenuItemC1296a {

    /* renamed from: A, reason: collision with root package name */
    public o f13545A;

    /* renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f13546B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f13547C;

    /* renamed from: a, reason: collision with root package name */
    public final int f13548a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13549b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13550c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13551d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f13552e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f13553f;
    public Intent g;

    /* renamed from: h, reason: collision with root package name */
    public char f13554h;

    /* renamed from: i, reason: collision with root package name */
    public int f13555i;
    public char j;

    /* renamed from: k, reason: collision with root package name */
    public int f13556k;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f13557l;

    /* renamed from: m, reason: collision with root package name */
    public int f13558m;

    /* renamed from: n, reason: collision with root package name */
    public final l f13559n;

    /* renamed from: o, reason: collision with root package name */
    public E f13560o;

    /* renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f13561p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f13562q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f13563r;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f13564s;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f13565t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f13566u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13567v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f13568w;

    /* renamed from: x, reason: collision with root package name */
    public int f13569x;

    /* renamed from: y, reason: collision with root package name */
    public int f13570y;

    /* renamed from: z, reason: collision with root package name */
    public View f13571z;

    public n(l r32, int r42, int r52, int r6, int r7, CharSequence r8, int r9) {
        this.f13555i = 4096;
        this.f13556k = 4096;
        this.f13558m = 0;
        this.f13564s = null;
        this.f13565t = null;
        this.f13566u = false;
        this.f13567v = false;
        this.f13568w = false;
        this.f13569x = 16;
        this.f13547C = false;
        this.f13559n = r32;
        this.f13548a = r52;
        this.f13549b = r42;
        this.f13550c = r6;
        this.f13551d = r7;
        this.f13552e = r8;
        this.f13570y = r9;
    }

    public static void c(StringBuilder r02, int r12, int r22, String r32) {
        if ((r12 & r22) != r22) goto L6;
        r02.append(r32);
        return;
    }

    @Override // l1.InterfaceMenuItemC1296a
    public final InterfaceMenuItemC1296a a(o r32) {
        this.f13571z = null;
        this.f13545A = r32;
        this.f13559n.p(true);
        o r33 = this.f13545A;
        if (r33 == null) goto L5;
        r33.f13574c = new L3.c(this, 24);
        r33.f13572a.setVisibilityListener(r33);
    L5:
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a
    public final o b() {
        return this.f13545A;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f13570y & 8) != 0) goto L6;
        return false;
    L6:
        if (this.f13571z != null) goto L9;
        return true;
    L9:
        MenuItem.OnActionExpandListener r02 = this.f13546B;
        if (r02 == null) goto L16;
        if (r02.onMenuItemActionCollapse(this) == true) goto L16;
        return false;
    L16:
        return this.f13559n.d(this);
    }

    public final Drawable d(Drawable r22) {
        if (r22 != null) goto L4;
    L16:
        return r22;
    L4:
        if (this.f13568w == false) goto L16;
        if (this.f13566u == false) goto L8;
    L9:
        r22 = r22.mutate();
        if (this.f13566u == false) goto L13;
        AbstractC1247a.h(r22, this.f13564s);
    L13:
        if (this.f13567v == false) goto L15;
        AbstractC1247a.i(r22, this.f13565t);
    L15:
        this.f13568w = false;
        goto L16
    L8:
        if (this.f13567v == false) goto L16;
        goto L9
    }

    public final boolean e() {
        if ((this.f13570y & 8) != 0) goto L5;
        return false;
    L5:
        if (this.f13571z != null) goto L10;
        o r02 = this.f13545A;
        if (r02 == null) goto L10;
        this.f13571z = r02.a(this);
    L10:
        if (this.f13571z == null) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (e() == true) goto L5;
        return false;
    L5:
        MenuItem.OnActionExpandListener r02 = this.f13546B;
        if (r02 == null) goto L12;
        if (r02.onMenuItemActionExpand(this) == true) goto L12;
        return false;
    L12:
        return this.f13559n.f(this);
    }

    public final boolean f() {
        if ((this.f13569x & 32) != 32) goto L5;
        return true;
    L5:
        return false;
    }

    public final void g(boolean r12) {
        if (r12 == false) goto L4;
        this.f13569x |= 32;
        return;
    L4:
        this.f13569x &= -33;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View r02 = this.f13571z;
        if (r02 == null) goto L5;
        return r02;
    L5:
        o r03 = this.f13545A;
        if (r03 == null) goto L9;
        View r04 = r03.a(this);
        this.f13571z = r04;
        return r04;
    L9:
        return null;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f13556k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.j;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f13562q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f13549b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable r02 = this.f13557l;
        if (r02 != null) goto L5;
        int r03 = this.f13558m;
        if (r03 == 0) goto L10;
        Drawable r04 = AbstractC1693g.C(this.f13559n.f13520a, r03);
        this.f13558m = 0;
        this.f13557l = r04;
        return d(r04);
    L10:
        return null;
    L5:
        return d(r02);
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f13564s;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f13565t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f13548a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f13555i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f13554h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f13550c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f13560o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f13552e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence r02 = this.f13553f;
        if (r02 == null) goto L6;
        return r02;
    L6:
        return this.f13552e;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f13563r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        if (this.f13560o == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f13547C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.f13569x & 1) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.f13569x & 2) != 2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.f13569x & 16) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        o r02 = this.f13545A;
        if (r02 == null) goto L13;
        if (r02.f13572a.overridesItemVisibility() == false) goto L13;
        if ((this.f13569x & 8) == 0) goto L9;
        return false;
    L9:
        if (this.f13545A.f13572a.isVisible() == true) goto L11;
        return false;
    L11:
        return true;
    L13:
        if ((this.f13569x & 8) == 0) goto L15;
        return false;
    L15:
        return true;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider r22) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View r32) {
        this.f13571z = r32;
        this.f13545A = null;
        if (r32 != null) goto L5;
    L9:
        l r33 = this.f13559n;
        r33.f13528k = true;
        r33.p(true);
        return this;
    L5:
        if (r32.getId() != (-1)) goto L9;
        int r02 = this.f13548a;
        if (r02 <= 0) goto L9;
        r32.setId(r02);
        goto L9
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char r22) {
        if (this.j != r22) goto L5;
        return this;
    L5:
        this.j = Character.toLowerCase(r22);
        this.f13559n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean r32) {
        int r02 = this.f13569x;
        int r33 = r32 ? 1 : 0;
        int r34 = r33 | (r02 & (-2));
        this.f13569x = r34;
        if (r02 == r34) goto L5;
        this.f13559n.p(false);
    L5:
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean r10) {
        int r02 = this.f13569x;
        int r22 = 2;
        if ((r02 & 4) == 0) goto L25;
        l r102 = this.f13559n;
        r102.getClass();
        ArrayList r03 = r102.f13525f;
        int r12 = r03.size();
        r102.w();
        int r42 = 0;
    L5:
        if (r42 >= r12) goto L24;
        n r52 = (n) r03.get(r42);
        if (r52.f13549b != this.f13549b) goto L23;
        if ((r52.f13569x & 4) == 0) goto L23;
        if (r52.isCheckable() == false) goto L23;
        if (r52 != this) goto L15;
        boolean r6 = true;
    L16:
        int r7 = r52.f13569x;
        int r8 = r7 & (-3);
        if (r6 == false) goto L19;
        int r62 = 2;
    L20:
        int r63 = r62 | r8;
        r52.f13569x = r63;
        if (r7 == r63) goto L23;
        r52.f13559n.p(false);
        goto L23
    L19:
        r62 = 0;
        goto L20
    L15:
        r6 = false;
    L23:
        r42 = r42 + 1;
        goto L5
    L24:
        r102.v();
    L32:
        return this;
    L25:
        int r13 = r02 & (-3);
        if (r10 == true) goto L29;
        r22 = 0;
    L29:
        int r103 = r13 | r22;
        this.f13569x = r103;
        if (r02 == r103) goto L32;
        this.f13559n.p(false);
        goto L32
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence r12) {
        setContentDescription(r12);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean r22) {
        if (r22 == false) goto L4;
        this.f13569x |= 16;
    L5:
        this.f13559n.p(false);
        return this;
    L4:
        this.f13569x &= -17;
        goto L5
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable r22) {
        this.f13558m = 0;
        this.f13557l = r22;
        this.f13568w = true;
        this.f13559n.p(false);
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList r22) {
        this.f13564s = r22;
        this.f13566u = true;
        this.f13568w = true;
        this.f13559n.p(false);
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode r22) {
        this.f13565t = r22;
        this.f13567v = true;
        this.f13568w = true;
        this.f13559n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent r12) {
        this.g = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char r22) {
        if (this.f13554h != r22) goto L5;
        return this;
    L5:
        this.f13554h = r22;
        this.f13559n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener r12) {
        this.f13546B = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener r12) {
        this.f13561p = r12;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char r12, char r22) {
        this.f13554h = r12;
        this.j = Character.toLowerCase(r22);
        this.f13559n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int r42) {
        int r02 = r42 & 3;
        if (r02 == 0) goto L10;
        if (r02 == 1) goto L10;
        if (r02 == 2) goto L10;
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    L10:
        this.f13570y = r42;
        l r43 = this.f13559n;
        r43.f13528k = true;
        r43.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int r12) {
        setShowAsAction(r12);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence r32) {
        this.f13552e = r32;
        this.f13559n.p(false);
        E r02 = this.f13560o;
        if (r02 == null) goto L5;
        r02.setHeaderTitle(r32);
    L5:
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence r22) {
        this.f13553f = r22;
        this.f13559n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence r12) {
        setTooltipText(r12);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean r32) {
        int r02 = this.f13569x;
        int r12 = r02 & (-9);
        if (r32 == false) goto L5;
        int r33 = 0;
    L6:
        int r34 = r33 | r12;
        this.f13569x = r34;
        if (r02 == r34) goto L9;
        l r35 = this.f13559n;
        r35.f13526h = true;
        r35.p(true);
    L9:
        return this;
    L5:
        r33 = 8;
        goto L6
    }

    public final String toString() {
        CharSequence r02 = this.f13552e;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.toString();
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final InterfaceMenuItemC1296a setContentDescription(CharSequence r22) {
        this.f13562q = r22;
        this.f13559n.p(false);
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final InterfaceMenuItemC1296a setTooltipText(CharSequence r22) {
        this.f13563r = r22;
        this.f13559n.p(false);
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char r22, int r32) {
        if (this.j == r22) goto L5;
    L7:
        this.j = Character.toLowerCase(r22);
        this.f13556k = KeyEvent.normalizeMetaState(r32);
        this.f13559n.p(false);
        return this;
    L5:
        if (this.f13556k != r32) goto L7;
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char r22, int r32) {
        if (this.f13554h == r22) goto L5;
    L7:
        this.f13554h = r22;
        this.f13555i = KeyEvent.normalizeMetaState(r32);
        this.f13559n.p(false);
        return this;
    L5:
        if (this.f13555i != r32) goto L7;
        return this;
    }

    @Override // l1.InterfaceMenuItemC1296a, android.view.MenuItem
    public final MenuItem setShortcut(char r12, char r22, int r32, int r42) {
        this.f13554h = r12;
        this.f13555i = KeyEvent.normalizeMetaState(r32);
        this.j = Character.toLowerCase(r22);
        this.f13556k = KeyEvent.normalizeMetaState(r42);
        this.f13559n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int r22) {
        this.f13557l = null;
        this.f13558m = r22;
        this.f13568w = true;
        this.f13559n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int r22) {
        setTitle(this.f13559n.f13520a.getString(r22));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int r42) {
        Context r02 = this.f13559n.f13520a;
        View r43 = LayoutInflater.from(r02).inflate(r42, new LinearLayout(r02), false);
        this.f13571z = r43;
        this.f13545A = null;
        if (r43 != null) goto L5;
    L9:
        l r44 = this.f13559n;
        r44.f13528k = true;
        r44.p(true);
        return this;
    L5:
        if (r43.getId() != (-1)) goto L9;
        int r03 = this.f13548a;
        if (r03 <= 0) goto L9;
        r43.setId(r03);
        goto L9
    }
}
