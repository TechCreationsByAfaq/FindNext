package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
final class zzo extends zzl implements Serializable {
    private final Pattern zza;

    public zzo(Pattern r12) {
        this.zza = (Pattern) zzu.zza(r12);
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzl
    public final zzm zza(CharSequence r32) {
        return new zzn(this.zza.matcher(r32));
    }
}
