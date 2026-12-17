package com.google.android.recaptcha.internal;

import java.util.Map;

/* loaded from: classes.dex */
final class zznp implements Map.Entry {
    private final Map.Entry zza;

    public /* synthetic */ zznp(Map.Entry r12, zznr r22) {
        this.zza = r12;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((zzns) this.zza.getValue()) != null) goto L5;
        return null;
    L5:
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r22) {
        if ((r22 instanceof zzoi) == false) goto L7;
        return ((zzns) this.zza.getValue()).zzc((zzoi) r22);
    L7:
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzns zza() {
        return (zzns) this.zza.getValue();
    }
}
