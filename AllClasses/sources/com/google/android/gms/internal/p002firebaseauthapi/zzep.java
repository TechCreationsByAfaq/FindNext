package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import f5.f;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzep implements zzba {
    private static final byte[] zza = null;
    private static final Set<String> zzb = null;
    private final String zzc;
    private final zzcb zzd;
    private final zzba zze;

    static {
        zza = new byte[0];
        HashSet r02 = new HashSet();
        r02.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        r02.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        r02.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        r02.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        r02.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        r02.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzb = Collections.unmodifiableSet(r02);
    }

    @Deprecated
    private zzep(zzxb r32, zzba r42) {
        String r02 = r32.zzf();
        if (zzb.contains(r02) == false) goto L7;
        this.zzc = r32.zzf();
        this.zzd = zzcj.zza(((zzxb) ((zzalf) zzxb.zza(r32).zza(zzxz.zzd).zze())).zzk());
        this.zze = r42;
        return;
    L7:
        throw new IllegalArgumentException(f.s("Unsupported DEK key type: ", r32.zzf(), ". Only Tink AEAD key types are supported."));
    }

    public static zzba zza(zzcy r12, zzba r22) {
        return new zzep(zzxb.zza(zzcj.zza(r12), zzaku.zza()), r22);
    L5:
        e = move-exception;
        throw new GeneralSecurityException(e);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zzb(byte[] r52, byte[] r6) {
        zzbi r02 = zzop.zza().zza(this.zzd, null);
        byte[] r12 = ((zzqb) zzoz.zza().zza(r02, zzqb.class, zzbf.zza())).zzd().zzd();
        byte[] r13 = this.zze.zzb(r12, zza);
        if (r13.length > 4096) goto L7;
        byte[] r53 = ((zzba) zzpa.zza().zza(r02, zzba.class)).zzb(r52, r6);
        return ByteBuffer.allocate((r13.length + 4) + r53.length).putInt(r13.length).put(r13).put(r53).array();
    L7:
        throw new GeneralSecurityException("length of encrypted DEK too large");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzba
    public final byte[] zza(byte[] r6, byte[] r7) {
        ByteBuffer r02 = ByteBuffer.wrap(r6);     // Catch: NegativeArraySizeException -> L10 BufferUnderflowException -> L12 IndexOutOfBoundsException -> L14
        int r12 = r02.getInt();     // Catch: NegativeArraySizeException -> L10 BufferUnderflowException -> L12 IndexOutOfBoundsException -> L14
        if (r12 <= 0) goto L17;
        if (r12 > 4096) goto L17;
        if (r12 > (r6.length - 4)) goto L17;
        byte[] r62 = new byte[r12];     // Catch: NegativeArraySizeException -> L10 BufferUnderflowException -> L12 IndexOutOfBoundsException -> L14
        r02.get(r62, 0, r12);     // Catch: NegativeArraySizeException -> L10 BufferUnderflowException -> L12 IndexOutOfBoundsException -> L14
        byte[] r13 = new byte[r02.remaining()];     // Catch: NegativeArraySizeException -> L10 BufferUnderflowException -> L12 IndexOutOfBoundsException -> L14
        r02.get(r13, 0, r02.remaining());     // Catch: NegativeArraySizeException -> L10 BufferUnderflowException -> L12 IndexOutOfBoundsException -> L14
        return ((zzba) zzpa.zza().zza(zzoz.zza().zza(zzqb.zza(this.zzc, zzajv.zza(this.zze.zza(r62, zza)), zzwx.zzb.zzb, zzxz.zzd, null), zzbf.zza()), zzba.class)).zza(r13, r7);
    L17:
        throw new GeneralSecurityException("length of encrypted DEK too large");     // Catch: NegativeArraySizeException -> L10 BufferUnderflowException -> L12 IndexOutOfBoundsException -> L14
    L14:
        e = e;
    L19:
        throw new GeneralSecurityException("invalid ciphertext", e);
    L10:
        e = e;
    L12:
        e = e;
        goto L19
    }
}
