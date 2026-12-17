package com.google.android.gms.internal.common;

import com.google.android.gms.common.api.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzw {
    private final zzp zza;
    private final boolean zzb;
    private final zzu zzc;

    private zzw(zzu r12, boolean r22, zzp r32, int r42) {
        this.zzc = r12;
        this.zzb = r22;
        this.zza = r32;
    }

    public static zzw zza(zzp r42) {
        return new zzw(new zzu(r42), false, zzo.zza, f.API_PRIORITY_OTHER);
    }

    public final zzw zzb() {
        zzp r02 = this.zza;
        return new zzw(this.zzc, true, r02, f.API_PRIORITY_OTHER);
    }

    public final Iterable zzc(CharSequence r22) {
        return new zzt(this, r22);
    }

    public final List zzd(CharSequence r32) {
        r32.getClass();
        Iterator r33 = this.zzc.zza(this, r32);
        ArrayList r02 = new ArrayList();
    L4:
        if (r33.hasNext() == false) goto L7;
        r02.add((String) r33.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r02);
    }

    public final /* synthetic */ Iterator zze(CharSequence r22) {
        return this.zzc.zza(this, r22);
    }

    public final /* synthetic */ zzp zzf() {
        return this.zza;
    }

    public final /* synthetic */ boolean zzg() {
        return this.zzb;
    }
}
