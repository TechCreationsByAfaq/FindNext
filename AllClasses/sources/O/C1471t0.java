package o;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import k1.AbstractC1247a;

/* renamed from: o.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1471t0 extends Drawable implements Drawable.Callback {

    /* renamed from: a, reason: collision with root package name */
    public Drawable f13923a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13924b;

    public final void a(Canvas r22) {
        this.f13923a.draw(r22);
    }

    public final void b(float r22, float r32) {
        AbstractC1247a.e(this.f13923a, r22, r32);
    }

    public final void c(int r22, int r32, int r42, int r52) {
        AbstractC1247a.f(this.f13923a, r22, r32, r42, r52);
    }

    public final boolean d(boolean r22, boolean r32) {
        if (super.setVisible(r22, r32) == false) goto L5;
    L8:
        return true;
    L5:
        if (this.f13923a.setVisible(r22, r32) == true) goto L8;
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r22) {
        if (this.f13924b == false) goto L6;
        a(r22);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return this.f13923a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f13923a.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f13923a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f13923a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.f13923a.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.f13923a.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f13923a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect r22) {
        return this.f13923a.getPadding(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final int[] getState() {
        return this.f13923a.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        return this.f13923a.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable r12) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f13923a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f13923a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f13923a.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r22) {
        this.f13923a.setBounds(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int r22) {
        return this.f13923a.setLevel(r22);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable r12, Runnable r22, long r32) {
        scheduleSelf(r22, r32);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r22) {
        this.f13923a.setAlpha(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean r22) {
        this.f13923a.setAutoMirrored(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int r22) {
        this.f13923a.setChangingConfigurations(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r22) {
        this.f13923a.setColorFilter(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean r22) {
        this.f13923a.setDither(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean r22) {
        this.f13923a.setFilterBitmap(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float r22, float r32) {
        if (this.f13924b == false) goto L6;
        b(r22, r32);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int r22, int r32, int r42, int r52) {
        if (this.f13924b == false) goto L6;
        c(r22, r32, r42, r52);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] r22) {
        if (this.f13924b == true) goto L5;
        return false;
    L5:
        return this.f13923a.setState(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int r22) {
        AbstractC1247a.g(this.f13923a, r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList r22) {
        AbstractC1247a.h(this.f13923a, r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode r22) {
        AbstractC1247a.i(this.f13923a, r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r22, boolean r32) {
        if (this.f13924b == true) goto L5;
        return false;
    L5:
        return d(r22, r32);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable r12, Runnable r22) {
        unscheduleSelf(r22);
    }
}
