package j3;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzbc;
import com.google.android.gms.internal.p002firebaseauthapi.zzbd;
import com.google.android.gms.internal.p002firebaseauthapi.zzby;
import com.google.android.gms.internal.p002firebaseauthapi.zzks;
import com.google.android.gms.internal.p002firebaseauthapi.zzkt;
import com.google.android.gms.internal.p002firebaseauthapi.zzlh;
import com.google.android.gms.internal.p002firebaseauthapi.zzmy;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: c, reason: collision with root package name */
    public static w f12775c;

    /* renamed from: a, reason: collision with root package name */
    public final String f12776a;

    /* renamed from: b, reason: collision with root package name */
    public final zzmy f12777b;

    public w(Context r6, String r7) {
        this.f12776a = r7;
        zzkt.zza();     // Catch: IOException -> L5 Throwable -> L7
        zzmy.zza r62 = new zzmy.zza().zza(r6, "GenericIdpKeyset", "com.google.firebase.auth.api.crypto." + r7).zza(zzlh.zza);     // Catch: IOException -> L5 Throwable -> L7
        r62.zza("android-keystore://firebear_master_key_id." + r7);     // Catch: IOException -> L5 Throwable -> L7
        zzmy r63 = r62.zza();     // Catch: IOException -> L5 Throwable -> L7
    L9:
        this.f12777b = r63;
        return;
    L7:
        e = move-exception;
        Log.e("FirebearCryptoHelper", "Exception encountered during crypto setup:\n" + e.getMessage());
        r63 = null;
        goto L9
    }

    public static w a(Context r12, String r22) {
        w r02 = f12775c;
        if (r02 != null) goto L5;
    L6:
        f12775c = new w(r12, r22);
    L8:
        return f12775c;
    L5:
        if (Objects.equals(r02.f12776a, r22) == true) goto L8;
        goto L6
    }

    public final String b() {
        if (this.f12777b != null) goto L6;
        Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to get Public key");
        return null;
    L6:
        ByteArrayOutputStream r02 = new ByteArrayOutputStream();
        zzby r22 = zzbc.zza(r02);
        zzmy r32 = this.f12777b;     // Catch: Throwable -> L16 GeneralSecurityException -> L18
        monitor-enter(r32);     // Catch: Throwable -> L16 GeneralSecurityException -> L18
        this.f12777b.zza().zzb().zza(r22);     // Catch: Throwable -> L13
        monitor-exit(r32);     // Catch: Throwable -> L13
    L12:
        return Base64.encodeToString(r02.toByteArray(), 8);
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16 GeneralSecurityException -> L18
    L16:
        e = move-exception;
        Log.e("FirebearCryptoHelper", "Exception encountered when attempting to get Public Key:\n" + e.getMessage());
        return null;
    }

    public final String c(String r6) {
        zzmy r02 = this.f12777b;
        if (r02 != null) goto L20;
        Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to decrypt payload");
        return null;
    L20:
        monitor-enter(r02);     // Catch: Throwable -> L13 GeneralSecurityException -> L15
        String r32 = new String(((zzbd) this.f12777b.zza().zza(zzks.zza(), zzbd.class)).zza(Base64.decode(r6, 8), null), "UTF-8");     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        return r32;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L13 GeneralSecurityException -> L15
    L13:
        e = move-exception;
        Log.e("FirebearCryptoHelper", "Exception encountered while decrypting bytes:\n" + e.getMessage());
        return null;
    }
}
