package k1;

import android.graphics.Bitmap;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;

/* renamed from: k1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1250d {
    public static Drawable a(Drawable r12, Drawable r22) {
        return new AdaptiveIconDrawable(r12, r22);
    }

    public static Icon b(Bitmap r02) {
        return Icon.createWithAdaptiveBitmap(r02);
    }
}
