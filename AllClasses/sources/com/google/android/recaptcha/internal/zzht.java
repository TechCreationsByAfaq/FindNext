package com.google.android.recaptcha.internal;

import H5.f;
import H5.g;
import K5.a;
import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Iterator;
import p5.AbstractC1545k;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class zzht implements zzgx {
    public static final zzht zza = null;

    static {
        zza = new zzht();
    }

    private zzht() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        if (r9.length != 2) goto L20;
        Object r02 = r8.zzc().zza(r9[0]);
        if (true == (r02 instanceof Object)) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L18;
        Object r92 = r8.zzc().zza(r9[1]);
        if (true == (r92 instanceof Object)) goto L12;
        r92 = null;
    L12:
        if (r92 == null) goto L16;
        r8.zzc().zze(r7, zzb(r02, r92));
        return;
    L16:
        throw new zzce(4, 5, null);
    L18:
        throw new zzce(4, 5, null);
    L20:
        throw new zzce(4, 3, null);
    }

    public final Object zzb(Object r9, Object r10) {
        boolean r02 = r9 instanceof Byte;
        if (r02 == true) goto L5;
    L7:
        boolean r12 = r9 instanceof Short;
        if (r12 == true) goto L10;
    L12:
        boolean r22 = r9 instanceof Integer;
        if (r22 == true) goto L15;
    L17:
        boolean r32 = r9 instanceof Long;
        if (r32 == true) goto L20;
    L22:
        int r52 = 0;
        if ((r9 instanceof String) == true) goto L25;
    L36:
        if (r02 == true) goto L38;
    L43:
        if (r12 == true) goto L45;
    L50:
        if (r22 == true) goto L52;
    L57:
        if (r32 == true) goto L59;
    L64:
        boolean r03 = r9 instanceof byte[];
        if (r03 == true) goto L67;
    L72:
        boolean r13 = r9 instanceof short[];
        if (r13 == true) goto L75;
    L80:
        boolean r23 = r9 instanceof int[];
        if (r23 == true) goto L83;
    L88:
        boolean r33 = r9 instanceof long[];
        if (r33 == true) goto L91;
    L96:
        if (r03 == true) goto L98;
    L104:
        if (r13 == true) goto L106;
    L112:
        if (r23 == true) goto L114;
    L120:
        if (r33 == false) goto L130;
        if ((r10 instanceof long[]) == false) goto L130;
        long[] r92 = (long[]) r9;
        int r04 = r92.length;
        long[] r102 = (long[]) r10;
        zzgw.zza(this, r04, r102.length);
        g r05 = AbstractC0984a.X(0, r04);
        ArrayList r14 = new ArrayList(AbstractC1547m.i0(r05));
        Iterator r06 = r05.iterator();
    L125:
        if (((f) r06).f2836c == false) goto L128;
        int r24 = ((f) r06).b();
        r14.add(Long.valueOf(r92[r24] ^ r102[r24]));
        goto L125
    L128:
        return r14.toArray(new Long[0]);
    L130:
        throw new zzce(4, 5, null);
    L114:
        if ((r10 instanceof int[]) == false) goto L120;
        int[] r93 = (int[]) r9;
        int r07 = r93.length;
        int[] r103 = (int[]) r10;
        zzgw.zza(this, r07, r103.length);
        g r08 = AbstractC0984a.X(0, r07);
        ArrayList r15 = new ArrayList(AbstractC1547m.i0(r08));
        Iterator r09 = r08.iterator();
    L117:
        if (((f) r09).f2836c == false) goto L161;
        int r25 = ((f) r09).b();
        r15.add(Integer.valueOf(r103[r25] ^ r93[r25]));
        goto L117
    L161:
        return r15.toArray(new Integer[0]);
    L106:
        if ((r10 instanceof short[]) == false) goto L112;
        short[] r94 = (short[]) r9;
        int r010 = r94.length;
        short[] r104 = (short[]) r10;
        zzgw.zza(this, r010, r104.length);
        g r011 = AbstractC0984a.X(0, r010);
        ArrayList r16 = new ArrayList(AbstractC1547m.i0(r011));
        Iterator r012 = r011.iterator();
    L109:
        if (((f) r012).f2836c == false) goto L160;
        int r26 = ((f) r012).b();
        r16.add(Short.valueOf((short) (r104[r26] ^ r94[r26])));
        goto L109
    L160:
        return r16.toArray(new Short[0]);
    L98:
        if ((r10 instanceof byte[]) == false) goto L104;
        byte[] r95 = (byte[]) r9;
        int r013 = r95.length;
        byte[] r105 = (byte[]) r10;
        zzgw.zza(this, r013, r105.length);
        g r014 = AbstractC0984a.X(0, r013);
        ArrayList r17 = new ArrayList(AbstractC1547m.i0(r014));
        Iterator r015 = r014.iterator();
    L101:
        if (((f) r015).f2836c == false) goto L159;
        int r27 = ((f) r015).b();
        r17.add(Byte.valueOf((byte) (r105[r27] ^ r95[r27])));
        goto L101
    L159:
        return r17.toArray(new Byte[0]);
    L91:
        if ((r10 instanceof Long) == false) goto L96;
        long[] r96 = (long[]) r9;
        int r016 = r96.length;
        ArrayList r18 = new ArrayList(r016);
        int r28 = 0;
    L93:
        if (r28 >= r016) goto L158;
        r18.add(Long.valueOf(r96[r28] ^ ((Number) r10).longValue()));
        r28 = r28 + 1;
        goto L93
    L158:
        return r18.toArray(new Long[0]);
    L83:
        if ((r10 instanceof Integer) == false) goto L88;
        int[] r97 = (int[]) r9;
        int r017 = r97.length;
        ArrayList r19 = new ArrayList(r017);
        int r29 = 0;
    L85:
        if (r29 >= r017) goto L157;
        r19.add(Integer.valueOf(r97[r29] ^ ((Number) r10).intValue()));
        r29 = r29 + 1;
        goto L85
    L157:
        return r19.toArray(new Integer[0]);
    L75:
        if ((r10 instanceof Short) == false) goto L80;
        short[] r98 = (short[]) r9;
        int r018 = r98.length;
        ArrayList r110 = new ArrayList(r018);
        int r210 = 0;
    L77:
        if (r210 >= r018) goto L156;
        r110.add(Short.valueOf((short) (r98[r210] ^ ((Number) r10).shortValue())));
        r210 = r210 + 1;
        goto L77
    L156:
        return r110.toArray(new Short[0]);
    L67:
        if ((r10 instanceof Byte) == false) goto L72;
        byte[] r99 = (byte[]) r9;
        int r019 = r99.length;
        ArrayList r111 = new ArrayList(r019);
        int r211 = 0;
    L69:
        if (r211 >= r019) goto L155;
        r111.add(Byte.valueOf((byte) (r99[r211] ^ ((Number) r10).byteValue())));
        r211 = r211 + 1;
        goto L69
    L155:
        return r111.toArray(new Byte[0]);
    L59:
        if ((r10 instanceof long[]) == false) goto L64;
        long[] r106 = (long[]) r10;
        int r020 = r106.length;
        ArrayList r112 = new ArrayList(r020);
        int r212 = 0;
    L61:
        if (r212 >= r020) goto L154;
        r112.add(Long.valueOf(r106[r212] ^ ((Number) r9).longValue()));
        r212 = r212 + 1;
        goto L61
    L154:
        return r112.toArray(new Long[0]);
    L52:
        if ((r10 instanceof int[]) == false) goto L57;
        int[] r107 = (int[]) r10;
        int r021 = r107.length;
        ArrayList r113 = new ArrayList(r021);
        int r213 = 0;
    L54:
        if (r213 >= r021) goto L153;
        r113.add(Integer.valueOf(r107[r213] ^ ((Number) r9).intValue()));
        r213 = r213 + 1;
        goto L54
    L153:
        return r113.toArray(new Integer[0]);
    L45:
        if ((r10 instanceof short[]) == false) goto L50;
        short[] r108 = (short[]) r10;
        int r022 = r108.length;
        ArrayList r114 = new ArrayList(r022);
        int r214 = 0;
    L47:
        if (r214 >= r022) goto L152;
        r114.add(Short.valueOf((short) (r108[r214] ^ ((Number) r9).shortValue())));
        r214 = r214 + 1;
        goto L47
    L152:
        return r114.toArray(new Short[0]);
    L38:
        if ((r10 instanceof byte[]) == false) goto L43;
        byte[] r109 = (byte[]) r10;
        int r023 = r109.length;
        ArrayList r115 = new ArrayList(r023);
        int r215 = 0;
    L40:
        if (r215 >= r023) goto L151;
        r115.add(Byte.valueOf((byte) (r109[r215] ^ ((Number) r9).byteValue())));
        r215 = r215 + 1;
        goto L40
    L151:
        return r115.toArray(new Byte[0]);
    L25:
        if ((r10 instanceof Byte) == false) goto L31;
        byte[] r910 = ((String) r9).getBytes(a.f3495a);
        int r116 = r910.length;
        ArrayList r024 = new ArrayList(r116);
    L27:
        if (r52 >= r116) goto L149;
        r024.add(Byte.valueOf((byte) (r910[r52] ^ ((Number) r10).byteValue())));
        r52 = r52 + 1;
        goto L27
    L149:
        return AbstractC1545k.G0(r024);
    L31:
        if ((r10 instanceof Integer) == false) goto L36;
        char[] r911 = ((String) r9).toCharArray();
        int r117 = r911.length;
        ArrayList r025 = new ArrayList(r117);
    L33:
        if (r52 >= r117) goto L150;
        r025.add(Integer.valueOf(r911[r52] ^ ((Number) r10).intValue()));
        r52 = r52 + 1;
        goto L33
    L150:
        return AbstractC1545k.I0(r025);
    L20:
        if ((r10 instanceof Long) == false) goto L22;
        return Long.valueOf(((Number) r10).longValue() ^ ((Number) r9).longValue());
    L15:
        if ((r10 instanceof Integer) == false) goto L17;
        return Integer.valueOf(((Number) r9).intValue() ^ ((Number) r10).intValue());
    L10:
        if ((r10 instanceof Short) == false) goto L12;
        return Short.valueOf((short) (((Number) r9).shortValue() ^ ((Number) r10).shortValue()));
    L5:
        if ((r10 instanceof Byte) == false) goto L7;
        return Byte.valueOf((byte) (((Number) r9).byteValue() ^ ((Number) r10).byteValue()));
    }
}
