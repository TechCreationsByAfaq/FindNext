package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzmx;
import com.google.android.recaptcha.internal.zznd;

/* loaded from: classes.dex */
public class zzmx<MessageType extends zznd<MessageType, BuilderType>, BuilderType extends zzmx<MessageType, BuilderType>> extends zzkn<MessageType, BuilderType> {
    protected zznd zza;
    private final zznd zzb;

    public zzmx(MessageType r22) {
        this.zzb = r22;
        if (r22.zzL() == true) goto L7;
        this.zza = r22.zzv();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zze(Object r22, Object r32) {
        zzos.zza().zzb(r22.getClass()).zzg(r22, r32);
    }

    @Override // com.google.android.recaptcha.internal.zzkn
    public final /* bridge */ /* synthetic */ Object clone() {
        return zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzkn
    public final /* bridge */ /* synthetic */ zzkn zza() {
        return zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzkn
    public final /* synthetic */ zzkn zzb(zzko r12) {
        zzh((zznd) r12);
        return this;
    }

    public final zzmx zzg() {
        zzmx r02 = (zzmx) this.zzb.zzh(5, null, null);
        r02.zza = zzj();
        return r02;
    }

    public final zzmx zzh(zznd r22) {
        if (this.zzb.equals(r22) == false) goto L5;
    L8:
        return this;
    L5:
        if (this.zza.zzL() == true) goto L7;
        zzo();
    L7:
        zze(this.zza, r22);
        goto L8
    }

    public final MessageType zzi() {
        MessageType r02 = (MessageType) zzj();
        if (zznd.zzK(r02, true) == false) goto L6;
        return r02;
    L6:
        throw new zzpk(r02);
    }

    public MessageType zzj() {
        if (this.zza.zzL() == false) goto L5;
        this.zza.zzG();
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzoh
    public /* bridge */ /* synthetic */ zzoi zzk() {
        return zzi();
    }

    @Override // com.google.android.recaptcha.internal.zzoh
    public /* bridge */ /* synthetic */ zzoi zzl() {
        return zzj();
    }

    @Override // com.google.android.recaptcha.internal.zzoj
    public final /* synthetic */ zzoi zzm() {
        return this.zzb;
    }

    public final void zzn() {
        if (this.zza.zzL() == true) goto L6;
        zzo();
        return;
    }

    public void zzo() {
        zznd r02 = this.zzb.zzv();
        zze(r02, this.zza);
        this.zza = r02;
    }

    @Override // com.google.android.recaptcha.internal.zzoj
    public final boolean zzp() {
        return zznd.zzK(this.zza, false);
    }
}
