package n;

import E0.AbstractC0172b;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Method;
import l1.InterfaceMenuItemC1296a;

/* loaded from: classes.dex */
public final class s extends AbstractC0172b implements MenuItem {

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceMenuItemC1296a f13580c;

    /* renamed from: d, reason: collision with root package name */
    public Method f13581d;

    public s(Context r12, InterfaceMenuItemC1296a r22) {
        super(r12);
        if (r22 == null) goto L7;
        this.f13580c = r22;
        return;
    L7:
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return this.f13580c.collapseActionView();
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return this.f13580c.expandActionView();
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        o r02 = this.f13580c.b();
        if ((r02 instanceof o) == true) goto L5;
        return null;
    L5:
        return r02.f13572a;
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View r02 = this.f13580c.getActionView();
        if ((r02 instanceof p) == true) goto L5;
        return r02;
    L5:
        return (View) ((p) r02).f13575a;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f13580c.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f13580c.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f13580c.getContentDescription();
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f13580c.getGroupId();
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f13580c.getIcon();
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f13580c.getIconTintList();
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f13580c.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f13580c.getIntent();
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f13580c.getItemId();
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f13580c.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f13580c.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f13580c.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f13580c.getOrder();
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f13580c.getSubMenu();
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f13580c.getTitle();
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        return this.f13580c.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f13580c.getTooltipText();
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f13580c.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f13580c.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return this.f13580c.isCheckable();
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return this.f13580c.isChecked();
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return this.f13580c.isEnabled();
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return this.f13580c.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider r22) {
        o r02 = new o(this, r22);
        if (r22 != null) goto L6;
        r02 = null;
    L6:
        this.f13580c.a(r02);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View r22) {
        if ((r22 instanceof CollapsibleActionView) == false) goto L5;
        r22 = new p(r22);
    L5:
        this.f13580c.setActionView(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char r22) {
        this.f13580c.setAlphabeticShortcut(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean r22) {
        this.f13580c.setCheckable(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean r22) {
        this.f13580c.setChecked(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence r22) {
        this.f13580c.setContentDescription(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean r22) {
        this.f13580c.setEnabled(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable r22) {
        this.f13580c.setIcon(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList r22) {
        this.f13580c.setIconTintList(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode r22) {
        this.f13580c.setIconTintMode(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent r22) {
        this.f13580c.setIntent(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char r22) {
        this.f13580c.setNumericShortcut(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener r22) {
        if (r22 == null) goto L4;
        q r02 = new q(this, r22);
    L5:
        this.f13580c.setOnActionExpandListener(r02);
        return this;
    L4:
        r02 = null;
        goto L5
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener r22) {
        if (r22 == null) goto L4;
        r r02 = new r(this, r22);
    L5:
        this.f13580c.setOnMenuItemClickListener(r02);
        return this;
    L4:
        r02 = null;
        goto L5
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char r22, char r32) {
        this.f13580c.setShortcut(r22, r32);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int r22) {
        this.f13580c.setShowAsAction(r22);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int r22) {
        this.f13580c.setShowAsActionFlags(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence r22) {
        this.f13580c.setTitle(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence r22) {
        this.f13580c.setTitleCondensed(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence r22) {
        this.f13580c.setTooltipText(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean r22) {
        return this.f13580c.setVisible(r22);
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char r22, int r32) {
        this.f13580c.setAlphabeticShortcut(r22, r32);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int r22) {
        this.f13580c.setIcon(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char r22, int r32) {
        this.f13580c.setNumericShortcut(r22, r32);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char r22, char r32, int r42, int r52) {
        this.f13580c.setShortcut(r22, r32, r42, r52);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int r22) {
        this.f13580c.setTitle(r22);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int r32) {
        InterfaceMenuItemC1296a r02 = this.f13580c;
        r02.setActionView(r32);
        View r33 = r02.getActionView();
        if ((r33 instanceof CollapsibleActionView) == false) goto L5;
        r02.setActionView(new p(r33));
    L5:
        return this;
    }
}
