package Y1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* loaded from: classes.dex */
public final class p extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable.ConstantState f7436a;

    public p(Drawable.ConstantState r12) {
        this.f7436a = r12;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f7436a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f7436a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        q r02 = new q();
        r02.f7390a = (VectorDrawable) this.f7436a.newDrawable();
        return r02;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources r32) {
        q r02 = new q();
        r02.f7390a = (VectorDrawable) this.f7436a.newDrawable(r32);
        return r02;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources r32, Resources.Theme r42) {
        q r02 = new q();
        r02.f7390a = (VectorDrawable) this.f7436a.newDrawable(r32, r42);
        return r02;
    }
}
