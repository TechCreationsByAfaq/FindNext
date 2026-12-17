package com.google.android.gms.internal.p002firebaseauthapi;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.KeyGenerator;

/* loaded from: classes.dex */
public final class zznd implements zzbx {
    private static final Object zza = null;

    public static final class zza {
        public zza() {
            zznd.zza();
        }
    }

    static {
        zza = new Object();
    }

    public zznd() {
        this(new zza());
    }

    public static /* synthetic */ boolean zza() {
        return true;
    }

    public static boolean zzc(String r32) {
        Object r02 = zza;
        monitor-enter(r02);
        String r33 = zzaai.zza("android-keystore://", r32);     // Catch: Throwable -> L10
        if (zzmz.zzb(r33) == true) goto L12;
        KeyGenParameterSpec r34 = new KeyGenParameterSpec.Builder(r33, 3).setKeySize(256).setBlockModes(new String[]{"GCM"}).setEncryptionPaddings(new String[]{"NoPadding"}).build();     // Catch: Throwable -> L10
        KeyGenerator r12 = KeyGenerator.getInstance("AES", "AndroidKeyStore");     // Catch: Throwable -> L10
        r12.init(r34);     // Catch: Throwable -> L10
        r12.generateKey();     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        return true;
    L12:
        monitor-exit(r02);     // Catch: Throwable -> L10
        return false;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbx
    public final boolean zzb(String r22) {
        if (r22.toLowerCase(Locale.US).startsWith("android-keystore://") == false) goto L6;
        return true;
    L6:
        return false;
    }

    private zznd(zza r12) {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbx
    public final zzba zza(String r52) {
        Object r02 = zza;     // Catch: IOException -> L14
        monitor-enter(r02);     // Catch: IOException -> L14
        zznb r12 = new zznb(zzaai.zza("android-keystore://", r52));     // Catch: Throwable -> L8
        byte[] r53 = zzqd.zza(10);     // Catch: Throwable -> L8
        byte[] r22 = new byte[0];     // Catch: Throwable -> L8
        if (Arrays.equals(r53, r12.zza(r12.zzb(r53, r22), r22)) == false) goto L11;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return r12;
    L11:
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;     // Catch: IOException -> L14
    L14:
        e = move-exception;
        throw new GeneralSecurityException(e);
    }
}
