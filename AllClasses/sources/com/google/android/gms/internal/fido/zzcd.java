package com.google.android.gms.internal.fido;

import f5.f;
import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzcd {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean zzh;

    public zzcd(String r10, char[] r11) {
        byte[] r12 = new byte[128];
        Arrays.fill(r12, (byte) -1);
        int r42 = 0;
    L4:
        if (r42 >= r11.length) goto L14;
        char r52 = r11[r42];
        boolean r6 = true;
        if (r52 >= 128) goto L8;
        boolean r7 = true;
    L9:
        zzap.zzd(r7, "Non-ASCII character: %s", r52);
        if (r12[r52] == (-1)) goto L13;
        r6 = false;
    L13:
        zzap.zzd(r6, "Duplicate character: %s", r52);
        r12[r52] = (byte) r42;
        r42 = r42 + 1;
        goto L4
    L8:
        r7 = false;
        goto L9
    L14:
        this(r10, r11, r12, false);
    }

    public static /* bridge */ /* synthetic */ char[] zzd(zzcd r02) {
        return r02.zzf;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzcd) == false) goto L10;
        zzcd r43 = (zzcd) r42;
        if (this.zzh != r43.zzh) goto L10;
        if (Arrays.equals(this.zzf, r43.zzf) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        int r02 = Arrays.hashCode(this.zzf);
        if (true == this.zzh) goto L5;
        int r12 = 1237;
    L7:
        return r02 + r12;
    L5:
        r12 = 1231;
        goto L7
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int r22) {
        return this.zzf[r22];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15 */
    public final zzcd zzb() {
        char[] r12 = this.zzf;
        int r22 = r12.length;
        int r42 = 0;
    L3:
        if (r42 >= r22) goto L44;
        if (zzad.zza(r12[r42]) == true) goto L6;
        r42 = r42 + 1;
        goto L3
    L6:
        char[] r13 = this.zzf;
        int r23 = r13.length;
        int r43 = 0;
    L7:
        int r6 = 65;
        if (r43 >= r23) goto L14;
        char r7 = r13[r43];
        if (r7 < 'A') goto L13;
        if (r7 > 'Z') goto L13;
        boolean r14 = true;
    L15:
        if (r14 == true) goto L42;
        char[] r15 = new char[this.zzf.length];
        int r24 = 0;
    L17:
        char[] r44 = this.zzf;
        if (r24 >= r44.length) goto L23;
        int r45 = r44[r24];
        if (zzad.zza(r45) == false) goto L22;
        r45 = r45 ^ 32;
    L22:
        r15[r24] = (char) r45;
        r24 = r24 + 1;
        goto L17
    L23:
        zzcd r25 = new zzcd(this.zze.concat(".upperCase()"), r15);
        if (this.zzh == true) goto L26;
        return r25;
    L26:
        if (r25.zzh == true) goto L59;
        byte[] r16 = r25.zzg;
        byte[] r17 = Arrays.copyOf(r16, r16.length);
    L29:
        if (r6 > 90) goto L40;
        int r46 = r6 | 32;
        byte[] r72 = r25.zzg;
        byte r8 = r72[r6];
        byte r73 = r72[r46];
        if (r8 != (-1)) goto L33;
        r17[r6] = r73;
    L36:
        r6 = r6 + 1;
        goto L29
    L33:
        char r10 = (char) r6;
        char r11 = (char) r46;
        if (r73 != (-1)) goto L38;
        r17[r46] = r8;
        goto L36
    L38:
        throw new IllegalStateException(zzaq.zza("Can't ignoreCase() since '%s' and '%s' encode different values", new Object[]{Character.valueOf(r10), Character.valueOf(r11)}));
    L40:
        return new zzcd(r25.zze.concat(".ignoreCase()"), r25.zzf, r17, true);
    L59:
        return r25;
    L42:
        throw new IllegalStateException("Cannot call upperCase() on a mixed-case alphabet");
    L13:
        r43 = r43 + 1;
        goto L7
    L14:
        r14 = false;
        goto L15
    L44:
        return this;
    }

    public final boolean zzc(char r32) {
        byte[] r33 = this.zzg;
        if (r33.length > 61) goto L5;
        return false;
    L5:
        if (r33[61] == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    private zzcd(String r42, char[] r52, byte[] r6, boolean r7) {
        this.zze = r42;
        r52.getClass();
        this.zzf = r52;
        int r43 = r52.length;     // Catch: ArithmeticException -> L10
        int r02 = zzcj.zzb(r43, RoundingMode.UNNECESSARY);     // Catch: ArithmeticException -> L10
        this.zzb = r02;     // Catch: ArithmeticException -> L10
        int r53 = Integer.numberOfTrailingZeros(r02);
        int r12 = 1 << (3 - r53);
        this.zzc = r12;
        this.zzd = r02 >> r53;
        this.zza = r43 - 1;
        this.zzg = r6;
        boolean[] r44 = new boolean[r12];
        int r54 = 0;
    L6:
        if (r54 >= this.zzd) goto L8;
        r44[zzcj.zza(r54 * 8, this.zzb, RoundingMode.CEILING)] = true;
        r54 = r54 + 1;
        goto L6
    L8:
        this.zzh = r7;
        return;
    L10:
        e = move-exception;
        throw new IllegalArgumentException(f.q(r52.length, "Illegal alphabet length "), e);
    }
}
