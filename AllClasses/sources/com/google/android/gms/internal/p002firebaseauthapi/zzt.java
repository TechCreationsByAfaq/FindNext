package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzt {
    private final zzf zza;
    private final zzz zzb;
    private final int zzc;

    private zzt(zzz r42) {
        this(r42, false, zzj.zza, f.API_PRIORITY_OTHER);
    }

    public static /* bridge */ /* synthetic */ int zza(zzt r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ zzf zzb(zzt r02) {
        return r02.zza;
    }

    public static zzt zza(char r22) {
        final zzh r02 = new zzh(r22);
        zzu.zza(r02);
        return new zzt(new zzw(r02));
    }

    private zzt(zzz r12, boolean r22, zzf r32, int r42) {
        this.zzb = r12;
        this.zza = r32;
        this.zzc = f.API_PRIORITY_OTHER;
    }

    public static zzt zza(String r32) {
        final zzl r33 = zzp.zza(r32);
        if (r33.zza("").zzc() == true) goto L7;
        return new zzt(new zzv(r33));
    L7:
        throw new IllegalArgumentException(zzp.zza("The pattern may not match the empty string: %s", new Object[]{r33}));
    }

    public final List<String> zza(CharSequence r32) {
        zzu.zza(r32);
        Iterator<String> r33 = this.zzb.zza(this, r32);
        ArrayList r02 = new ArrayList();
    L4:
        if (r33.hasNext() == false) goto L7;
        r02.add(r33.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r02);
    }
}
