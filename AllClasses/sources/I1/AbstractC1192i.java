package i1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: i1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1192i {
    public static Drawable a(Resources r02, int r12, Resources.Theme r22) {
        return r02.getDrawable(r12, r22);
    }

    public static Drawable b(Resources r02, int r12, int r22, Resources.Theme r32) {
        return r02.getDrawableForDensity(r12, r22, r32);
    }
}
