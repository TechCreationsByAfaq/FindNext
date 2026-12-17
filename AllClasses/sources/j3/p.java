package j3;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzcl;
import com.google.android.gms.internal.p002firebaseauthapi.zzcv;
import com.google.android.gms.internal.p002firebaseauthapi.zzmy;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static p f12764c;

    /* renamed from: a, reason: collision with root package name */
    public final String f12765a;

    /* renamed from: b, reason: collision with root package name */
    public final zzmy f12766b;

    public p(String r12, zzmy r22) {
        this.f12765a = r12;
        this.f12766b = r22;
    }

    public static p a(Context r52, String r6) {
        p r02 = f12764c;
        if (r02 == null) goto L27;
        if (Objects.equals(r02.f12765a, r6) == false) goto L27;
    L24:
        return f12764c;
    L27:
        zzcl.zza();     // Catch: Throwable -> L9 GeneralSecurityException -> L11
        zzmy r53 = b(r52, r6);     // Catch: Throwable -> L9 GeneralSecurityException -> L11
    L22:
        f12764c = new p(r6, r53);
    L9:
        e = move-exception;
        Log.e("FirebearStorageCryptoHelper", "Exception encountered during crypto setup:\n" + e.getMessage());
        if ((e instanceof GeneralSecurityException) == false) goto L21;
        r52.getSharedPreferences("com.google.firebase.auth.api.crypto." + r6, 0).edit().remove("StorageCryptoKeyset").apply();
        r53 = b(r52, r6);     // Catch: Throwable -> L17 GeneralSecurityException -> L19
    L17:
        e = move-exception;
        Log.e("FirebearStorageCryptoHelper", "Exception encountered during second attempt to crypto setup:\n" + e.getMessage());
    L21:
        r53 = null;
        goto L22
    }

    public static zzmy b(Context r32, String r42) {
        return new zzmy.zza().zza(r32, "StorageCryptoKeyset", "com.google.firebase.auth.api.crypto." + r42).zza(zzcv.zzb).zza("android-keystore://firebear_main_key_id_for_storage_crypto." + r42).zza();
    }
}
