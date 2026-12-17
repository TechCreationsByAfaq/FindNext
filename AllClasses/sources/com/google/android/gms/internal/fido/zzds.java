package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.io.InputStream;
import java.util.TreeMap;

/* loaded from: classes.dex */
final class zzds {
    public static final zzdr zza(InputStream r02, zzdu r12) {
        zzdr r03 = zzb(r02, r12);     // Catch: Throwable -> L5
        r12.close();     // Catch: IOException -> L8
    L4:
        return r03;
    L5:
        th = move-exception;
        r12.close();     // Catch: IOException -> L9
    L7:
        throw th;
    }

    private static final zzdr zzb(InputStream r11, zzdu r12) {
        zzdt r22 = r12.zzd();     // Catch: IOException -> L78
        if (r22 == null) goto L77;
        byte r32 = r22.zza();     // Catch: RuntimeException -> L22 IOException -> L24
        byte r42 = r22.zzb();     // Catch: RuntimeException -> L22 IOException -> L24
        int r8 = 0;
        if (r42 != (-128)) goto L8;
        long r13 = r12.zza();     // Catch: RuntimeException -> L22 IOException -> L24
        if (r13 > 1000) goto L73;
        zzc(r32, r13, r11, r12);     // Catch: RuntimeException -> L22 IOException -> L24
        zzdr[] r33 = new zzdr[(int) r13];     // Catch: RuntimeException -> L22 IOException -> L24
    L68:
        if (r8 >= r13) goto L71;
        r33[r8] = zzb(r11, r12);     // Catch: RuntimeException -> L22 IOException -> L24
        r8 = r8 + 1;     // Catch: RuntimeException -> L22 IOException -> L24
        goto L68
    L71:
        return new zzdi(zzaz.zzi(r33));
    L73:
        throw new zzdl("Parser being asked to read a large CBOR array");     // Catch: RuntimeException -> L22 IOException -> L24
    L8:
        if (r42 != (-96)) goto L10;
        long r14 = r12.zzc();     // Catch: RuntimeException -> L22 IOException -> L24
        if (r14 > 1000) goto L63;
        zzc(r32, r14, r11, r12);     // Catch: RuntimeException -> L22 IOException -> L24
        int r34 = (int) r14;     // Catch: RuntimeException -> L22 IOException -> L24
        zzdn[] r43 = new zzdn[r34];     // Catch: RuntimeException -> L22 IOException -> L24
        zzdr r52 = null;
        int r6 = 0;
    L44:
        if (r6 >= r14) goto L53;
        zzdr r7 = zzb(r11, r12);     // Catch: RuntimeException -> L22 IOException -> L24
        if (r52 == null) goto L52;
        if (r7.compareTo(r52) > 0) goto L52;
        throw new zzdh("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + r52.toString() + "\nCurrent key: " + r7.toString());     // Catch: RuntimeException -> L22 IOException -> L24
    L52:
        r43[r6] = new zzdn(r7, zzb(r11, r12));     // Catch: RuntimeException -> L22 IOException -> L24
        r6 = r6 + 1;     // Catch: RuntimeException -> L22 IOException -> L24
        r52 = r7;
        goto L44
    L53:
        TreeMap r112 = new TreeMap();     // Catch: RuntimeException -> L22 IOException -> L24
    L54:
        if (r8 >= r34) goto L61;
        zzdn r122 = r43[r8];     // Catch: RuntimeException -> L22 IOException -> L24
        if (r112.containsKey(r122.zza()) == true) goto L59;
        r112.put(r122.zza(), r122.zzb());     // Catch: RuntimeException -> L22 IOException -> L24
        r8 = r8 + 1;     // Catch: RuntimeException -> L22 IOException -> L24
        goto L54
    L59:
        throw new zzdh("Attempted to add duplicate key to canonical CBOR Map.");     // Catch: RuntimeException -> L22 IOException -> L24
    L61:
        return new zzdo(zzbg.zzf(r112));
    L63:
        throw new zzdl("Parser being asked to read a large CBOR map");     // Catch: RuntimeException -> L22 IOException -> L24
    L10:
        if (r42 == (-64)) goto L39;
        if (r42 == (-32)) goto L37;
        if (r42 != 0) goto L15;
    L30:
        long r15 = r12.zzb();     // Catch: RuntimeException -> L22 IOException -> L24
        if (r15 <= 0) goto L33;
        long r44 = r15;
    L34:
        zzc(r32, r44, r11, r12);     // Catch: RuntimeException -> L22 IOException -> L24
        return new zzdm(r15);
    L33:
        r44 = ~r15;     // Catch: RuntimeException -> L22 IOException -> L24
        goto L34
    L15:
        if (r42 == 32) goto L30;
        if (r42 != 64) goto L19;
        byte[] r16 = r12.zzg();     // Catch: RuntimeException -> L22 IOException -> L24
        int r23 = r16.length;     // Catch: RuntimeException -> L22 IOException -> L24
        zzc(r32, r23, r11, r12);     // Catch: RuntimeException -> L22 IOException -> L24
        return new zzdk(zzcz.zzl(r16, 0, r23));
    L19:
        if (r42 != 96) goto L27;
        String r17 = r12.zze();     // Catch: RuntimeException -> L22 IOException -> L24
        zzc(r32, r17.length(), r11, r12);     // Catch: RuntimeException -> L22 IOException -> L24
        return new zzdp(r17);
    L27:
        throw new zzdl("Unidentifiable major type: " + r22.zzc());     // Catch: RuntimeException -> L22 IOException -> L24
    L37:
        return new zzdj(r12.zzf());
    L39:
        throw new zzdl("Tags are currently unsupported");     // Catch: RuntimeException -> L22 IOException -> L24
    L24:
        e = e;
    L75:
        throw new zzdl("Error in decoding CborValue from bytes", e);
    L22:
        e = e;
        goto L75
    L77:
        throw new zzdl("Parser being asked to parse an empty input stream");
    L78:
        e = move-exception;
        throw new zzdl("Error in decoding CborValue from bytes", e);
    }

    private static final void zzc(byte r22, long r32, InputStream r52, zzdu r6) {
        switch(r22) {
            case 24: goto L21;
            case 25: goto L16;
            case 26: goto L11;
            case 27: goto L6;
            default: goto L25;
        };
    L25:
        return;
    L6:
        if (r32 < 4294967296L) goto L9;
        return;
    L9:
        throw new zzdh("Integer value " + r32 + " after add info could have been represented in 0-4 additional bytes, but used 8");
    L11:
        if (r32 < 65536) goto L14;
        return;
    L14:
        throw new zzdh("Integer value " + r32 + " after add info could have been represented in 0-2 additional bytes, but used 4");
    L16:
        if (r32 < 256) goto L19;
        return;
    L19:
        throw new zzdh("Integer value " + r32 + " after add info could have been represented in 0-1 additional bytes, but used 2");
    L21:
        if (r32 < 24) goto L24;
        return;
    L24:
        throw new zzdh("Integer value " + r32 + " after add info could have been represented in 0 additional bytes, but used 1");
    }
}
