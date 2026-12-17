package l0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import m0.AbstractC1336c;
import m0.C1337d;

/* renamed from: l0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1283k {
    public static final AbstractC1336c a(Bitmap r02) {
        ColorSpace r03 = com.mapbox.common.location.e.e(r02);
        if (r03 == null) goto L7;
        AbstractC1336c r04 = AbstractC1272A.b(r03);
        if (r04 == null) goto L7;
        return r04;
    L7:
        return C1337d.f13332c;
    }

    public static final Bitmap b(int r02, int r12, int r22, boolean r32, AbstractC1336c r42) {
        return com.mapbox.common.location.e.c(r02, r12, M.E(r22), r32, AbstractC1272A.a(r42));
    }
}
