package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzahg extends Enum<zzahg> {
    public static final zzahg zza = null;
    private static final zzahg zzb = null;
    private static final /* synthetic */ zzahg[] zzc = null;
    private final String zzd;

    static {
        zzahg r02 = new zzahg("ACCESS_TOKEN", 0, "ACCESS_TOKEN");
        zza = r02;
        zzahg r12 = new zzahg("ID_TOKEN", 1, "idToken");
        zzb = r12;
        zzc = new zzahg[]{r02, r12};
    }

    zzahg(String r12, int r22, String r32) {
        this.zzd = r32;
    }

    public static zzahg[] values() {
        return (zzahg[]) zzc.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzd;
    }
}
