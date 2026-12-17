package com.google.android.gms.internal.fido;

import java.util.Map;

/* loaded from: classes.dex */
abstract class zzbb extends zzbc {
    public zzbb() {
    }

    @Override // com.google.android.gms.internal.fido.zzav, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r42) {
        if ((r42 instanceof Map.Entry) == false) goto L10;
        Map.Entry r43 = (Map.Entry) r42;
        Object r02 = zzf().get(r43.getKey());
        if (r02 == null) goto L10;
        if (r02.equals(r43.getValue()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.fido.zzbc, java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzbx.zza(zzf().zzc());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return zzf().size();
    }

    public abstract zzba zzf();

    @Override // com.google.android.gms.internal.fido.zzbc
    public final boolean zzg() {
        return false;
    }
}
