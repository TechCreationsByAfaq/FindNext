package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* loaded from: classes.dex */
final class zzbc extends zzau {
    static final zzau zza = null;
    final transient Object[] zzb;
    private final transient Object zzc;
    private final transient int zzd;

    static {
        zza = new zzbc(null, new Object[0], 0);
    }

    private zzbc(Object r12, Object[] r22, int r32) {
        this.zzc = r12;
        this.zzb = r22;
        this.zzd = r32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static zzbc zzg(int r16, Object[] r17, zzat r18) {
        int r02 = r16;
        Object[] r12 = r17;
        if (r02 == 0) goto L5;
        Object r32 = null;
        int r52 = 1;
        if (r02 != 1) goto L10;
        Object r03 = r12[0];
        r03.getClass();
        Object r22 = r12[1];
        r22.getClass();
        zzai.zza(r03, r22);
        return new zzbc(null, r12, 1);
    L10:
        zzaf.zzb(r02, r12.length >> 1, "index");
        int r7 = Math.max(r02, 2);
        if (r7 >= 751619276) goto L16;
        int r8 = Integer.highestOneBit(r7 - 1);
    L13:
        r8 = r8 + r8;
        if ((r8 * 0.7d) < r7) goto L13;
    L18:
        if (r02 != 1) goto L20;
        Object r72 = r12[0];
        r72.getClass();
        Object r82 = r12[1];
        r82.getClass();
        zzai.zza(r72, r82);
        char r73 = 1;
        char r53 = 2;
    L77:
        boolean r6 = r32 instanceof Object[];
        Object r33 = r32;
        if (r6 == false) goto L85;
        Object[] r34 = (Object[]) r32;
        zzas r04 = (zzas) r34[r53];
        if (r18 == null) goto L83;
        r18.zzc = r04;
        Object r05 = r34[0];
        int r23 = ((Integer) r34[r73]).intValue();
        r12 = Arrays.copyOf(r12, r23 + r23);
        r33 = r05;
        r02 = r23;
        goto L85
    L83:
        throw r04.zza();
    L85:
        return new zzbc(r33, r12, r02);
    L20:
        int r74 = r8 - 1;
        char r11 = 65535;
        if (r8 > 128) goto L42;
        byte[] r83 = new byte[r8];
        Arrays.fill(r83, (byte) -1);
        int r9 = 0;
        int r112 = 0;
    L23:
        if (r9 >= r02) goto L36;
        int r122 = r112 + r112;
        int r13 = r9 + r9;
        Object r14 = r12[r13];
        r14.getClass();
        Object r132 = r12[r13 ^ r52];
        r132.getClass();
        zzai.zza(r14, r132);
        int r15 = zzak.zza(r14.hashCode());
    L25:
        int r152 = r15 & r74;
        int r62 = r83[r152] & 255;
        if (r62 == 255) goto L27;
        if (r14.equals(r12[r62]) == true) goto L33;
        r15 = r152 + 1;
        goto L25
    L33:
        int r35 = r62 ^ 1;
        Object r63 = r12[r35];
        r63.getClass();
        zzas r54 = new zzas(r14, r132, r63);
        r12[r35] = r132;
        r32 = r54;
    L34:
        r9 = r9 + 1;
        r52 = 1;
        goto L23
    L27:
        r83[r152] = (byte) r122;
        if (r112 >= r9) goto L30;
        r12[r122] = r14;
        r12[r122 ^ 1] = r132;
    L30:
        r112 = r112 + 1;
        goto L34
    L36:
        if (r112 != r02) goto L40;
        byte[] r36 = r83;
    L38:
        r53 = 2;
    L39:
        r73 = 1;
        r32 = r36;
        goto L77
    L40:
        r36 = new Object[]{r83, Integer.valueOf(r112), r32};
        r53 = 2;
        goto L39
    L42:
        if (r8 > 32768) goto L60;
        short[] r55 = new short[r8];
        Arrays.fill(r55, -1);
        int r64 = 0;
        int r84 = 0;
    L44:
        if (r64 >= r02) goto L57;
        int r92 = r84 + r84;
        int r113 = r64 + r64;
        Object r123 = r12[r113];
        r123.getClass();
        Object r114 = r12[r113 ^ 1];
        r114.getClass();
        zzai.zza(r123, r114);
        int r133 = zzak.zza(r123.hashCode());
    L46:
        int r134 = r133 & r74;
        char r142 = (char) r55[r134];
        if (r142 == 65535) goto L48;
        if (r123.equals(r12[r142]) == true) goto L54;
        r133 = r134 + 1;
        goto L46
    L54:
        int r37 = r142 ^ 1;
        Object r135 = r12[r37];
        r135.getClass();
        zzas r93 = new zzas(r123, r114, r135);
        r12[r37] = r114;
        r32 = r93;
    L55:
        r64 = r64 + 1;
        goto L44
    L48:
        r55[r134] = (short) r92;
        if (r84 >= r64) goto L51;
        r12[r92] = r123;
        r12[r92 ^ 1] = r114;
    L51:
        r84 = r84 + 1;
        goto L55
    L57:
        if (r84 != r02) goto L59;
    L58:
        r36 = r55;
        goto L38
    L59:
        r53 = 2;
        r32 = new Object[]{r55, Integer.valueOf(r84), r32};
        r73 = 1;
        goto L77
    L60:
        int r94 = 1;
        r55 = new int[r8];
        Arrays.fill(r55, -1);
        int r65 = 0;
        int r85 = 0;
    L61:
        if (r65 >= r02) goto L74;
        int r124 = r85 + r85;
        int r136 = r65 + r65;
        Object r143 = r12[r136];
        r143.getClass();
        Object r95 = r12[r136 ^ r94];
        r95.getClass();
        zzai.zza(r143, r95);
        int r137 = zzak.zza(r143.hashCode());
    L63:
        int r138 = r137 & r74;
        ?? r153 = r55[r138];
        if (r153 == r11) goto L65;
        if (r143.equals(r12[r153]) == true) goto L71;
        r137 = r138 + 1;
        r11 = 65535;
        goto L63
    L71:
        int r38 = r153 ^ 1;
        Object r125 = r12[r38];
        r125.getClass();
        zzas r115 = new zzas(r143, r95, r125);
        r12[r38] = r95;
        r32 = r115;
    L72:
        r65 = r65 + 1;
        r94 = 1;
        r11 = 65535;
        goto L61
    L65:
        r55[r138] = r124;
        if (r85 >= r65) goto L68;
        r12[r124] = r143;
        r12[r124 ^ 1] = r95;
    L68:
        r85 = r85 + 1;
        goto L72
    L74:
        if (r85 == r02) goto L58;
        r73 = 1;
        r53 = 2;
        r32 = new Object[]{r55, Integer.valueOf(r85), r32};
        goto L77
    L16:
        r8 = 1073741824;
        if (r7 < 1073741824) goto L18;
        throw new IllegalArgumentException("collection too large");
    L5:
        return (zzbc) zza;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzau, java.util.Map
    public final Object get(Object r10) {
        Object r02 = this.zzc;
        Object[] r12 = this.zzb;
        int r22 = this.zzd;
        if (r10 != null) goto L6;
    L4:
        Object r102 = null;
    L39:
        if (r102 != null) goto L41;
        return null;
    L41:
        return r102;
    L6:
        if (r22 != 1) goto L10;
        Object r03 = r12[0];
        r03.getClass();
        if (r03.equals(r10) == false) goto L4;
        r102 = r12[1];
        r102.getClass();
        goto L39
    L10:
        if (r02 == null) goto L4;
        if ((r02 instanceof byte[]) == false) goto L23;
        byte[] r23 = (byte[]) r02;
        int r6 = r23.length - 1;
        int r04 = zzak.zza(r10.hashCode());
    L15:
        int r05 = r04 & r6;
        int r52 = r23[r05] & 255;
        if (r52 == 255) goto L4;
        if (r10.equals(r12[r52]) == true) goto L20;
        r04 = r05 + 1;
        goto L15
    L20:
        r102 = r12[r52 ^ 1];
        goto L39
    L23:
        if ((r02 instanceof short[]) == false) goto L32;
        short[] r24 = (short[]) r02;
        int r62 = r24.length - 1;
        int r06 = zzak.zza(r10.hashCode());
    L25:
        int r07 = r06 & r62;
        char r53 = (char) r24[r07];
        if (r53 == 65535) goto L4;
        if (r10.equals(r12[r53]) == true) goto L30;
        r06 = r07 + 1;
        goto L25
    L30:
        r102 = r12[r53 ^ 1];
        goto L39
    L32:
        int[] r08 = (int[]) r02;
        int r25 = r08.length - 1;
        int r63 = zzak.zza(r10.hashCode());
    L33:
        int r64 = r63 & r25;
        int r7 = r08[r64];
        if (r7 == (-1)) goto L4;
        if (r10.equals(r12[r7]) == true) goto L38;
        r63 = r64 + 1;
        goto L33
    L38:
        r102 = r12[r7 ^ 1];
        goto L39
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzau
    public final zzan zza() {
        return new zzbb(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzau
    public final zzav zzd() {
        return new zzaz(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzau
    public final zzav zze() {
        return new zzba(this, new zzbb(this.zzb, 0, this.zzd));
    }
}
