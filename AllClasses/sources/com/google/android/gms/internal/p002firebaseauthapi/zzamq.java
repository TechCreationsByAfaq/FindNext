package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzamq<T> implements zzanb<T> {
    private static final int[] zza = null;
    private static final Unsafe zzb = null;
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzamm zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzamu zzn;
    private final zzalw zzo;
    private final zzanu<?, ?> zzp;
    private final zzakw<?> zzq;
    private final zzamf zzr;

    static {
        zza = new int[0];
        zzb = zzanz.zzb();
    }

    private zzamq(int[] r12, Object[] r22, int r32, int r42, zzamm r52, boolean r6, int[] r7, int r8, int r9, zzamu r10, zzalw r11, zzanu<?, ?> r122, zzakw<?> r13, zzamf r14) {
        this.zzc = r12;
        this.zzd = r22;
        this.zze = r32;
        this.zzf = r42;
        this.zzi = r52 instanceof zzalf;
        if (r13 != null) goto L5;
    L7:
        boolean r23 = false;
    L8:
        this.zzh = r23;
        this.zzj = false;
        this.zzk = r7;
        this.zzl = r8;
        this.zzm = r9;
        this.zzn = r10;
        this.zzo = r11;
        this.zzp = r122;
        this.zzq = r13;
        this.zzg = r52;
        this.zzr = r14;
        return;
    L5:
        if (r13.zza(r52) == false) goto L7;
        r23 = true;
        goto L8
    }

    private static <T> double zza(T r02, long r12) {
        return ((Double) zzanz.zze(r02, r12)).doubleValue();
    }

    private static <T> float zzb(T r02, long r12) {
        return ((Float) zzanz.zze(r02, r12)).floatValue();
    }

    private static <T> int zzc(T r02, long r12) {
        return ((Integer) zzanz.zze(r02, r12)).intValue();
    }

    private static <T> long zzd(T r02, long r12) {
        return ((Long) zzanz.zze(r02, r12)).longValue();
    }

    private final zzanb zze(int r42) {
        int r43 = (r42 / 3) << 1;
        zzanb r02 = (zzanb) this.zzd[r43];
        if (r02 == null) goto L5;
        return r02;
    L5:
        zzanb<T> r03 = zzamx.zza().zza((Class) this.zzd[r43 + 1]);
        this.zzd[r43] = r03;
        return r03;
    }

    private final Object zzf(int r22) {
        return this.zzd[(r22 / 3) << 1];
    }

    private static boolean zzg(int r12) {
        if ((r12 & 536870912) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private static int zza(byte[] r12, int r22, int r32, zzaog r42, Class<?> r52, zzaju r6) {
        switch(zzamp.zza[r42.ordinal()]) {
            case 1: goto L19;
            case 2: goto L33;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L11;
            case 10: goto L11;
            case 11: goto L11;
            case 12: goto L10;
            case 13: goto L10;
            case 14: goto L28;
            case 15: goto L8;
            case 16: goto L7;
            case 17: goto L25;
            default: goto L5;
        };
    L7:
        int r13 = zzajr.zzd(r12, r22, r6);
        r6.zzc = Long.valueOf(zzakh.zza(r6.zzb));
        return r13;
    L8:
        int r14 = zzajr.zzc(r12, r22, r6);
        r6.zzc = Integer.valueOf(zzakh.zza(r6.zza));
        return r14;
    L10:
        int r15 = zzajr.zzd(r12, r22, r6);
        r6.zzc = Long.valueOf(r6.zzb);
        return r15;
    L11:
        int r16 = zzajr.zzc(r12, r22, r6);
        r6.zzc = Integer.valueOf(r6.zza);
        return r16;
    L12:
        r6.zzc = Float.valueOf(zzajr.zzb(r12, r22));
    L31:
        return r22 + 4;
    L14:
        r6.zzc = Long.valueOf(zzajr.zzd(r12, r22));
    L32:
        return r22 + 8;
    L16:
        r6.zzc = Integer.valueOf(zzajr.zzc(r12, r22));
        goto L31
    L17:
        r6.zzc = Double.valueOf(zzajr.zza(r12, r22));
        goto L32
    L19:
        int r17 = zzajr.zzd(r12, r22, r6);
        if (r6.zzb == 0) goto L22;
        boolean r23 = true;
    L23:
        r6.zzc = Boolean.valueOf(r23);
        return r17;
    L22:
        r23 = false;
        goto L23
    L5:
        throw new RuntimeException("unsupported field type.");
    L25:
        return zzajr.zzb(r12, r22, r6);
    L28:
        return zzajr.zza(zzamx.zza().zza(r52), r12, r22, r32, r6);
    L33:
        return zzajr.zza(r12, r22, r6);
    }

    private final int zzc(int r22) {
        return this.zzc[r22 + 1];
    }

    private final zzalj zzd(int r22) {
        return (zzalj) this.zzd[((r22 / 3) << 1) + 1];
    }

    private static void zzf(Object r22) {
        if (zzg(r22) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(r22)));
    }

    private static boolean zzg(Object r12) {
        if (r12 != null) goto L6;
        return false;
    L6:
        if ((r12 instanceof zzalf) == true) goto L8;
        return true;
    L8:
        return ((zzalf) r12).zzw();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final int zzb(T r9) {
        int r02 = this.zzc.length;
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L89;
        int r32 = zzc(r12);
        int r42 = this.zzc[r12];
        long r52 = 1048575 & r32;
        int r7 = 37;
        switch(((r32 & 267386880) >>> 20)) {
            case 0: goto L87;
            case 1: goto L86;
            case 2: goto L85;
            case 3: goto L84;
            case 4: goto L83;
            case 5: goto L82;
            case 6: goto L81;
            case 7: goto L80;
            case 8: goto L79;
            case 9: goto L76;
            case 10: goto L75;
            case 11: goto L74;
            case 12: goto L73;
            case 13: goto L72;
            case 14: goto L71;
            case 15: goto L70;
            case 16: goto L69;
            case 17: goto L65;
            case 18: goto L64;
            case 19: goto L64;
            case 20: goto L64;
            case 21: goto L64;
            case 22: goto L64;
            case 23: goto L64;
            case 24: goto L64;
            case 25: goto L64;
            case 26: goto L64;
            case 27: goto L64;
            case 28: goto L64;
            case 29: goto L64;
            case 30: goto L64;
            case 31: goto L64;
            case 32: goto L64;
            case 33: goto L64;
            case 34: goto L64;
            case 35: goto L64;
            case 36: goto L64;
            case 37: goto L64;
            case 38: goto L64;
            case 39: goto L64;
            case 40: goto L64;
            case 41: goto L64;
            case 42: goto L64;
            case 43: goto L64;
            case 44: goto L64;
            case 45: goto L64;
            case 46: goto L64;
            case 47: goto L64;
            case 48: goto L64;
            case 49: goto L64;
            case 50: goto L63;
            case 51: goto L61;
            case 52: goto L58;
            case 53: goto L55;
            case 54: goto L52;
            case 55: goto L49;
            case 56: goto L46;
            case 57: goto L43;
            case 58: goto L40;
            case 59: goto L37;
            case 60: goto L34;
            case 61: goto L31;
            case 62: goto L28;
            case 63: goto L25;
            case 64: goto L22;
            case 65: goto L19;
            case 66: goto L15;
            case 67: goto L12;
            case 68: goto L8;
            default: goto L88;
        };
    L63:
        int r23 = r22 * 53;
        int r33 = zzanz.zze(r9, r52).hashCode();
    L10:
        r22 = r33 + r23;
        goto L88
    L64:
        r23 = r22 * 53;
        r33 = zzanz.zze(r9, r52).hashCode();
        goto L10
    L65:
        Object r34 = zzanz.zze(r9, r52);
        if (r34 == null) goto L68;
        r7 = r34.hashCode();
    L68:
        r22 = (r22 * 53) + r7;
        goto L88
    L69:
        r23 = r22 * 53;
        r33 = zzalh.zza(zzanz.zzd(r9, r52));
        goto L10
    L70:
        int r24 = r22 * 53;
        int r35 = zzanz.zzc(r9, r52);
    L17:
        r22 = r24 + r35;
        goto L88
    L71:
        r23 = r22 * 53;
        r33 = zzalh.zza(zzanz.zzd(r9, r52));
        goto L10
    L72:
        r24 = r22 * 53;
        r35 = zzanz.zzc(r9, r52);
        goto L17
    L73:
        r24 = r22 * 53;
        r35 = zzanz.zzc(r9, r52);
        goto L17
    L74:
        r24 = r22 * 53;
        r35 = zzanz.zzc(r9, r52);
        goto L17
    L75:
        r23 = r22 * 53;
        r33 = zzanz.zze(r9, r52).hashCode();
        goto L10
    L76:
        Object r36 = zzanz.zze(r9, r52);
        if (r36 == null) goto L68;
        r7 = r36.hashCode();
        goto L68
    L79:
        r23 = r22 * 53;
        r33 = ((String) zzanz.zze(r9, r52)).hashCode();
        goto L10
    L80:
        r23 = r22 * 53;
        r33 = zzalh.zza(zzanz.zzh(r9, r52));
        goto L10
    L81:
        r24 = r22 * 53;
        r35 = zzanz.zzc(r9, r52);
        goto L17
    L82:
        r23 = r22 * 53;
        r33 = zzalh.zza(zzanz.zzd(r9, r52));
        goto L10
    L83:
        r24 = r22 * 53;
        r35 = zzanz.zzc(r9, r52);
        goto L17
    L84:
        r23 = r22 * 53;
        r33 = zzalh.zza(zzanz.zzd(r9, r52));
        goto L10
    L85:
        r23 = r22 * 53;
        r33 = zzalh.zza(zzanz.zzd(r9, r52));
        goto L10
    L86:
        r23 = r22 * 53;
        r33 = Float.floatToIntBits(zzanz.zzb(r9, r52));
        goto L10
    L87:
        r23 = r22 * 53;
        r33 = zzalh.zza(Double.doubleToLongBits(zzanz.zza(r9, r52)));
        goto L10
    L8:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzanz.zze(r9, r52).hashCode();
        goto L10
    L12:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzalh.zza(zzd(r9, r52));
        goto L10
    L15:
        if (zzc(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzc(r9, r52);
        goto L17
    L19:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzalh.zza(zzd(r9, r52));
        goto L10
    L22:
        if (zzc(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzc(r9, r52);
        goto L17
    L25:
        if (zzc(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzc(r9, r52);
        goto L17
    L28:
        if (zzc(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzc(r9, r52);
        goto L17
    L31:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzanz.zze(r9, r52).hashCode();
        goto L10
    L34:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzanz.zze(r9, r52).hashCode();
        goto L10
    L37:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = ((String) zzanz.zze(r9, r52)).hashCode();
        goto L10
    L40:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzalh.zza(zze(r9, r52));
        goto L10
    L43:
        if (zzc(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzc(r9, r52);
        goto L17
    L46:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzalh.zza(zzd(r9, r52));
        goto L10
    L49:
        if (zzc(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzc(r9, r52);
        goto L17
    L52:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzalh.zza(zzd(r9, r52));
        goto L10
    L55:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzalh.zza(zzd(r9, r52));
        goto L10
    L58:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = Float.floatToIntBits(zzb(r9, r52));
        goto L10
    L61:
        if (zzc(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzalh.zza(Double.doubleToLongBits(zza(r9, r52)));
    L88:
        r12 = r12 + 3;
        goto L3
    L89:
        int r03 = this.zzp.zzd(r9).hashCode() + (r22 * 53);
        if (this.zzh == true) goto L92;
        return r03;
    L92:
        return (r03 * 53) + this.zzq.zza(r9).hashCode();
    }

    public static zzanx zzc(Object r22) {
        zzalf r23 = (zzalf) r22;
        zzanx r02 = r23.zzb;
        if (r02 != zzanx.zzc()) goto L6;
        zzanx r03 = zzanx.zzd();
        r23.zzb = r03;
        return r03;
    L6:
        return r02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zzd(T r8) {
        if (zzg(r8) == true) goto L5;
        return;
    L5:
        int r12 = 0;
        if ((r8 instanceof zzalf) == false) goto L8;
        zzalf r02 = (zzalf) r8;
        r02.zzb(f.API_PRIORITY_OTHER);
        r02.zza = 0;
        r02.zzu();
    L8:
        int r03 = this.zzc.length;
    L9:
        if (r12 >= r03) goto L29;
        int r22 = zzc(r12);
        long r32 = 1048575 & r22;
        int r23 = (r22 & 267386880) >>> 20;
        if (r23 == 9) goto L26;
        if (r23 == 60) goto L23;
        if (r23 == 68) goto L23;
        switch(r23) {
            case 17: goto L26;
            case 18: goto L21;
            case 19: goto L21;
            case 20: goto L21;
            case 21: goto L21;
            case 22: goto L21;
            case 23: goto L21;
            case 24: goto L21;
            case 25: goto L21;
            case 26: goto L21;
            case 27: goto L21;
            case 28: goto L21;
            case 29: goto L21;
            case 30: goto L21;
            case 31: goto L21;
            case 32: goto L21;
            case 33: goto L21;
            case 34: goto L21;
            case 35: goto L21;
            case 36: goto L21;
            case 37: goto L21;
            case 38: goto L21;
            case 39: goto L21;
            case 40: goto L21;
            case 41: goto L21;
            case 42: goto L21;
            case 43: goto L21;
            case 44: goto L21;
            case 45: goto L21;
            case 46: goto L21;
            case 47: goto L21;
            case 48: goto L21;
            case 49: goto L21;
            case 50: goto L18;
            default: goto L28;
        };
    L18:
        Unsafe r24 = zzb;
        Object r52 = r24.getObject(r8, r32);
        if (r52 == null) goto L28;
        r24.putObject(r8, r32, this.zzr.zzc(r52));
        goto L28
    L21:
        this.zzo.zzb(r8, r32);
    L28:
        r12 = r12 + 3;
    L23:
        if (zzc(r8, this.zzc[r12], r12) == false) goto L28;
        zze(r12).zzd(zzb.getObject(r8, r32));
    L26:
        if (zzc(r8, r12) == false) goto L28;
        zze(r12).zzd(zzb.getObject(r8, r32));
        goto L28
    L29:
        this.zzp.zzf(r8);
        if (this.zzh == false) goto L42;
        this.zzq.zzc(r8);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.firebase-auth-api.zzanb] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.firebase-auth-api.zzanb] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final boolean zze(T r18) {
        int r02 = 1048575;
        int r12 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.zzl) goto L65;
        int r11 = this.zzk[r10];
        int r122 = this.zzc[r11];
        int r13 = zzc(r11);
        int r22 = this.zzc[r11 + 2];
        int r42 = r22 & 1048575;
        int r14 = 1 << (r22 >>> 20);
        if (r42 == r02) goto L10;
        if (r42 == 1048575) goto L9;
        r12 = zzb.getInt(r18, r42);
    L9:
        int r16 = r12;
        int r15 = r42;
    L12:
        if ((268435456 & r13) != 0) goto L14;
    L16:
        int r03 = (267386880 & r13) >>> 20;
        if (r03 == 9) goto L59;
        if (r03 == 17) goto L59;
        if (r03 != 27) goto L23;
    L49:
        List r04 = (List) zzanz.zze(r18, r13 & 1048575);
        if (r04.isEmpty() == true) goto L63;
        ?? r17 = zze(r11);
        int r23 = 0;
    L53:
        if (r23 >= r04.size()) goto L63;
        if (r17.zze(r04.get(r23)) == false) goto L56;
        r23 = r23 + 1;
        goto L53
    L56:
        return false;
    L63:
        r10 = r10 + 1;
        r02 = r15;
        r12 = r16;
        goto L4
    L23:
        if (r03 == 60) goto L45;
        if (r03 == 68) goto L45;
        if (r03 == 49) goto L49;
        if (r03 != 50) goto L63;
        Map<?, ?> r05 = this.zzr.zzd(zzanz.zze(r18, r13 & 1048575));
        if (r05.isEmpty() == true) goto L63;
        if (this.zzr.zza(zzf(r11)).zzc.zzb() != zzaoj.zzi) goto L63;
        Iterator<?> r06 = r05.values().iterator();
        ?? r19 = 0;
    L37:
        if (r06.hasNext() == false) goto L63;
        Object r24 = r06.next();
        r19 = r19;
        if (r19 != 0) goto L42;
        r19 = zzamx.zza().zza(r24.getClass());
    L42:
        if (r19.zze(r24) == true) goto L37;
        return false;
    L45:
        if (zzc(r18, r122, r11) == false) goto L63;
        if (zza(r18, r13, zze(r11)) == true) goto L63;
        return false;
    L59:
        if (zza(r18, r11, r15, r16, r14) == false) goto L63;
        if (zza(r18, r13, zze(r11)) == true) goto L63;
        return false;
    L14:
        if (zza(r18, r11, r15, r16, r14) == true) goto L16;
        return false;
    L10:
        r15 = r02;
        r16 = r12;
        goto L12
    L65:
        if (this.zzh == true) goto L67;
    L69:
        return true;
    L67:
        if (this.zzq.zza(r18).zzg() == true) goto L69;
        return false;
    }

    private final boolean zzc(T r12, T r22, int r32) {
        if (zzc(r12, r32) != zzc(r22, r32)) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzc(T r8, int r9) {
        int r02 = zzb(r9);
        long r22 = r02 & 1048575;
        if (r22 != 1048575) goto L89;
        int r92 = zzc(r9);
        long r03 = r92 & 1048575;
        switch(((r92 & 267386880) >>> 20)) {
            case 0: goto L85;
            case 1: goto L81;
            case 2: goto L77;
            case 3: goto L73;
            case 4: goto L69;
            case 5: goto L65;
            case 6: goto L61;
            case 7: goto L59;
            case 8: goto L44;
            case 9: goto L41;
            case 10: goto L37;
            case 11: goto L33;
            case 12: goto L29;
            case 13: goto L25;
            case 14: goto L21;
            case 15: goto L17;
            case 16: goto L13;
            case 17: goto L9;
            default: goto L7;
        };
    L44:
        Object r82 = zzanz.zze(r8, r03);
        if ((r82 instanceof String) == false) goto L51;
        if (((String) r82).isEmpty() == true) goto L49;
        return true;
    L49:
        return false;
    L51:
        if ((r82 instanceof zzajv) == false) goto L57;
        if (zzajv.zza.equals(r82) == true) goto L55;
        return true;
    L55:
        return false;
    L57:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (zzanz.zze(r8, r03) == null) goto L11;
        return true;
    L11:
        return false;
    L13:
        if (zzanz.zzd(r8, r03) == 0) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (zzanz.zzc(r8, r03) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (zzanz.zzd(r8, r03) == 0) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (zzanz.zzc(r8, r03) == 0) goto L27;
        return true;
    L27:
        return false;
    L29:
        if (zzanz.zzc(r8, r03) == 0) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (zzanz.zzc(r8, r03) == 0) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (zzajv.zza.equals(zzanz.zze(r8, r03)) == true) goto L39;
        return true;
    L39:
        return false;
    L41:
        if (zzanz.zze(r8, r03) == null) goto L43;
        return true;
    L43:
        return false;
    L59:
        return zzanz.zzh(r8, r03);
    L61:
        if (zzanz.zzc(r8, r03) == 0) goto L63;
        return true;
    L63:
        return false;
    L65:
        if (zzanz.zzd(r8, r03) == 0) goto L67;
        return true;
    L67:
        return false;
    L69:
        if (zzanz.zzc(r8, r03) == 0) goto L71;
        return true;
    L71:
        return false;
    L73:
        if (zzanz.zzd(r8, r03) == 0) goto L75;
        return true;
    L75:
        return false;
    L77:
        if (zzanz.zzd(r8, r03) == 0) goto L79;
        return true;
    L79:
        return false;
    L81:
        if (Float.floatToRawIntBits(zzanz.zzb(r8, r03)) == 0) goto L83;
        return true;
    L83:
        return false;
    L85:
        if (Double.doubleToRawLongBits(zzanz.zza(r8, r03)) == 0) goto L87;
        return true;
    L87:
        return false;
    L89:
        if ((zzanz.zzc(r8, r22) & (1 << (r02 >>> 20))) == 0) goto L91;
        return true;
    L91:
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final int zza(T r18) {
        Unsafe r8 = zzb;
        int r10 = 1048575;
        int r02 = 1048575;
        int r12 = 0;
        int r11 = 0;
        int r122 = 0;
    L4:
        if (r11 >= this.zzc.length) goto L203;
        int r22 = zzc(r11);
        int r32 = (267386880 & r22) >>> 20;
        int[] r42 = this.zzc;
        int r13 = r42[r11];
        int r43 = r42[r11 + 2];
        int r52 = r43 & r10;
        if (r32 > 17) goto L13;
        if (r52 == r02) goto L12;
        if (r52 != r10) goto L10;
        r12 = 0;
    L11:
        r02 = r52;
        goto L12
    L10:
        r12 = r8.getInt(r18, r52);
    L12:
        int r14 = r02;
        int r16 = r12;
        int r53 = 1 << (r43 >>> 20);
    L14:
        long r15 = r22 & r10;
        if (r32 < zzalc.zza.zza()) goto L18;
        zzalc.zzb.zza();
    L18:
        switch(r32) {
            case 0: goto L200;
            case 1: goto L197;
            case 2: goto L194;
            case 3: goto L191;
            case 4: goto L188;
            case 5: goto L185;
            case 6: goto L181;
            case 7: goto L178;
            case 8: goto L172;
            case 9: goto L169;
            case 10: goto L166;
            case 11: goto L163;
            case 12: goto L160;
            case 13: goto L157;
            case 14: goto L154;
            case 15: goto L151;
            case 16: goto L148;
            case 17: goto L145;
            case 18: goto L143;
            case 19: goto L142;
            case 20: goto L141;
            case 21: goto L140;
            case 22: goto L139;
            case 23: goto L138;
            case 24: goto L137;
            case 25: goto L136;
            case 26: goto L135;
            case 27: goto L134;
            case 28: goto L133;
            case 29: goto L132;
            case 30: goto L131;
            case 31: goto L130;
            case 32: goto L129;
            case 33: goto L128;
            case 34: goto L126;
            case 35: goto L123;
            case 36: goto L120;
            case 37: goto L117;
            case 38: goto L114;
            case 39: goto L111;
            case 40: goto L108;
            case 41: goto L105;
            case 42: goto L102;
            case 43: goto L99;
            case 44: goto L96;
            case 45: goto L93;
            case 46: goto L90;
            case 47: goto L87;
            case 48: goto L83;
            case 49: goto L82;
            case 50: goto L81;
            case 51: goto L79;
            case 52: goto L76;
            case 53: goto L73;
            case 54: goto L70;
            case 55: goto L67;
            case 56: goto L64;
            case 57: goto L61;
            case 58: goto L58;
            case 59: goto L52;
            case 60: goto L49;
            case 61: goto L46;
            case 62: goto L43;
            case 63: goto L40;
            case 64: goto L36;
            case 65: goto L33;
            case 66: goto L30;
            case 67: goto L26;
            case 68: goto L21;
            default: goto L202;
        };
    L81:
        int r03 = this.zzr.zza(r13, r8.getObject(r18, r15), zzf(r11));
    L23:
        r122 = r122 + r03;
        goto L202
    L82:
        r03 = zzand.zza(r13, (List) r8.getObject(r18, r15), zze(r11));
        goto L23
    L83:
        int r04 = zzand.zzh((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        int r17 = zzakn.zzh(r13);
        int r23 = zzakn.zzi(r04);
    L86:
        r122 = r122 + ((r23 + r17) + r04);
        goto L202
    L87:
        r04 = zzand.zzg((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L90:
        r04 = zzand.zzd((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L93:
        r04 = zzand.zzc((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L96:
        r04 = zzand.zzb((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L99:
        r04 = zzand.zzi((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L102:
        r04 = zzand.zza((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L105:
        r04 = zzand.zzc((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L108:
        r04 = zzand.zzd((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L111:
        r04 = zzand.zze((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L114:
        r04 = zzand.zzj((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L117:
        r04 = zzand.zzf((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L120:
        r04 = zzand.zzc((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L123:
        r04 = zzand.zzd((List) r8.getObject(r18, r15));
        if (r04 <= 0) goto L202;
        r17 = zzakn.zzh(r13);
        r23 = zzakn.zzi(r04);
        goto L86
    L126:
        boolean r33 = false;
        int r05 = zzand.zzh(r13, (List) r8.getObject(r18, r15), false);
    L127:
        r122 = r122 + r05;
        goto L202
    L128:
        r33 = false;
        r05 = zzand.zzg(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L129:
        r33 = false;
        r05 = zzand.zzd(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L130:
        r33 = false;
        r05 = zzand.zzc(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L131:
        r33 = false;
        r05 = zzand.zzb(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L132:
        r03 = zzand.zzi(r13, (List) r8.getObject(r18, r15), false);
        goto L23
    L133:
        r03 = zzand.zza(r13, (List) r8.getObject(r18, r15));
        goto L23
    L134:
        r03 = zzand.zzb(r13, (List) r8.getObject(r18, r15), zze(r11));
        goto L23
    L135:
        r03 = zzand.zzb(r13, (List) r8.getObject(r18, r15));
        goto L23
    L136:
        r33 = false;
        r05 = zzand.zza(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L137:
        r33 = false;
        r05 = zzand.zzc(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L138:
        r33 = false;
        r05 = zzand.zzd(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L139:
        r33 = false;
        r05 = zzand.zze(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L140:
        r33 = false;
        r05 = zzand.zzj(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L141:
        r33 = false;
        r05 = zzand.zzf(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L142:
        r33 = false;
        r05 = zzand.zzc(r13, (List) r8.getObject(r18, r15), false);
        goto L127
    L143:
        r03 = zzand.zzd(r13, (List) r8.getObject(r18, r15), false);
        goto L23
    L21:
        if (zzc(r18, r13, r11) == false) goto L202;
        r03 = zzand.zza(r13, (zzamm) r8.getObject(r18, r15), zze(r11));
        goto L23
    L26:
        if (zzc(r18, r13, r11) == false) goto L202;
        int r06 = zzakn.zzd(r13, zzd(r18, r15));
    L28:
        r122 = r122 + r06;
        goto L202
    L30:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zze(r13, zzc(r18, r15));
        goto L28
    L33:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zzc(r13, 0);
        goto L28
    L36:
        if (zzc(r18, r13, r11) == false) goto L202;
        int r19 = zzakn.zzd(r13, 0);
    L38:
        r122 = r122 + r19;
        goto L202
    L40:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zza(r13, zzc(r18, r15));
        goto L28
    L43:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zzf(r13, zzc(r18, r15));
        goto L28
    L46:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zza(r13, (zzajv) r8.getObject(r18, r15));
        goto L28
    L49:
        if (zzc(r18, r13, r11) == false) goto L202;
        r03 = zzand.zza(r13, r8.getObject(r18, r15), zze(r11));
        goto L23
    L52:
        if (zzc(r18, r13, r11) == false) goto L202;
        Object r07 = r8.getObject(r18, r15);
        if ((r07 instanceof zzajv) == false) goto L56;
        r06 = zzakn.zza(r13, (zzajv) r07);
        goto L28
    L56:
        r06 = zzakn.zza(r13, (String) r07);
        goto L28
    L58:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zza(r13, true);
        goto L28
    L61:
        if (zzc(r18, r13, r11) == false) goto L202;
        r19 = zzakn.zzb(r13, 0);
        goto L38
    L64:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zza(r13, 0);
        goto L28
    L67:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zzc(r13, zzc(r18, r15));
        goto L28
    L70:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zze(r13, zzd(r18, r15));
        goto L28
    L73:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zzb(r13, zzd(r18, r15));
        goto L28
    L76:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zza(r13, 0.0f);
        goto L28
    L79:
        if (zzc(r18, r13, r11) == false) goto L202;
        r06 = zzakn.zza(r13, 0.0d);
        goto L28
    L145:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r03 = zzand.zza(r13, (zzamm) r8.getObject(r18, r15), zze(r11));
        goto L23
    L148:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r06 = zzakn.zzd(r13, r8.getLong(r18, r15));
        goto L28
    L151:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r06 = zzakn.zze(r13, r8.getInt(r18, r15));
        goto L28
    L154:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r06 = zzakn.zzc(r13, 0);
        goto L28
    L157:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r19 = zzakn.zzd(r13, 0);
        goto L38
    L160:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r06 = zzakn.zza(r13, r8.getInt(r18, r15));
        goto L28
    L163:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r06 = zzakn.zzf(r13, r8.getInt(r18, r15));
        goto L28
    L166:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r06 = zzakn.zza(r13, (zzajv) r8.getObject(r18, r15));
        goto L28
    L169:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r03 = zzand.zza(r13, r8.getObject(r18, r15), zze(r11));
        goto L23
    L172:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        Object r08 = r8.getObject(r18, r15);
        if ((r08 instanceof zzajv) == false) goto L176;
        r06 = zzakn.zza(r13, (zzajv) r08);
        goto L28
    L176:
        r06 = zzakn.zza(r13, (String) r08);
        goto L28
    L178:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r06 = zzakn.zza(r13, true);
        goto L28
    L181:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        int r09 = zzakn.zzb(r13, 0);
    L183:
        r122 = r122 + r09;
        goto L202
    L185:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r09 = zzakn.zza(r13, 0);
        goto L183
    L188:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r09 = zzakn.zzc(r13, r8.getInt(r18, r15));
        goto L183
    L191:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r09 = zzakn.zze(r13, r8.getLong(r18, r15));
        goto L183
    L194:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r09 = zzakn.zzb(r13, r8.getLong(r18, r15));
        goto L183
    L197:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r09 = zzakn.zza(r13, 0.0f);
        goto L183
    L200:
        if (zza(r18, r11, r14, r16, r53) == false) goto L202;
        r09 = zzakn.zza(r13, 0.0d);
    L202:
        r11 = r11 + 3;
        r02 = r14;
        r12 = r16;
        r10 = 1048575;
        goto L4
    L13:
        r14 = r02;
        r16 = r12;
        r53 = 0;
        goto L14
    L203:
        int r152 = 0;
        zzanu<?, ?> r010 = this.zzp;
        int r123 = r122 + r010.zza(r010.zzd(r18));
        if (this.zzh == false) goto L226;
        zzakx<T> r011 = this.zzq.zza(r18);
        int r110 = r011.zza.zzb();
        int r9 = 0;
    L206:
        if (r9 >= r110) goto L208;
        Map.Entry r24 = r011.zza.zza(r9);
        r152 = r152 + zzakx.zza((zzakz) r24.getKey(), r24.getValue());
        r9 = r9 + 1;
        goto L206
    L208:
        Iterator<T> r012 = r011.zza.zzc().iterator();
    L210:
        if (r012.hasNext() == false) goto L213;
        Map.Entry r111 = (Map.Entry) r012.next();
        r152 = r152 + zzakx.zza((zzakz) r111.getKey(), r111.getValue());
        goto L210
    L213:
        return r123 + r152;
    L226:
        return r123;
    }

    private static <T> boolean zze(T r02, long r12) {
        return ((Boolean) zzanz.zze(r02, r12)).booleanValue();
    }

    private final boolean zzc(T r32, int r42, int r52) {
        if (zzanz.zzc(r32, zzb(r52) & 1048575) != r42) goto L6;
        return true;
    L6:
        return false;
    }

    private final int zzb(int r22) {
        return this.zzc[r22 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T r7, T r8, int r9) {
        int r02 = this.zzc[r9];
        if (zzc(r8, r02, r9) == true) goto L5;
        return;
    L5:
        long r12 = zzc(r9) & 1048575;
        Unsafe r32 = zzb;
        Object r42 = r32.getObject(r8, r12);
        if (r42 == null) goto L21;
        zzanb r82 = zze(r9);
        if (zzc(r7, r02, r9) == false) goto L10;
        Object r92 = r32.getObject(r7, r12);
        if (zzg(r92) == true) goto L18;
        Object r03 = r82.zza();
        r82.zza(r03, r92);
        r32.putObject(r7, r12, r03);
        r92 = r03;
    L18:
        r82.zza(r92, r42);
        return;
    L10:
        if (zzg(r42) == true) goto L12;
        r32.putObject(r7, r12, r42);
    L13:
        zzb(r7, r02, r9);
        return;
    L12:
        Object r52 = r82.zza();
        r82.zza(r52, r42);
        r32.putObject(r7, r12, r52);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.zzc[r9] + " is present but null: " + String.valueOf(r8));
    }

    private final void zzb(T r52, int r6) {
        int r62 = zzb(r6);
        long r02 = 1048575 & r62;
        if (r02 != 1048575) goto L5;
        return;
    L5:
        zzanz.zza(r52, r02, (1 << (r62 >>> 20)) | zzanz.zzc(r52, r02));
    }

    private final void zzb(T r32, int r42, int r52) {
        zzanz.zza(r32, zzb(r52) & 1048575, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final boolean zzb(T r10, T r11) {
        int r02 = this.zzc.length;
        int r22 = 0;
    L3:
        boolean r32 = true;
        if (r22 >= r02) goto L109;
        int r42 = zzc(r22);
        long r6 = r42 & 1048575;
        switch(((r42 & 267386880) >>> 20)) {
            case 0: goto L101;
            case 1: goto L96;
            case 2: goto L91;
            case 3: goto L86;
            case 4: goto L81;
            case 5: goto L76;
            case 6: goto L71;
            case 7: goto L66;
            case 8: goto L61;
            case 9: goto L56;
            case 10: goto L51;
            case 11: goto L46;
            case 12: goto L41;
            case 13: goto L36;
            case 14: goto L31;
            case 15: goto L26;
            case 16: goto L21;
            case 17: goto L16;
            case 18: goto L14;
            case 19: goto L14;
            case 20: goto L14;
            case 21: goto L14;
            case 22: goto L14;
            case 23: goto L14;
            case 24: goto L14;
            case 25: goto L14;
            case 26: goto L14;
            case 27: goto L14;
            case 28: goto L14;
            case 29: goto L14;
            case 30: goto L14;
            case 31: goto L14;
            case 32: goto L14;
            case 33: goto L14;
            case 34: goto L14;
            case 35: goto L14;
            case 36: goto L14;
            case 37: goto L14;
            case 38: goto L14;
            case 39: goto L14;
            case 40: goto L14;
            case 41: goto L14;
            case 42: goto L14;
            case 43: goto L14;
            case 44: goto L14;
            case 45: goto L14;
            case 46: goto L14;
            case 47: goto L14;
            case 48: goto L14;
            case 49: goto L14;
            case 50: goto L13;
            case 51: goto L8;
            case 52: goto L8;
            case 53: goto L8;
            case 54: goto L8;
            case 55: goto L8;
            case 56: goto L8;
            case 57: goto L8;
            case 58: goto L8;
            case 59: goto L8;
            case 60: goto L8;
            case 61: goto L8;
            case 62: goto L8;
            case 63: goto L8;
            case 64: goto L8;
            case 65: goto L8;
            case 66: goto L8;
            case 67: goto L8;
            case 68: goto L8;
            default: goto L105;
        };
    L8:
        long r43 = zzb(r22) & 1048575;
        if (zzanz.zzc(r10, r43) == zzanz.zzc(r11, r43)) goto L11;
    L12:
        r32 = false;
        goto L105
    L11:
        if (zzand.zza(zzanz.zze(r10, r6), zzanz.zze(r11, r6)) == true) goto L105;
    L13:
        r32 = zzand.zza(zzanz.zze(r10, r6), zzanz.zze(r11, r6));
        goto L105
    L14:
        r32 = zzand.zza(zzanz.zze(r10, r6), zzanz.zze(r11, r6));
    L105:
        if (r32 == false) goto L106;
        r22 = r22 + 3;
        goto L3
    L106:
        return false;
    L16:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzand.zza(zzanz.zze(r10, r6), zzanz.zze(r11, r6)) == true) goto L105;
    L21:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzd(r10, r6) == zzanz.zzd(r11, r6)) goto L105;
    L26:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzc(r10, r6) == zzanz.zzc(r11, r6)) goto L105;
    L31:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzd(r10, r6) == zzanz.zzd(r11, r6)) goto L105;
    L36:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzc(r10, r6) == zzanz.zzc(r11, r6)) goto L105;
    L41:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzc(r10, r6) == zzanz.zzc(r11, r6)) goto L105;
    L46:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzc(r10, r6) == zzanz.zzc(r11, r6)) goto L105;
    L51:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzand.zza(zzanz.zze(r10, r6), zzanz.zze(r11, r6)) == true) goto L105;
    L56:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzand.zza(zzanz.zze(r10, r6), zzanz.zze(r11, r6)) == true) goto L105;
    L61:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzand.zza(zzanz.zze(r10, r6), zzanz.zze(r11, r6)) == true) goto L105;
    L66:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzh(r10, r6) == zzanz.zzh(r11, r6)) goto L105;
    L71:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzc(r10, r6) == zzanz.zzc(r11, r6)) goto L105;
    L76:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzd(r10, r6) == zzanz.zzd(r11, r6)) goto L105;
    L81:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzc(r10, r6) == zzanz.zzc(r11, r6)) goto L105;
    L86:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzd(r10, r6) == zzanz.zzd(r11, r6)) goto L105;
    L91:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (zzanz.zzd(r10, r6) == zzanz.zzd(r11, r6)) goto L105;
    L96:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (Float.floatToIntBits(zzanz.zzb(r10, r6)) == Float.floatToIntBits(zzanz.zzb(r11, r6))) goto L105;
    L101:
        if (zzc(r10, r11, r22) == false) goto L12;
        if (Double.doubleToLongBits(zzanz.zza(r10, r6)) == Double.doubleToLongBits(zzanz.zza(r11, r6))) goto L105;
    L109:
        if (this.zzp.zzd(r10).equals(this.zzp.zzd(r11)) == true) goto L112;
        return false;
    L112:
        if (this.zzh == true) goto L114;
        return true;
    L114:
        return this.zzq.zza(r10).equals(this.zzq.zza(r11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v56, types: [int] */
    public final int zza(T r35, byte[] r36, int r37, int r38, int r39, zzaju r40) {
        zzamq<T> r6 = this;
        T r15 = r35;
        byte[] r14 = r36;
        int r42 = r38;
        zzaju r52 = r40;
        zzf(r35);
        Unsafe r22 = zzb;
        int r12 = -1;
        int r02 = r37;
        int r7 = -1;
        int r8 = 0;
        int r9 = 0;
        int r122 = 0;
        int r13 = 1048575;
    L3:
        if (r02 >= r42) goto L523;
        int r92 = r02 + 1;
        int r03 = r14[r02];
        if (r03 >= 0) goto L7;
        int r11 = zzajr.zza(r03, r14, r92, r52);
        r03 = r52.zza;
    L8:
        int r10 = r03 >>> 3;
        int r93 = r03 & 7;
        if (r10 <= r7) goto L17;
        int r82 = r8 / 3;
        if (r10 >= r6.zze) goto L13;
    L15:
        int r72 = r12;
    L16:
        r8 = r72;
        if (r8 == r12) goto L19;
        int[] r73 = r6.zzc;
        int r16 = r73[r8 + 1];
        int r32 = (r16 & 267386880) >>> 20;
        int r18 = r03;
        long r04 = r16 & 1048575;
        if (r32 <= 17) goto L22;
        zzaju r05 = r52;
        Unsafe r17 = r22;
        int r222 = r18;
        int r182 = -1;
        if (r32 == 27) goto L107;
        int r27 = r122;
        int r28 = r13;
        if (r32 <= 49) goto L119;
        int r152 = r11;
        int r23 = r8;
        int r123 = r222;
        zzaju r112 = r05;
        if (r32 == 50) goto L392;
        Unsafe r30 = r17;
        r15 = r35;
        Unsafe r06 = zzb;
        long r19 = r73[r23 + 2] & 1048575;
        switch(r32) {
            case 51: goto L506;
            case 52: goto L503;
            case 53: goto L500;
            case 54: goto L500;
            case 55: goto L497;
            case 56: goto L494;
            case 57: goto L490;
            case 58: goto L483;
            case 59: goto L468;
            case 60: goto L464;
            case 61: goto L461;
            case 62: goto L497;
            case 63: goto L450;
            case 64: goto L490;
            case 65: goto L494;
            case 66: goto L446;
            case 67: goto L441;
            case 68: goto L438;
            default: goto L436;
        };
    L436:
        int r132 = r39;
        int r43 = r10;
        int r74 = r123;
        int r192 = r23;
        zzaju r124 = r112;
    L509:
        r02 = r152;
    L510:
        if (r02 == r152) goto L387;
        int r94 = r43;
        int r62 = r74;
        r14 = r36;
        r42 = r38;
        r52 = r40;
        r7 = r94;
        r12 = -1;
        r8 = r192;
        r122 = r27;
        r13 = r28;
        r22 = r30;
        r9 = r62;
        r6 = this;
    L387:
        int r24 = r02;
    L512:
        if (r74 != r132) goto L517;
        if (r132 == 0) goto L517;
        int r83 = r38;
        int r63 = r24;
        r9 = r74;
        int r102 = r132;
        r122 = r27;
        r13 = r28;
        int r113 = 1048575;
        zzamq<T> r75 = this;
    L524:
        if (r13 == r113) goto L526;
        r30.putInt(r15, r13, r122);
    L526:
        int r114 = r75.zzl;
        zzanx r33 = null;
    L528:
        if (r114 >= r75.zzm) goto L530;
        r33 = (zzanx) zza(r35, r75.zzk[r114], r33, r75.zzp, r35);
        r114 = r114 + 1;
        goto L528
    L530:
        if (r33 == null) goto L532;
        r75.zzp.zzb(r15, r33);
    L532:
        if (r102 != 0) goto L537;
        if (r63 != r83) goto L536;
    L539:
        return r63;
    L536:
        throw zzall.zzg();
    L537:
        if (r63 > r83) goto L541;
        if (r9 == r102) goto L539;
    L541:
        throw zzall.zzg();
    L517:
        if (this.zzh == false) goto L521;
        if (r124.zzd == zzaku.zza) goto L521;
        int r64 = r74;
        r02 = zzajr.zza(r74, r36, r24, r38, r35, this.zzg, this.zzp, r40);
        r14 = r36;
        r7 = r43;
        r9 = r64;
        r12 = r182;
        r8 = r192;
        r122 = r27;
        r13 = r28;
        r22 = r30;
        r42 = r38;
        r6 = this;
    L36:
        r52 = r40;
    L521:
        int r65 = r74;
        int r95 = r43;
        r52 = r40;
        r02 = zzajr.zza(r65, r36, r24, r38, zzc(r35), r52);
        r14 = r36;
        r42 = r38;
        r12 = r182;
        r8 = r192;
        r122 = r27;
        r13 = r28;
        r22 = r30;
        r9 = r65;
        r6 = this;
        r7 = r95;
        goto L3
    L441:
        r132 = r39;
        int r84 = r10;
        r74 = r123;
        r124 = r112;
        int r44 = r23;
        if (r93 != 0) goto L445;
        int r53 = zzajr.zzd(r14, r152, r124);
        int r20 = r44;
        r06.putObject(r15, r04, Long.valueOf(zzakh.zza(r124.zzb)));
        r06.putInt(r15, r19, r84);
        r02 = r53;
    L444:
        r43 = r84;
        r192 = r20;
    L445:
        r192 = r44;
        r43 = r84;
        goto L509
    L446:
        r132 = r39;
        r20 = r23;
        r84 = r10;
        r74 = r123;
        r124 = r112;
        if (r93 != 0) goto L449;
        int r34 = zzajr.zzc(r14, r152, r124);
        r06.putObject(r15, r04, Integer.valueOf(zzakh.zza(r124.zza)));
        r06.putInt(r15, r19, r84);
        r02 = r34;
    L449:
        r43 = r84;
        r192 = r20;
        goto L509
    L450:
        r132 = r39;
        r20 = r23;
        r84 = r10;
        r74 = r123;
        r124 = r112;
        if (r93 != 0) goto L449;
        int r310 = zzajr.zzc(r14, r152, r124);
        int r45 = r124.zza;
        zzalj r311 = zzd(r20);
        if (r311 != null) goto L455;
    L458:
        r06.putObject(r15, r04, Integer.valueOf(r45));
        r06.putInt(r15, r19, r84);
    L459:
        r02 = r310;
        r43 = r84;
        r192 = r20;
        goto L510
    L455:
        if (r311.zza(r45) == true) goto L458;
        zzc(r35).zza(r74, Long.valueOf(r45));
        goto L459
    L461:
        r132 = r39;
        r84 = r10;
        r74 = r123;
        r44 = r23;
        r124 = r112;
        if (r93 != 2) goto L445;
        int r312 = zzajr.zza(r14, r152, r124);
        r06.putObject(r15, r04, r124.zzc);
        r06.putInt(r15, r19, r84);
        r02 = r312;
        r192 = r44;
        r43 = r84;
        goto L510
    L464:
        r132 = r39;
        r44 = r23;
        r84 = r10;
        r74 = r123;
        r124 = r112;
        if (r93 != 2) goto L445;
        Object r96 = zza(r15, r84, r44);
        r02 = zzajr.zza(r96, zze(r44), r36, r152, r38, r40);
        zza(r15, r84, r44, r96);
        r43 = r84;
        r192 = r44;
        goto L510
    L468:
        r132 = r39;
        r74 = r123;
        r43 = r10;
        r192 = r23;
        r124 = r112;
        if (r93 != 2) goto L509;
        int r313 = zzajr.zzc(r14, r152, r124);
        int r97 = r124.zza;
        if (r97 != 0) goto L474;
        r06.putObject(r15, r04, "");
    L481:
        r06.putInt(r15, r19, r43);
    L482:
        r02 = r313;
        goto L510
    L474:
        if ((536870912 & r16) != 0) goto L476;
    L480:
        r06.putObject(r15, r04, new String(r14, r313, r97, zzalh.zza));
        r313 = r313 + r97;
        goto L481
    L476:
        if (zzaoa.zzc(r14, r313, r313 + r97) == true) goto L480;
        throw zzall.zzd();
    L483:
        r132 = r39;
        r74 = r123;
        r124 = r112;
        r43 = r10;
        r192 = r23;
        if (r93 != 0) goto L509;
        r313 = zzajr.zzd(r14, r152, r124);
        if (r124.zzb == 0) goto L488;
        boolean r31 = true;
    L489:
        r06.putObject(r15, r04, Boolean.valueOf(r31));
        r06.putInt(r15, r19, r43);
        goto L482
    L488:
        r31 = false;
        goto L489
    L490:
        r132 = r39;
        r74 = r123;
        r124 = r112;
        r43 = r10;
        r192 = r23;
        if (r93 != 5) goto L509;
        r06.putObject(r15, r04, Integer.valueOf(zzajr.zzc(r14, r152)));
        int r115 = r152 + 4;
        r06.putInt(r15, r19, r43);
    L493:
        r02 = r115;
        goto L510
    L494:
        r132 = r39;
        r74 = r123;
        r124 = r112;
        r43 = r10;
        r192 = r23;
        if (r93 != 1) goto L509;
        r06.putObject(r15, r04, Long.valueOf(zzajr.zzd(r14, r152)));
        r115 = r152 + 8;
        r06.putInt(r15, r19, r43);
        goto L493
    L497:
        r132 = r39;
        r74 = r123;
        r124 = r112;
        r43 = r10;
        r192 = r23;
        if (r93 != 0) goto L509;
        r313 = zzajr.zzc(r14, r152, r124);
        r06.putObject(r15, r04, Integer.valueOf(r124.zza));
        r06.putInt(r15, r19, r43);
        goto L482
    L500:
        r132 = r39;
        r74 = r123;
        r124 = r112;
        r43 = r10;
        r192 = r23;
        if (r93 != 0) goto L509;
        r313 = zzajr.zzd(r14, r152, r124);
        r06.putObject(r15, r04, Long.valueOf(r124.zzb));
        r06.putInt(r15, r19, r43);
        goto L482
    L503:
        r132 = r39;
        r74 = r123;
        r124 = r112;
        r43 = r10;
        r192 = r23;
        if (r93 != 5) goto L509;
        r06.putObject(r15, r04, Float.valueOf(zzajr.zzb(r14, r152)));
        r115 = r152 + 4;
        r06.putInt(r15, r19, r43);
        goto L493
    L506:
        r132 = r39;
        r74 = r123;
        r124 = r112;
        r43 = r10;
        r192 = r23;
        if (r93 != 1) goto L509;
        r06.putObject(r15, r04, Double.valueOf(zzajr.zza(r14, r152)));
        r115 = r152 + 8;
        r06.putInt(r15, r19, r43);
        goto L493
    L438:
        if (r93 != 3) goto L440;
        Object r110 = zza(r15, r10, r23);
        int r25 = zzajr.zza(r110, zze(r23), r36, r152, r38, (r123 & (-8)) | 4, r40);
        zza(r15, r10, r23, r110);
        r132 = r39;
        r124 = r40;
        r192 = r23;
        r74 = r123;
        r43 = r10;
        r02 = r25;
        goto L510
    L440:
        r132 = r39;
        r43 = r10;
        r74 = r123;
        r192 = r23;
        r124 = r40;
        goto L509
    L392:
        if (r93 != 2) goto L432;
        Unsafe r07 = zzb;
        Object r314 = r6.zzf(r23);
        r15 = r35;
        Object r85 = r07.getObject(r15, r04);
        if (r6.zzr.zzf(r85) == false) goto L396;
        Object r98 = r6.zzr.zzb(r314);
        r6.zzr.zza(r98, r85);
        r07.putObject(r15, r04, r98);
        r85 = r98;
    L396:
        zzamd<?, ?> r99 = r6.zzr.zza(r314);
        Map<?, ?> r86 = r6.zzr.zze(r85);
        int r08 = zzajr.zzc(r14, r152, r112);
        int r315 = r112.zza;
        if (r315 < 0) goto L431;
        if (r315 > (r38 - r08)) goto L431;
        int r103 = r08 + r315;
        Object r316 = r99.zzb;
        Object r46 = r99.zzd;
        Object r54 = r316;
    L401:
        if (r08 >= r103) goto L421;
        int r317 = r08 + 1;
        byte r09 = r14[r08];
        if (r09 >= 0) goto L405;
        r317 = zzajr.zza(r09, r14, r317, r112);
        r09 = r112.zza;
    L405:
        Unsafe r29 = r17;
        int r111 = r09 >>> 3;
        int r202 = r23;
        int r26 = r09 & 7;
        Object r372 = r46;
        if (r111 != 1) goto L408;
        Object r66 = r54;
        int r223 = r123;
        int r125 = r202;
        Unsafe r302 = r29;
        if (r26 == r99.zza.zza()) goto L419;
    L416:
        r46 = r372;
    L420:
        r08 = zzajr.zza(r09, r14, r317, r38, r112);
    L413:
        r54 = r66;
    L414:
        r23 = r125;
        r123 = r223;
        r17 = r302;
        goto L401
    L419:
        r08 = zza(r36, r317, r38, r99.zza, null, r40);
        r54 = r112.zzc;
        r46 = r372;
        goto L414
    L408:
        if (r111 == 2) goto L411;
        r46 = r372;
        r66 = r54;
        r223 = r123;
        r125 = r202;
        r302 = r29;
        goto L420
    L411:
        if (r26 != r99.zzc.zza()) goto L415;
        r223 = r123;
        r302 = r29;
        r125 = r202;
        r66 = r54;
        r08 = zza(r36, r317, r38, r99.zzc, r99.zzd.getClass(), r40);
        r46 = r112.zzc;
        goto L413
    L415:
        r66 = r54;
        r223 = r123;
        r125 = r202;
        r302 = r29;
        goto L416
    L421:
        r30 = r17;
        Object r67 = r54;
        r222 = r123;
        int r126 = r23;
        if (r08 != r103) goto L429;
        r86.put(r67, r46);
        if (r103 == r152) goto L425;
        r6 = this;
        r02 = r103;
        r52 = r112;
        r8 = r126;
        r42 = r38;
        r12 = -1;
        r7 = r10;
        r9 = r222;
        r122 = r27;
        r13 = r28;
        r22 = r30;
        goto L3
    L425:
        r132 = r39;
        r24 = r103;
    L426:
        r43 = r10;
        r74 = r222;
        r192 = r126;
        r124 = r112;
        goto L512
    L429:
        throw zzall.zzg();
    L431:
        throw zzall.zzj();
    L432:
        r30 = r17;
        r222 = r123;
        int r76 = r152;
        r15 = r35;
        r126 = r23;
    L433:
        r132 = r39;
        r24 = r76;
        goto L426
    L119:
        long r77 = r16;
        Unsafe r104 = zzb;
        zzalm r133 = (zzalm) r104.getObject(r15, r04);
        if (r133.zzc() == true) goto L122;
        Unsafe r292 = r17;
        zzalm r116 = r133.zza(r133.size() << 1);
        r104.putObject(r15, r04, r116);
        r133 = r116;
    L123:
        switch(r32) {
            case 18: goto L364;
            case 19: goto L344;
            case 20: goto L329;
            case 21: goto L329;
            case 22: goto L324;
            case 23: goto L304;
            case 24: goto L283;
            case 25: goto L256;
            case 26: goto L207;
            case 27: goto L203;
            case 28: goto L173;
            case 29: goto L324;
            case 30: goto L165;
            case 31: goto L283;
            case 32: goto L304;
            case 33: goto L149;
            case 34: goto L130;
            case 35: goto L364;
            case 36: goto L344;
            case 37: goto L329;
            case 38: goto L329;
            case 39: goto L324;
            case 40: goto L304;
            case 41: goto L283;
            case 42: goto L256;
            case 43: goto L324;
            case 44: goto L165;
            case 45: goto L283;
            case 46: goto L304;
            case 47: goto L149;
            case 48: goto L130;
            case 49: goto L126;
            default: goto L124;
        };
    L124:
        int r87 = r38;
        int r153 = r11;
        int r210 = r8;
        int r127 = r222;
        Unsafe r78 = r292;
        zzaju r117 = r05;
    L384:
        r02 = r153;
    L385:
        if (r02 == r153) goto L386;
        r15 = r35;
        r42 = r87;
        r52 = r117;
        r9 = r127;
        r12 = -1;
        r122 = r27;
        r13 = r28;
        r8 = r210;
        r22 = r78;
        r7 = r10;
        goto L3
    L386:
        r15 = r35;
        r132 = r39;
        r30 = r78;
        r74 = r127;
        r43 = r10;
        r192 = r210;
        r124 = r117;
        goto L387
    L130:
        int r55 = r11;
        int r47 = r8;
        char r318 = 65535;
        if (r93 != 2) goto L139;
        zzalx r134 = (zzalx) r133;
        int r118 = zzajr.zzc(r14, r55, r05);
        int r79 = r05.zza + r118;
    L133:
        if (r118 >= r79) goto L135;
        r118 = zzajr.zzd(r14, r118, r05);
        r134.zza(zzakh.zza(r05.zzb));
        goto L133
    L135:
        if (r118 != r79) goto L138;
    L128:
        r117 = r05;
        r02 = r118;
        r87 = r38;
        r210 = r47;
        r153 = r55;
        r127 = r222;
    L129:
        r78 = r292;
        goto L385
    L138:
        throw zzall.zzj();
    L139:
        if (r93 != 0) goto L147;
        zzalx r135 = (zzalx) r133;
        int r119 = zzajr.zzd(r14, r55, r05);
        r135.zza(zzakh.zza(r05.zzb));
    L141:
        if (r119 >= r38) goto L145;
        int r710 = zzajr.zzc(r14, r119, r05);
        r127 = r222;
        if (r127 != r05.zza) goto L146;
        r119 = zzajr.zzd(r14, r710, r05);
        r135.zza(zzakh.zza(r05.zzb));
        r222 = r127;
    L146:
        r117 = r05;
        r02 = r119;
        r87 = r38;
        r210 = r47;
        r153 = r55;
        goto L129
    L145:
        r127 = r222;
        goto L146
    L147:
        r117 = r05;
        r87 = r38;
        r210 = r47;
        r153 = r55;
        r127 = r222;
    L148:
        r78 = r292;
        goto L384
    L149:
        r55 = r11;
        r47 = r8;
        r127 = r222;
        r318 = 65535;
        if (r93 != 2) goto L158;
        zzali r136 = (zzali) r133;
        r119 = zzajr.zzc(r14, r55, r05);
        int r711 = r05.zza + r119;
    L152:
        if (r119 >= r711) goto L154;
        r119 = zzajr.zzc(r14, r119, r05);
        r136.zzc(zzakh.zza(r05.zza));
        goto L152
    L154:
        if (r119 == r711) goto L146;
        throw zzall.zzj();
    L158:
        if (r93 != 0) goto L164;
        zzali r137 = (zzali) r133;
        r119 = zzajr.zzc(r14, r55, r05);
        r137.zzc(zzakh.zza(r05.zza));
    L160:
        if (r119 >= r38) goto L146;
        int r712 = zzajr.zzc(r14, r119, r05);
        if (r127 != r05.zza) goto L146;
        r119 = zzajr.zzc(r14, r712, r05);
        r137.zzc(zzakh.zza(r05.zza));
        goto L160
    L164:
        r117 = r05;
        r87 = r38;
        r210 = r47;
        r153 = r55;
        goto L148
    L165:
        int r56 = r11;
        r127 = r222;
        if (r93 != 2) goto L168;
        r117 = r05;
        int r172 = zzajr.zza(r14, r56, r133, r05);
        r87 = r38;
        char r713 = 65535;
        int r910 = r8;
        r153 = r56;
        Unsafe r105 = r292;
    L170:
        zzand.zza(r35, r10, r133, r6.zzd(r910), null, r6.zzp);
        r210 = r910;
        r02 = r172;
    L171:
        r78 = r105;
        goto L385
    L168:
        if (r93 != 0) goto L172;
        r117 = r05;
        r105 = r292;
        r87 = r38;
        r713 = 65535;
        r910 = r8;
        r153 = r56;
        r172 = zzajr.zza(r127, r36, r56, r38, r133, r40);
        goto L170
    L172:
        r153 = r56;
        r117 = r05;
        r87 = r38;
        r210 = r8;
        goto L148
    L173:
        r87 = r38;
        r153 = r11;
        int r57 = r8;
        r127 = r222;
        r105 = r292;
        r713 = 65535;
        r117 = r05;
        if (r93 != 2) goto L202;
        r02 = zzajr.zzc(r14, r153, r117);
        int r120 = r117.zza;
        if (r120 < 0) goto L201;
        if (r120 > (r14.length - r02)) goto L199;
        if (r120 != 0) goto L181;
        r133.add(zzajv.zza);
    L183:
        if (r02 >= r87) goto L197;
        int r121 = zzajr.zzc(r14, r02, r117);
        if (r127 != r117.zza) goto L197;
        r02 = zzajr.zzc(r14, r121, r117);
        int r128 = r117.zza;
        if (r128 < 0) goto L196;
        if (r128 > (r14.length - r02)) goto L194;
        if (r128 == 0) goto L191;
        r133.add(zzajv.zza(r14, r02, r128));
        r02 = r02 + r128;
        goto L183
    L191:
        r133.add(zzajv.zza);
        goto L183
    L194:
        throw zzall.zzj();
    L196:
        throw zzall.zzf();
    L197:
        r210 = r57;
        goto L171
    L181:
        r133.add(zzajv.zza(r14, r02, r120));
        r02 = r02 + r120;
        goto L183
    L199:
        throw zzall.zzj();
    L201:
        throw zzall.zzf();
    L202:
        r210 = r57;
        r78 = r105;
        goto L384
    L203:
        r87 = r38;
        r153 = r11;
        r57 = r8;
        r127 = r222;
        r105 = r292;
        r713 = 65535;
        r117 = r05;
        if (r93 != 2) goto L202;
        char r48 = 65535;
        int r319 = r87;
        Unsafe r211 = r105;
        zzaju r129 = r117;
        int r010 = r127;
        int r714 = zzajr.zzb(r6.zze(r57), r127, r36, r153, r38, r133, r40);
    L206:
        r127 = r010;
        r117 = r129;
        r87 = r319;
        r02 = r714;
        r78 = r211;
        r210 = r57;
        goto L385
    L207:
        r129 = r05;
        r319 = r38;
        r153 = r11;
        r57 = r8;
        r010 = r222;
        r211 = r292;
        r48 = 65535;
        if (r93 == 2) goto L210;
    L255:
        r127 = r010;
        r117 = r129;
        r78 = r211;
        r87 = r319;
        r210 = r57;
        goto L384
    L210:
        if ((r77 & 536870912) != 0) goto L229;
        r714 = zzajr.zzc(r14, r153, r129);
        int r88 = r129.zza;
        if (r88 < 0) goto L228;
        if (r88 != 0) goto L215;
        Object r106 = "";
        r133.add(r106);
    L217:
        if (r714 >= r319) goto L206;
        int r89 = zzajr.zzc(r14, r714, r129);
        if (r010 != r129.zza) goto L206;
        r714 = zzajr.zzc(r14, r89, r129);
        int r810 = r129.zza;
        if (r810 < 0) goto L226;
        if (r810 == 0) goto L223;
        r133.add(new String(r14, r714, r810, zzalh.zza));
        r714 = r714 + r810;
        goto L217
    L223:
        r133.add(r106);
        goto L217
    L226:
        throw zzall.zzf();
    L215:
        r106 = "";
        r133.add(new String(r14, r714, r88, zzalh.zza));
        r714 = r714 + r88;
        goto L217
    L228:
        throw zzall.zzf();
    L229:
        r714 = zzajr.zzc(r14, r153, r129);
        int r811 = r129.zza;
        if (r811 < 0) goto L254;
        if (r811 != 0) goto L233;
        r133.add("");
    L237:
        if (r714 >= r319) goto L206;
        int r812 = zzajr.zzc(r14, r714, r129);
        if (r010 != r129.zza) goto L206;
        r714 = zzajr.zzc(r14, r812, r129);
        int r813 = r129.zza;
        if (r813 < 0) goto L250;
        if (r813 == 0) goto L243;
        int r911 = r714 + r813;
        if (zzaoa.zzc(r14, r714, r911) == false) goto L248;
        r133.add(new String(r14, r714, r813, zzalh.zza));
        r714 = r911;
        goto L237
    L248:
        throw zzall.zzd();
    L243:
        r133.add("");
        goto L237
    L250:
        throw zzall.zzf();
    L233:
        int r912 = r714 + r811;
        if (zzaoa.zzc(r14, r714, r912) == false) goto L252;
        r133.add(new String(r14, r714, r811, zzalh.zza));
        r714 = r912;
        goto L237
    L252:
        throw zzall.zzd();
    L254:
        throw zzall.zzf();
    L256:
        r129 = r05;
        r319 = r38;
        r153 = r11;
        r57 = r8;
        r010 = r222;
        r211 = r292;
        r48 = 65535;
        if (r93 != 2) goto L269;
        zzajt r138 = (zzajt) r133;
        r714 = zzajr.zzc(r14, r153, r129);
        int r814 = r129.zza + r714;
    L259:
        if (r714 >= r814) goto L265;
        r714 = zzajr.zzd(r14, r714, r129);
        if (r129.zzb == 0) goto L263;
        boolean r913 = true;
    L264:
        r138.zza(r913);
        goto L259
    L263:
        r913 = false;
        goto L264
    L265:
        if (r714 == r814) goto L206;
        throw zzall.zzj();
    L269:
        if (r93 != 0) goto L255;
        zzajt r139 = (zzajt) r133;
        r714 = zzajr.zzd(r14, r153, r129);
        if (r129.zzb == 0) goto L273;
        boolean r815 = true;
    L274:
        r139.zza(r815);
    L275:
        if (r714 >= r319) goto L206;
        int r816 = zzajr.zzc(r14, r714, r129);
        if (r010 != r129.zza) goto L206;
        r714 = zzajr.zzd(r14, r816, r129);
        if (r129.zzb == 0) goto L281;
        boolean r817 = true;
    L282:
        r139.zza(r817);
        goto L275
    L281:
        r817 = false;
        goto L282
    L273:
        r815 = false;
        goto L274
    L283:
        r129 = r05;
        r319 = r38;
        r153 = r11;
        r57 = r8;
        r010 = r222;
        r211 = r292;
        r48 = 65535;
        if (r93 != 2) goto L297;
        zzali r1310 = (zzali) r133;
        r714 = zzajr.zzc(r14, r153, r129);
        int r818 = r129.zza;
        int r914 = r714 + r818;
        if (r914 > r14.length) goto L295;
        r1310.zzd((r818 / 4) + r1310.size());
    L288:
        if (r714 >= r914) goto L290;
        r1310.zzc(zzajr.zzc(r14, r714));
        r714 = r714 + 4;
        goto L288
    L290:
        if (r714 == r914) goto L206;
        throw zzall.zzj();
    L295:
        throw zzall.zzj();
    L297:
        if (r93 != 5) goto L255;
        zzali r1311 = (zzali) r133;
        r1311.zzc(zzajr.zzc(r14, r153));
        int r1110 = r153 + 4;
    L299:
        if (r1110 >= r319) goto L303;
        int r715 = zzajr.zzc(r14, r1110, r129);
        if (r010 != r129.zza) goto L303;
        r1311.zzc(zzajr.zzc(r14, r715));
        r1110 = r715 + 4;
    L303:
        r127 = r010;
        r78 = r211;
        r87 = r319;
        r210 = r57;
        r02 = r1110;
        r117 = r129;
        goto L385
    L304:
        r129 = r05;
        r319 = r38;
        r153 = r11;
        r57 = r8;
        r010 = r222;
        r211 = r292;
        r48 = 65535;
        if (r93 != 2) goto L318;
        zzalx r1312 = (zzalx) r133;
        r714 = zzajr.zzc(r14, r153, r129);
        int r819 = r129.zza;
        int r915 = r714 + r819;
        if (r915 > r14.length) goto L316;
        r1312.zzc((r819 / 8) + r1312.size());
    L309:
        if (r714 >= r915) goto L311;
        r1312.zza(zzajr.zzd(r14, r714));
        r714 = r714 + 8;
        goto L309
    L311:
        if (r714 == r915) goto L206;
        throw zzall.zzj();
    L316:
        throw zzall.zzj();
    L318:
        if (r93 != 1) goto L255;
        zzalx r1313 = (zzalx) r133;
        r1313.zza(zzajr.zzd(r14, r153));
        r1110 = r153 + 8;
    L320:
        if (r1110 >= r319) goto L303;
        int r716 = zzajr.zzc(r14, r1110, r129);
        if (r010 != r129.zza) goto L303;
        r1313.zza(zzajr.zzd(r14, r716));
        r1110 = r716 + 8;
        goto L320
    L324:
        r129 = r05;
        r319 = r38;
        r153 = r11;
        r57 = r8;
        r010 = r222;
        r211 = r292;
        r48 = 65535;
        if (r93 != 2) goto L327;
        r714 = zzajr.zza(r14, r153, r133, r129);
        goto L206
    L327:
        if (r93 != 0) goto L255;
        r127 = r010;
        r117 = r129;
        r78 = r211;
        r87 = r319;
        r02 = zzajr.zza(r010, r36, r153, r38, r133, r40);
        r210 = r57;
        goto L385
    L329:
        r87 = r38;
        r153 = r11;
        r210 = r8;
        r127 = r222;
        r78 = r292;
        r117 = r05;
        if (r93 != 2) goto L338;
        zzalx r1314 = (zzalx) r133;
        r02 = zzajr.zzc(r14, r153, r117);
        int r130 = r117.zza + r02;
    L332:
        if (r02 >= r130) goto L334;
        r02 = zzajr.zzd(r14, r02, r117);
        r1314.zza(r117.zzb);
        goto L332
    L334:
        if (r02 == r130) goto L385;
        throw zzall.zzj();
    L338:
        if (r93 != 0) goto L384;
        zzalx r1315 = (zzalx) r133;
        r02 = zzajr.zzd(r14, r153, r117);
        r1315.zza(r117.zzb);
    L340:
        if (r02 >= r87) goto L385;
        int r131 = zzajr.zzc(r14, r02, r117);
        if (r127 != r117.zza) goto L385;
        r02 = zzajr.zzd(r14, r131, r117);
        r1315.zza(r117.zzb);
        goto L340
    L344:
        r87 = r38;
        r153 = r11;
        r210 = r8;
        r127 = r222;
        r78 = r292;
        r117 = r05;
        if (r93 != 2) goto L358;
        zzald r1316 = (zzald) r133;
        r02 = zzajr.zzc(r14, r153, r117);
        int r140 = r117.zza;
        int r320 = r02 + r140;
        if (r320 > r14.length) goto L356;
        r1316.zzc((r140 / 4) + r1316.size());
    L349:
        if (r02 >= r320) goto L351;
        r1316.zza(zzajr.zzb(r14, r02));
        r02 = r02 + 4;
        goto L349
    L351:
        if (r02 == r320) goto L385;
        throw zzall.zzj();
    L356:
        throw zzall.zzj();
    L358:
        if (r93 != 5) goto L384;
        zzald r1317 = (zzald) r133;
        r1317.zza(zzajr.zzb(r14, r153));
        r02 = r153 + 4;
    L360:
        if (r02 >= r87) goto L385;
        int r141 = zzajr.zzc(r14, r02, r117);
        if (r127 != r117.zza) goto L385;
        r1317.zza(zzajr.zzb(r14, r141));
        r02 = r141 + 4;
        goto L360
    L364:
        r87 = r38;
        r153 = r11;
        r210 = r8;
        r127 = r222;
        r78 = r292;
        r117 = r05;
        if (r93 != 2) goto L378;
        zzaks r1318 = (zzaks) r133;
        r02 = zzajr.zzc(r14, r153, r117);
        int r142 = r117.zza;
        int r321 = r02 + r142;
        if (r321 > r14.length) goto L376;
        r1318.zzc((r142 / 8) + r1318.size());
    L369:
        if (r02 >= r321) goto L371;
        r1318.zza(zzajr.zza(r14, r02));
        r02 = r02 + 8;
        goto L369
    L371:
        if (r02 == r321) goto L385;
        throw zzall.zzj();
    L376:
        throw zzall.zzj();
    L378:
        if (r93 != 1) goto L384;
        zzaks r1319 = (zzaks) r133;
        r1319.zza(zzajr.zza(r14, r153));
        r02 = r153 + 8;
    L380:
        if (r02 >= r87) goto L385;
        int r143 = zzajr.zzc(r14, r02, r117);
        if (r127 != r117.zza) goto L385;
        r1319.zza(zzajr.zza(r14, r143));
        r02 = r143 + 8;
        goto L380
    L126:
        if (r93 != 3) goto L124;
        r55 = r11;
        r47 = r8;
        r318 = 65535;
        r118 = zzajr.zza(r6.zze(r8), r222, r36, r11, r38, r133, r40);
        goto L128
    L122:
        r292 = r17;
        goto L123
    L107:
        if (r93 != 2) goto L116;
        zzalm r322 = (zzalm) r17.getObject(r15, r04);
        if (r322.zzc() == true) goto L115;
        int r717 = r322.size();
        if (r717 != 0) goto L113;
        int r718 = 10;
    L114:
        r322 = r322.zza(r718);
        r17.putObject(r15, r04, r322);
        goto L115
    L113:
        r718 = r717 << 1;
    L115:
        r52 = r05;
        r02 = zzajr.zzb(r6.zze(r8), r222, r36, r11, r38, r322, r40);
        r8 = r8;
        r7 = r10;
        r9 = r222;
        r122 = r122;
        r13 = r13;
        r42 = r38;
        r22 = r17;
    L46:
        r12 = r182;
        goto L3
    L116:
        r27 = r122;
        r28 = r13;
        r30 = r17;
        r126 = r8;
        r76 = r11;
        r112 = r05;
        goto L433
    L22:
        int r011 = r73[r8 + 2];
        int r262 = 1 << (r011 >>> 20);
        int r012 = r011 & 1048575;
        if (r012 == r13) goto L30;
        if (r13 == 1048575) goto L26;
        r22.putInt(r15, r13, r122);
    L26:
        if (r012 != 1048575) goto L28;
        int r49 = 0;
    L29:
        r28 = r012;
        r27 = r49;
    L31:
        switch(r32) {
            case 0: goto L100;
            case 1: goto L97;
            case 2: goto L94;
            case 3: goto L94;
            case 4: goto L91;
            case 5: goto L87;
            case 6: goto L83;
            case 7: goto L76;
            case 8: goto L63;
            case 9: goto L60;
            case 10: goto L57;
            case 11: goto L91;
            case 12: goto L47;
            case 13: goto L83;
            case 14: goto L87;
            case 15: goto L41;
            case 16: goto L37;
            case 17: goto L34;
            default: goto L32;
        };
    L32:
        Unsafe r1320 = r22;
        int r193 = r10;
        int r1210 = r18;
        r182 = -1;
        zzaju r719 = r40;
    L103:
        r24 = r11;
        r30 = r1320;
        r43 = r193;
        r132 = r39;
        r192 = r8;
        int r323 = r1210;
        r124 = r719;
        r74 = r323;
        goto L512
    L34:
        if (r93 != 3) goto L32;
        Object r013 = r6.zza(r15, r8);
        int r144 = zzajr.zza(r013, r6.zze(r8), r36, r11, r38, (r10 << 3) | 4, r40);
        r6.zza(r15, r8, r013);
        r122 = r27 | r262;
        r02 = r144;
        r8 = r8;
        r7 = r10;
        r9 = r18;
        r13 = r28;
        r12 = -1;
        r42 = r38;
        goto L36
    L41:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 0) goto L103;
        r02 = zzajr.zzc(r14, r11, r719);
        r1320.putInt(r15, r04, zzakh.zza(r719.zza));
    L44:
        int r145 = r27 | r262;
        r42 = r38;
    L45:
        r52 = r719;
        r9 = r1210;
        r22 = r1320;
        r7 = r193;
        r13 = r28;
        r122 = r145;
        goto L46
    L47:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 0) goto L103;
        r02 = zzajr.zzc(r14, r11, r719);
        int r146 = r719.zza;
        zzalj r212 = r6.zzd(r8);
        if ((r16 & Integer.MIN_VALUE) == 0) goto L56;
        if (r212 == null) goto L56;
        if (r212.zza(r146) == true) goto L56;
        zzc(r35).zza(r1210, Long.valueOf(r146));
        r42 = r38;
        r52 = r719;
        r9 = r1210;
        r22 = r1320;
        r12 = -1;
        r7 = r193;
        r122 = r27;
        r13 = r28;
    L56:
        r1320.putInt(r15, r04, r146);
        goto L44
    L57:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 2) goto L103;
        r02 = zzajr.zza(r14, r11, r719);
        r1320.putObject(r15, r04, r719.zzc);
        goto L44
    L60:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 2) goto L103;
        Object r916 = r6.zza(r15, r8);
        r42 = r38;
        r02 = zzajr.zza(r916, r6.zze(r8), r36, r11, r42, r40);
        r6.zza(r15, r8, r916);
        r145 = r27 | r262;
        goto L45
    L63:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 2) goto L103;
        if (zzg(r16) == false) goto L68;
        r02 = zzajr.zzb(r14, r11, r719);
    L73:
        r1320.putObject(r15, r04, r719.zzc);
        goto L44
    L68:
        r02 = zzajr.zzc(r14, r11, r719);
        int r213 = r719.zza;
        if (r213 < 0) goto L75;
        if (r213 != 0) goto L72;
        r719.zzc = "";
        goto L73
    L72:
        r719.zzc = new String(r14, r02, r213, zzalh.zza);
        r02 = r02 + r213;
        goto L73
    L75:
        throw zzall.zzf();
    L76:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 0) goto L103;
        r02 = zzajr.zzd(r14, r11, r719);
        if (r719.zzb == 0) goto L81;
        boolean r147 = true;
    L82:
        zzanz.zzc(r15, r04, r147);
        goto L44
    L81:
        r147 = false;
        goto L82
    L83:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 5) goto L103;
        r1320.putInt(r15, r04, zzajr.zzc(r14, r11));
    L86:
        r02 = r11 + 4;
        goto L44
    L87:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 1) goto L103;
        r1320.putLong(r35, r04, zzajr.zzd(r14, r11));
    L90:
        r02 = r11 + 8;
        goto L44
    L91:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 0) goto L103;
        r02 = zzajr.zzc(r14, r11, r719);
        r1320.putInt(r15, r04, r719.zza);
        goto L44
    L94:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 0) goto L103;
        int r917 = zzajr.zzd(r14, r11, r719);
        r1320.putLong(r35, r04, r719.zzb);
        r42 = r38;
        r52 = r719;
        r22 = r1320;
        r12 = -1;
        r7 = r193;
        r13 = r28;
        r122 = r27 | r262;
        r02 = r917;
        r9 = r1210;
        goto L3
    L97:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 5) goto L103;
        zzanz.zza(r15, r04, zzajr.zzb(r14, r11));
        goto L86
    L100:
        r1320 = r22;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        r719 = r40;
        if (r93 != 1) goto L103;
        zzanz.zza(r15, r04, zzajr.zza(r14, r11));
        goto L90
    L37:
        r719 = r40;
        if (r93 != 0) goto L40;
        int r820 = zzajr.zzd(r14, r11, r719);
        r8 = r8;
        r22.putLong(r35, r04, zzakh.zza(r719.zzb));
        r42 = r38;
        r52 = r719;
        r9 = r18;
        r22 = r22;
        r12 = -1;
        r7 = r10;
        r13 = r28;
        r122 = r27 | r262;
        r02 = r820;
        goto L3
    L40:
        r1320 = r22;
        r8 = r8;
        r193 = r10;
        r1210 = r18;
        r182 = -1;
        goto L103
    L28:
        r49 = r22.getInt(r15, r012);
        goto L29
    L30:
        r27 = r122;
        r28 = r13;
        goto L31
    L19:
        r74 = r03;
        r182 = r12;
        r30 = r22;
        r43 = r10;
        r24 = r11;
        r27 = r122;
        r28 = r13;
        r192 = 0;
        r132 = r39;
        r124 = r52;
        goto L512
    L13:
        if (r10 > r6.zzf) goto L15;
        r72 = r6.zza(r10, r82);
        goto L16
    L17:
        r72 = r6.zza(r10);
        goto L16
    L7:
        r11 = r92;
        goto L8
    L523:
        r102 = r39;
        r30 = r22;
        r83 = r42;
        r75 = r6;
        r113 = 1048575;
        r63 = r02;
        goto L524
    }

    private final int zza(int r22) {
        if (r22 >= this.zze) goto L5;
        return -1;
    L5:
        if (r22 <= this.zzf) goto L7;
        return -1;
    L7:
        return zza(r22, 0);
    }

    private final int zza(int r52, int r6) {
        int r02 = (this.zzc.length / 3) - 1;
    L3:
        if (r6 > r02) goto L10;
        int r12 = (r02 + r6) >>> 1;
        int r22 = r12 * 3;
        int r32 = this.zzc[r22];
        if (r52 == r32) goto L6;
        if (r52 < r32) goto L8;
        r6 = r12 + 1;
        goto L3
    L8:
        r02 = r12 - 1;
        goto L3
    L6:
        return r22;
    L10:
        return -1;
    }

    public static <T> zzamq<T> zza(Class<T> r32, zzamk r33, zzamu r34, zzalw r35, zzanu<?, ?> r36, zzakw<?> r37, zzamf r38) {
        if ((r33 instanceof zzamz) == false) goto L204;
        zzamz r02 = (zzamz) r33;
        String r12 = r02.zzd();
        int r22 = r12.length();
        char r52 = 55296;
        if (r12.charAt(0) < 55296) goto L10;
        int r42 = 1;
    L7:
        int r7 = r42 + 1;
        if (r12.charAt(r42) < 55296) goto L11;
        r42 = r7;
    L11:
        int r43 = r7 + 1;
        int r72 = r12.charAt(r7);
        if (r72 < 55296) goto L18;
        int r73 = r72 & 8191;
        int r9 = 13;
    L14:
        int r10 = r43 + 1;
        char r44 = r12.charAt(r43);
        if (r44 < 55296) goto L17;
        r73 = r73 | ((r44 & 8191) << r9);
        r9 = r9 + 13;
        r43 = r10;
        goto L14
    L17:
        r72 = r73 | (r44 << r9);
        r43 = r10;
    L18:
        if (r72 != 0) goto L20;
        int r92 = 0;
        int r11 = 0;
        int r122 = 0;
        int r13 = 0;
        int r14 = 0;
        int r17 = 0;
        int[] r16 = zza;
        int r74 = 0;
    L77:
        Unsafe r102 = zzb;
        Object[] r15 = r02.zze();
        Class<?> r39 = r02.zza().getClass();
        int[] r8 = new int[r11 * 3];
        Object[] r112 = new Object[r11 << 1];
        int r18 = r17 + r122;
        int r20 = r17;
        int r21 = r18;
        int r123 = 0;
        int r19 = 0;
    L78:
        if (r43 >= r22) goto L203;
        int r222 = r43 + 1;
        int r45 = r12.charAt(r43);
        if (r45 < r52) goto L86;
        int r46 = r45 & 8191;
        int r6 = r222;
        int r223 = 13;
    L82:
        int r24 = r6 + 1;
        char r62 = r12.charAt(r6);
        if (r62 < r52) goto L85;
        r46 = r46 | ((r62 & 8191) << r223);
        r223 = r223 + 13;
        r6 = r24;
        goto L82
    L85:
        r45 = r46 | (r62 << r223);
        int r63 = r24;
    L87:
        int r224 = r63 + 1;
        int r64 = r12.charAt(r63);
        if (r64 < r52) goto L94;
        int r65 = r64 & 8191;
        int r53 = r224;
        int r225 = 13;
    L90:
        int r25 = r53 + 1;
        char r54 = r12.charAt(r53);
        int r26 = r22;
        if (r54 < 55296) goto L93;
        r65 = r65 | ((r54 & 8191) << r225);
        r225 = r225 + 13;
        r53 = r25;
        r22 = r26;
        goto L90
    L93:
        r64 = r65 | (r54 << r225);
        int r23 = r25;
    L95:
        int r55 = r64 & 255;
        int r226 = r14;
        if ((r64 & 1024) == 0) goto L98;
        r16[r19] = r123;
        r19 = r19 + 1;
    L98:
        int r27 = r13;
        if (r55 < 51) goto L133;
        int r142 = r23 + 1;
        int r28 = r12.charAt(r23);
        char r132 = 55296;
        if (r28 < 55296) goto L107;
        int r29 = r28 & 8191;
        int r292 = 13;
    L103:
        int r30 = r142 + 1;
        char r143 = r12.charAt(r142);
        if (r143 < r132) goto L106;
        r29 = r29 | ((r143 & 8191) << r292);
        r292 = r292 + 13;
        r142 = r30;
        r132 = 55296;
        goto L103
    L106:
        r28 = r29 | (r143 << r292);
        r142 = r30;
    L107:
        int r133 = r55 - 51;
        int r293 = r142;
        if (r133 != 9) goto L110;
    L111:
        int r144 = 1;
        int r232 = r92 + 1;
        r112[((r123 / 3) << 1) + 1] = r15[r92];
    L121:
        r92 = r232;
    L123:
        int r210 = r28 << r144;
        Object r134 = r15[r210];
        if ((r134 instanceof Field) == false) goto L126;
        Field r135 = (Field) r134;
    L127:
        int r136 = (int) r102.objectFieldOffset(r135);
        int r211 = r210 + 1;
        Object r145 = r15[r211];
        int r252 = r92;
        if ((r145 instanceof Field) == false) goto L131;
        Field r146 = (Field) r145;
    L132:
        int r93 = (int) r102.objectFieldOffset(r146);
        String r147 = r12;
        int r137 = r136;
        int r242 = r252;
        int r212 = 0;
        zzamz r253 = r02;
        int r294 = r45;
        int r47 = r293;
    L189:
        int r03 = r123 + 1;
        r8[r123] = r294;
        int r110 = r123 + 2;
        Class<?> r282 = r39;
        if ((r64 & 512) == 0) goto L192;
        int r310 = 536870912;
    L193:
        int r295 = r47;
        if ((r64 & 256) == 0) goto L196;
        int r48 = 268435456;
    L197:
        int r311 = r310 | r48;
        if ((r64 & 2048) == 0) goto L200;
        int r49 = Integer.MIN_VALUE;
    L201:
        r8[r03] = ((r311 | r49) | (r55 << 20)) | r137;
        r123 = r123 + 3;
        r8[r110] = (r212 << 20) | r93;
        r12 = r147;
        r14 = r226;
        r92 = r242;
        r02 = r253;
        r22 = r26;
        r13 = r27;
        r39 = r282;
        r43 = r295;
        r52 = 55296;
        goto L78
    L200:
        r49 = 0;
        goto L201
    L196:
        r48 = 0;
        goto L197
    L192:
        r310 = 0;
        goto L193
    L131:
        r146 = zza(r39, (String) r145);
        r15[r211] = r146;
        goto L132
    L126:
        r135 = zza(r39, (String) r134);
        r15[r210] = r135;
        goto L127
    L110:
        if (r133 == 17) goto L111;
        if (r133 == 12) goto L115;
    L119:
        r144 = 1;
        goto L123
    L115:
        if (r02.zzb().equals(zzamy.zza) == false) goto L117;
    L120:
        r144 = 1;
        r232 = r92 + 1;
        r112[((r123 / 3) << 1) + 1] = r15[r92];
        goto L121
    L117:
        if ((r64 & 2048) == 0) goto L119;
    L133:
        int r138 = r92 + 1;
        Field r148 = zza(r39, (String) r15[r92]);
        r294 = r45;
        if (r55 != 9) goto L136;
    L137:
        r253 = r02;
        r112[((r123 / 3) << 1) + 1] = r148.getType();
    L155:
        int r04 = r138;
    L166:
        r137 = (int) r102.objectFieldOffset(r148);
        if ((r64 & 4096) != 0) goto L169;
    L183:
        r242 = r04;
        r147 = r12;
        r93 = 1048575;
        r47 = r23;
        r212 = 0;
    L185:
        if (r55 < 18) goto L189;
        if (r55 > 49) goto L189;
        r16[r21] = r137;
        r21 = r21 + 1;
        goto L189
    L169:
        if (r55 > 17) goto L183;
        r47 = r23 + 1;
        int r213 = r12.charAt(r23);
        if (r213 < 55296) goto L177;
        int r214 = r213 & 8191;
        int r149 = 13;
    L173:
        int r243 = r47 + 1;
        char r410 = r12.charAt(r47);
        if (r410 < 55296) goto L176;
        r214 = r214 | ((r410 & 8191) << r149);
        r149 = r149 + 13;
        r47 = r243;
        goto L173
    L176:
        r213 = r214 | (r410 << r149);
        r47 = r243;
    L177:
        int r244 = (r213 / 32) + (r74 << 1);
        Object r94 = r15[r244];
        if ((r94 instanceof Field) == false) goto L181;
        Field r95 = (Field) r94;
    L180:
        r242 = r04;
        r147 = r12;
        r212 = r213 % 32;
        r93 = (int) r102.objectFieldOffset(r95);
        goto L185
    L181:
        r95 = zza(r39, (String) r94);
        r15[r244] = r95;
        goto L180
    L136:
        if (r55 == 17) goto L137;
        if (r55 != 27) goto L141;
    L142:
        r253 = r02;
        int r96 = r92 + 2;
        r112[((r123 / 3) << 1) + 1] = r15[r138];
    L163:
        r04 = r96;
        goto L166
    L141:
        if (r55 == 49) goto L142;
        if (r55 != 12) goto L146;
    L158:
        r253 = r02;
        if (r02.zzb() != zzamy.zza) goto L161;
    L162:
        r96 = r92 + 2;
        r112[((r123 / 3) << 1) + 1] = r15[r138];
        goto L163
    L161:
        if ((r64 & 2048) == 0) goto L155;
    L146:
        if (r55 == 30) goto L158;
        if (r55 == 44) goto L158;
        if (r55 != 50) goto L157;
        int r411 = r20 + 1;
        r16[r20] = r123;
        int r202 = (r123 / 3) << 1;
        int r254 = r92 + 2;
        r112[r202] = r15[r138];
        if ((r64 & 2048) == 0) goto L156;
        r138 = r92 + 3;
        r112[r202 + 1] = r15[r254];
        r253 = r02;
        r20 = r411;
        goto L155
    L156:
        r20 = r411;
        r253 = r02;
        r04 = r254;
        goto L166
    L157:
        r253 = r02;
        goto L155
    L94:
        r26 = r22;
        r23 = r224;
        goto L95
    L86:
        r63 = r222;
        goto L87
    L203:
        return new zzamq(r8, r112, r13, r14, r02.zza(), false, r16, r17, r18, r34, r35, r36, r37, r38);
    L20:
        int r75 = r43 + 1;
        int r412 = r12.charAt(r43);
        if (r412 < 55296) goto L27;
        int r413 = r412 & 8191;
        int r97 = 13;
    L23:
        int r103 = r75 + 1;
        char r76 = r12.charAt(r75);
        if (r76 < 55296) goto L26;
        r413 = r413 | ((r76 & 8191) << r97);
        r97 = r97 + 13;
        r75 = r103;
        goto L23
    L26:
        r412 = r413 | (r76 << r97);
        r75 = r103;
    L27:
        int r98 = r75 + 1;
        int r77 = r12.charAt(r75);
        if (r77 < 55296) goto L34;
        int r78 = r77 & 8191;
        int r104 = 13;
    L30:
        int r113 = r98 + 1;
        char r99 = r12.charAt(r98);
        if (r99 < 55296) goto L33;
        r78 = r78 | ((r99 & 8191) << r104);
        r104 = r104 + 13;
        r98 = r113;
        goto L30
    L33:
        r77 = r78 | (r99 << r104);
        r98 = r113;
    L34:
        int r105 = r98 + 1;
        int r910 = r12.charAt(r98);
        if (r910 < 55296) goto L41;
        int r911 = r910 & 8191;
        int r114 = 13;
    L37:
        int r124 = r105 + 1;
        char r106 = r12.charAt(r105);
        if (r106 < 55296) goto L40;
        r911 = r911 | ((r106 & 8191) << r114);
        r114 = r114 + 13;
        r105 = r124;
        goto L37
    L40:
        r910 = r911 | (r106 << r114);
        r105 = r124;
    L41:
        int r115 = r105 + 1;
        int r107 = r12.charAt(r105);
        if (r107 < 55296) goto L48;
        int r108 = r107 & 8191;
        int r125 = 13;
    L44:
        int r139 = r115 + 1;
        char r116 = r12.charAt(r115);
        if (r116 < 55296) goto L47;
        r108 = r108 | ((r116 & 8191) << r125);
        r125 = r125 + 13;
        r115 = r139;
        goto L44
    L47:
        r107 = r108 | (r116 << r125);
        r115 = r139;
    L48:
        int r126 = r115 + 1;
        r11 = r12.charAt(r115);
        if (r11 < 55296) goto L55;
        int r117 = r11 & 8191;
        int r1310 = 13;
    L51:
        int r1410 = r126 + 1;
        char r127 = r12.charAt(r126);
        if (r127 < 55296) goto L54;
        r117 = r117 | ((r127 & 8191) << r1310);
        r1310 = r1310 + 13;
        r126 = r1410;
        goto L51
    L54:
        r11 = r117 | (r127 << r1310);
        r126 = r1410;
    L55:
        int r1311 = r126 + 1;
        r122 = r12.charAt(r126);
        if (r122 < 55296) goto L62;
        int r128 = r122 & 8191;
        int r1411 = 13;
    L58:
        int r152 = r1311 + 1;
        char r1312 = r12.charAt(r1311);
        if (r1312 < 55296) goto L61;
        r128 = r128 | ((r1312 & 8191) << r1411);
        r1411 = r1411 + 13;
        r1311 = r152;
        goto L58
    L61:
        r122 = r128 | (r1312 << r1411);
        r1311 = r152;
    L62:
        int r1412 = r1311 + 1;
        int r1313 = r12.charAt(r1311);
        if (r1313 < 55296) goto L69;
        int r1314 = r1313 & 8191;
        int r153 = 13;
    L65:
        int r162 = r1412 + 1;
        char r1413 = r12.charAt(r1412);
        if (r1413 < 55296) goto L68;
        r1314 = r1314 | ((r1413 & 8191) << r153);
        r153 = r153 + 13;
        r1412 = r162;
        goto L65
    L68:
        r1313 = r1314 | (r1413 << r153);
        r1412 = r162;
    L69:
        int r154 = r1412 + 1;
        int r1414 = r12.charAt(r1412);
        if (r1414 < 55296) goto L76;
        int r1415 = r1414 & 8191;
        int r163 = 13;
    L72:
        int r172 = r154 + 1;
        char r155 = r12.charAt(r154);
        if (r155 < 55296) goto L75;
        r1415 = r1415 | ((r155 & 8191) << r163);
        r163 = r163 + 13;
        r154 = r172;
        goto L72
    L75:
        r1414 = r1415 | (r155 << r163);
        r154 = r172;
    L76:
        int[] r1315 = new int[(r1414 + r122) + r1313];
        int r164 = (r412 << 1) + r77;
        r74 = r412;
        r17 = r1414;
        r43 = r154;
        r14 = r107;
        r13 = r910;
        r92 = r164;
        r16 = r1315;
        goto L77
    L10:
        r7 = 1;
        goto L11
    L204:
        zzano r05 = (zzano) r33;
        throw new NoSuchMethodError();
    }

    private final <UT, UB> UB zza(Object r10, int r11, UB r12, zzanu<UT, UB> r13, Object r14) {
        int r32 = this.zzc[r11];
        Object r102 = zzanz.zze(r10, zzc(r11) & 1048575);
        if (r102 != null) goto L5;
        return r12;
    L5:
        zzalj r52 = zzd(r11);
        if (r52 != null) goto L9;
        return r12;
    L9:
        return (UB) zza(r11, r32, this.zzr.zze(r102), r52, r12, r13, r14);
    }

    private final <K, V, UT, UB> UB zza(int r52, int r6, Map<K, V> r7, zzalj r8, UB r9, zzanu<UT, UB> r10, Object r11) {
        zzamd<?, ?> r53 = this.zzr.zza(zzf(r52));
        Iterator<Map.Entry<K, V>> r72 = r7.entrySet().iterator();
    L4:
        if (r72.hasNext() == false) goto L15;
        Map.Entry<K, V> r02 = r72.next();
        if (r8.zza(((Integer) r02.getValue()).intValue()) == true) goto L4;
        if (r9 != null) goto L9;
        r9 = r10.zzc(r11);
    L9:
        zzake r12 = zzajv.zzc(zzame.zza(r53, r02.getKey(), r02.getValue()));
        zzakn r22 = r12.zzb();
        zzame.zza(r22, r53, r02.getKey(), r02.getValue());     // Catch: IOException -> L12
        UB r92 = r9;
        r10.zza(r92, r6, r12.zza());
        r72.remove();
    L12:
        e = move-exception;
        throw new RuntimeException(e);
    L15:
        return r9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T r42, int r52) {
        zzanb r02 = zze(r52);
        long r12 = zzc(r52) & 1048575;
        if (zzc(r42, r52) == false) goto L5;
        Object r43 = zzb.getObject(r42, r12);
        if (zzg(r43) == false) goto L9;
        return r43;
    L9:
        Object r53 = r02.zza();
        if (r43 == null) goto L12;
        r02.zza(r53, r43);
    L12:
        return r53;
    L5:
        return r02.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T r42, int r52, int r6) {
        zzanb r02 = zze(r6);
        if (zzc(r42, r52, r6) == false) goto L5;
        Object r43 = zzb.getObject(r42, zzc(r6) & 1048575);
        if (zzg(r43) == false) goto L9;
        return r43;
    L9:
        Object r53 = r02.zza();
        if (r43 == null) goto L12;
        r02.zza(r53, r43);
    L12:
        return r53;
    L5:
        return r02.zza();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> r6, String r7) {
        return r6.getDeclaredField(r7);
    L4:
        e = move-exception;
        Field[] r12 = r6.getDeclaredFields();
        int r22 = r12.length;
        int r32 = 0;
    L6:
        if (r32 >= r22) goto L12;
        Field r42 = r12[r32];
        if (r7.equals(r42.getName()) == true) goto L9;
        r32 = r32 + 1;
        goto L6
    L9:
        return r42;
    L12:
        throw new RuntimeException("Field " + r7 + " for " + r6.getName() + " not found. Known fields are " + Arrays.toString(r12), e);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T r7, T r8) {
        zzf(r7);
        r8.getClass();
        int r02 = 0;
    L4:
        if (r02 >= this.zzc.length) goto L69;
        int r12 = zzc(r02);
        long r22 = 1048575 & r12;
        int r42 = this.zzc[r02];
        switch(((r12 & 267386880) >>> 20)) {
            case 0: goto L66;
            case 1: goto L63;
            case 2: goto L60;
            case 3: goto L57;
            case 4: goto L54;
            case 5: goto L51;
            case 6: goto L48;
            case 7: goto L45;
            case 8: goto L42;
            case 9: goto L40;
            case 10: goto L38;
            case 11: goto L35;
            case 12: goto L32;
            case 13: goto L29;
            case 14: goto L26;
            case 15: goto L23;
            case 16: goto L20;
            case 17: goto L18;
            case 18: goto L17;
            case 19: goto L17;
            case 20: goto L17;
            case 21: goto L17;
            case 22: goto L17;
            case 23: goto L17;
            case 24: goto L17;
            case 25: goto L17;
            case 26: goto L17;
            case 27: goto L17;
            case 28: goto L17;
            case 29: goto L17;
            case 30: goto L17;
            case 31: goto L17;
            case 32: goto L17;
            case 33: goto L17;
            case 34: goto L17;
            case 35: goto L17;
            case 36: goto L17;
            case 37: goto L17;
            case 38: goto L17;
            case 39: goto L17;
            case 40: goto L17;
            case 41: goto L17;
            case 42: goto L17;
            case 43: goto L17;
            case 44: goto L17;
            case 45: goto L17;
            case 46: goto L17;
            case 47: goto L17;
            case 48: goto L17;
            case 49: goto L17;
            case 50: goto L16;
            case 51: goto L14;
            case 52: goto L14;
            case 53: goto L14;
            case 54: goto L14;
            case 55: goto L14;
            case 56: goto L14;
            case 57: goto L14;
            case 58: goto L14;
            case 59: goto L14;
            case 60: goto L12;
            case 61: goto L10;
            case 62: goto L10;
            case 63: goto L10;
            case 64: goto L10;
            case 65: goto L10;
            case 66: goto L10;
            case 67: goto L10;
            case 68: goto L8;
            default: goto L68;
        };
    L8:
        zzb(r7, r8, r02);
        goto L68
    L12:
        zzb(r7, r8, r02);
        goto L68
    L16:
        zzand.zza(this.zzr, r7, r8, r22);
        goto L68
    L17:
        this.zzo.zza(r7, r8, r22);
        goto L68
    L18:
        zza(r7, r8, r02);
        goto L68
    L40:
        zza(r7, r8, r02);
        goto L68
    L10:
        if (zzc(r8, r42, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zze(r8, r22));
        zzb(r7, r42, r02);
        goto L68
    L14:
        if (zzc(r8, r42, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zze(r8, r22));
        zzb(r7, r42, r02);
        goto L68
    L20:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzd(r8, r22));
        zzb(r7, r02);
        goto L68
    L23:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzc(r8, r22));
        zzb(r7, r02);
        goto L68
    L26:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzd(r8, r22));
        zzb(r7, r02);
        goto L68
    L29:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzc(r8, r22));
        zzb(r7, r02);
        goto L68
    L32:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzc(r8, r22));
        zzb(r7, r02);
        goto L68
    L35:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzc(r8, r22));
        zzb(r7, r02);
        goto L68
    L38:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zze(r8, r22));
        zzb(r7, r02);
        goto L68
    L42:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zze(r8, r22));
        zzb(r7, r02);
        goto L68
    L45:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zzc(r7, r22, zzanz.zzh(r8, r22));
        zzb(r7, r02);
        goto L68
    L48:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzc(r8, r22));
        zzb(r7, r02);
        goto L68
    L51:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzd(r8, r22));
        zzb(r7, r02);
        goto L68
    L54:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzc(r8, r22));
        zzb(r7, r02);
        goto L68
    L57:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzd(r8, r22));
        zzb(r7, r02);
        goto L68
    L60:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzd(r8, r22));
        zzb(r7, r02);
        goto L68
    L63:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zzb(r8, r22));
        zzb(r7, r02);
        goto L68
    L66:
        if (zzc(r8, r02) == false) goto L68;
        zzanz.zza(r7, r22, zzanz.zza(r8, r22));
        zzb(r7, r02);
    L68:
        r02 = r02 + 3;
        goto L4
    L69:
        zzand.zza(this.zzp, r7, r8);
        if (this.zzh == false) goto L117;
        zzand.zza(this.zzq, r7, r8);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.firebase-auth-api.zzanc] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T r18, zzanc r19, zzaku r20) {
        T r15 = r18;
        zzaku r6 = r20;
        r20.getClass();
        zzf(r18);
        zzanu r14 = this.zzp;
        zzakw<?> r52 = this.zzq;
        Object r42 = null;
        zzakx r8 = null;
    L194:
        int r22 = r19.zzc();     // Catch: Throwable -> L178
        int r12 = zza(r22);     // Catch: Throwable -> L178
        if (r12 < 0) goto L7;
        zzanu r11 = r14;
        T r10 = r15;
        int r32 = zzc(r12);     // Catch: Throwable -> L109
        switch(((267386880 & r32) >>> 20)) {
            case 0: goto L163;
            case 1: goto L162;
            case 2: goto L161;
            case 3: goto L160;
            case 4: goto L159;
            case 5: goto L158;
            case 6: goto L157;
            case 7: goto L156;
            case 8: goto L155;
            case 9: goto L154;
            case 10: goto L153;
            case 11: goto L152;
            case 12: goto L145;
            case 13: goto L144;
            case 14: goto L143;
            case 15: goto L142;
            case 16: goto L141;
            case 17: goto L140;
            case 18: goto L139;
            case 19: goto L138;
            case 20: goto L137;
            case 21: goto L136;
            case 22: goto L135;
            case 23: goto L134;
            case 24: goto L133;
            case 25: goto L132;
            case 26: goto L128;
            case 27: goto L127;
            case 28: goto L126;
            case 29: goto L125;
            case 30: goto L124;
            case 31: goto L123;
            case 32: goto L122;
            case 33: goto L121;
            case 34: goto L120;
            case 35: goto L119;
            case 36: goto L118;
            case 37: goto L117;
            case 38: goto L116;
            case 39: goto L115;
            case 40: goto L114;
            case 41: goto L113;
            case 42: goto L112;
            case 43: goto L111;
            case 44: goto L103;
            case 45: goto L101;
            case 46: goto L100;
            case 47: goto L99;
            case 48: goto L98;
            case 49: goto L97;
            case 50: goto L90;
            case 51: goto L89;
            case 52: goto L88;
            case 53: goto L87;
            case 54: goto L86;
            case 55: goto L85;
            case 56: goto L84;
            case 57: goto L83;
            case 58: goto L82;
            case 59: goto L81;
            case 60: goto L80;
            case 61: goto L79;
            case 62: goto L78;
            case 63: goto L71;
            case 64: goto L70;
            case 65: goto L69;
            case 66: goto L68;
            case 67: goto L67;
            case 68: goto L65;
            default: goto L48;
        };
    L48:
        if (r42 == null) goto L196;
    L188:
        if (r11.zza(r42, r19, 0) == false) goto L56;
    L63:
        r15 = r10;
        r14 = r11;
        goto L194
    L56:
        int r02 = this.zzl;
    L58:
        if (r02 >= this.zzm) goto L60;
        r42 = zza(r18, this.zzk[r02], r42, r11, r18);
        r02 = r02 + 1;
        goto L58
    L60:
        if (r42 == null) goto L291;
        r11.zzb(r10, r42);
        return;
    L291:
        return;
    L64:
        zzakw<?> r122 = r52;
        zzaku r152 = r6;
    L166:
        r11.zza(r19);     // Catch: Throwable -> L51
        if (r42 != null) goto L170;
        r42 = r11.zzc(r10);     // Catch: Throwable -> L51
    L170:
        if (r11.zza(r42, r19, 0) == false) goto L171;
    L106:
        r14 = r11;
        r52 = r122;
        r6 = r152;
        r15 = r10;
        goto L194
    L171:
        int r03 = this.zzl;
    L173:
        if (r03 >= this.zzm) goto L175;
        r42 = zza(r18, this.zzk[r03], r42, r11, r18);
        r03 = r03 + 1;
        goto L173
    L175:
        if (r42 == null) goto L292;
        r11.zzb(r10, r42);
        return;
    L292:
        return;
    L196:
        r42 = r11.zzc(r10);     // Catch: Throwable -> L51 zzalo -> L53
        goto L188
    L51:
        th = th;
    L180:
        int r82 = this.zzl;
    L182:
        if (r82 >= this.zzm) goto L184;
        r42 = zza(r18, this.zzk[r82], r42, r11, r18);
        r82 = r82 + 1;
        goto L182
    L184:
        if (r42 == null) goto L186;
        r11.zzb(r10, r42);
    L186:
        throw th;
    L53:
        Object r142 = r42;
        r122 = r52;
        r152 = r6;
    L165:
        r42 = r142;
        goto L166
    L145:
        Object r143 = r42;
        r122 = r52;
        r152 = r6;
        int r43 = r19.zze();     // Catch: Throwable -> L107 zzalo -> L187
        zzalj r53 = zzd(r12);     // Catch: Throwable -> L107 zzalo -> L187
        if (r53 == null) goto L151;
        if (r53.zza(r43) == true) goto L151;
        r42 = zzand.zza(r10, r22, r43, r143, r11);     // Catch: Throwable -> L107 zzalo -> L187
    L151:
        zzanz.zza(r10, r32 & 1048575, r43);     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
    L164:
        r52 = r122;
        r42 = r143;
        r6 = r152;
        goto L63
    L103:
        List r33 = this.zzo.zza(r10, r32 & 1048575);     // Catch: zzalo -> L53 Throwable -> L109
        r19.zzd(r33);     // Catch: zzalo -> L53 Throwable -> L109
        r142 = r42;
        r122 = r52;
        r152 = r6;
        r42 = zzand.zza(r18, r22, r33, zzd(r12), r142, r11);     // Catch: Throwable -> L107 zzalo -> L187
    L107:
        th = th;
        r42 = r142;
        goto L180
    L124:
        r122 = r52;
        r152 = r6;
        List r34 = this.zzo.zza(r10, r32 & 1048575);     // Catch: Throwable -> L107 zzalo -> L187
        r19.zzd(r34);     // Catch: Throwable -> L107 zzalo -> L187
        r42 = zzand.zza(r18, r22, r34, zzd(r12), r42, r11);     // Catch: Throwable -> L107 zzalo -> L187
        goto L106
    L65:
        zzamm r35 = (zzamm) zza(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        r19.zza(r35, zze(r12), r6);     // Catch: Throwable -> L51 zzalo -> L53
        zza(r10, r22, r12, r35);     // Catch: Throwable -> L51 zzalo -> L53
    L66:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        goto L164
    L67:
        zzanz.zza(r10, r32 & 1048575, Long.valueOf(r19.zzn()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L68:
        zzanz.zza(r10, r32 & 1048575, Integer.valueOf(r19.zzi()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L69:
        zzanz.zza(r10, r32 & 1048575, Long.valueOf(r19.zzm()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L70:
        zzanz.zza(r10, r32 & 1048575, Integer.valueOf(r19.zzh()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L71:
        int r123 = r19.zze();     // Catch: Throwable -> L51 zzalo -> L53
        zzalj r144 = zzd(r12);     // Catch: Throwable -> L51 zzalo -> L53
        if (r144 != null) goto L74;
    L77:
        zzanz.zza(r10, r32 & 1048575, Integer.valueOf(r123));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L74:
        if (r144.zza(r123) == true) goto L77;
        r42 = zzand.zza(r10, r22, r123, r42, r11);     // Catch: Throwable -> L51 zzalo -> L53
        goto L63
    L78:
        zzanz.zza(r10, r32 & 1048575, Integer.valueOf(r19.zzj()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L79:
        zzanz.zza(r10, r32 & 1048575, r19.zzp());     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L80:
        zzamm r36 = (zzamm) zza(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        r19.zzb(r36, zze(r12), r6);     // Catch: Throwable -> L51 zzalo -> L53
        zza(r10, r22, r12, r36);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L81:
        zza(r10, r32, r19);     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L82:
        zzanz.zza(r10, r32 & 1048575, Boolean.valueOf(r19.zzs()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L83:
        zzanz.zza(r10, r32 & 1048575, Integer.valueOf(r19.zzf()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L84:
        zzanz.zza(r10, r32 & 1048575, Long.valueOf(r19.zzk()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L85:
        zzanz.zza(r10, r32 & 1048575, Integer.valueOf(r19.zzg()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L86:
        zzanz.zza(r10, r32 & 1048575, Long.valueOf(r19.zzo()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L87:
        zzanz.zza(r10, r32 & 1048575, Long.valueOf(r19.zzl()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L88:
        zzanz.zza(r10, r32 & 1048575, Float.valueOf(r19.zzb()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L89:
        zzanz.zza(r10, r32 & 1048575, Double.valueOf(r19.zza()));     // Catch: Throwable -> L51 zzalo -> L53
        zzb(r10, r22, r12);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L90:
        Object r23 = zzf(r12);     // Catch: Throwable -> L51 zzalo -> L53
        long r124 = zzc(r12) & 1048575;     // Catch: Throwable -> L51 zzalo -> L53
        Object r13 = zzanz.zze(r10, r124);     // Catch: Throwable -> L51 zzalo -> L53
        if (r13 != null) goto L94;
        r13 = this.zzr.zzb(r23);     // Catch: Throwable -> L51 zzalo -> L53
        zzanz.zza(r10, r124, r13);     // Catch: Throwable -> L51 zzalo -> L53
    L96:
        r19.zza(this.zzr.zze(r13), this.zzr.zza(r23), r6);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L94:
        if (this.zzr.zzf(r13) == false) goto L96;
        Object r37 = this.zzr.zzb(r23);     // Catch: Throwable -> L51 zzalo -> L53
        this.zzr.zza(r37, r13);     // Catch: Throwable -> L51 zzalo -> L53
        zzanz.zza(r10, r124, r37);     // Catch: Throwable -> L51 zzalo -> L53
        r13 = r37;
        goto L96
    L97:
        r19.zza(this.zzo.zza(r10, r32 & 1048575), zze(r12), r6);     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L98:
        r19.zzm(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L99:
        r19.zzl(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L100:
        r19.zzk(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L101:
        r19.zzj(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L51 zzalo -> L53
        goto L66
    L111:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzp(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L112:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zza(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L113:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zze(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L114:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzf(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L115:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzh(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L116:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzq(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L117:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzi(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L118:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzg(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L119:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzc(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L120:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzm(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L121:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzl(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L122:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzk(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L123:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzj(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L125:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzp(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L126:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzb(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L127:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzb(this.zzo.zza(r10, r32 & 1048575), zze(r12), r152);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L128:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        if (zzg(r32) == false) goto L131;
        r19.zzo(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L131:
        r19.zzn(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L132:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zza(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L133:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zze(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L134:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzf(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L135:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzh(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L136:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzq(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L137:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzi(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L138:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzg(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L139:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        r19.zzc(this.zzo.zza(r10, r32 & 1048575));     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L140:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzamm r24 = (zzamm) zza(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        r19.zza(r24, zze(r12), r152);     // Catch: Throwable -> L107 zzalo -> L187
        zza(r10, r12, r24);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L141:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzn());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L142:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzi());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L143:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzm());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L144:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzh());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L152:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzj());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L153:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzp());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L154:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzamm r25 = (zzamm) zza(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        r19.zzb(r25, zze(r12), r152);     // Catch: Throwable -> L107 zzalo -> L187
        zza(r10, r12, r25);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L155:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zza(r10, r32, r19);     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L156:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zzc(r10, r32 & 1048575, r19.zzs());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L157:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzf());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L158:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzk());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L159:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzg());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L160:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzo());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L161:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzl());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L162:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zzb());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
        goto L164
    L163:
        r143 = r42;
        r122 = r52;
        r152 = r6;
        zzanz.zza(r10, r32 & 1048575, r19.zza());     // Catch: Throwable -> L107 zzalo -> L187
        zzb(r10, r12);     // Catch: Throwable -> L107 zzalo -> L187
    L109:
        th = th;
        goto L180
    L7:
        if (r22 == Integer.MAX_VALUE) goto L8;
        if (this.zzh == true) goto L18;
        Object r112 = null;
    L19:
        if (r112 == null) goto L31;
        if (r8 != null) goto L25;
        zzakx r16 = r52.zzb(r15);     // Catch: Throwable -> L23
    L26:
        zzanu r38 = r14;
        T r26 = r15;
        r42 = r52.zza(r18, r19, r112, r20, r16, r42, r38);     // Catch: Throwable -> L29
        r8 = r16;
    L28:
        r15 = r26;
        r14 = r38;
    L29:
        th = th;
        r10 = r26;
        r11 = r38;
        goto L180
    L25:
        r16 = r8;
        goto L26
    L31:
        r38 = r14;
        r26 = r15;
        r38.zza(r19);     // Catch: Throwable -> L29
        if (r42 != null) goto L35;
        r42 = r38.zzc(r26);     // Catch: Throwable -> L29
    L35:
        if (r38.zza(r42, r19, 0) == true) goto L28;
        int r04 = this.zzl;
    L38:
        if (r04 >= this.zzm) goto L40;
        zzanu r113 = r38;
        r42 = zza(r18, this.zzk[r04], r42, r113, r18);
        r04 = r04 + 1;
        r26 = r26;
        r38 = r113;
        goto L38
    L40:
        Object r102 = r26;
        zzanu r114 = r38;
        if (r42 == null) goto L290;
        r114.zzb(r102, r42);
        return;
    L290:
        return;
    L18:
        r112 = r52.zza(r6, this.zzg, r22);     // Catch: Throwable -> L23
    L23:
        th = th;
        r11 = r14;
        r10 = r15;
        goto L180
    L8:
        int r05 = this.zzl;
    L10:
        if (r05 >= this.zzm) goto L12;
        r42 = zza(r18, this.zzk[r05], r42, r14, r18);
        r05 = r05 + 1;
        goto L10
    L12:
        if (r42 == null) goto L289;
        r14.zzb(r15, r42);
        return;
    L289:
        return;
    L178:
        th = th;
        r11 = r14;
        r10 = r15;
        goto L180
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T r8, byte[] r9, int r10, int r11, zzaju r12) {
        zza(r8, r9, r10, r11, 0, r12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T r6, T r7, int r8) {
        if (zzc(r7, r8) == true) goto L5;
        return;
    L5:
        long r02 = zzc(r8) & 1048575;
        Unsafe r22 = zzb;
        Object r32 = r22.getObject(r7, r02);
        if (r32 == null) goto L21;
        zzanb r72 = zze(r8);
        if (zzc(r6, r8) == false) goto L10;
        Object r82 = r22.getObject(r6, r02);
        if (zzg(r82) == true) goto L18;
        Object r42 = r72.zza();
        r72.zza(r42, r82);
        r22.putObject(r6, r02, r42);
        r82 = r42;
    L18:
        r72.zza(r82, r32);
        return;
    L10:
        if (zzg(r32) == true) goto L12;
        r22.putObject(r6, r02, r32);
    L13:
        zzb(r6, r8);
        return;
    L12:
        Object r43 = r72.zza();
        r72.zza(r43, r32);
        r22.putObject(r6, r02, r43);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.zzc[r8] + " is present but null: " + String.valueOf(r7));
    }

    private final void zza(Object r32, int r42, zzanc r52) {
        if (zzg(r42) == false) goto L7;
        zzanz.zza(r32, r42 & 1048575, r52.zzr());
        return;
    L7:
        if (this.zzi == false) goto L10;
        zzanz.zza(r32, r42 & 1048575, r52.zzq());
        return;
    L10:
        zzanz.zza(r32, r42 & 1048575, r52.zzp());
    }

    private final void zza(T r42, int r52, Object r6) {
        zzb.putObject(r42, zzc(r52) & 1048575, r6);
        zzb(r42, r52);
    }

    private final void zza(T r42, int r52, int r6, Object r7) {
        zzb.putObject(r42, zzc(r6) & 1048575, r7);
        zzb(r42, r52, r6);
    }

    private final <K, V> void zza(zzaol r22, int r32, Object r42, int r52) {
        if (r42 == null) goto L5;
        r22.zza(r32, this.zzr.zza(zzf(r52)), this.zzr.zzd(r42));
        return;
    }

    private static void zza(int r12, Object r22, zzaol r32) {
        if ((r22 instanceof String) == false) goto L6;
        r32.zza(r12, (String) r22);
        return;
    L6:
        r32.zza(r12, (zzajv) r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T r24, zzaol r25) {
        zzaol r8 = r25;
        int r9 = 267386880;
        int r13 = 1048575;
        if (r25.zza() != 2) goto L172;
        zza(this.zzp, r24, r8);
        if (this.zzh == false) goto L9;
        zzakx<T> r02 = this.zzq.zza(r24);
        if (r02.zza.isEmpty() == true) goto L9;
        Iterator r03 = r02.zzc();
        Map.Entry<?, ?> r12 = (Map.Entry) r03.next();
    L10:
        int r22 = this.zzc.length - 3;
    L11:
        if (r22 < 0) goto L165;
        int r32 = zzc(r22);
        int r42 = this.zzc[r22];
    L13:
        if (r12 == null) goto L21;
        if (this.zzq.zza(r12) <= r42) goto L21;
        this.zzq.zza(r8, r12);
        if (r03.hasNext() == true) goto L18;
        r12 = null;
        goto L13
    L18:
        r12 = (Map.Entry) r03.next();
    L21:
        switch(((r32 & 267386880) >>> 20)) {
            case 0: goto L162;
            case 1: goto L159;
            case 2: goto L156;
            case 3: goto L153;
            case 4: goto L150;
            case 5: goto L147;
            case 6: goto L144;
            case 7: goto L141;
            case 8: goto L138;
            case 9: goto L135;
            case 10: goto L132;
            case 11: goto L129;
            case 12: goto L126;
            case 13: goto L123;
            case 14: goto L120;
            case 15: goto L117;
            case 16: goto L114;
            case 17: goto L111;
            case 18: goto L109;
            case 19: goto L108;
            case 20: goto L107;
            case 21: goto L106;
            case 22: goto L105;
            case 23: goto L104;
            case 24: goto L103;
            case 25: goto L102;
            case 26: goto L101;
            case 27: goto L100;
            case 28: goto L99;
            case 29: goto L98;
            case 30: goto L97;
            case 31: goto L96;
            case 32: goto L95;
            case 33: goto L94;
            case 34: goto L93;
            case 35: goto L92;
            case 36: goto L91;
            case 37: goto L90;
            case 38: goto L89;
            case 39: goto L88;
            case 40: goto L87;
            case 41: goto L86;
            case 42: goto L85;
            case 43: goto L84;
            case 44: goto L83;
            case 45: goto L82;
            case 46: goto L81;
            case 47: goto L80;
            case 48: goto L79;
            case 49: goto L78;
            case 50: goto L77;
            case 51: goto L75;
            case 52: goto L72;
            case 53: goto L69;
            case 54: goto L66;
            case 55: goto L63;
            case 56: goto L60;
            case 57: goto L57;
            case 58: goto L54;
            case 59: goto L51;
            case 60: goto L48;
            case 61: goto L45;
            case 62: goto L42;
            case 63: goto L39;
            case 64: goto L36;
            case 65: goto L33;
            case 66: goto L30;
            case 67: goto L27;
            case 68: goto L24;
            default: goto L164;
        };
    L77:
        zza(r8, r42, zzanz.zze(r24, r32 & 1048575), r22);
        goto L164
    L78:
        zzand.zza(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, zze(r22));
        goto L164
    L79:
        zzand.zzl(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L80:
        zzand.zzk(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L81:
        zzand.zzj(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L82:
        zzand.zzi(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L83:
        zzand.zzc(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L84:
        zzand.zzm(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L85:
        zzand.zza(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L86:
        zzand.zzd(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L87:
        zzand.zze(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L88:
        zzand.zzg(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L89:
        zzand.zzn(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L90:
        zzand.zzh(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L91:
        zzand.zzf(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L92:
        zzand.zzb(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, true);
        goto L164
    L93:
        zzand.zzl(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L94:
        zzand.zzk(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L95:
        zzand.zzj(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L96:
        zzand.zzi(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L97:
        zzand.zzc(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L98:
        zzand.zzm(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L99:
        zzand.zza(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8);
        goto L164
    L100:
        zzand.zzb(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, zze(r22));
        goto L164
    L101:
        zzand.zzb(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8);
        goto L164
    L102:
        zzand.zza(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L103:
        zzand.zzd(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L104:
        zzand.zze(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L105:
        zzand.zzg(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L106:
        zzand.zzn(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L107:
        zzand.zzh(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L108:
        zzand.zzf(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L109:
        zzand.zzb(this.zzc[r22], (List) zzanz.zze(r24, r32 & 1048575), r8, false);
        goto L164
    L24:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zza(r42, zzanz.zze(r24, r32 & 1048575), zze(r22));
        goto L164
    L27:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zzd(r42, zzd(r24, r32 & 1048575));
        goto L164
    L30:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zze(r42, zzc(r24, r32 & 1048575));
        goto L164
    L33:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zzc(r42, zzd(r24, r32 & 1048575));
        goto L164
    L36:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zzd(r42, zzc(r24, r32 & 1048575));
        goto L164
    L39:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zza(r42, zzc(r24, r32 & 1048575));
        goto L164
    L42:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zzf(r42, zzc(r24, r32 & 1048575));
        goto L164
    L45:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zza(r42, (zzajv) zzanz.zze(r24, r32 & 1048575));
        goto L164
    L48:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zzb(r42, zzanz.zze(r24, r32 & 1048575), zze(r22));
        goto L164
    L51:
        if (zzc(r24, r42, r22) == false) goto L164;
        zza(r42, zzanz.zze(r24, r32 & 1048575), r8);
        goto L164
    L54:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zza(r42, zze(r24, r32 & 1048575));
        goto L164
    L57:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zzb(r42, zzc(r24, r32 & 1048575));
        goto L164
    L60:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zza(r42, zzd(r24, r32 & 1048575));
        goto L164
    L63:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zzc(r42, zzc(r24, r32 & 1048575));
        goto L164
    L66:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zze(r42, zzd(r24, r32 & 1048575));
        goto L164
    L69:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zzb(r42, zzd(r24, r32 & 1048575));
        goto L164
    L72:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zza(r42, zzb(r24, r32 & 1048575));
        goto L164
    L75:
        if (zzc(r24, r42, r22) == false) goto L164;
        r8.zza(r42, zza(r24, r32 & 1048575));
        goto L164
    L111:
        if (zzc(r24, r22) == false) goto L164;
        r8.zza(r42, zzanz.zze(r24, r32 & 1048575), zze(r22));
        goto L164
    L114:
        if (zzc(r24, r22) == false) goto L164;
        r8.zzd(r42, zzanz.zzd(r24, r32 & 1048575));
        goto L164
    L117:
        if (zzc(r24, r22) == false) goto L164;
        r8.zze(r42, zzanz.zzc(r24, r32 & 1048575));
        goto L164
    L120:
        if (zzc(r24, r22) == false) goto L164;
        r8.zzc(r42, zzanz.zzd(r24, r32 & 1048575));
        goto L164
    L123:
        if (zzc(r24, r22) == false) goto L164;
        r8.zzd(r42, zzanz.zzc(r24, r32 & 1048575));
        goto L164
    L126:
        if (zzc(r24, r22) == false) goto L164;
        r8.zza(r42, zzanz.zzc(r24, r32 & 1048575));
        goto L164
    L129:
        if (zzc(r24, r22) == false) goto L164;
        r8.zzf(r42, zzanz.zzc(r24, r32 & 1048575));
        goto L164
    L132:
        if (zzc(r24, r22) == false) goto L164;
        r8.zza(r42, (zzajv) zzanz.zze(r24, r32 & 1048575));
        goto L164
    L135:
        if (zzc(r24, r22) == false) goto L164;
        r8.zzb(r42, zzanz.zze(r24, r32 & 1048575), zze(r22));
        goto L164
    L138:
        if (zzc(r24, r22) == false) goto L164;
        zza(r42, zzanz.zze(r24, r32 & 1048575), r8);
        goto L164
    L141:
        if (zzc(r24, r22) == false) goto L164;
        r8.zza(r42, zzanz.zzh(r24, r32 & 1048575));
        goto L164
    L144:
        if (zzc(r24, r22) == false) goto L164;
        r8.zzb(r42, zzanz.zzc(r24, r32 & 1048575));
        goto L164
    L147:
        if (zzc(r24, r22) == false) goto L164;
        r8.zza(r42, zzanz.zzd(r24, r32 & 1048575));
        goto L164
    L150:
        if (zzc(r24, r22) == false) goto L164;
        r8.zzc(r42, zzanz.zzc(r24, r32 & 1048575));
        goto L164
    L153:
        if (zzc(r24, r22) == false) goto L164;
        r8.zze(r42, zzanz.zzd(r24, r32 & 1048575));
        goto L164
    L156:
        if (zzc(r24, r22) == false) goto L164;
        r8.zzb(r42, zzanz.zzd(r24, r32 & 1048575));
        goto L164
    L159:
        if (zzc(r24, r22) == false) goto L164;
        r8.zza(r42, zzanz.zzb(r24, r32 & 1048575));
        goto L164
    L162:
        if (zzc(r24, r22) == false) goto L164;
        r8.zza(r42, zzanz.zza(r24, r32 & 1048575));
    L164:
        r22 = r22 - 3;
    L165:
        if (r12 == null) goto L170;
        this.zzq.zza(r8, r12);
        if (r03.hasNext() == true) goto L168;
        r12 = null;
        goto L165
    L168:
        r12 = (Map.Entry) r03.next();
        goto L165
    L170:
        return;
    L9:
        r03 = null;
        r12 = null;
        goto L10
    L172:
        if (this.zzh == false) goto L176;
        zzakx<T> r04 = this.zzq.zza(r24);
        if (r04.zza.isEmpty() == true) goto L176;
        Iterator r05 = r04.zzd();
        Map.Entry<?, ?> r14 = (Map.Entry) r05.next();
        Iterator r142 = r05;
    L177:
        int r15 = this.zzc.length;
        Unsafe r52 = zzb;
        int r23 = 0;
        int r43 = 0;
        int r06 = 1048575;
    L178:
        if (r43 >= r15) goto L346;
        int r33 = zzc(r43);
        int[] r10 = this.zzc;
        int r122 = r10[r43];
        int r92 = (r33 & r9) >>> 20;
        if (r92 > 17) goto L189;
        int r102 = r10[r43 + 2];
        int r11 = r102 & r13;
        if (r11 == r06) goto L187;
        if (r11 != r13) goto L185;
        Iterator r19 = r142;
        r23 = 0;
    L186:
        r06 = r11;
    L188:
        Map.Entry<?, ?> r112 = r14;
        int r132 = r23;
        int r143 = 1 << (r102 >>> 20);
        int r103 = r06;
    L190:
        if (r112 == null) goto L197;
        if (this.zzq.zza(r112) > r122) goto L197;
        this.zzq.zza(r8, r112);
        if (r19.hasNext() == true) goto L195;
        r112 = null;
        goto L190
    L195:
        r112 = (Map.Entry) r19.next();
    L197:
        long r26 = r33 & 1048575;
        switch(r92) {
            case 0: goto L342;
            case 1: goto L339;
            case 2: goto L336;
            case 3: goto L333;
            case 4: goto L330;
            case 5: goto L327;
            case 6: goto L324;
            case 7: goto L321;
            case 8: goto L318;
            case 9: goto L315;
            case 10: goto L312;
            case 11: goto L309;
            case 12: goto L306;
            case 13: goto L303;
            case 14: goto L300;
            case 15: goto L297;
            case 16: goto L294;
            case 17: goto L289;
            case 18: goto L288;
            case 19: goto L287;
            case 20: goto L286;
            case 21: goto L285;
            case 22: goto L284;
            case 23: goto L283;
            case 24: goto L282;
            case 25: goto L281;
            case 26: goto L280;
            case 27: goto L279;
            case 28: goto L278;
            case 29: goto L277;
            case 30: goto L276;
            case 31: goto L275;
            case 32: goto L274;
            case 33: goto L273;
            case 34: goto L271;
            case 35: goto L270;
            case 36: goto L269;
            case 37: goto L268;
            case 38: goto L267;
            case 39: goto L266;
            case 40: goto L265;
            case 41: goto L264;
            case 42: goto L263;
            case 43: goto L262;
            case 44: goto L261;
            case 45: goto L260;
            case 46: goto L259;
            case 47: goto L258;
            case 48: goto L257;
            case 49: goto L256;
            case 50: goto L255;
            case 51: goto L253;
            case 52: goto L250;
            case 53: goto L247;
            case 54: goto L244;
            case 55: goto L241;
            case 56: goto L238;
            case 57: goto L235;
            case 58: goto L232;
            case 59: goto L229;
            case 60: goto L226;
            case 61: goto L223;
            case 62: goto L220;
            case 63: goto L217;
            case 64: goto L214;
            case 65: goto L211;
            case 66: goto L208;
            case 67: goto L205;
            case 68: goto L202;
            default: goto L199;
        };
    L199:
        int r222 = r103;
        Map.Entry<?, ?> r20 = r112;
        int r21 = r15;
        boolean r16 = false;
    L200:
        int r113 = r43;
        Unsafe r152 = r52;
    L345:
        r43 = r113 + 3;
        r23 = r132;
        r52 = r152;
        r13 = 1048575;
        r142 = r19;
        r14 = r20;
        r15 = r21;
        r06 = r222;
        r9 = 267386880;
        goto L178
    L255:
        zza(r8, r122, r52.getObject(r24, r26), r43);
        goto L199
    L256:
        zzand.zza(this.zzc[r43], (List) r52.getObject(r24, r26), r8, zze(r43));
        goto L199
    L257:
        zzand.zzl(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L258:
        zzand.zzk(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L259:
        zzand.zzj(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L260:
        zzand.zzi(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L261:
        zzand.zzc(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L262:
        zzand.zzm(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L263:
        zzand.zza(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L264:
        zzand.zzd(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L265:
        zzand.zze(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L266:
        zzand.zzg(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L267:
        zzand.zzn(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L268:
        zzand.zzh(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L269:
        zzand.zzf(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L270:
        zzand.zzb(this.zzc[r43], (List) r52.getObject(r24, r26), r8, true);
        goto L199
    L271:
        boolean r123 = false;
        zzand.zzl(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
    L272:
        r222 = r103;
        r20 = r112;
        r16 = r123;
        r21 = r15;
        goto L200
    L273:
        r123 = false;
        zzand.zzk(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L274:
        r123 = false;
        zzand.zzj(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L275:
        r123 = false;
        zzand.zzi(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L276:
        r123 = false;
        zzand.zzc(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L277:
        r123 = false;
        zzand.zzm(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L278:
        zzand.zza(this.zzc[r43], (List) r52.getObject(r24, r26), r8);
        goto L199
    L279:
        zzand.zzb(this.zzc[r43], (List) r52.getObject(r24, r26), r8, zze(r43));
        goto L199
    L280:
        zzand.zzb(this.zzc[r43], (List) r52.getObject(r24, r26), r8);
        goto L199
    L281:
        r123 = false;
        zzand.zza(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L282:
        r123 = false;
        zzand.zzd(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L283:
        r123 = false;
        zzand.zze(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L284:
        r123 = false;
        zzand.zzg(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L285:
        r123 = false;
        zzand.zzn(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L286:
        r123 = false;
        zzand.zzh(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L287:
        r123 = false;
        zzand.zzf(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L288:
        r123 = false;
        zzand.zzb(this.zzc[r43], (List) r52.getObject(r24, r26), r8, false);
        goto L272
    L289:
        r16 = false;
        r20 = r112;
        r113 = r43;
        r21 = r15;
        r152 = r52;
        if (zza(r24, r43, r103, r132, r143) == false) goto L293;
        r8 = r25;
        r8.zza(r122, r152.getObject(r24, r26), zze(r113));
    L292:
        r222 = r103;
        goto L345
    L293:
        r8 = r25;
        goto L292
    L294:
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        r222 = r103;
        if (zza(r24, r113, r103, r132, r143) == false) goto L345;
        r8.zzd(r122, r152.getLong(r24, r26));
        goto L345
    L297:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zze(r122, r152.getInt(r24, r26));
        goto L345
    L300:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zzc(r122, r152.getLong(r24, r26));
        goto L345
    L303:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zzd(r122, r152.getInt(r24, r26));
        goto L345
    L306:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zza(r122, r152.getInt(r24, r26));
        goto L345
    L309:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zzf(r122, r152.getInt(r24, r26));
        goto L345
    L312:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zza(r122, (zzajv) r152.getObject(r24, r26));
        goto L345
    L315:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zzb(r122, r152.getObject(r24, r26), zze(r113));
        goto L345
    L318:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        zza(r122, r152.getObject(r24, r26), r8);
        goto L345
    L321:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zza(r122, zzanz.zzh(r24, r26));
        goto L345
    L324:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zzb(r122, r152.getInt(r24, r26));
        goto L345
    L327:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zza(r122, r152.getLong(r24, r26));
        goto L345
    L330:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zzc(r122, r152.getInt(r24, r26));
        goto L345
    L333:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zze(r122, r152.getLong(r24, r26));
        goto L345
    L336:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zzb(r122, r152.getLong(r24, r26));
        goto L345
    L339:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zza(r122, zzanz.zzb(r24, r26));
        goto L345
    L342:
        r222 = r103;
        r20 = r112;
        r21 = r15;
        r16 = false;
        r113 = r43;
        r152 = r52;
        if (zza(r24, r113, r222, r132, r143) == false) goto L345;
        r8.zza(r122, zzanz.zza(r24, r26));
        goto L345
    L202:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zza(r122, r52.getObject(r24, r26), zze(r43));
        goto L199
    L205:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zzd(r122, zzd(r24, r26));
        goto L199
    L208:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zze(r122, zzc(r24, r26));
        goto L199
    L211:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zzc(r122, zzd(r24, r26));
        goto L199
    L214:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zzd(r122, zzc(r24, r26));
        goto L199
    L217:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zza(r122, zzc(r24, r26));
        goto L199
    L220:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zzf(r122, zzc(r24, r26));
        goto L199
    L223:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zza(r122, (zzajv) r52.getObject(r24, r26));
        goto L199
    L226:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zzb(r122, r52.getObject(r24, r26), zze(r43));
        goto L199
    L229:
        if (zzc(r24, r122, r43) == false) goto L199;
        zza(r122, r52.getObject(r24, r26), r8);
        goto L199
    L232:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zza(r122, zze(r24, r26));
        goto L199
    L235:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zzb(r122, zzc(r24, r26));
        goto L199
    L238:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zza(r122, zzd(r24, r26));
        goto L199
    L241:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zzc(r122, zzc(r24, r26));
        goto L199
    L244:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zze(r122, zzd(r24, r26));
        goto L199
    L247:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zzb(r122, zzd(r24, r26));
        goto L199
    L250:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zza(r122, zzb(r24, r26));
        goto L199
    L253:
        if (zzc(r24, r122, r43) == false) goto L199;
        r8.zza(r122, zza(r24, r26));
        goto L199
    L185:
        r19 = r142;
        r23 = r52.getInt(r24, r11);
        goto L186
    L187:
        r19 = r142;
        goto L188
    L189:
        r19 = r142;
        r103 = r06;
        r112 = r14;
        r132 = r23;
        r143 = 0;
        goto L190
    L346:
        Iterator r192 = r142;
    L347:
        if (r14 == null) goto L352;
        this.zzq.zza(r8, r14);
        if (r192.hasNext() == true) goto L350;
        r14 = null;
        goto L347
    L350:
        r14 = (Map.Entry) r192.next();
        goto L347
    L352:
        zza(this.zzp, r24, r8);
        return;
    L176:
        r14 = null;
        r142 = null;
        goto L177
    }

    private static <UT, UB> void zza(zzanu<UT, UB> r02, T r12, zzaol r22) {
        r02.zzb(r02.zzd(r12), r22);
    }

    private final boolean zza(T r22, int r32, int r42, int r52, int r6) {
        if (r42 != 1048575) goto L7;
        return zzc(r22, r32);
    L7:
        if ((r52 & r6) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object r22, int r32, zzanb r42) {
        return r42.zze(zzanz.zze(r22, r32 & 1048575));
    }
}
