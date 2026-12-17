package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzahh extends Enum<zzahh> {
    public static final zzahh zza = null;
    private static final zzahh zzb = null;
    private static final /* synthetic */ zzahh[] zzc = null;
    private final String zzd;

    static {
        zzahh r02 = new zzahh("REFRESH_TOKEN", 0, "refresh_token");
        zza = r02;
        zzahh r22 = new zzahh("AUTHORIZATION_CODE", 1, "authorization_code");
        zzb = r22;
        zzc = new zzahh[]{r02, r22};
    }

    zzahh(String r12, int r22, String r32) {
        this.zzd = r32;
    }

    public static zzahh[] values() {
        return (zzahh[]) zzc.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzd;
    }
}
