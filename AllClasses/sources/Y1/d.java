package Y1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class d extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable.ConstantState f7384a;

    public d(Drawable.ConstantState r12) {
        this.f7384a = r12;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f7384a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f7384a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        e r02 = new e(null);
        Drawable r12 = this.f7384a.newDrawable();
        r02.f7390a = r12;
        r12.setCallback(r02.f7387d);
        return r02;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources r32) {
        e r02 = new e(null);
        Drawable r33 = this.f7384a.newDrawable(r32);
        r02.f7390a = r33;
        r33.setCallback(r02.f7387d);
        return r02;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources r32, Resources.Theme r42) {
        e r02 = new e(null);
        Drawable r33 = this.f7384a.newDrawable(r32, r42);
        r02.f7390a = r33;
        r33.setCallback(r02.f7387d);
        return r02;
    }
}
