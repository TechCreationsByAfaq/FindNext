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
public final class zzhh implements zzgx {
    public static final zzhh zza = null;

    static {
        zza = new zzhh();
    }

    private zzhh() {
    }

    private final Object zzb(Object r9, Object r10) {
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
        boolean r42 = r9 instanceof Float;
        if (r42 == true) goto L25;
    L27:
        boolean r52 = r9 instanceof Double;
        if (r52 == true) goto L30;
    L32:
        int r7 = 0;
        if ((r9 instanceof String) == true) goto L35;
    L46:
        if (r02 == true) goto L48;
    L53:
        if (r12 == true) goto L55;
    L60:
        if (r22 == true) goto L62;
    L67:
        if (r32 == true) goto L69;
    L74:
        if (r42 == true) goto L76;
    L81:
        if (r52 == true) goto L83;
    L88:
        boolean r03 = r9 instanceof byte[];
        if (r03 == true) goto L91;
    L96:
        boolean r13 = r9 instanceof short[];
        if (r13 == true) goto L99;
    L104:
        boolean r23 = r9 instanceof int[];
        if (r23 == true) goto L107;
    L112:
        boolean r33 = r9 instanceof long[];
        if (r33 == true) goto L115;
    L120:
        boolean r43 = r9 instanceof float[];
        if (r43 == true) goto L123;
    L128:
        boolean r53 = r9 instanceof double[];
        if (r53 == true) goto L131;
    L136:
        if (r03 == true) goto L138;
    L144:
        if (r13 == true) goto L146;
    L152:
        if (r23 == true) goto L154;
    L160:
        if (r33 == true) goto L162;
    L168:
        if (r43 == true) goto L170;
    L176:
        if (r53 == false) goto L186;
        if ((r10 instanceof double[]) == false) goto L186;
        double[] r92 = (double[]) r9;
        int r04 = r92.length;
        double[] r102 = (double[]) r10;
        zzgw.zza(this, r04, r102.length);
        g r05 = AbstractC0984a.X(0, r04);
        ArrayList r14 = new ArrayList(AbstractC1547m.i0(r05));
        Iterator r06 = r05.iterator();
    L181:
        if (((f) r06).f2836c == false) goto L184;
        int r24 = ((f) r06).b();
        r14.add(Double.valueOf(r92[r24] % r102[r24]));
        goto L181
    L184:
        return r14.toArray(new Double[0]);
    L186:
        throw new zzce(4, 5, null);
    L170:
        if ((r10 instanceof float[]) == false) goto L176;
        float[] r93 = (float[]) r9;
        int r07 = r93.length;
        float[] r103 = (float[]) r10;
        zzgw.zza(this, r07, r103.length);
        g r08 = AbstractC0984a.X(0, r07);
        ArrayList r15 = new ArrayList(AbstractC1547m.i0(r08));
        Iterator r09 = r08.iterator();
    L173:
        if (((f) r09).f2836c == false) goto L231;
        int r25 = ((f) r09).b();
        r15.add(Float.valueOf(r93[r25] % r103[r25]));
        goto L173
    L231:
        return r15.toArray(new Float[0]);
    L162:
        if ((r10 instanceof long[]) == false) goto L168;
        long[] r94 = (long[]) r9;
        int r010 = r94.length;
        long[] r104 = (long[]) r10;
        zzgw.zza(this, r010, r104.length);
        g r011 = AbstractC0984a.X(0, r010);
        ArrayList r16 = new ArrayList(AbstractC1547m.i0(r011));
        Iterator r012 = r011.iterator();
    L165:
        if (((f) r012).f2836c == false) goto L230;
        int r26 = ((f) r012).b();
        r16.add(Long.valueOf(r94[r26] % r104[r26]));
        goto L165
    L230:
        return r16.toArray(new Long[0]);
    L154:
        if ((r10 instanceof int[]) == false) goto L160;
        int[] r95 = (int[]) r9;
        int r013 = r95.length;
        int[] r105 = (int[]) r10;
        zzgw.zza(this, r013, r105.length);
        g r014 = AbstractC0984a.X(0, r013);
        ArrayList r17 = new ArrayList(AbstractC1547m.i0(r014));
        Iterator r015 = r014.iterator();
    L157:
        if (((f) r015).f2836c == false) goto L229;
        int r27 = ((f) r015).b();
        r17.add(Integer.valueOf(r95[r27] % r105[r27]));
        goto L157
    L229:
        return r17.toArray(new Integer[0]);
    L146:
        if ((r10 instanceof short[]) == false) goto L152;
        short[] r96 = (short[]) r9;
        int r016 = r96.length;
        short[] r106 = (short[]) r10;
        zzgw.zza(this, r016, r106.length);
        g r017 = AbstractC0984a.X(0, r016);
        ArrayList r18 = new ArrayList(AbstractC1547m.i0(r017));
        Iterator r018 = r017.iterator();
    L149:
        if (((f) r018).f2836c == false) goto L228;
        int r28 = ((f) r018).b();
        r18.add(Integer.valueOf(r96[r28] % r106[r28]));
        goto L149
    L228:
        return r18.toArray(new Integer[0]);
    L138:
        if ((r10 instanceof byte[]) == false) goto L144;
        byte[] r97 = (byte[]) r9;
        int r019 = r97.length;
        byte[] r107 = (byte[]) r10;
        zzgw.zza(this, r019, r107.length);
        g r020 = AbstractC0984a.X(0, r019);
        ArrayList r19 = new ArrayList(AbstractC1547m.i0(r020));
        Iterator r021 = r020.iterator();
    L141:
        if (((f) r021).f2836c == false) goto L227;
        int r29 = ((f) r021).b();
        r19.add(Integer.valueOf(r97[r29] % r107[r29]));
        goto L141
    L227:
        return r19.toArray(new Integer[0]);
    L131:
        if ((r10 instanceof Double) == false) goto L136;
        double[] r98 = (double[]) r9;
        int r022 = r98.length;
        ArrayList r110 = new ArrayList(r022);
        int r210 = 0;
    L133:
        if (r210 >= r022) goto L226;
        r110.add(Double.valueOf(r98[r210] % ((Number) r10).doubleValue()));
        r210 = r210 + 1;
        goto L133
    L226:
        return r110.toArray(new Double[0]);
    L123:
        if ((r10 instanceof Float) == false) goto L128;
        float[] r99 = (float[]) r9;
        int r023 = r99.length;
        ArrayList r111 = new ArrayList(r023);
        int r211 = 0;
    L125:
        if (r211 >= r023) goto L225;
        r111.add(Float.valueOf(r99[r211] % ((Number) r10).floatValue()));
        r211 = r211 + 1;
        goto L125
    L225:
        return r111.toArray(new Float[0]);
    L115:
        if ((r10 instanceof Long) == false) goto L120;
        long[] r910 = (long[]) r9;
        int r024 = r910.length;
        ArrayList r112 = new ArrayList(r024);
        int r212 = 0;
    L117:
        if (r212 >= r024) goto L224;
        r112.add(Long.valueOf(r910[r212] % ((Number) r10).longValue()));
        r212 = r212 + 1;
        goto L117
    L224:
        return r112.toArray(new Long[0]);
    L107:
        if ((r10 instanceof Integer) == false) goto L112;
        int[] r911 = (int[]) r9;
        int r025 = r911.length;
        ArrayList r113 = new ArrayList(r025);
    L109:
        if (r7 >= r025) goto L223;
        r113.add(Integer.valueOf(r911[r7] % ((Number) r10).intValue()));
        r7 = r7 + 1;
        goto L109
    L223:
        return AbstractC1545k.I0(r113);
    L99:
        if ((r10 instanceof Short) == false) goto L104;
        short[] r912 = (short[]) r9;
        int r026 = r912.length;
        ArrayList r114 = new ArrayList(r026);
        int r213 = 0;
    L101:
        if (r213 >= r026) goto L222;
        r114.add(Integer.valueOf(r912[r213] % ((Number) r10).intValue()));
        r213 = r213 + 1;
        goto L101
    L222:
        return r114.toArray(new Integer[0]);
    L91:
        if ((r10 instanceof Byte) == false) goto L96;
        byte[] r913 = (byte[]) r9;
        int r027 = r913.length;
        ArrayList r115 = new ArrayList(r027);
        int r214 = 0;
    L93:
        if (r214 >= r027) goto L221;
        r115.add(Integer.valueOf(r913[r214] % ((Number) r10).intValue()));
        r214 = r214 + 1;
        goto L93
    L221:
        return r115.toArray(new Integer[0]);
    L83:
        if ((r10 instanceof double[]) == false) goto L88;
        double[] r108 = (double[]) r10;
        int r028 = r108.length;
        ArrayList r116 = new ArrayList(r028);
        int r215 = 0;
    L85:
        if (r215 >= r028) goto L220;
        r116.add(Double.valueOf(r108[r215] % ((Number) r9).doubleValue()));
        r215 = r215 + 1;
        goto L85
    L220:
        return r116.toArray(new Double[0]);
    L76:
        if ((r10 instanceof float[]) == false) goto L81;
        float[] r109 = (float[]) r10;
        int r029 = r109.length;
        ArrayList r117 = new ArrayList(r029);
        int r216 = 0;
    L78:
        if (r216 >= r029) goto L219;
        r117.add(Float.valueOf(r109[r216] % ((Number) r9).floatValue()));
        r216 = r216 + 1;
        goto L78
    L219:
        return r117.toArray(new Float[0]);
    L69:
        if ((r10 instanceof long[]) == false) goto L74;
        long[] r1010 = (long[]) r10;
        int r030 = r1010.length;
        ArrayList r118 = new ArrayList(r030);
        int r217 = 0;
    L71:
        if (r217 >= r030) goto L218;
        r118.add(Long.valueOf(r1010[r217] % ((Number) r9).longValue()));
        r217 = r217 + 1;
        goto L71
    L218:
        return r118.toArray(new Long[0]);
    L62:
        if ((r10 instanceof int[]) == false) goto L67;
        int[] r1011 = (int[]) r10;
        int r031 = r1011.length;
        ArrayList r119 = new ArrayList(r031);
        int r218 = 0;
    L64:
        if (r218 >= r031) goto L217;
        r119.add(Integer.valueOf(r1011[r218] % ((Number) r9).intValue()));
        r218 = r218 + 1;
        goto L64
    L217:
        return r119.toArray(new Integer[0]);
    L55:
        if ((r10 instanceof short[]) == false) goto L60;
        short[] r1012 = (short[]) r10;
        int r032 = r1012.length;
        ArrayList r120 = new ArrayList(r032);
        int r219 = 0;
    L57:
        if (r219 >= r032) goto L216;
        r120.add(Integer.valueOf(r1012[r219] % ((Number) r9).intValue()));
        r219 = r219 + 1;
        goto L57
    L216:
        return r120.toArray(new Integer[0]);
    L48:
        if ((r10 instanceof byte[]) == false) goto L53;
        byte[] r1013 = (byte[]) r10;
        int r033 = r1013.length;
        ArrayList r121 = new ArrayList(r033);
        int r220 = 0;
    L50:
        if (r220 >= r033) goto L215;
        r121.add(Integer.valueOf(r1013[r220] % ((Number) r9).intValue()));
        r220 = r220 + 1;
        goto L50
    L215:
        return r121.toArray(new Integer[0]);
    L35:
        if ((r10 instanceof Byte) == false) goto L41;
        byte[] r914 = ((String) r9).getBytes(a.f3495a);
        int r122 = r914.length;
        ArrayList r034 = new ArrayList(r122);
    L37:
        if (r7 >= r122) goto L213;
        r034.add(Byte.valueOf((byte) (r914[r7] % ((Number) r10).intValue())));
        r7 = r7 + 1;
        goto L37
    L213:
        return new String(AbstractC1545k.G0(r034), a.f3495a);
    L41:
        if ((r10 instanceof Integer) == false) goto L46;
        char[] r915 = ((String) r9).toCharArray();
        int r123 = r915.length;
        ArrayList r035 = new ArrayList(r123);
    L43:
        if (r7 >= r123) goto L214;
        r035.add(Integer.valueOf(r915[r7] % ((Number) r10).intValue()));
        r7 = r7 + 1;
        goto L43
    L214:
        return AbstractC1545k.I0(r035);
    L30:
        if ((r10 instanceof Double) == false) goto L32;
        return Double.valueOf(((Number) r9).doubleValue() % ((Number) r10).doubleValue());
    L25:
        if ((r10 instanceof Float) == false) goto L27;
        return Float.valueOf(((Number) r9).floatValue() % ((Number) r10).floatValue());
    L20:
        if ((r10 instanceof Long) == false) goto L22;
        return Long.valueOf(((Number) r9).longValue() % ((Number) r10).longValue());
    L15:
        if ((r10 instanceof Integer) == false) goto L17;
        return Integer.valueOf(((Number) r9).intValue() % ((Number) r10).intValue());
    L10:
        if ((r10 instanceof Short) == false) goto L12;
        return Integer.valueOf(((Number) r9).intValue() % ((Number) r10).intValue());
    L5:
        if ((r10 instanceof Byte) == false) goto L7;
        return Integer.valueOf(((Number) r9).intValue() % ((Number) r10).intValue());
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r7, zzgd r8, zzue... r9) {
        if (r9.length != 2) goto L23;
        Object r02 = r8.zzc().zza(r9[0]);
        if (true == (r02 instanceof Object)) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L21;
        Object r92 = r8.zzc().zza(r9[1]);
        if (true == (r92 instanceof Object)) goto L12;
        r92 = null;
    L12:
        if (r92 == null) goto L19;
        r8.zzc().zze(r7, zzb(r02, r92));     // Catch: ArithmeticException -> L15
        return;
    L15:
        e = move-exception;
        throw new zzce(4, 6, e);
    L19:
        throw new zzce(4, 5, null);
    L21:
        throw new zzce(4, 5, null);
    L23:
        throw new zzce(4, 3, null);
    }
}
