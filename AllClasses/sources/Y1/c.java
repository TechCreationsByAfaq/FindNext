package Y1;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import r.C1596e;

/* loaded from: classes.dex */
public final class c extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public q f7380a;

    /* renamed from: b, reason: collision with root package name */
    public AnimatorSet f7381b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f7382c;

    /* renamed from: d, reason: collision with root package name */
    public C1596e f7383d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources r22) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
