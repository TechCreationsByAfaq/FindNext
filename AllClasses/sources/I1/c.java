package I1;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* loaded from: classes.dex */
public final class c extends W3.a {
    @Override // W3.a
    public final Signature[] h(PackageManager r22, String r32) {
        return r22.getPackageInfo(r32, 64).signatures;
    }
}
