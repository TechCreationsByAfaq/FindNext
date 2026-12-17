package l1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import n.o;

/* renamed from: l1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceMenuItemC1296a extends MenuItem {
    InterfaceMenuItemC1296a a(o r12);

    o b();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    MenuItem setAlphabeticShortcut(char r12, int r22);

    @Override // android.view.MenuItem
    InterfaceMenuItemC1296a setContentDescription(CharSequence r12);

    @Override // android.view.MenuItem
    MenuItem setIconTintList(ColorStateList r12);

    @Override // android.view.MenuItem
    MenuItem setIconTintMode(PorterDuff.Mode r12);

    @Override // android.view.MenuItem
    MenuItem setNumericShortcut(char r12, int r22);

    @Override // android.view.MenuItem
    MenuItem setShortcut(char r12, char r22, int r32, int r42);

    @Override // android.view.MenuItem
    InterfaceMenuItemC1296a setTooltipText(CharSequence r12);
}
