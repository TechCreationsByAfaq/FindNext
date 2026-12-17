package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzfz<T> implements zzgh<T> {
    private static final int[] zza = null;
    private static final Unsafe zzb = null;
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfw zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzfk zzl;
    private final zzgy zzm;
    private final zzel zzn;
    private final zzgb zzo;
    private final zzfr zzp;

    static {
        zza = new int[0];
        zzb = zzhi.zzg();
    }

    private zzfz(int[] r32, Object[] r42, int r52, int r6, zzfw r7, boolean r8, boolean r9, int[] r10, int r11, int r12, zzgb r13, zzfk r14, zzgy r15, zzel r16, zzfr r17, byte[] r18) {
        this.zzc = r32;
        this.zzd = r42;
        this.zze = r52;
        this.zzf = r6;
        this.zzh = r8;
        this.zzi = r10;
        this.zzj = r11;
        this.zzk = r12;
        this.zzo = r13;
        this.zzl = r14;
        this.zzm = r15;
        this.zzn = r16;
        this.zzg = r7;
        this.zzp = r17;
    }

    private static Field zzA(Class r52, String r6) {
        return r52.getDeclaredField(r6);
    L4:
        Field[] r02 = r52.getDeclaredFields();
        int r12 = r02.length;
        int r22 = 0;
    L5:
        if (r22 >= r12) goto L11;
        Field r32 = r02[r22];
        if (r6.equals(r32.getName()) == true) goto L8;
        r22 = r22 + 1;
        goto L5
    L8:
        return r32;
    L11:
        throw new RuntimeException("Field " + r6 + " for " + r52.getName() + " not found. Known fields are " + Arrays.toString(r02));
    }

    private final void zzB(Object r42, Object r52, int r6) {
        long r02 = zzv(r6) & 1048575;
        if (zzG(r52, r6) == true) goto L5;
        return;
    L5:
        Object r22 = zzhi.zzf(r42, r02);
        Object r53 = zzhi.zzf(r52, r02);
        if (r22 == null) goto L11;
        if (r53 == null) goto L11;
        zzhi.zzp(r42, r02, zzez.zzg(r22, r53));
        zzD(r42, r6);
        return;
    L11:
        if (r53 == null) goto L14;
        zzhi.zzp(r42, r02, r53);
        zzD(r42, r6);
        return;
    }

    private final void zzC(Object r52, Object r6, int r7) {
        int r02 = zzv(r7);
        int r12 = this.zzc[r7];
        long r22 = r02 & 1048575;
        if (zzJ(r6, r12, r7) == true) goto L6;
        return;
    L6:
        if (zzJ(r52, r12, r7) == false) goto L8;
        Object r03 = zzhi.zzf(r52, r22);
    L9:
        Object r62 = zzhi.zzf(r6, r22);
        if (r03 == null) goto L15;
        if (r62 == null) goto L15;
        zzhi.zzp(r52, r22, zzez.zzg(r03, r62));
        zzE(r52, r12, r7);
        return;
    L15:
        if (r62 == null) goto L18;
        zzhi.zzp(r52, r22, r62);
        zzE(r52, r12, r7);
        return;
    L18:
        return;
    L8:
        r03 = null;
        goto L9
    }

    private final void zzD(Object r52, int r6) {
        int r62 = zzs(r6);
        long r02 = 1048575 & r62;
        if (r02 != 1048575) goto L5;
        return;
    L5:
        zzhi.zzn(r52, r02, (1 << (r62 >>> 20)) | zzhi.zzc(r52, r02));
    }

    private final void zzE(Object r32, int r42, int r52) {
        zzhi.zzn(r32, zzs(r52) & 1048575, r42);
    }

    private final boolean zzF(Object r12, Object r22, int r32) {
        if (zzG(r12, r32) != zzG(r22, r32)) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzG(Object r8, int r9) {
        int r02 = zzs(r9);
        long r22 = r02 & 1048575;
        if (r22 != 1048575) goto L89;
        int r92 = zzv(r9);
        long r03 = r92 & 1048575;
        switch(zzu(r92)) {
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
        Object r82 = zzhi.zzf(r8, r03);
        if ((r82 instanceof String) == false) goto L51;
        if (((String) r82).isEmpty() == true) goto L49;
        return true;
    L49:
        return false;
    L51:
        if ((r82 instanceof zzee) == false) goto L57;
        if (zzee.zzb.equals(r82) == true) goto L55;
        return true;
    L55:
        return false;
    L57:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (zzhi.zzf(r8, r03) == null) goto L11;
        return true;
    L11:
        return false;
    L13:
        if (zzhi.zzd(r8, r03) == 0) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (zzhi.zzc(r8, r03) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (zzhi.zzd(r8, r03) == 0) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (zzhi.zzc(r8, r03) == 0) goto L27;
        return true;
    L27:
        return false;
    L29:
        if (zzhi.zzc(r8, r03) == 0) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (zzhi.zzc(r8, r03) == 0) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (zzee.zzb.equals(zzhi.zzf(r8, r03)) == true) goto L39;
        return true;
    L39:
        return false;
    L41:
        if (zzhi.zzf(r8, r03) == null) goto L43;
        return true;
    L43:
        return false;
    L59:
        return zzhi.zzt(r8, r03);
    L61:
        if (zzhi.zzc(r8, r03) == 0) goto L63;
        return true;
    L63:
        return false;
    L65:
        if (zzhi.zzd(r8, r03) == 0) goto L67;
        return true;
    L67:
        return false;
    L69:
        if (zzhi.zzc(r8, r03) == 0) goto L71;
        return true;
    L71:
        return false;
    L73:
        if (zzhi.zzd(r8, r03) == 0) goto L75;
        return true;
    L75:
        return false;
    L77:
        if (zzhi.zzd(r8, r03) == 0) goto L79;
        return true;
    L79:
        return false;
    L81:
        if (Float.floatToRawIntBits(zzhi.zzb(r8, r03)) == 0) goto L83;
        return true;
    L83:
        return false;
    L85:
        if (Double.doubleToRawLongBits(zzhi.zza(r8, r03)) == 0) goto L87;
        return true;
    L87:
        return false;
    L89:
        if ((zzhi.zzc(r8, r22) & (1 << (r02 >>> 20))) == 0) goto L91;
        return true;
    L91:
        return false;
    }

    private final boolean zzH(Object r22, int r32, int r42, int r52, int r6) {
        if (r42 != 1048575) goto L7;
        return zzG(r22, r32);
    L7:
        if ((r52 & r6) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean zzI(Object r22, int r32, zzgh r42) {
        return r42.zzi(zzhi.zzf(r22, r32 & 1048575));
    }

    private final boolean zzJ(Object r32, int r42, int r52) {
        if (zzhi.zzc(r32, zzs(r52) & 1048575) != r42) goto L6;
        return true;
    L6:
        return false;
    }

    public static zzgz zzc(Object r22) {
        zzeu r23 = (zzeu) r22;
        zzgz r02 = r23.zzc;
        if (r02 != zzgz.zza()) goto L6;
        zzgz r03 = zzgz.zzc();
        r23.zzc = r03;
        return r03;
    L6:
        return r02;
    }

    public static zzfz zzj(Class r6, zzft r7, zzgb r8, zzfk r9, zzgy r10, zzel r11, zzfr r12) {
        if ((r7 instanceof zzgg) == true) goto L5;
        zzgv r72 = (zzgv) r7;
        throw null;
    L5:
        return zzk((zzgg) r7, r8, r9, r10, r11, r12);
    }

    public static zzfz zzk(zzgg r34, zzgb r35, zzfk r36, zzgy r37, zzel r38, zzfr r39) {
        if (r34.zzc() != 2) goto L5;
        boolean r10 = true;
    L6:
        String r02 = r34.zzd();
        int r12 = r02.length();
        char r52 = 55296;
        if (r02.charAt(0) < 55296) goto L12;
        int r42 = 1;
    L9:
        int r6 = r42 + 1;
        if (r02.charAt(r42) < 55296) goto L13;
        r42 = r6;
    L13:
        int r43 = r6 + 1;
        int r62 = r02.charAt(r6);
        if (r62 < 55296) goto L20;
        int r63 = r62 & 8191;
        int r8 = 13;
    L16:
        int r9 = r43 + 1;
        char r44 = r02.charAt(r43);
        if (r44 < 55296) goto L19;
        r63 = r63 | ((r44 & 8191) << r8);
        r8 = r8 + 13;
        r43 = r9;
        goto L16
    L19:
        r62 = r63 | (r44 << r8);
        r43 = r9;
    L20:
        if (r62 != 0) goto L22;
        int r82 = 0;
        int r92 = 0;
        int r11 = 0;
        int r122 = 0;
        int r14 = 0;
        int r16 = 0;
        int[] r13 = zza;
        int r64 = 0;
    L79:
        Unsafe r15 = zzb;
        Object[] r17 = r34.zze();
        Class<?> r22 = r34.zza().getClass();
        int[] r7 = new int[r11 * 3];
        Object[] r112 = new Object[r11 + r11];
        int r21 = r14 + r92;
        int r222 = r14;
        int r23 = r21;
        int r93 = 0;
        int r20 = 0;
    L80:
        if (r43 >= r12) goto L195;
        int r24 = r43 + 1;
        int r45 = r02.charAt(r43);
        if (r45 < r52) goto L88;
        int r46 = r45 & 8191;
        int r32 = r24;
        int r242 = 13;
    L84:
        int r26 = r32 + 1;
        char r33 = r02.charAt(r32);
        if (r33 < r52) goto L87;
        r46 = r46 | ((r33 & 8191) << r242);
        r242 = r242 + 13;
        r32 = r26;
        goto L84
    L87:
        r45 = r46 | (r33 << r242);
        int r310 = r26;
    L89:
        int r243 = r310 + 1;
        int r311 = r02.charAt(r310);
        if (r311 < r52) goto L96;
        int r312 = r311 & 8191;
        int r53 = r243;
        int r244 = 13;
    L92:
        int r27 = r53 + 1;
        char r54 = r02.charAt(r53);
        int r28 = r12;
        if (r54 < 55296) goto L95;
        r312 = r312 | ((r54 & 8191) << r244);
        r244 = r244 + 13;
        r53 = r27;
        r12 = r28;
        goto L92
    L95:
        r311 = r312 | (r54 << r244);
        int r18 = r27;
    L97:
        int r55 = r311 & 255;
        int r245 = r14;
        if ((r311 & 1024) == 0) goto L101;
        r13[r20] = r93;
        r20 = r20 + 1;
    L101:
        if (r55 < 51) goto L132;
        int r142 = r18 + 1;
        int r19 = r02.charAt(r18);
        if (r19 < 55296) goto L109;
        int r110 = r19 & 8191;
        int r143 = r142;
        int r272 = 13;
    L105:
        int r31 = r143 + 1;
        char r144 = r02.charAt(r143);
        int r322 = r122;
        if (r144 < 55296) goto L108;
        r110 = r110 | ((r144 & 8191) << r272);
        r272 = r272 + 13;
        r143 = r31;
        r122 = r322;
        goto L105
    L108:
        r19 = r110 | (r144 << r272);
        int r145 = r31;
    L110:
        int r123 = r55 - 51;
        int r273 = r145;
        if (r123 != 9) goto L113;
    L120:
        int r124 = r93 / 3;
        int r146 = r16 + 1;
        r112[(r124 + r124) + 1] = r17[r16];
    L119:
        r16 = r146;
    L121:
        int r111 = r19 + r19;
        Object r125 = r17[r111];
        if ((r125 instanceof Field) == false) goto L125;
        Field r126 = (Field) r125;
    L124:
        int[] r313 = r7;
        int r147 = r82;
        int r72 = (int) r15.objectFieldOffset(r126);
        int r113 = r111 + 1;
        Object r83 = r17[r113];
        if ((r83 instanceof Field) == false) goto L130;
        Field r84 = (Field) r83;
    L131:
        Object[] r29 = r112;
        int r30 = r16;
        int r262 = r273;
        int r162 = (int) r15.objectFieldOffset(r84);
        int r73 = r72;
        int r114 = 0;
    L186:
        int r85 = r93 + 1;
        r313[r93] = r45;
        int r47 = r93 + 2;
        if ((r311 & 512) == 0) goto L189;
        int r115 = 536870912;
    L191:
        if ((r311 & 256) == 0) goto L193;
        int r314 = 268435456;
    L194:
        r313[r85] = ((r314 | r115) | (r55 << 20)) | r73;
        r93 = r93 + 3;
        r313[r47] = (r114 << 20) | r162;
        r82 = r147;
        r14 = r245;
        r43 = r262;
        r12 = r28;
        r112 = r29;
        r16 = r30;
        r7 = r313;
        r122 = r322;
        r52 = 55296;
        goto L80
    L193:
        r314 = 0;
        goto L194
    L189:
        r115 = 0;
        goto L191
    L130:
        r84 = zzA(r22, (String) r83);
        r17[r113] = r84;
        goto L131
    L125:
        r126 = zzA(r22, (String) r125);
        r17[r111] = r126;
        goto L124
    L113:
        if (r123 == 17) goto L120;
        if (r123 != 12) goto L121;
        if (r10 == true) goto L121;
        int r127 = r93 / 3;
        r146 = r16 + 1;
        r112[(r127 + r127) + 1] = r17[r16];
        goto L119
    L109:
        r322 = r122;
        r145 = r142;
        goto L110
    L132:
        r313 = r7;
        r147 = r82;
        r322 = r122;
        int r74 = r16 + 1;
        Field r86 = zzA(r22, (String) r17[r16]);
        if (r55 == 9) goto L161;
        if (r55 == 17) goto L161;
        if (r55 == 27) goto L160;
        if (r55 == 49) goto L160;
        if (r55 != 12) goto L145;
    L157:
        if (r10 == true) goto L155;
        int r128 = r93 / 3;
        int r163 = r16 + 2;
        r112[(r128 + r128) + 1] = r17[r74];
    L159:
        int r129 = r163;
    L162:
        r73 = (int) r15.objectFieldOffset(r86);
        r162 = 1048575;
        r29 = r112;
        if ((r311 & 4096) == 4096) goto L165;
    L180:
        r30 = r129;
        r262 = r18;
        r114 = 0;
    L182:
        if (r55 < 18) goto L186;
        if (r55 > 49) goto L186;
        r13[r23] = r73;
        r23 = r23 + 1;
        goto L186
    L165:
        if (r55 > 17) goto L180;
        int r87 = r18 + 1;
        int r116 = r02.charAt(r18);
        if (r116 < 55296) goto L173;
        int r117 = r116 & 8191;
        int r164 = 13;
    L169:
        r262 = r87 + 1;
        char r88 = r02.charAt(r87);
        if (r88 < 55296) goto L172;
        r117 = r117 | ((r88 & 8191) << r164);
        r164 = r164 + 13;
        r87 = r262;
        goto L169
    L172:
        r116 = r117 | (r88 << r164);
    L174:
        int r165 = (r116 / 32) + (r64 + r64);
        Object r89 = r17[r165];
        if ((r89 instanceof Field) == false) goto L178;
        Field r810 = (Field) r89;
    L177:
        r30 = r129;
        r114 = r116 % 32;
        r162 = (int) r15.objectFieldOffset(r810);
        goto L182
    L178:
        r810 = zzA(r22, (String) r89);
        r17[r165] = r810;
        goto L177
    L173:
        r262 = r87;
    L155:
        r129 = r74;
        goto L162
    L145:
        if (r55 == 30) goto L157;
        if (r55 == 44) goto L157;
        if (r55 != 50) goto L155;
        int r1210 = r222 + 1;
        r13[r222] = r93;
        int r223 = r93 / 3;
        int r224 = r223 + r223;
        int r292 = r16 + 2;
        r112[r224] = r17[r74];
        if ((r311 & 2048) == 0) goto L156;
        r74 = r16 + 3;
        r112[r224 + 1] = r17[r292];
        r222 = r1210;
        goto L155
    L156:
        r222 = r1210;
        r129 = r292;
    L160:
        int r1211 = r93 / 3;
        r163 = r16 + 2;
        r112[(r1211 + r1211) + 1] = r17[r74];
    L161:
        int r1212 = r93 / 3;
        r112[(r1212 + r1212) + 1] = r86.getType();
        goto L155
    L96:
        r28 = r12;
        r18 = r243;
        goto L97
    L88:
        r310 = r24;
        goto L89
    L195:
        int r246 = r14;
        return new zzfz(r7, r112, r82, r122, r34.zza(), r10, false, r13, r246, r21, r35, r36, r37, r38, r39, null);
    L22:
        int r65 = r43 + 1;
        int r48 = r02.charAt(r43);
        if (r48 < 55296) goto L29;
        int r49 = r48 & 8191;
        int r811 = 13;
    L25:
        int r94 = r65 + 1;
        char r66 = r02.charAt(r65);
        if (r66 < 55296) goto L28;
        r49 = r49 | ((r66 & 8191) << r811);
        r811 = r811 + 13;
        r65 = r94;
        goto L25
    L28:
        r48 = r49 | (r66 << r811);
        r65 = r94;
    L29:
        int r812 = r65 + 1;
        int r67 = r02.charAt(r65);
        if (r67 < 55296) goto L36;
        int r68 = r67 & 8191;
        int r95 = 13;
    L32:
        int r118 = r812 + 1;
        char r813 = r02.charAt(r812);
        if (r813 < 55296) goto L35;
        r68 = r68 | ((r813 & 8191) << r95);
        r95 = r95 + 13;
        r812 = r118;
        goto L32
    L35:
        r67 = r68 | (r813 << r95);
        r812 = r118;
    L36:
        int r96 = r812 + 1;
        r82 = r02.charAt(r812);
        if (r82 < 55296) goto L43;
        int r814 = r82 & 8191;
        int r119 = 13;
    L39:
        int r1213 = r96 + 1;
        char r97 = r02.charAt(r96);
        if (r97 < 55296) goto L42;
        r814 = r814 | ((r97 & 8191) << r119);
        r119 = r119 + 13;
        r96 = r1213;
        goto L39
    L42:
        r82 = r814 | (r97 << r119);
        r96 = r1213;
    L43:
        int r1110 = r96 + 1;
        int r98 = r02.charAt(r96);
        if (r98 < 55296) goto L50;
        int r99 = r98 & 8191;
        int r1214 = 13;
    L46:
        int r132 = r1110 + 1;
        char r1111 = r02.charAt(r1110);
        if (r1111 < 55296) goto L49;
        r99 = r99 | ((r1111 & 8191) << r1214);
        r1214 = r1214 + 13;
        r1110 = r132;
        goto L46
    L49:
        r98 = r99 | (r1111 << r1214);
        r1110 = r132;
    L50:
        int r1215 = r1110 + 1;
        r11 = r02.charAt(r1110);
        if (r11 < 55296) goto L57;
        int r1112 = r11 & 8191;
        int r133 = 13;
    L53:
        int r148 = r1215 + 1;
        char r1216 = r02.charAt(r1215);
        if (r1216 < 55296) goto L56;
        r1112 = r1112 | ((r1216 & 8191) << r133);
        r133 = r133 + 13;
        r1215 = r148;
        goto L53
    L56:
        r11 = r1112 | (r1216 << r133);
        r1215 = r148;
    L57:
        int r134 = r1215 + 1;
        int r1217 = r02.charAt(r1215);
        if (r1217 < 55296) goto L64;
        int r1218 = r1217 & 8191;
        int r149 = 13;
    L60:
        int r152 = r134 + 1;
        char r135 = r02.charAt(r134);
        if (r135 < 55296) goto L63;
        r1218 = r1218 | ((r135 & 8191) << r149);
        r149 = r149 + 13;
        r134 = r152;
        goto L60
    L63:
        r1217 = r1218 | (r135 << r149);
        r134 = r152;
    L64:
        int r1410 = r134 + 1;
        int r136 = r02.charAt(r134);
        if (r136 < 55296) goto L71;
        int r137 = r136 & 8191;
        int r153 = 13;
    L67:
        int r166 = r1410 + 1;
        char r1411 = r02.charAt(r1410);
        if (r1411 < 55296) goto L70;
        r137 = r137 | ((r1411 & 8191) << r153);
        r153 = r153 + 13;
        r1410 = r166;
        goto L67
    L70:
        r136 = r137 | (r1411 << r153);
        r1410 = r166;
    L71:
        int r154 = r1410 + 1;
        r14 = r02.charAt(r1410);
        if (r14 < 55296) goto L78;
        int r1412 = r14 & 8191;
        int r167 = 13;
    L74:
        int r172 = r154 + 1;
        char r155 = r02.charAt(r154);
        if (r155 < 55296) goto L77;
        r1412 = r1412 | ((r155 & 8191) << r167);
        r167 = r167 + 13;
        r154 = r172;
        goto L74
    L77:
        r14 = r1412 | (r155 << r167);
        r154 = r172;
    L78:
        r13 = new int[(r14 + r1217) + r136];
        r16 = (r48 + r48) + r67;
        r64 = r48;
        r43 = r154;
        int r332 = r1217;
        r122 = r98;
        r92 = r332;
        goto L79
    L12:
        r6 = 1;
        goto L13
    L5:
        r10 = false;
        goto L6
    }

    private static int zzl(Object r02, long r12) {
        return ((Integer) zzhi.zzf(r02, r12)).intValue();
    }

    private final int zzm(Object r12, byte[] r22, int r32, int r42, int r52, long r6, zzds r8) {
        Unsafe r23 = zzb;
        Object r33 = zzz(r52);
        Object r43 = r23.getObject(r12, r6);
        if (((zzfq) r43).zze() == true) goto L6;
        zzfq r53 = zzfq.zza().zzb();
        zzfr.zza(r53, r43);
        r23.putObject(r12, r6, r53);
    L6:
        zzfp r34 = (zzfp) r33;
        throw null;
    }

    private final int zzn(Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, zzds r29) {
        Unsafe r12 = zzb;
        long r13 = this.zzc[r28 + 2] & 1048575;
        switch(r25) {
            case 51: goto L87;
            case 52: goto L82;
            case 53: goto L78;
            case 54: goto L78;
            case 55: goto L74;
            case 56: goto L70;
            case 57: goto L65;
            case 58: goto L58;
            case 59: goto L45;
            case 60: goto L36;
            case 61: goto L32;
            case 62: goto L74;
            case 63: goto L23;
            case 64: goto L65;
            case 65: goto L70;
            case 66: goto L19;
            case 67: goto L15;
            case 68: goto L6;
            default: goto L89;
        };
    L15:
        if (r23 != 0) goto L89;
        int r27 = zzdt.zzm(r18, r19, r29);
        r12.putObject(r17, r26, Long.valueOf(zzei.zzc(r29.zzb)));
        r12.putInt(r17, r13, r22);
        return r27;
    L19:
        if (r23 != 0) goto L89;
        int r210 = zzdt.zzj(r18, r19, r29);
        r12.putObject(r17, r26, Integer.valueOf(zzei.zzb(r29.zza)));
        r12.putInt(r17, r13, r22);
        return r210;
    L23:
        if (r23 != 0) goto L89;
        int r32 = zzdt.zzj(r18, r19, r29);
        int r42 = r29.zza;
        zzex r52 = zzx(r28);
        if (r52 != null) goto L27;
    L30:
        r12.putObject(r17, r26, Integer.valueOf(r42));
        r12.putInt(r17, r13, r22);
    L93:
        return r32;
    L27:
        if (r52.zza() == true) goto L30;
        zzc(r17).zzf(r21, Long.valueOf(r42));
        goto L93
    L32:
        if (r23 != 2) goto L89;
        int r211 = zzdt.zza(r18, r19, r29);
        r12.putObject(r17, r26, r29.zzc);
        r12.putInt(r17, r13, r22);
        return r211;
    L36:
        if (r23 != 2) goto L89;
        int r212 = zzdt.zzd(zzy(r28), r18, r19, r20, r29);
        if (r12.getInt(r17, r13) != r22) goto L40;
        Object r15 = r12.getObject(r17, r26);
    L41:
        if (r15 != null) goto L43;
        r12.putObject(r17, r26, r29.zzc);
    L44:
        r12.putInt(r17, r13, r22);
        return r212;
    L43:
        r12.putObject(r17, r26, zzez.zzg(r15, r29.zzc));
        goto L44
    L40:
        r15 = null;
        goto L41
    L45:
        if (r23 != 2) goto L89;
        int r213 = zzdt.zzj(r18, r19, r29);
        int r43 = r29.zza;
        if (r43 != 0) goto L50;
        r12.putObject(r17, r26, "");
    L57:
        r12.putInt(r17, r13, r22);
        return r213;
    L50:
        if ((r24 & 536870912) != 0) goto L52;
    L56:
        r12.putObject(r17, r26, new String(r18, r213, r43, zzez.zzb));
        r213 = r213 + r43;
        goto L57
    L52:
        if (zzhm.zzd(r18, r213, r213 + r43) == true) goto L56;
        throw zzfa.zzb();
    L58:
        if (r23 != 0) goto L89;
        int r214 = zzdt.zzm(r18, r19, r29);
        if (r29.zzb == 0) goto L62;
        boolean r152 = true;
    L63:
        r12.putObject(r17, r26, Boolean.valueOf(r152));
        r12.putInt(r17, r13, r22);
        return r214;
    L62:
        r152 = false;
        goto L63
    L65:
        if (r23 != 5) goto L89;
        r12.putObject(r17, r26, Integer.valueOf(zzdt.zzb(r18, r19)));
        r12.putInt(r17, r13, r22);
        return r19 + 4;
    L74:
        if (r23 != 0) goto L89;
        int r215 = zzdt.zzj(r18, r19, r29);
        r12.putObject(r17, r26, Integer.valueOf(r29.zza));
        r12.putInt(r17, r13, r22);
        return r215;
    L78:
        if (r23 != 0) goto L89;
        int r216 = zzdt.zzm(r18, r19, r29);
        r12.putObject(r17, r26, Long.valueOf(r29.zzb));
        r12.putInt(r17, r13, r22);
        return r216;
    L82:
        if (r23 != 5) goto L89;
        r12.putObject(r17, r26, Float.valueOf(Float.intBitsToFloat(zzdt.zzb(r18, r19))));
        r12.putInt(r17, r13, r22);
        return r19 + 4;
    L6:
        if (r23 != 3) goto L89;
        int r217 = zzdt.zzc(zzy(r28), r18, r19, r20, (r21 & (-8)) | 4, r29);
        if (r12.getInt(r17, r13) != r22) goto L10;
        Object r153 = r12.getObject(r17, r26);
    L11:
        if (r153 != null) goto L13;
        r12.putObject(r17, r26, r29.zzc);
    L14:
        r12.putInt(r17, r13, r22);
        return r217;
    L13:
        r12.putObject(r17, r26, zzez.zzg(r153, r29.zzc));
        goto L14
    L10:
        r153 = null;
        goto L11
    L70:
        if (r23 != 1) goto L89;
        r12.putObject(r17, r26, Long.valueOf(zzdt.zzn(r18, r19)));
        r12.putInt(r17, r13, r22);
        return r19 + 8;
    L87:
        if (r23 != 1) goto L89;
        r12.putObject(r17, r26, Double.valueOf(Double.longBitsToDouble(zzdt.zzn(r18, r19))));
        r12.putInt(r17, r13, r22);
        return r19 + 8;
    L89:
        return r19;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    private final int zzo(Object r30, byte[] r31, int r32, int r33, zzds r34) {
        zzfz<T> r15 = this;
        Object r14 = r30;
        byte[] r12 = r31;
        int r13 = r33;
        zzds r11 = r34;
        Unsafe r9 = zzb;
        int r10 = 1048575;
        int r8 = -1;
        int r02 = r32;
        int r16 = -1;
        int r7 = 1048575;
        int r22 = 0;
        int r6 = 0;
    L3:
        if (r02 >= r13) goto L116;
        int r35 = r02 + 1;
        byte r03 = r12[r02];
        if (r03 >= 0) goto L7;
        int r42 = zzdt.zzk(r03, r12, r35, r11);
        byte r17 = r11.zza;
    L8:
        int r52 = r17 >>> 3;
        int r36 = r17 & 7;
        if (r52 <= r16) goto L12;
        int r04 = r15.zzr(r52, r22 / 3);
    L11:
        int r23 = r04;
        if (r23 == r8) goto L14;
        int[] r05 = r15.zzc;
        int r18 = r05[r23 + 1];
        int r82 = zzu(r18);
        long r102 = r18 & r10;
        if (r82 <= 17) goto L17;
        r11 = r34;
        int r103 = r23;
        int r24 = r42;
        int r242 = 1048575;
        int r21 = r52;
        if (r82 == 27) goto L87;
        if (r82 > 49) goto L104;
        int r232 = r6;
        int r152 = r7;
        int r182 = -1;
        Unsafe r28 = r9;
        int r243 = r103;
        r02 = zzp(r30, r31, r24, r33, r17, r21, r36, r103, r18, r82, r102, r34);
        if (r02 == r24) goto L102;
    L101:
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r7 = r152;
        r8 = r182;
        r16 = r21;
        r6 = r232;
        r22 = r243;
        r9 = r28;
        r10 = 1048575;
        r15 = this;
    L102:
        int r25 = r02;
    L103:
        r7 = r152;
        r6 = r232;
    L115:
        r02 = zzdt.zzi(r17, r31, r25, r33, zzc(r30), r34);
        r15 = this;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r8 = r182;
        r16 = r21;
        r22 = r243;
        r9 = r28;
        r10 = 1048575;
        goto L3
    L104:
        int r142 = r24;
        r232 = r6;
        r152 = r7;
        r28 = r9;
        r243 = r103;
        r182 = -1;
        if (r82 == 50) goto L107;
        r02 = zzn(r30, r31, r142, r33, r17, r21, r36, r18, r82, r102, r243, r34);
        if (r02 == r142) goto L102;
    L107:
        if (r36 != 2) goto L111;
        r02 = zzm(r30, r31, r142, r33, r243, r102, r34);
        if (r02 == r142) goto L102;
    L111:
        r25 = r142;
        goto L103
    L87:
        if (r36 != 2) goto L96;
        zzey r06 = (zzey) r9.getObject(r14, r102);
        if (r06.zzc() == true) goto L95;
        int r19 = r06.size();
        if (r19 != 0) goto L93;
        int r110 = 10;
    L94:
        r06 = r06.zzd(r110);
        r9.putObject(r14, r102, r06);
        goto L95
    L93:
        r110 = r19 + r19;
    L95:
        r02 = zzdt.zze(r15.zzy(r103), r17, r31, r24, r33, r06, r34);
        r6 = r6;
    L30:
        r22 = r103;
        r16 = r21;
        r10 = r242;
        r8 = -1;
        goto L3
    L96:
        r142 = r24;
        r232 = r6;
        r152 = r7;
        r28 = r9;
        r243 = r103;
        r182 = -1;
        goto L111
    L17:
        int r07 = r05[r23 + 2];
        int r222 = 1 << (r07 >>> 20);
        int r08 = r07 & 1048575;
        if (r08 == r7) goto L25;
        if (r7 == 1048575) goto L21;
        r9.putInt(r14, r7, r6);
    L21:
        if (r08 == 1048575) goto L23;
        r6 = r9.getInt(r14, r08);
    L23:
        r7 = r08;
    L25:
        switch(r82) {
            case 0: goto L80;
            case 1: goto L77;
            case 2: goto L74;
            case 3: goto L74;
            case 4: goto L71;
            case 5: goto L67;
            case 6: goto L64;
            case 7: goto L57;
            case 8: goto L49;
            case 9: goto L43;
            case 10: goto L40;
            case 11: goto L71;
            case 12: goto L37;
            case 13: goto L64;
            case 14: goto L67;
            case 15: goto L33;
            case 16: goto L27;
            default: goto L26;
        };
    L27:
        if (r36 != 0) goto L31;
        r11 = r34;
        int r83 = zzdt.zzm(r12, r42, r11);
        r103 = r23;
        r21 = r52;
        r242 = 1048575;
        r9.putLong(r30, r102, zzei.zzc(r11.zzb));
    L29:
        r6 = r6 | r222;
        r02 = r83;
        goto L30
    L31:
        r21 = r52;
        r103 = r23;
    L32:
        int r84 = r42;
    L83:
        r25 = r84;
        r28 = r9;
        r243 = r103;
        r182 = -1;
        goto L115
    L33:
        r11 = r34;
        r103 = r23;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 0) goto L32;
        int r26 = zzdt.zzj(r12, r42, r11);
        r9.putInt(r14, r102, zzei.zzb(r11.zza));
    L36:
        r6 = r6 | r222;
        r02 = r26;
        goto L30
    L37:
        r11 = r34;
        r103 = r23;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 0) goto L32;
        r26 = zzdt.zzj(r12, r42, r11);
        r9.putInt(r14, r102, r11.zza);
        goto L36
    L40:
        r11 = r34;
        r103 = r23;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 2) goto L32;
        r26 = zzdt.zza(r12, r42, r11);
        r9.putObject(r14, r102, r11.zzc);
        goto L36
    L43:
        r11 = r34;
        r103 = r23;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 2) goto L32;
        r26 = zzdt.zzd(r15.zzy(r103), r12, r42, r13, r11);
        Object r37 = r9.getObject(r14, r102);
        if (r37 != null) goto L48;
        r9.putObject(r14, r102, r11.zzc);
        goto L36
    L48:
        r9.putObject(r14, r102, zzez.zzg(r37, r11.zzc));
        goto L36
    L49:
        r11 = r34;
        r103 = r23;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 2) goto L32;
        if ((536870912 & r18) != 0) goto L54;
        r02 = zzdt.zzg(r12, r42, r11);
    L55:
        r9.putObject(r14, r102, r11.zzc);
    L56:
        r6 = r6 | r222;
        goto L30
    L54:
        r02 = zzdt.zzh(r12, r42, r11);
        goto L55
    L57:
        r11 = r34;
        r103 = r23;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 0) goto L32;
        r02 = zzdt.zzm(r12, r42, r11);
        if (r11.zzb == 0) goto L62;
        boolean r38 = true;
    L63:
        zzhi.zzk(r14, r102, r38);
        goto L56
    L62:
        r38 = false;
        goto L63
    L64:
        r11 = r34;
        r103 = r23;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 5) goto L32;
        r9.putInt(r14, r102, zzdt.zzb(r12, r42));
        r02 = r42 + 4;
        goto L56
    L67:
        r11 = r34;
        r103 = r23;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 1) goto L32;
        r84 = r42;
        r9.putLong(r30, r102, zzdt.zzn(r12, r42));
    L70:
        r02 = r84 + 8;
        goto L56
    L71:
        r11 = r34;
        r103 = r23;
        r84 = r42;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 0) goto L83;
        r02 = zzdt.zzj(r12, r84, r11);
        r9.putInt(r14, r102, r11.zza);
        goto L56
    L74:
        r11 = r34;
        r103 = r23;
        r84 = r42;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 0) goto L83;
        r83 = zzdt.zzm(r12, r84, r11);
        r9.putLong(r30, r102, r11.zzb);
        goto L29
    L77:
        r11 = r34;
        r103 = r23;
        r84 = r42;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 5) goto L83;
        zzhi.zzm(r14, r102, Float.intBitsToFloat(zzdt.zzb(r12, r84)));
        r02 = r84 + 4;
        goto L56
    L80:
        r11 = r34;
        r103 = r23;
        r84 = r42;
        r242 = 1048575;
        r21 = r52;
        if (r36 != 1) goto L83;
        zzhi.zzl(r14, r102, Double.longBitsToDouble(zzdt.zzn(r12, r84)));
        goto L70
    L26:
        r21 = r52;
        r103 = r23;
        r84 = r42;
        goto L83
    L14:
        r25 = r42;
        r21 = r52;
        r182 = r8;
        r28 = r9;
        r243 = 0;
        goto L115
    L12:
        r04 = r15.zzq(r52);
        goto L11
    L7:
        r17 = r03;
        r42 = r35;
        goto L8
    L116:
        int r233 = r6;
        int r153 = r7;
        Unsafe r282 = r9;
        if (r153 == r10) goto L120;
        r282.putInt(r30, r153, r233);
    L120:
        if (r02 != r33) goto L123;
        return r02;
    L123:
        throw zzfa.zzd();
    }

    private final int zzp(Object r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, zzds r29) {
        int r42 = r18;
        Unsafe r11 = zzb;
        zzey r12 = (zzey) r11.getObject(r16, r27);
        if (r12.zzc() == true) goto L10;
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        int r132 = 10;
    L8:
        r12 = r12.zzd(r132);
        r11.putObject(r16, r27, r12);
        goto L10
    L7:
        r132 = r13 + r13;
    L10:
        switch(r26) {
            case 18: goto L246;
            case 19: goto L229;
            case 20: goto L213;
            case 21: goto L213;
            case 22: goto L207;
            case 23: goto L190;
            case 24: goto L173;
            case 25: goto L145;
            case 26: goto L97;
            case 27: goto L93;
            case 28: goto L64;
            case 29: goto L207;
            case 30: goto L52;
            case 31: goto L173;
            case 32: goto L190;
            case 33: goto L36;
            case 34: goto L20;
            case 35: goto L246;
            case 36: goto L229;
            case 37: goto L213;
            case 38: goto L213;
            case 39: goto L207;
            case 40: goto L190;
            case 41: goto L173;
            case 42: goto L145;
            case 43: goto L207;
            case 44: goto L52;
            case 45: goto L173;
            case 46: goto L190;
            case 47: goto L36;
            case 48: goto L20;
            default: goto L12;
        };
    L20:
        if (r22 != 2) goto L28;
        zzfl r122 = (zzfl) r12;
        int r14 = zzdt.zzj(r17, r42, r29);
        int r25 = r29.zza + r14;
    L22:
        if (r14 >= r25) goto L24;
        r14 = zzdt.zzm(r17, r14, r29);
        r122.zze(zzei.zzc(r29.zzb));
        goto L22
    L24:
        if (r14 != r25) goto L27;
        return r14;
    L27:
        throw zzfa.zzf();
    L28:
        if (r22 != 0) goto L264;
        zzfl r123 = (zzfl) r12;
        int r15 = zzdt.zzm(r17, r42, r29);
        r123.zze(zzei.zzc(r29.zzb));
    L30:
        if (r15 >= r19) goto L35;
        int r43 = zzdt.zzj(r17, r15, r29);
        if (r20 != r29.zza) goto L35;
        r15 = zzdt.zzm(r17, r43, r29);
        r123.zze(zzei.zzc(r29.zzb));
    L35:
        return r15;
    L264:
        return r42;
    L36:
        if (r22 != 2) goto L44;
        zzev r124 = (zzev) r12;
        int r110 = zzdt.zzj(r17, r42, r29);
        int r28 = r29.zza + r110;
    L38:
        if (r110 >= r28) goto L40;
        r110 = zzdt.zzj(r17, r110, r29);
        r124.zze(zzei.zzb(r29.zza));
        goto L38
    L40:
        if (r110 != r28) goto L43;
        return r110;
    L43:
        throw zzfa.zzf();
    L44:
        if (r22 != 0) goto L264;
        zzev r125 = (zzev) r12;
        int r111 = zzdt.zzj(r17, r42, r29);
        r125.zze(zzei.zzb(r29.zza));
    L46:
        if (r111 >= r19) goto L51;
        int r44 = zzdt.zzj(r17, r111, r29);
        if (r20 != r29.zza) goto L51;
        r111 = zzdt.zzj(r17, r44, r29);
        r125.zze(zzei.zzb(r29.zza));
    L51:
        return r111;
    L52:
        if (r22 != 2) goto L54;
        int r210 = zzdt.zzf(r17, r42, r12, r29);
    L56:
        zzeu r112 = (zzeu) r16;
        zzgz r32 = r112.zzc;
        if (r32 != zzgz.zza()) goto L59;
        r32 = null;
    L59:
        Object r33 = zzgj.zzd(r21, r12, zzx(r23), r32, this.zzm);
        if (r33 == null) goto L327;
        r112.zzc = (zzgz) r33;
        return r210;
    L327:
        return r210;
    L54:
        if (r22 != 0) goto L264;
        r210 = zzdt.zzl(r20, r17, r18, r19, r12, r29);
        goto L56
    L64:
        if (r22 != 2) goto L264;
        int r113 = zzdt.zzj(r17, r42, r29);
        int r45 = r29.zza;
        if (r45 < 0) goto L92;
        if (r45 > (r17.length - r113)) goto L90;
        if (r45 != 0) goto L71;
        r12.add(zzee.zzb);
    L73:
        if (r113 >= r19) goto L88;
        int r46 = zzdt.zzj(r17, r113, r29);
        if (r20 != r29.zza) goto L88;
        r113 = zzdt.zzj(r17, r46, r29);
        int r47 = r29.zza;
        if (r47 < 0) goto L87;
        if (r47 > (r17.length - r113)) goto L85;
        if (r47 == 0) goto L82;
        r12.add(zzee.zzk(r17, r113, r47));
        r113 = r113 + r47;
        goto L73
    L82:
        r12.add(zzee.zzb);
        goto L73
    L85:
        throw zzfa.zzf();
    L87:
        throw zzfa.zzc();
    L88:
        return r113;
    L71:
        r12.add(zzee.zzk(r17, r113, r45));
        r113 = r113 + r45;
        goto L73
    L90:
        throw zzfa.zzf();
    L92:
        throw zzfa.zzc();
    L93:
        if (r22 != 2) goto L264;
        return zzdt.zze(zzy(r23), r20, r17, r18, r19, r12, r29);
    L97:
        if (r22 != 2) goto L264;
        if ((r24 & 536870912) != 0) goto L118;
        int r114 = zzdt.zzj(r17, r42, r29);
        int r48 = r29.zza;
        if (r48 < 0) goto L117;
        if (r48 != 0) goto L104;
        r12.add("");
    L106:
        if (r114 >= r19) goto L336;
        int r49 = zzdt.zzj(r17, r114, r29);
        if (r20 != r29.zza) goto L337;
        r114 = zzdt.zzj(r17, r49, r29);
        int r410 = r29.zza;
        if (r410 < 0) goto L115;
        if (r410 == 0) goto L112;
        r12.add(new String(r17, r114, r410, zzez.zzb));
        r114 = r114 + r410;
        goto L106
    L112:
        r12.add("");
        goto L106
    L115:
        throw zzfa.zzc();
    L337:
        return r114;
    L336:
        return r114;
    L104:
        r12.add(new String(r17, r114, r48, zzez.zzb));
        r114 = r114 + r48;
        goto L106
    L117:
        throw zzfa.zzc();
    L118:
        int r115 = zzdt.zzj(r17, r42, r29);
        int r411 = r29.zza;
        if (r411 < 0) goto L143;
        if (r411 != 0) goto L122;
        r12.add("");
    L126:
        if (r115 >= r19) goto L339;
        int r412 = zzdt.zzj(r17, r115, r29);
        if (r20 != r29.zza) goto L338;
        r115 = zzdt.zzj(r17, r412, r29);
        int r413 = r29.zza;
        if (r413 < 0) goto L139;
        if (r413 == 0) goto L132;
        int r8 = r115 + r413;
        if (zzhm.zzd(r17, r115, r8) == false) goto L137;
        r12.add(new String(r17, r115, r413, zzez.zzb));
        r115 = r8;
        goto L126
    L137:
        throw zzfa.zzb();
    L132:
        r12.add("");
        goto L126
    L139:
        throw zzfa.zzc();
    L338:
        return r115;
    L339:
        return r115;
    L122:
        int r82 = r115 + r411;
        if (zzhm.zzd(r17, r115, r82) == false) goto L141;
        r12.add(new String(r17, r115, r411, zzez.zzb));
        r115 = r82;
        goto L126
    L141:
        throw zzfa.zzb();
    L143:
        throw zzfa.zzc();
    L173:
        if (r22 != 2) goto L181;
        zzev r126 = (zzev) r12;
        int r116 = zzdt.zzj(r17, r42, r29);
        int r211 = r29.zza + r116;
    L175:
        if (r116 >= r211) goto L177;
        r126.zze(zzdt.zzb(r17, r116));
        r116 = r116 + 4;
        goto L175
    L177:
        if (r116 != r211) goto L180;
        return r116;
    L180:
        throw zzfa.zzf();
    L181:
        if (r22 != 5) goto L264;
        zzev r127 = (zzev) r12;
        r127.zze(zzdt.zzb(r17, r18));
    L183:
        int r117 = r42 + 4;
        if (r117 >= r19) goto L189;
        r42 = zzdt.zzj(r17, r117, r29);
        if (r20 != r29.zza) goto L189;
        r127.zze(zzdt.zzb(r17, r42));
    L189:
        return r117;
    L190:
        if (r22 != 2) goto L198;
        zzfl r128 = (zzfl) r12;
        int r118 = zzdt.zzj(r17, r42, r29);
        int r212 = r29.zza + r118;
    L192:
        if (r118 >= r212) goto L194;
        r128.zze(zzdt.zzn(r17, r118));
        r118 = r118 + 8;
        goto L192
    L194:
        if (r118 != r212) goto L197;
        return r118;
    L197:
        throw zzfa.zzf();
    L198:
        if (r22 != 1) goto L264;
        zzfl r129 = (zzfl) r12;
        r129.zze(zzdt.zzn(r17, r18));
    L200:
        int r119 = r42 + 8;
        if (r119 >= r19) goto L206;
        r42 = zzdt.zzj(r17, r119, r29);
        if (r20 != r29.zza) goto L206;
        r129.zze(zzdt.zzn(r17, r42));
    L206:
        return r119;
    L207:
        if (r22 == 2) goto L328;
        if (r22 != 0) goto L264;
        return zzdt.zzl(r20, r17, r18, r19, r12, r29);
    L328:
        return zzdt.zzf(r17, r42, r12, r29);
    L213:
        if (r22 != 2) goto L221;
        zzfl r1210 = (zzfl) r12;
        int r120 = zzdt.zzj(r17, r42, r29);
        int r213 = r29.zza + r120;
    L215:
        if (r120 >= r213) goto L217;
        r120 = zzdt.zzm(r17, r120, r29);
        r1210.zze(r29.zzb);
        goto L215
    L217:
        if (r120 != r213) goto L220;
        return r120;
    L220:
        throw zzfa.zzf();
    L221:
        if (r22 != 0) goto L264;
        zzfl r1211 = (zzfl) r12;
        int r121 = zzdt.zzm(r17, r42, r29);
        r1211.zze(r29.zzb);
    L223:
        if (r121 >= r19) goto L228;
        int r414 = zzdt.zzj(r17, r121, r29);
        if (r20 != r29.zza) goto L228;
        r121 = zzdt.zzm(r17, r414, r29);
        r1211.zze(r29.zzb);
    L228:
        return r121;
    L229:
        if (r22 != 2) goto L237;
        zzeq r1212 = (zzeq) r12;
        int r130 = zzdt.zzj(r17, r42, r29);
        int r214 = r29.zza + r130;
    L231:
        if (r130 >= r214) goto L233;
        r1212.zze(Float.intBitsToFloat(zzdt.zzb(r17, r130)));
        r130 = r130 + 4;
        goto L231
    L233:
        if (r130 != r214) goto L236;
        return r130;
    L236:
        throw zzfa.zzf();
    L237:
        if (r22 != 5) goto L264;
        zzeq r1213 = (zzeq) r12;
        r1213.zze(Float.intBitsToFloat(zzdt.zzb(r17, r18)));
    L239:
        int r131 = r42 + 4;
        if (r131 >= r19) goto L245;
        r42 = zzdt.zzj(r17, r131, r29);
        if (r20 != r29.zza) goto L245;
        r1213.zze(Float.intBitsToFloat(zzdt.zzb(r17, r42)));
    L245:
        return r131;
    L246:
        if (r22 != 2) goto L254;
        zzej r1214 = (zzej) r12;
        int r133 = zzdt.zzj(r17, r42, r29);
        int r215 = r29.zza + r133;
    L248:
        if (r133 >= r215) goto L250;
        r1214.zze(Double.longBitsToDouble(zzdt.zzn(r17, r133)));
        r133 = r133 + 8;
        goto L248
    L250:
        if (r133 != r215) goto L253;
        return r133;
    L253:
        throw zzfa.zzf();
    L254:
        if (r22 != 1) goto L264;
        zzej r1215 = (zzej) r12;
        r1215.zze(Double.longBitsToDouble(zzdt.zzn(r17, r18)));
    L256:
        int r134 = r42 + 8;
        if (r134 >= r19) goto L262;
        r42 = zzdt.zzj(r17, r134, r29);
        if (r20 != r29.zza) goto L262;
        r1215.zze(Double.longBitsToDouble(zzdt.zzn(r17, r42)));
    L262:
        return r134;
    L12:
        if (r22 != 3) goto L264;
        zzgh r135 = zzy(r23);
        int r6 = (r20 & (-8)) | 4;
        int r415 = zzdt.zzc(r135, r17, r18, r19, r6, r29);
        r12.add(r29.zzc);
    L14:
        if (r415 >= r19) goto L19;
        int r83 = zzdt.zzj(r17, r415, r29);
        if (r20 != r29.zza) goto L19;
        r415 = zzdt.zzc(r135, r17, r83, r19, r6, r29);
        r12.add(r29.zzc);
    L19:
        return r415;
    L145:
        if (r22 != 2) goto L157;
        zzdu r1216 = (zzdu) r12;
        r210 = zzdt.zzj(r17, r42, r29);
        int r416 = r29.zza + r210;
    L147:
        if (r210 >= r416) goto L153;
        r210 = zzdt.zzm(r17, r210, r29);
        if (r29.zzb == 0) goto L151;
        boolean r52 = true;
    L152:
        r1216.zze(r52);
        goto L147
    L151:
        r52 = false;
        goto L152
    L153:
        if (r210 == r416) goto L327;
        throw zzfa.zzf();
    L157:
        if (r22 != 0) goto L264;
        zzdu r1217 = (zzdu) r12;
        int r417 = zzdt.zzm(r17, r42, r29);
        if (r29.zzb == 0) goto L161;
        boolean r62 = true;
    L162:
        r1217.zze(r62);
    L163:
        if (r417 >= r19) goto L172;
        int r63 = zzdt.zzj(r17, r417, r29);
        if (r20 != r29.zza) goto L172;
        r417 = zzdt.zzm(r17, r63, r29);
        if (r29.zzb == 0) goto L170;
        boolean r64 = true;
    L171:
        r1217.zze(r64);
        goto L163
    L170:
        r64 = false;
    L172:
        return r417;
    L161:
        r62 = false;
        goto L162
    }

    private final int zzq(int r22) {
        if (r22 >= this.zze) goto L5;
        return -1;
    L5:
        if (r22 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzt(r22, 0);
    }

    private final int zzr(int r22, int r32) {
        if (r22 >= this.zze) goto L5;
        return -1;
    L5:
        if (r22 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzt(r22, r32);
    }

    private final int zzs(int r22) {
        return this.zzc[r22 + 2];
    }

    private final int zzt(int r6, int r7) {
        int r02 = (this.zzc.length / 3) - 1;
    L3:
        if (r7 > r02) goto L10;
        int r22 = (r02 + r7) >>> 1;
        int r32 = r22 * 3;
        int r42 = this.zzc[r32];
        if (r6 == r42) goto L6;
        if (r6 < r42) goto L8;
        r7 = r22 + 1;
        goto L3
    L8:
        r02 = r22 - 1;
        goto L3
    L6:
        return r32;
    L10:
        return -1;
    }

    private static int zzu(int r02) {
        return (r02 >>> 20) & 255;
    }

    private final int zzv(int r22) {
        return this.zzc[r22 + 1];
    }

    private static long zzw(Object r02, long r12) {
        return ((Long) zzhi.zzf(r02, r12)).longValue();
    }

    private final zzex zzx(int r22) {
        int r23 = r22 / 3;
        return (zzex) this.zzd[(r23 + r23) + 1];
    }

    private final zzgh zzy(int r42) {
        int r43 = r42 / 3;
        int r44 = r43 + r43;
        zzgh r02 = (zzgh) this.zzd[r44];
        if (r02 == null) goto L5;
        return r02;
    L5:
        zzgh r03 = zzge.zza().zzb((Class) this.zzd[r44 + 1]);
        this.zzd[r44] = r03;
        return r03;
    }

    private final Object zzz(int r22) {
        int r23 = r22 / 3;
        return this.zzd[r23 + r23];
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final int zza(Object r9) {
        int r02 = this.zzc.length;
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L90;
        int r32 = zzv(r12);
        int r42 = this.zzc[r12];
        long r52 = 1048575 & r32;
        int r7 = 37;
        switch(zzu(r32)) {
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
        int r33 = zzhi.zzf(r9, r52).hashCode();
    L10:
        r22 = r33 + r23;
        goto L88
    L64:
        r23 = r22 * 53;
        r33 = zzhi.zzf(r9, r52).hashCode();
        goto L10
    L65:
        Object r34 = zzhi.zzf(r9, r52);
        if (r34 == null) goto L68;
        r7 = r34.hashCode();
    L68:
        r22 = (r22 * 53) + r7;
        goto L88
    L69:
        r23 = r22 * 53;
        r33 = zzez.zzc(zzhi.zzd(r9, r52));
        goto L10
    L70:
        int r24 = r22 * 53;
        int r35 = zzhi.zzc(r9, r52);
    L17:
        r22 = r24 + r35;
        goto L88
    L71:
        r23 = r22 * 53;
        r33 = zzez.zzc(zzhi.zzd(r9, r52));
        goto L10
    L72:
        r24 = r22 * 53;
        r35 = zzhi.zzc(r9, r52);
        goto L17
    L73:
        r24 = r22 * 53;
        r35 = zzhi.zzc(r9, r52);
        goto L17
    L74:
        r24 = r22 * 53;
        r35 = zzhi.zzc(r9, r52);
        goto L17
    L75:
        r23 = r22 * 53;
        r33 = zzhi.zzf(r9, r52).hashCode();
        goto L10
    L76:
        Object r36 = zzhi.zzf(r9, r52);
        if (r36 == null) goto L68;
        r7 = r36.hashCode();
        goto L68
    L79:
        r23 = r22 * 53;
        r33 = ((String) zzhi.zzf(r9, r52)).hashCode();
        goto L10
    L80:
        r23 = r22 * 53;
        r33 = zzez.zza(zzhi.zzt(r9, r52));
        goto L10
    L81:
        r24 = r22 * 53;
        r35 = zzhi.zzc(r9, r52);
        goto L17
    L82:
        r23 = r22 * 53;
        r33 = zzez.zzc(zzhi.zzd(r9, r52));
        goto L10
    L83:
        r24 = r22 * 53;
        r35 = zzhi.zzc(r9, r52);
        goto L17
    L84:
        r23 = r22 * 53;
        r33 = zzez.zzc(zzhi.zzd(r9, r52));
        goto L10
    L85:
        r23 = r22 * 53;
        r33 = zzez.zzc(zzhi.zzd(r9, r52));
        goto L10
    L86:
        r23 = r22 * 53;
        r33 = Float.floatToIntBits(zzhi.zzb(r9, r52));
        goto L10
    L87:
        r23 = r22 * 53;
        r33 = zzez.zzc(Double.doubleToLongBits(zzhi.zza(r9, r52)));
        goto L10
    L8:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzhi.zzf(r9, r52).hashCode();
        goto L10
    L12:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzez.zzc(zzw(r9, r52));
        goto L10
    L15:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzl(r9, r52);
        goto L17
    L19:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzez.zzc(zzw(r9, r52));
        goto L10
    L22:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzl(r9, r52);
        goto L17
    L25:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzl(r9, r52);
        goto L17
    L28:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzl(r9, r52);
        goto L17
    L31:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzhi.zzf(r9, r52).hashCode();
        goto L10
    L34:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzhi.zzf(r9, r52).hashCode();
        goto L10
    L37:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = ((String) zzhi.zzf(r9, r52)).hashCode();
        goto L10
    L40:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzez.zza(((Boolean) zzhi.zzf(r9, r52)).booleanValue());
        goto L10
    L43:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzl(r9, r52);
        goto L17
    L46:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzez.zzc(zzw(r9, r52));
        goto L10
    L49:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r24 = r22 * 53;
        r35 = zzl(r9, r52);
        goto L17
    L52:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzez.zzc(zzw(r9, r52));
        goto L10
    L55:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzez.zzc(zzw(r9, r52));
        goto L10
    L58:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = Float.floatToIntBits(((Float) zzhi.zzf(r9, r52)).floatValue());
        goto L10
    L61:
        if (zzJ(r9, r42, r12) == false) goto L88;
        r23 = r22 * 53;
        r33 = zzez.zzc(Double.doubleToLongBits(((Double) zzhi.zzf(r9, r52)).doubleValue()));
    L88:
        r12 = r12 + 3;
        goto L3
    L90:
        return this.zzm.zza(r9).hashCode() + (r22 * 53);
    }

    public final int zzb(Object r30, byte[] r31, int r32, int r33, int r34, zzds r35) {
        zzfz<T> r15 = this;
        Object r14 = r30;
        byte[] r12 = r31;
        int r13 = r33;
        zzds r11 = r35;
        Unsafe r9 = zzb;
        int r8 = -1;
        int r02 = r32;
        int r22 = -1;
        int r16 = 0;
        int r36 = 0;
        int r6 = 0;
        int r7 = 1048575;
    L3:
        if (r02 >= r13) goto L137;
        int r17 = r02 + 1;
        byte r03 = r12[r02];
        if (r03 >= 0) goto L7;
        int r42 = zzdt.zzk(r03, r12, r17, r11);
        int r52 = r11.zza;
    L8:
        int r18 = r52 >>> 3;
        int r04 = r52 & 7;
        if (r18 <= r22) goto L12;
        int r23 = r15.zzr(r18, r36 / 3);
    L11:
        int r37 = r23;
        if (r37 == r8) goto L14;
        int[] r24 = r15.zzc;
        int r82 = r24[r37 + 1];
        int r10 = zzu(r82);
        int r182 = r52;
        long r122 = r82 & 1048575;
        if (r10 > 17) goto L100;
        int r25 = r24[r37 + 2];
        int r222 = 1 << (r25 >>> 20);
        int r26 = r25 & 1048575;
        if (r26 == r7) goto L23;
        if (r7 == 1048575) goto L21;
        r9.putInt(r14, r7, r6);
    L21:
        r6 = r9.getInt(r14, r26);
        r7 = r26;
    L23:
        switch(r10) {
            case 0: goto L96;
            case 1: goto L93;
            case 2: goto L90;
            case 3: goto L90;
            case 4: goto L87;
            case 5: goto L84;
            case 6: goto L79;
            case 7: goto L72;
            case 8: goto L65;
            case 9: goto L58;
            case 10: goto L55;
            case 11: goto L87;
            case 12: goto L46;
            case 13: goto L79;
            case 14: goto L84;
            case 15: goto L42;
            case 16: goto L39;
            default: goto L25;
        };
    L39:
        int r232 = r18;
        int r102 = r37;
        int r83 = r182;
        if (r04 != 0) goto L38;
        r12 = r31;
        int r132 = zzdt.zzm(r12, r42, r11);
        r9.putLong(r30, r122, zzei.zzc(r11.zzb));
        r6 = r6 | r222;
        r16 = r83;
        r36 = r102;
        r02 = r132;
        r22 = r232;
        r8 = -1;
        r13 = r33;
    L38:
        int r53 = r42;
        int r322 = r7;
        int r172 = r83;
    L99:
        r7 = r322;
        int r84 = r34;
        int r27 = r53;
        Unsafe r28 = r9;
        int r242 = r102;
        int r92 = r172;
        int r173 = -1;
    L132:
        if (r92 != r84) goto L136;
        if (r84 == 0) goto L136;
        r02 = r27;
        r16 = r92;
    L138:
        if (r7 == 1048575) goto L141;
        Object r54 = r30;
        r28.putInt(r54, r7, r6);
    L142:
        int r43 = this.zzj;
    L144:
        if (r43 >= this.zzk) goto L153;
        int r62 = this.zzi[r43];
        int r72 = this.zzc[r62];
        Object r73 = zzhi.zzf(r54, zzv(r62) & 1048575);
        if (r73 == null) goto L150;
        if (zzx(r62) == null) goto L150;
        zzfq r74 = (zzfq) r73;
        zzfp r05 = (zzfp) zzz(r62);
        throw null;
    L150:
        r43 = r43 + 1;
        goto L144
    L153:
        if (r84 != 0) goto L160;
        if (r02 != r33) goto L158;
    L162:
        return r02;
    L158:
        throw zzfa.zzd();
    L160:
        if (r02 > r33) goto L164;
        if (r16 == r84) goto L162;
    L164:
        throw zzfa.zzd();
    L141:
        r54 = r30;
    L136:
        r02 = zzdt.zzi(r92, r31, r27, r33, zzc(r30), r35);
        r15 = this;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r35;
        r16 = r92;
        r8 = r173;
        r22 = r232;
        r36 = r242;
    L118:
        r9 = r28;
        goto L3
    L25:
        if (r04 != 3) goto L35;
        r232 = r18;
        r102 = r37;
        r83 = r182;
        r02 = zzdt.zzc(r15.zzy(r37), r31, r42, r33, (r18 << 3) | 4, r35);
        if ((r6 & r222) != 0) goto L29;
        r9.putObject(r14, r122, r11.zzc);
    L30:
        r6 = r6 | r222;
        r12 = r31;
    L31:
        r13 = r33;
    L32:
        r16 = r83;
        r36 = r102;
    L33:
        r22 = r232;
    L34:
        r8 = -1;
        goto L3
    L29:
        r9.putObject(r14, r122, zzez.zzg(r9.getObject(r14, r122), r11.zzc));
        goto L30
    L35:
        r232 = r18;
        r102 = r37;
        r83 = r182;
        goto L38
    L42:
        r232 = r18;
        r102 = r37;
        r83 = r182;
        r12 = r31;
        if (r04 != 0) goto L38;
        r02 = zzdt.zzj(r12, r42, r11);
        r9.putInt(r14, r122, zzei.zzb(r11.zza));
    L45:
        r6 = r6 | r222;
        goto L31
    L46:
        r232 = r18;
        r102 = r37;
        r83 = r182;
        r12 = r31;
        if (r04 != 0) goto L38;
        r02 = zzdt.zzj(r12, r42, r11);
        int r19 = r11.zza;
        zzex r44 = r15.zzx(r102);
        if (r44 != null) goto L51;
    L54:
        r9.putInt(r14, r122, r19);
        goto L45
    L51:
        if (r44.zza() == true) goto L54;
        zzc(r30).zzf(r83, Long.valueOf(r19));
        goto L31
    L55:
        r232 = r18;
        r102 = r37;
        r83 = r182;
        r12 = r31;
        if (r04 != 2) goto L38;
        r02 = zzdt.zza(r12, r42, r11);
        r9.putObject(r14, r122, r11.zzc);
        goto L45
    L58:
        r232 = r18;
        r102 = r37;
        r83 = r182;
        r12 = r31;
        if (r04 != 2) goto L38;
        r13 = r33;
        r02 = zzdt.zzd(r15.zzy(r102), r12, r42, r13, r11);
        if ((r6 & r222) != 0) goto L63;
        r9.putObject(r14, r122, r11.zzc);
    L64:
        r6 = r6 | r222;
        goto L32
    L63:
        r9.putObject(r14, r122, zzez.zzg(r9.getObject(r14, r122), r11.zzc));
        goto L64
    L65:
        r232 = r18;
        r102 = r37;
        r83 = r182;
        r12 = r31;
        r13 = r33;
        if (r04 != 2) goto L38;
        if ((r82 & 536870912) != 0) goto L70;
        r02 = zzdt.zzg(r12, r42, r11);
    L71:
        r9.putObject(r14, r122, r11.zzc);
        goto L64
    L70:
        r02 = zzdt.zzh(r12, r42, r11);
        goto L71
    L72:
        r232 = r18;
        r102 = r37;
        r83 = r182;
        r12 = r31;
        r13 = r33;
        if (r04 != 0) goto L38;
        r02 = zzdt.zzm(r12, r42, r11);
        if (r11.zzb == 0) goto L77;
        boolean r110 = true;
    L78:
        zzhi.zzk(r14, r122, r110);
        goto L64
    L77:
        r110 = false;
        goto L78
    L79:
        r232 = r18;
        r102 = r37;
        r322 = r7;
        r172 = r182;
        r12 = r31;
        r13 = r33;
        if (r04 != 5) goto L83;
        r9.putInt(r14, r122, zzdt.zzb(r12, r42));
        r02 = r42 + 4;
    L82:
        r6 = r6 | r222;
        r7 = r322;
        r36 = r102;
        r16 = r172;
    L83:
        r53 = r42;
        goto L99
    L84:
        r232 = r18;
        r102 = r37;
        r322 = r7;
        r172 = r182;
        r12 = r31;
        r13 = r33;
        if (r04 != 1) goto L83;
        r9.putLong(r30, r122, zzdt.zzn(r12, r42));
        r02 = r42 + 8;
        goto L82
    L87:
        r232 = r18;
        r102 = r37;
        r322 = r7;
        r172 = r182;
        r12 = r31;
        r13 = r33;
        r53 = r42;
        if (r04 != 0) goto L99;
        r02 = zzdt.zzj(r12, r53, r11);
        r9.putInt(r14, r122, r11.zza);
        goto L82
    L90:
        r232 = r18;
        r102 = r37;
        r322 = r7;
        r172 = r182;
        r12 = r31;
        r13 = r33;
        r53 = r42;
        if (r04 != 0) goto L99;
        int r20 = zzdt.zzm(r12, r53, r11);
        r9.putLong(r30, r122, r11.zzb);
        r6 = r6 | r222;
        r7 = r322;
        r36 = r102;
        r16 = r172;
        r02 = r20;
        goto L33
    L93:
        r232 = r18;
        r102 = r37;
        r322 = r7;
        r172 = r182;
        r12 = r31;
        r13 = r33;
        r53 = r42;
        if (r04 != 5) goto L99;
        zzhi.zzm(r14, r122, Float.intBitsToFloat(zzdt.zzb(r12, r53)));
        r02 = r53 + 4;
        goto L82
    L96:
        r232 = r18;
        r102 = r37;
        r322 = r7;
        r172 = r182;
        r12 = r31;
        r13 = r33;
        r53 = r42;
        if (r04 != 1) goto L99;
        zzhi.zzl(r14, r122, Double.longBitsToDouble(zzdt.zzn(r12, r53)));
        r02 = r53 + 8;
        goto L82
    L100:
        r232 = r18;
        int r55 = r42;
        int r223 = r7;
        r12 = r31;
        r13 = r33;
        if (r10 != 27) goto L113;
        if (r04 != 2) goto L112;
        zzey r06 = (zzey) r9.getObject(r14, r122);
        if (r06.zzc() == true) goto L111;
        int r111 = r06.size();
        if (r111 != 0) goto L109;
        int r112 = 10;
    L110:
        r06 = r06.zzd(r112);
        r9.putObject(r14, r122, r06);
        goto L111
    L109:
        r112 = r111 + r111;
    L111:
        r16 = r182;
        r02 = zzdt.zze(r15.zzy(r37), r16, r31, r55, r33, r06, r35);
        r7 = r223;
        r22 = r232;
        r36 = r37;
        r6 = r6;
        goto L34
    L112:
        r242 = r37;
        int r252 = r6;
        int r152 = r55;
        r28 = r9;
        int r192 = r182;
        r173 = -1;
    L128:
        r84 = r34;
        r27 = r152;
    L120:
        r92 = r192;
        r7 = r223;
        r6 = r252;
        goto L132
    L113:
        r242 = r37;
        r252 = r6;
        if (r10 > 49) goto L121;
        r192 = r182;
        r173 = -1;
        r28 = r9;
        r02 = zzp(r30, r31, r55, r33, r182, r232, r04, r242, r82, r10, r122, r35);
        if (r02 == r55) goto L119;
    L117:
        r15 = this;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r35;
        r8 = r173;
        r16 = r192;
        r7 = r223;
        r22 = r232;
        r36 = r242;
        r6 = r252;
    L119:
        r84 = r34;
        r27 = r02;
        goto L120
    L121:
        r152 = r55;
        r28 = r9;
        r192 = r182;
        r173 = -1;
        if (r10 == 50) goto L124;
        r02 = zzn(r30, r31, r152, r33, r192, r232, r04, r82, r10, r122, r242, r35);
        if (r02 == r152) goto L119;
    L124:
        if (r04 != 2) goto L128;
        r02 = zzm(r30, r31, r152, r33, r242, r122, r35);
        if (r02 == r152) goto L119;
    L14:
        r232 = r18;
        r27 = r42;
        r173 = r8;
        r28 = r9;
        r242 = 0;
        r84 = r34;
        r92 = r52;
        goto L132
    L12:
        r23 = r15.zzq(r18);
        goto L11
    L7:
        r52 = r03;
        r42 = r17;
        goto L8
    L137:
        r84 = r34;
        r28 = r9;
        goto L138
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final Object zzd() {
        return ((zzeu) this.zzg).zzi(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zze(Object r6) {
        int r02 = this.zzj;
    L3:
        int r12 = this.zzk;
        if (r02 >= r12) goto L9;
        long r13 = zzv(this.zzi[r02]) & 1048575;
        Object r32 = zzhi.zzf(r6, r13);
        if (r32 == null) goto L8;
        ((zzfq) r32).zzc();
        zzhi.zzp(r6, r13, r32);
    L8:
        r02 = r02 + 1;
        goto L3
    L9:
        int r03 = this.zzi.length;
    L10:
        if (r12 >= r03) goto L12;
        this.zzl.zza(r6, this.zzi[r12]);
        r12 = r12 + 1;
        goto L10
    L12:
        this.zzm.zze(r6);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzf(Object r7, Object r8) {
        r8.getClass();
        int r02 = 0;
    L4:
        if (r02 >= this.zzc.length) goto L69;
        int r12 = zzv(r02);
        long r22 = 1048575 & r12;
        int r42 = this.zzc[r02];
        switch(zzu(r12)) {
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
        zzC(r7, r8, r02);
        goto L68
    L12:
        zzC(r7, r8, r02);
        goto L68
    L16:
        zzgj.zzi(this.zzp, r7, r8, r22);
        goto L68
    L17:
        this.zzl.zzb(r7, r8, r22);
        goto L68
    L18:
        zzB(r7, r8, r02);
        goto L68
    L40:
        zzB(r7, r8, r02);
        goto L68
    L10:
        if (zzJ(r8, r42, r02) == false) goto L68;
        zzhi.zzp(r7, r22, zzhi.zzf(r8, r22));
        zzE(r7, r42, r02);
        goto L68
    L14:
        if (zzJ(r8, r42, r02) == false) goto L68;
        zzhi.zzp(r7, r22, zzhi.zzf(r8, r22));
        zzE(r7, r42, r02);
        goto L68
    L20:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzo(r7, r22, zzhi.zzd(r8, r22));
        zzD(r7, r02);
        goto L68
    L23:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzn(r7, r22, zzhi.zzc(r8, r22));
        zzD(r7, r02);
        goto L68
    L26:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzo(r7, r22, zzhi.zzd(r8, r22));
        zzD(r7, r02);
        goto L68
    L29:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzn(r7, r22, zzhi.zzc(r8, r22));
        zzD(r7, r02);
        goto L68
    L32:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzn(r7, r22, zzhi.zzc(r8, r22));
        zzD(r7, r02);
        goto L68
    L35:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzn(r7, r22, zzhi.zzc(r8, r22));
        zzD(r7, r02);
        goto L68
    L38:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzp(r7, r22, zzhi.zzf(r8, r22));
        zzD(r7, r02);
        goto L68
    L42:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzp(r7, r22, zzhi.zzf(r8, r22));
        zzD(r7, r02);
        goto L68
    L45:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzk(r7, r22, zzhi.zzt(r8, r22));
        zzD(r7, r02);
        goto L68
    L48:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzn(r7, r22, zzhi.zzc(r8, r22));
        zzD(r7, r02);
        goto L68
    L51:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzo(r7, r22, zzhi.zzd(r8, r22));
        zzD(r7, r02);
        goto L68
    L54:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzn(r7, r22, zzhi.zzc(r8, r22));
        zzD(r7, r02);
        goto L68
    L57:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzo(r7, r22, zzhi.zzd(r8, r22));
        zzD(r7, r02);
        goto L68
    L60:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzo(r7, r22, zzhi.zzd(r8, r22));
        zzD(r7, r02);
        goto L68
    L63:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzm(r7, r22, zzhi.zzb(r8, r22));
        zzD(r7, r02);
        goto L68
    L66:
        if (zzG(r8, r02) == false) goto L68;
        zzhi.zzl(r7, r22, zzhi.zza(r8, r22));
        zzD(r7, r02);
    L68:
        r02 = r02 + 3;
        goto L4
    L69:
        zzgj.zzf(this.zzm, r7, r8);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzg(Object r9, byte[] r10, int r11, int r12, zzds r13) {
        if (this.zzh == false) goto L6;
        zzo(r9, r10, r11, r12, r13);
        return;
    L6:
        zzb(r9, r10, r11, r12, 0, r13);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzh(Object r9, Object r10) {
        int r02 = this.zzc.length;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L108;
        int r32 = zzv(r22);
        long r52 = r32 & 1048575;
        switch(zzu(r32)) {
            case 0: goto L102;
            case 1: goto L97;
            case 2: goto L92;
            case 3: goto L87;
            case 4: goto L82;
            case 5: goto L77;
            case 6: goto L72;
            case 7: goto L67;
            case 8: goto L62;
            case 9: goto L57;
            case 10: goto L52;
            case 11: goto L47;
            case 12: goto L42;
            case 13: goto L37;
            case 14: goto L32;
            case 15: goto L27;
            case 16: goto L22;
            case 17: goto L17;
            case 18: goto L13;
            case 19: goto L13;
            case 20: goto L13;
            case 21: goto L13;
            case 22: goto L13;
            case 23: goto L13;
            case 24: goto L13;
            case 25: goto L13;
            case 26: goto L13;
            case 27: goto L13;
            case 28: goto L13;
            case 29: goto L13;
            case 30: goto L13;
            case 31: goto L13;
            case 32: goto L13;
            case 33: goto L13;
            case 34: goto L13;
            case 35: goto L13;
            case 36: goto L13;
            case 37: goto L13;
            case 38: goto L13;
            case 39: goto L13;
            case 40: goto L13;
            case 41: goto L13;
            case 42: goto L13;
            case 43: goto L13;
            case 44: goto L13;
            case 45: goto L13;
            case 46: goto L13;
            case 47: goto L13;
            case 48: goto L13;
            case 49: goto L13;
            case 50: goto L12;
            case 51: goto L7;
            case 52: goto L7;
            case 53: goto L7;
            case 54: goto L7;
            case 55: goto L7;
            case 56: goto L7;
            case 57: goto L7;
            case 58: goto L7;
            case 59: goto L7;
            case 60: goto L7;
            case 61: goto L7;
            case 62: goto L7;
            case 63: goto L7;
            case 64: goto L7;
            case 65: goto L7;
            case 66: goto L7;
            case 67: goto L7;
            case 68: goto L7;
            default: goto L105;
        };
    L7:
        long r33 = zzs(r22) & 1048575;
        if (zzhi.zzc(r9, r33) != zzhi.zzc(r10, r33)) goto L106;
        if (zzgj.zzh(zzhi.zzf(r9, r52), zzhi.zzf(r10, r52)) == true) goto L105;
    L106:
        return false;
    L12:
        boolean r34 = zzgj.zzh(zzhi.zzf(r9, r52), zzhi.zzf(r10, r52));
    L14:
        if (r34 == true) goto L105;
    L13:
        r34 = zzgj.zzh(zzhi.zzf(r9, r52), zzhi.zzf(r10, r52));
        goto L14
    L17:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzgj.zzh(zzhi.zzf(r9, r52), zzhi.zzf(r10, r52)) == false) goto L106;
    L22:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzd(r9, r52) != zzhi.zzd(r10, r52)) goto L106;
    L27:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzc(r9, r52) != zzhi.zzc(r10, r52)) goto L106;
    L32:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzd(r9, r52) != zzhi.zzd(r10, r52)) goto L106;
    L37:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzc(r9, r52) != zzhi.zzc(r10, r52)) goto L106;
    L42:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzc(r9, r52) != zzhi.zzc(r10, r52)) goto L106;
    L47:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzc(r9, r52) != zzhi.zzc(r10, r52)) goto L106;
    L52:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzgj.zzh(zzhi.zzf(r9, r52), zzhi.zzf(r10, r52)) == false) goto L106;
    L57:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzgj.zzh(zzhi.zzf(r9, r52), zzhi.zzf(r10, r52)) == false) goto L106;
    L62:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzgj.zzh(zzhi.zzf(r9, r52), zzhi.zzf(r10, r52)) == false) goto L106;
    L67:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzt(r9, r52) != zzhi.zzt(r10, r52)) goto L106;
    L72:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzc(r9, r52) != zzhi.zzc(r10, r52)) goto L106;
    L77:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzd(r9, r52) != zzhi.zzd(r10, r52)) goto L106;
    L82:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzc(r9, r52) != zzhi.zzc(r10, r52)) goto L106;
    L87:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzd(r9, r52) != zzhi.zzd(r10, r52)) goto L106;
    L92:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (zzhi.zzd(r9, r52) != zzhi.zzd(r10, r52)) goto L106;
    L97:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (Float.floatToIntBits(zzhi.zzb(r9, r52)) != Float.floatToIntBits(zzhi.zzb(r10, r52))) goto L106;
    L102:
        if (zzF(r9, r10, r22) == false) goto L106;
        if (Double.doubleToLongBits(zzhi.zza(r9, r52)) != Double.doubleToLongBits(zzhi.zza(r10, r52))) goto L106;
    L105:
        r22 = r22 + 3;
        goto L3
    L108:
        if (this.zzm.zza(r9).equals(this.zzm.zza(r10)) == true) goto L110;
        return false;
    L110:
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzi(Object r18) {
        int r02 = 1048575;
        int r12 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.zzj) goto L57;
        int r11 = this.zzi[r10];
        int r122 = this.zzc[r11];
        int r13 = zzv(r11);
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
    L17:
        int r03 = zzu(r13);
        if (r03 == 9) goto L52;
        if (r03 == 17) goto L52;
        if (r03 != 27) goto L24;
    L42:
        List r04 = (List) zzhi.zzf(r18, r13 & 1048575);
        if (r04.isEmpty() == true) goto L56;
        zzgh r17 = zzy(r11);
        int r23 = 0;
    L46:
        if (r23 >= r04.size()) goto L56;
        if (r17.zzi(r04.get(r23)) == false) goto L49;
        r23 = r23 + 1;
        goto L46
    L49:
        return false;
    L56:
        r10 = r10 + 1;
        r02 = r15;
        r12 = r16;
        goto L4
    L24:
        if (r03 == 60) goto L38;
        if (r03 == 68) goto L38;
        if (r03 == 49) goto L42;
        if (r03 != 50) goto L56;
        if (((zzfq) zzhi.zzf(r18, r13 & 1048575)).isEmpty() == true) goto L56;
        zzfp r05 = (zzfp) zzz(r11);
        throw null;
    L38:
        if (zzJ(r18, r122, r11) == false) goto L56;
        if (zzI(r18, r13, zzy(r11)) == true) goto L56;
        return false;
    L52:
        if (zzH(r18, r11, r15, r16, r14) == false) goto L56;
        if (zzI(r18, r13, zzy(r11)) == true) goto L56;
        return false;
    L14:
        if (zzH(r18, r11, r15, r16, r14) == true) goto L17;
        return false;
    L10:
        r15 = r02;
        r16 = r12;
        goto L12
    L57:
        return true;
    }
}
