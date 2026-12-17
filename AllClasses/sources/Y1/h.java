package Y1;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import k1.AbstractC1247a;

/* loaded from: classes.dex */
public abstract class h extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public Drawable f7390a;

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.a(r02, r22);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void clearColorFilter() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.clearColorFilter();
        return;
    L6:
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getCurrent();
    L7:
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getMinimumHeight();
    L7:
        return super.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getMinimumWidth();
    L7:
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getPadding(r22);
    L7:
        return super.getPadding(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final int[] getState() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getState();
    L7:
        return super.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getTransparentRegion();
    L7:
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.jumpToCurrentState();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.setLevel(r22);
    L7:
        return super.onLevelChange(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setChangingConfigurations(r22);
        return;
    L6:
        super.setChangingConfigurations(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(int r22, PorterDuff.Mode r32) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setColorFilter(r22, r32);
        return;
    L6:
        super.setColorFilter(r22, r32);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setFilterBitmap(r22);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float r22, float r32) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.e(r02, r22, r32);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int r22, int r32, int r42, int r52) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.f(r02, r22, r32, r42, r52);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.setState(r22);
    L7:
        return super.setState(r22);
    }
}
