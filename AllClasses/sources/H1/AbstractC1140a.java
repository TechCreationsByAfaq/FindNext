package h1;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;

/* renamed from: h1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1140a {
    public static Signature[] a(SigningInfo r02) {
        return r02.getApkContentsSigners();
    }

    public static long b(PackageInfo r22) {
        return r22.getLongVersionCode();
    }

    public static Signature[] c(SigningInfo r02) {
        return r02.getSigningCertificateHistory();
    }

    public static boolean d(SigningInfo r02) {
        return r02.hasMultipleSigners();
    }

    public static boolean e(PackageManager r02, String r12, byte[] r22, int r32) {
        return r02.hasSigningCertificate(r12, r22, r32);
    }
}
