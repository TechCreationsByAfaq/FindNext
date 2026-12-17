package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class zziv {
    private static final Logger zza = null;
    private static final AtomicBoolean zzb = null;

    public enum zza extends Enum<zza> {
        public static final zza zza = null;
        public static final zza zzb = null;
        private static final /* synthetic */ zza[] zzc = null;

        static {
            zziy r32 = null;
            zzix r02 = new zzix("ALGORITHM_NOT_FIPS", 0, r32);
            zza = r02;
            zziz r12 = new zziz("ALGORITHM_REQUIRES_BORINGCRYPTO", 1, r32);
            zzb = r12;
            zzc = new zza[]{r02, r12};
        }

        /* synthetic */ zza(String r12, int r22, zziy r32) {
            this(r12, r22);
        }

        public static zza[] values() {
            return (zza[]) zzc.clone();
        }

        public abstract boolean zza();

        zza(String r12, int r22) {
        }
    }

    static {
        zza = Logger.getLogger(zziv.class.getName());
        zzb = new AtomicBoolean(false);
    }

    private zziv() {
    }

    public static Boolean zza() {
        return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", new Class[0]).invoke(null, new Object[0]);
    L4:
        zza.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
        return Boolean.FALSE;
    }

    public static boolean zzb() {
        if (zzb.get() == false) goto L6;
        return true;
    L6:
        return false;
    }
}
