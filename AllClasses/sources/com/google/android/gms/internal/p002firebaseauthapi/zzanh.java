package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzanh extends zzanm {
    private final /* synthetic */ zzang zza;

    public /* synthetic */ zzanh(zzang r12, zzanl r22) {
        this(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzani(this.zza, null);
    }

    private zzanh(zzang r22) {
        Objects.requireNonNull(r22);
        this.zza = r22;
        super(r22, null);
    }
}
