package com.google.android.gms.internal.common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzt implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzw zzb;

    public zzt(zzw r12, CharSequence r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
        this.zzb = r12;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zzb.zze(this.zza);
    }

    public final String toString() {
        StringBuilder r12 = new StringBuilder();
        r12.append('[');
        Iterator r22 = iterator();
    L10:
        e = move-exception;
        throw new AssertionError(e);
    L4:
        if (r22.hasNext() == false) goto L12;
        r12.append(zzq.zza(r22.next(), ", "));     // Catch: IOException -> L10
    L6:
        if (r22.hasNext() == false) goto L12;
        r12.append(", ");     // Catch: IOException -> L10
        r12.append(zzq.zza(r22.next(), ", "));     // Catch: IOException -> L10
    L12:
        r12.append(']');
        return r12.toString();
    }
}
