package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzpl<P> {
    private static final zzaaj zza = null;
    private final Map<zzaaj, List<P>> zzb;

    static {
        zza = zzaaj.zza(new byte[0]);
    }

    public /* synthetic */ zzpl(Map r12, zzpp r22) {
        this(r12);
    }

    public final Iterable<P> zza(byte[] r52) {
        List<P> r02 = this.zzb.get(zza);
        if (r52.length < 5) goto L5;
        List<P> r53 = this.zzb.get(zzaaj.zza(r52, 0, 5));
    L6:
        if (r02 != null) goto L10;
        if (r53 != null) goto L10;
        return new ArrayList();
    L10:
        if (r02 != null) goto L12;
        return r53;
    L12:
        if (r53 != null) goto L15;
        return r02;
    L15:
        return new zzpo(this, r53, r02);
    L5:
        r53 = null;
        goto L6
    }

    private zzpl(Map<zzaaj, List<P>> r12) {
        this.zzb = r12;
    }
}
