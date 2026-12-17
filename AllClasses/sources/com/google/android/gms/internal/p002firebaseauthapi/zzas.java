package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzas<K, V> extends zzal<K, V> {
    private static final zzal<Object, Object> zza = null;
    private final transient Object zzb;
    private final transient Object[] zzc;
    private final transient int zzd;

    static {
        zza = new zzas(null, new Object[0], 0);
    }

    private zzas(Object r12, Object[] r22, int r32) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal, java.util.Map
    public final V get(Object r9) {
        Object r02 = this.zzb;
        Object[] r12 = this.zzc;
        int r22 = this.zzd;
        if (r9 != null) goto L6;
    L4:
        V r92 = null;
    L39:
        if (r92 != null) goto L41;
        return null;
    L41:
        return r92;
    L6:
        if (r22 != 1) goto L10;
        Object r03 = r12[0];
        Objects.requireNonNull(r03);
        if (r03.equals(r9) == false) goto L4;
        r92 = (V) r12[1];
        Objects.requireNonNull(r92);
        goto L39
    L10:
        if (r02 == null) goto L4;
        if ((r02 instanceof byte[]) == false) goto L23;
        byte[] r23 = (byte[]) r02;
        int r52 = r23.length - 1;
        int r04 = zzad.zza(r9.hashCode());
    L15:
        int r05 = r04 & r52;
        int r6 = r23[r05] & 255;
        if (r6 == 255) goto L4;
        if (r9.equals(r12[r6]) == true) goto L20;
        r04 = r05 + 1;
        goto L15
    L20:
        r92 = (V) r12[r6 ^ 1];
        goto L39
    L23:
        if ((r02 instanceof short[]) == false) goto L32;
        short[] r24 = (short[]) r02;
        int r53 = r24.length - 1;
        int r06 = zzad.zza(r9.hashCode());
    L25:
        int r07 = r06 & r53;
        int r62 = r24[r07] & 65535;
        if (r62 == 65535) goto L4;
        if (r9.equals(r12[r62]) == true) goto L30;
        r06 = r07 + 1;
        goto L25
    L30:
        r92 = (V) r12[r62 ^ 1];
        goto L39
    L32:
        int[] r08 = (int[]) r02;
        int r25 = r08.length - 1;
        int r54 = zzad.zza(r9.hashCode());
    L33:
        int r55 = r54 & r25;
        int r63 = r08[r55];
        if (r63 == (-1)) goto L4;
        if (r9.equals(r12[r63]) == true) goto L38;
        r54 = r55 + 1;
        goto L33
    L38:
        r92 = (V) r12[r63 ^ 1];
        goto L39
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final zzag<V> zza() {
        return new zzaw(this.zzc, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final zzaq<Map.Entry<K, V>> zzb() {
        return new zzar(this, this.zzc, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final zzaq<K> zzc() {
        return new zzat(this, new zzaw(this.zzc, 0, this.zzd));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final boolean zzd() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static <K, V> zzas<K, V> zza(int r16, Object[] r17, zzao<K, V> r18) {
        int r02 = r16;
        Object[] r12 = r17;
        if (r02 == 0) goto L5;
        Object r32 = null;
        int r52 = 1;
        if (r02 != 1) goto L10;
        Object r03 = r12[0];
        Objects.requireNonNull(r03);
        Object r22 = r12[1];
        Objects.requireNonNull(r22);
        zzae.zza(r03, r22);
        return new zzas(null, r12, 1);
    L10:
        zzu.zzb(r02, r12.length >> 1);
        int r7 = Math.max(r02, 2);
        if (r7 >= 751619276) goto L16;
        int r8 = Integer.highestOneBit(r7 - 1) << 1;
    L14:
        if ((r8 * 0.7d) >= r7) goto L21;
        r8 = r8 << 1;
    L21:
        if (r02 != 1) goto L23;
        Object r72 = r12[0];
        Objects.requireNonNull(r72);
        Object r82 = r12[1];
        Objects.requireNonNull(r82);
        zzae.zza(r72, r82);
        char r73 = 1;
        char r53 = 2;
    L80:
        boolean r6 = r32 instanceof Object[];
        Object r33 = r32;
        if (r6 == false) goto L88;
        Object[] r34 = (Object[]) r32;
        zzan r04 = (zzan) r34[r53];
        if (r18 == null) goto L86;
        r18.zza = r04;
        Object r05 = r34[0];
        int r23 = ((Integer) r34[r73]).intValue();
        r12 = Arrays.copyOf(r12, r23 << 1);
        r33 = r05;
        r02 = r23;
        goto L88
    L86:
        throw r04.zza();
    L88:
        return new zzas(r33, r12, r02);
    L23:
        int r74 = r8 - 1;
        char r11 = 65535;
        if (r8 > 128) goto L45;
        byte[] r83 = new byte[r8];
        Arrays.fill(r83, (byte) -1);
        int r9 = 0;
        int r112 = 0;
    L26:
        if (r9 >= r02) goto L39;
        int r122 = r9 * 2;
        int r13 = r112 * 2;
        Object r14 = r12[r122];
        Objects.requireNonNull(r14);
        Object r123 = r12[r122 ^ r52];
        Objects.requireNonNull(r123);
        zzae.zza(r14, r123);
        int r15 = zzad.zza(r14.hashCode());
    L28:
        int r152 = r15 & r74;
        int r62 = r83[r152] & 255;
        if (r62 == 255) goto L30;
        if (r14.equals(r12[r62]) == true) goto L36;
        r15 = r152 + 1;
        goto L28
    L36:
        int r54 = r62 ^ 1;
        Object r63 = r12[r54];
        Objects.requireNonNull(r63);
        r32 = new zzan(r14, r123, r63);
        r12[r54] = r123;
    L37:
        r9 = r9 + 1;
        r52 = 1;
        goto L26
    L30:
        r83[r152] = (byte) r13;
        if (r112 >= r9) goto L33;
        r12[r13] = r14;
        r12[r13 ^ 1] = r123;
    L33:
        r112 = r112 + 1;
        goto L37
    L39:
        if (r112 != r02) goto L43;
        r32 = r83;
    L41:
        r53 = 2;
    L42:
        r73 = 1;
        goto L80
    L43:
        r32 = new Object[]{r83, Integer.valueOf(r112), r32};
        r53 = 2;
        goto L42
    L45:
        if (r8 > 32768) goto L63;
        short[] r55 = new short[r8];
        Arrays.fill(r55, -1);
        int r64 = 0;
        int r84 = 0;
    L47:
        if (r64 >= r02) goto L60;
        int r92 = r64 * 2;
        int r113 = r84 * 2;
        Object r124 = r12[r92];
        Objects.requireNonNull(r124);
        Object r93 = r12[r92 ^ 1];
        Objects.requireNonNull(r93);
        zzae.zza(r124, r93);
        int r132 = zzad.zza(r124.hashCode());
    L49:
        int r133 = r132 & r74;
        int r142 = r55[r133] & 65535;
        if (r142 == 65535) goto L51;
        if (r124.equals(r12[r142]) == true) goto L57;
        r132 = r133 + 1;
        goto L49
    L57:
        int r114 = r142 ^ 1;
        Object r134 = r12[r114];
        Objects.requireNonNull(r134);
        r32 = new zzan(r124, r93, r134);
        r12[r114] = r93;
    L58:
        r64 = r64 + 1;
        goto L47
    L51:
        r55[r133] = (short) r113;
        if (r84 >= r64) goto L54;
        r12[r113] = r124;
        r12[r113 ^ 1] = r93;
    L54:
        r84 = r84 + 1;
        goto L58
    L60:
        if (r84 != r02) goto L62;
    L61:
        r32 = r55;
        goto L41
    L62:
        r53 = 2;
        r32 = new Object[]{r55, Integer.valueOf(r84), r32};
        goto L42
    L63:
        r55 = new int[r8];
        Arrays.fill(r55, -1);
        int r65 = 0;
        int r85 = 0;
    L64:
        if (r65 >= r02) goto L77;
        int r94 = r65 * 2;
        int r125 = r85 * 2;
        Object r135 = r12[r94];
        Objects.requireNonNull(r135);
        Object r95 = r12[r94 ^ 1];
        Objects.requireNonNull(r95);
        zzae.zza(r135, r95);
        int r143 = zzad.zza(r135.hashCode());
    L66:
        int r144 = r143 & r74;
        ?? r153 = r55[r144];
        if (r153 == r11) goto L68;
        if (r135.equals(r12[r153]) == true) goto L74;
        r143 = r144 + 1;
        r11 = 65535;
        goto L66
    L74:
        int r115 = r153 ^ 1;
        Object r126 = r12[r115];
        Objects.requireNonNull(r126);
        r32 = new zzan(r135, r95, r126);
        r12[r115] = r95;
    L75:
        r65 = r65 + 1;
        r11 = 65535;
        goto L64
    L68:
        r55[r144] = r125;
        if (r85 >= r65) goto L71;
        r12[r125] = r135;
        r12[r125 ^ 1] = r95;
    L71:
        r85 = r85 + 1;
        goto L75
    L77:
        if (r85 == r02) goto L61;
        r73 = 1;
        r53 = 2;
        r32 = new Object[]{r55, Integer.valueOf(r85), r32};
        goto L80
    L16:
        r8 = 1073741824;
        if (r7 >= 1073741824) goto L19;
        boolean r75 = true;
    L20:
        zzu.zza(r75, "collection too large");
        goto L21
    L19:
        r75 = false;
        goto L20
    L5:
        return (zzas) zza;
    }
}
