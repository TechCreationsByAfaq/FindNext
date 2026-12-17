package com.google.android.recaptcha.internal;

import com.google.android.gms.common.api.f;

/* loaded from: classes.dex */
public enum zzlq extends Enum implements zznf {
    public static final zzlq zza = null;
    public static final zzlq zzb = null;
    public static final zzlq zzc = null;
    public static final zzlq zzd = null;
    public static final zzlq zze = null;
    public static final zzlq zzf = null;
    public static final zzlq zzg = null;
    public static final zzlq zzh = null;
    public static final zzlq zzi = null;
    public static final zzlq zzj = null;
    public static final zzlq zzk = null;
    public static final zzlq zzl = null;
    private static final /* synthetic */ zzlq[] zzm = null;
    private final int zzn;

    static {
        zzlq r02 = new zzlq("EDITION_UNKNOWN", 0, 0);
        zza = r02;
        zzlq r12 = new zzlq("EDITION_LEGACY", 1, 900);
        zzb = r12;
        zzlq r32 = new zzlq("EDITION_PROTO2", 2, 998);
        zzc = r32;
        zzlq r42 = new zzlq("EDITION_PROTO3", 3, 999);
        zzd = r42;
        zzlq r8 = new zzlq("EDITION_2023", 4, 1000);
        zze = r8;
        zzlq r10 = new zzlq("EDITION_2024", 5, 1001);
        zzf = r10;
        zzlq r122 = new zzlq("EDITION_1_TEST_ONLY", 6, 1);
        zzg = r122;
        zzlq r13 = new zzlq("EDITION_2_TEST_ONLY", 7, 2);
        zzh = r13;
        zzlq r15 = new zzlq("EDITION_99997_TEST_ONLY", 8, 99997);
        zzi = r15;
        zzlq r9 = new zzlq("EDITION_99998_TEST_ONLY", 9, 99998);
        zzj = r9;
        zzlq r6 = new zzlq("EDITION_99999_TEST_ONLY", 10, 99999);
        zzk = r6;
        zzlq r7 = new zzlq("EDITION_MAX", 11, f.API_PRIORITY_OTHER);
        zzl = r7;
        zzm = new zzlq[]{r02, r12, r32, r42, r8, r10, r122, r13, r15, r9, r6, r7};
    }

    zzlq(String r12, int r22, int r32) {
        this.zzn = r32;
    }

    public static zzlq[] values() {
        return (zzlq[]) zzm.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzn);
    }

    @Override // com.google.android.recaptcha.internal.zznf
    public final int zza() {
        return this.zzn;
    }
}
