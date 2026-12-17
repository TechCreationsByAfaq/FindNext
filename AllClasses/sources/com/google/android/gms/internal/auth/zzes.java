package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzes;
import com.google.android.gms.internal.auth.zzeu;

/* loaded from: classes.dex */
public class zzes<MessageType extends zzeu<MessageType, BuilderType>, BuilderType extends zzes<MessageType, BuilderType>> extends zzdo<MessageType, BuilderType> {
    protected zzeu zza;
    protected boolean zzb;
    private final zzeu zzc;

    public zzes(MessageType r32) {
        this.zzc = r32;
        this.zza = (zzeu) r32.zzi(4, null, null);
        this.zzb = false;
    }

    private static final void zzj(zzeu r22, zzeu r32) {
        zzge.zza().zzb(r22.getClass()).zzf(r22, r32);
    }

    @Override // com.google.android.gms.internal.auth.zzdo
    public final /* bridge */ /* synthetic */ Object clone() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.auth.zzdo
    public final /* bridge */ /* synthetic */ zzdo zza() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.auth.zzdo
    public final /* synthetic */ zzdo zzb(zzdp r12) {
        zze((zzeu) r12);
        return this;
    }

    public final zzes zzd() {
        zzes r02 = (zzes) this.zzc.zzi(5, null, null);
        r02.zze(zzf());
        return r02;
    }

    public final zzes zze(zzeu r22) {
        if (this.zzb == false) goto L5;
        zzi();
        this.zzb = false;
    L5:
        zzj(this.zza, r22);
        return this;
    }

    public MessageType zzf() {
        if (this.zzb == true) goto L5;
        zzeu r02 = this.zza;
        zzge.zza().zzb(r02.getClass()).zze(r02);
        this.zzb = true;
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    public /* bridge */ /* synthetic */ zzfw zzg() {
        return zzf();
    }

    @Override // com.google.android.gms.internal.auth.zzfx
    public final /* synthetic */ zzfw zzh() {
        return this.zzc;
    }

    public void zzi() {
        zzeu r02 = (zzeu) this.zza.zzi(4, null, null);
        zzj(r02, this.zza);
        this.zza = r02;
    }
}
