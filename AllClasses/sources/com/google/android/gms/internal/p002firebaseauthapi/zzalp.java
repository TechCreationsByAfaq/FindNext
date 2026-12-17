package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Map;

/* loaded from: classes.dex */
final class zzalp<K> implements Map.Entry<K, Object> {
    private Map.Entry<K, zzalq> zza;

    public /* synthetic */ zzalp(Map.Entry r12, zzalr r22) {
        this(r12);
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.zza.getValue() != null) goto L7;
        return null;
    L7:
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r22) {
        if ((r22 instanceof zzamm) == false) goto L7;
        return this.zza.getValue().zza((zzamm) r22);
    L7:
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzalq zza() {
        return this.zza.getValue();
    }

    private zzalp(Map.Entry<K, zzalq> r12) {
        this.zza = r12;
    }
}
