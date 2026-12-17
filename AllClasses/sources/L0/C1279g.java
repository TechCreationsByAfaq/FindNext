package l0;

import android.graphics.Bitmap;
import android.os.Build;

/* renamed from: l0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1279g {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f13048a;

    public C1279g(Bitmap r12) {
        this.f13048a = r12;
    }

    public final int a() {
        Bitmap.Config r02 = this.f13048a.getConfig();
        if (r02 != Bitmap.Config.ALPHA_8) goto L6;
        return 1;
    L6:
        if (r02 != Bitmap.Config.RGB_565) goto L9;
        return 2;
    L9:
        if (r02 == Bitmap.Config.ARGB_4444) goto L23;
        int r12 = Build.VERSION.SDK_INT;
        if (r12 >= 26) goto L14;
    L16:
        if (r12 < 26) goto L23;
        if (r02 != com.mapbox.common.location.e.u()) goto L23;
        return 4;
    L14:
        if (r02 != com.mapbox.common.location.e.b()) goto L16;
        return 3;
    L23:
        return 0;
    }
}
