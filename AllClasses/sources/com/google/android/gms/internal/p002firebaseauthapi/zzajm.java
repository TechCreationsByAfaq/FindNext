package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzajm;
import com.google.android.gms.internal.p002firebaseauthapi.zzajo;
import f5.f;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public abstract class zzajm<MessageType extends zzajm<MessageType, BuilderType>, BuilderType extends zzajo<MessageType, BuilderType>> implements zzamm {
    protected int zza;

    public zzajm() {
        this.zza = 0;
    }

    public int zza(zzanb r32) {
        int r02 = zzi();
        if (r02 != (-1)) goto L6;
        int r03 = r32.zza(this);
        zzb(r03);
        return r03;
    L6:
        return r02;
    }

    public void zzb(int r12) {
        throw new UnsupportedOperationException();
    }

    public int zzi() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamm
    public final zzajv zzj() {
        zzake r02 = zzajv.zzc(zzl());     // Catch: IOException -> L4
        zza(r02.zzb());     // Catch: IOException -> L4
        return r02.zza();
    L4:
        e = move-exception;
        throw new RuntimeException(f.s("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
    }

    public final byte[] zzk() {
        byte[] r02 = new byte[zzl()];     // Catch: IOException -> L4
        zzakn r12 = zzakn.zzb(r02);     // Catch: IOException -> L4
        zza(r12);     // Catch: IOException -> L4
        r12.zzb();     // Catch: IOException -> L4
        return r02;
    L4:
        e = move-exception;
        throw new RuntimeException(f.s("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
    }

    public final void zza(OutputStream r22) {
        zzakn r23 = zzakn.zza(r22, zzakn.zze(zzl()));
        zza(r23);
        r23.zzc();
    }
}
