package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;

/* loaded from: classes.dex */
final class zzalv implements zzalw {
    public zzalv() {
    }

    private static <E> zzalm<E> zzc(Object r02, long r12) {
        return (zzalm) zzanz.zze(r02, r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalw
    public final <L> List<L> zza(Object r32, long r42) {
        zzalm r02 = zzc(r32, r42);
        if (r02.zzc() == true) goto L10;
        int r12 = r02.size();
        if (r12 != 0) goto L7;
        int r13 = 10;
    L8:
        zzalm r03 = r02.zza(r13);
        zzanz.zza(r32, r42, r03);
        return r03;
    L7:
        r13 = r12 << 1;
        goto L8
    L10:
        return r02;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalw
    public final void zzb(Object r12, long r22) {
        zzc(r12, r22).zzb();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalw
    public final <E> void zza(Object r52, Object r6, long r7) {
        zzalm r02 = zzc(r52, r7);
        zzalm r62 = zzc(r6, r7);
        int r12 = r02.size();
        int r22 = r62.size();
        if (r12 <= 0) goto L9;
        if (r22 <= 0) goto L9;
        if (r02.zzc() == true) goto L8;
        r02 = r02.zza(r22 + r12);
    L8:
        r02.addAll(r62);
    L9:
        if (r12 <= 0) goto L11;
        r62 = r02;
    L11:
        zzanz.zza(r52, r7, r62);
    }
}
