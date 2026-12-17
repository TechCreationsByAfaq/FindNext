package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import f5.f;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;

/* loaded from: classes.dex */
public final class zzmy {
    private static final Object zza = null;
    private static final String zzb = "zzmy";
    private zzbw zzc;

    public static final class zza {
        private Context zza;
        private String zzb;
        private String zzc;
        private String zzd;
        private zzba zze;
        private boolean zzf;
        private zzbj zzg;
        private zzxb zzh;
        private zzbw zzi;

        public zza() {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = null;
            this.zzf = true;
            this.zzg = null;
            this.zzh = null;
        }

        public static /* bridge */ /* synthetic */ Context zza(zza r02) {
            return r02.zza;
        }

        public static /* bridge */ /* synthetic */ zzbw zzb(zza r02) {
            return r02.zzi;
        }

        public static /* bridge */ /* synthetic */ String zzc(zza r02) {
            return r02.zzb;
        }

        public static /* bridge */ /* synthetic */ String zzd(zza r02) {
            return r02.zzc;
        }

        private static zzbw zza(byte[] r12) {
            return zzbw.zza(zzbz.zza(zzaz.zza(r12), zzbf.zza()));
        }

        private final zzba zzb() {
            zzmy.zzd();
            zznd r12 = new zznd();
            boolean r32 = zznd.zzc(this.zzd);     // Catch: Throwable -> L14 GeneralSecurityException -> L16
            return r12.zza(this.zzd);
        L6:
            e = move-exception;
            if (r32 == false) goto L13;
            Log.w(zzmy.zzc(), "cannot use Android Keystore, it'll be disabled", e);
            return null;
        L13:
            throw new KeyStoreException(f.s("the master key ", this.zzd, " exists but is unusable"), e);
        L14:
            e = move-exception;
            Log.w(zzmy.zzc(), "cannot use Android Keystore, it'll be disabled", e);
            return null;
        }

        public final zza zza(zzxb r12) {
            this.zzh = r12;
            return this;
        }

        public final zza zza(String r22) {
            if (r22.startsWith("android-keystore://") == false) goto L11;
            if (this.zzf == false) goto L9;
            this.zzd = r22;
            return this;
        L9:
            throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
        L11:
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }

        public final zza zza(Context r12, String r22, String r32) {
            if (r12 == null) goto L6;
            this.zza = r12;
            this.zzb = r22;
            this.zzc = r32;
            return this;
        L6:
            throw new IllegalArgumentException("need an Android context");
        }

        public final synchronized zzmy zza() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.zzb == null) goto L37;
            zzxb r02 = this.zzh;     // Catch: Throwable -> L10
            if (r02 != null) goto L8;
        L12:
            Object r03 = zzmy.zzb();     // Catch: Throwable -> L10
            monitor-enter(r03);     // Catch: Throwable -> L10
            byte[] r12 = zzb(this.zza, this.zzb, this.zzc);     // Catch: Throwable -> L19
            if (r12 != null) goto L27;
            if (this.zzd == null) goto L21;
            this.zze = zzb();     // Catch: Throwable -> L19
        L21:
            zzbj r13 = this.zzg;     // Catch: Throwable -> L19
            if (r13 == null) goto L25;
            zzbm r14 = zzbm.zza(r13);     // Catch: Throwable -> L19
            zzmy.zza(r14, new zznf(this.zza, this.zzb, this.zzc), this.zze);     // Catch: Throwable -> L19
            this.zzi = zzbw.zza(r14);     // Catch: Throwable -> L19
        L30:
            zzmy r15 = new zzmy(this, null);     // Catch: Throwable -> L19
            monitor-exit(r03);     // Catch: Throwable -> L19
            monitor-exit(this);
            return r15;
        L25:
            throw new GeneralSecurityException("cannot read or generate keyset");     // Catch: Throwable -> L19
        L27:
            if (this.zzd == null) goto L29;
            zzmy.zzd();     // Catch: Throwable -> L19
            this.zzi = zzb(r12);     // Catch: Throwable -> L19
            goto L30
        L29:
            this.zzi = zza(r12);     // Catch: Throwable -> L19
        L19:
            th = move-exception;
            throw th;     // Catch: Throwable -> L10
        L8:
            if (this.zzg != null) goto L12;
            this.zzg = zzbj.zza(zzcj.zza(r02.zzk()));     // Catch: Throwable -> L10
            goto L12
        L37:
            throw new IllegalArgumentException("keysetName cannot be null");     // Catch: Throwable -> L10
        }

        private final zzbw zzb(byte[] r42) {
            this.zze = new zznd().zza(this.zzd);     // Catch: Throwable -> L12 GeneralSecurityException -> L14
            zzbv r12 = zzaz.zza(r42);     // Catch: Throwable -> L6 IOException -> L8
            zzba r22 = this.zze;     // Catch: Throwable -> L6 IOException -> L8
            return zzbw.zza(zzbm.zza(r12, r22, new byte[0]));
        L6:
            e = move-exception;
            return zza(r42);
        L11:
            throw e;
        L12:
            e = move-exception;
            zzbw r43 = zza(r42);     // Catch: IOException -> L17
            Log.w(zzmy.zzc(), "cannot use Android Keystore, it'll be disabled", e);     // Catch: IOException -> L17
            return r43;
        L17:
            throw e;
        }

        private static byte[] zzb(Context r12, String r22, String r32) {
            if (r22 == null) goto L16;
            Context r13 = r12.getApplicationContext();
            if (r32 != null) goto L6;
            SharedPreferences r14 = PreferenceManager.getDefaultSharedPreferences(r13);
        L17:
            String r15 = r14.getString(r22, null);     // Catch: Throwable -> L13
            if (r15 != null) goto L11;
            return null;
        L11:
            return zzzx.zza(r15);
        L14:
            throw new CharConversionException(f.s("can't read keyset; the pref value ", r22, " is not a valid hex string"));
        L6:
            r14 = r13.getSharedPreferences(r32, 0);
            goto L17
        L16:
            throw new IllegalArgumentException("keysetName cannot be null");
        }
    }

    static {
        zza = new Object();
    }

    public /* synthetic */ zzmy(zza r12, zzna r22) {
        this(r12);
    }

    public static /* bridge */ /* synthetic */ Object zzb() {
        return zza;
    }

    public static /* bridge */ /* synthetic */ String zzc() {
        return zzb;
    }

    public static /* synthetic */ boolean zzd() {
        return true;
    }

    public final synchronized zzbm zza() {
        monitor-enter(this);
        zzbm r02 = this.zzc.zza();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    private zzmy(zza r52) {
        new zznf(zza.zza(r52), zza.zzc(r52), zza.zzd(r52));
        this.zzc = zza.zzb(r52);
    }

    public static /* synthetic */ void zza(zzbm r12, zzby r22, zzba r32) {
        if (r32 != null) goto L4;
        zzbz.zza(r12, r22, zzbf.zza());     // Catch: IOException -> L6
        return;
    L4:
        r12.zza(r22, r32, new byte[0]);     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new GeneralSecurityException(e);
    }
}
