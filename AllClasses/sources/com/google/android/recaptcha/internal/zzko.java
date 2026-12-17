package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzkn;
import com.google.android.recaptcha.internal.zzko;
import f5.f;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzko<MessageType extends zzko<MessageType, BuilderType>, BuilderType extends zzkn<MessageType, BuilderType>> implements zzoi {
    protected int zza;

    public zzko() {
        this.zza = 0;
    }

    public static void zzc(Iterable r02, List r12) {
        zzkn.zzd(r02, r12);
    }

    public int zza(zzow r12) {
        throw null;
    }

    @Override // com.google.android.recaptcha.internal.zzoi
    public final zzle zzb() {
        int r02 = zzo();     // Catch: IOException -> L4
        zzle r12 = zzle.zzb;     // Catch: IOException -> L4
        byte[] r13 = new byte[r02];     // Catch: IOException -> L4
        zzlk r22 = new zzlk(r13, 0, r02);     // Catch: IOException -> L4
        zze(r22);     // Catch: IOException -> L4
        r22.zzC();     // Catch: IOException -> L4
        return new zzlc(r13);
    L4:
        e = move-exception;
        throw new RuntimeException(f.s("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
    }

    public final byte[] zzd() {
        int r02 = zzo();     // Catch: IOException -> L4
        byte[] r12 = new byte[r02];     // Catch: IOException -> L4
        zzlk r22 = new zzlk(r12, 0, r02);     // Catch: IOException -> L4
        zze(r22);     // Catch: IOException -> L4
        r22.zzC();     // Catch: IOException -> L4
        return r12;
    L4:
        e = move-exception;
        throw new RuntimeException(f.s("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
    }
}
