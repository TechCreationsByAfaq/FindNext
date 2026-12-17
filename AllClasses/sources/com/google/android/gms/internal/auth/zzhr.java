package com.google.android.gms.internal.auth;

import java.util.List;

/* loaded from: classes.dex */
public final class zzhr extends zzeu implements zzfx {
    private static final zzhr zzb = null;
    private zzey zzd;

    static {
        zzhr r02 = new zzhr();
        zzb = r02;
        zzeu.zzg(zzhr.class, r02);
    }

    private zzhr() {
        this.zzd = zzeu.zzc();
    }

    public static /* synthetic */ zzhr zzj() {
        return zzb;
    }

    public static zzhr zzk(byte[] r12) {
        return (zzhr) zzeu.zzb(zzb, r12);
    }

    @Override // com.google.android.gms.internal.auth.zzeu
    public final Object zzi(int r12, Object r22, Object r32) {
        int r13 = r12 - 1;
        if (r13 == 0) goto L22;
        if (r13 == 2) goto L20;
        if (r13 == 3) goto L18;
        zzhp r33 = null;
        if (r13 == 4) goto L16;
        if (r13 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzhq(r33);
    L18:
        return new zzhr();
    L20:
        return zzeu.zzf(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
    L22:
        return (byte) 1;
    }

    public final List zzl() {
        return this.zzd;
    }
}
