package com.google.android.recaptcha.internal;

import K5.a;
import java.util.Collection;
import p5.AbstractC1544j;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class zzgp implements zzgx {
    public static final zzgp zza = null;

    static {
        zza = new zzgp();
    }

    private zzgp() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int r12, zzgd r13, zzue... r14) {
        if (r14.length != 1) goto L74;
        int r42 = 0;
        Object r142 = r13.zzc().zza(r14[0]);
        if (true == (r142 instanceof Object)) goto L8;
        r142 = null;
    L8:
        if (r142 == null) goto L72;
        if ((r142 instanceof int[]) == false) goto L19;
        int[] r143 = (int[]) r142;
        StringBuilder r02 = new StringBuilder();
        r02.append("[");
        int r15 = r143.length;
        int r22 = 0;
    L12:
        if (r42 >= r15) goto L17;
        int r52 = r143[r42];
        r22 = r22 + 1;
        if (r22 <= 1) goto L16;
        r02.append(",");
    L16:
        r02.append(String.valueOf(r52));
        r42 = r42 + 1;
        goto L12
    L17:
        r02.append("]");
        String r144 = r02.toString();
    L67:
        r13.zzc().zze(r12, r144);
        return;
    L19:
        if ((r142 instanceof byte[]) == false) goto L23;
        String r03 = new String((byte[]) r142, a.f3495a);
    L21:
        r144 = r03;
        goto L67
    L23:
        if ((r142 instanceof long[]) == false) goto L32;
        long[] r145 = (long[]) r142;
        StringBuilder r04 = new StringBuilder();
        r04.append("[");
        int r16 = r145.length;
        int r23 = 0;
    L25:
        if (r42 >= r16) goto L30;
        long r9 = r145[r42];
        r23 = r23 + 1;
        if (r23 <= 1) goto L29;
        r04.append(",");
    L29:
        r04.append(String.valueOf(r9));
        r42 = r42 + 1;
        goto L25
    L30:
        r04.append("]");
        r144 = r04.toString();
        goto L67
    L32:
        if ((r142 instanceof short[]) == false) goto L41;
        short[] r146 = (short[]) r142;
        StringBuilder r05 = new StringBuilder();
        r05.append("[");
        int r17 = r146.length;
        int r24 = 0;
    L34:
        if (r42 >= r17) goto L39;
        short r53 = r146[r42];
        r24 = r24 + 1;
        if (r24 <= 1) goto L38;
        r05.append(",");
    L38:
        r05.append(String.valueOf(r53));
        r42 = r42 + 1;
        goto L34
    L39:
        r05.append("]");
        r144 = r05.toString();
        goto L67
    L41:
        if ((r142 instanceof float[]) == false) goto L50;
        float[] r147 = (float[]) r142;
        StringBuilder r06 = new StringBuilder();
        r06.append("[");
        int r18 = r147.length;
        int r25 = 0;
    L43:
        if (r42 >= r18) goto L48;
        float r54 = r147[r42];
        r25 = r25 + 1;
        if (r25 <= 1) goto L47;
        r06.append(",");
    L47:
        r06.append(String.valueOf(r54));
        r42 = r42 + 1;
        goto L43
    L48:
        r06.append("]");
        r144 = r06.toString();
        goto L67
    L50:
        if ((r142 instanceof double[]) == false) goto L59;
        double[] r148 = (double[]) r142;
        StringBuilder r07 = new StringBuilder();
        r07.append("[");
        int r19 = r148.length;
        int r26 = 0;
    L52:
        if (r42 >= r19) goto L57;
        double r92 = r148[r42];
        r26 = r26 + 1;
        if (r26 <= 1) goto L56;
        r07.append(",");
    L56:
        r07.append(String.valueOf(r92));
        r42 = r42 + 1;
        goto L52
    L57:
        r07.append("]");
        r144 = r07.toString();
        goto L67
    L59:
        if ((r142 instanceof char[]) == false) goto L62;
        r03 = new String((char[]) r142);
        goto L21
    L62:
        if ((r142 instanceof Object[]) == false) goto L65;
        r144 = AbstractC1544j.h0(56, (Object[]) r142);
        goto L67
    L65:
        if ((r142 instanceof Collection) == false) goto L70;
        r144 = AbstractC1545k.z0((Iterable) r142, ",", "[", "]", null, 56);
        goto L67
    L70:
        throw new zzce(4, 5, null);
    L72:
        throw new zzce(4, 5, null);
    L74:
        throw new zzce(4, 3, null);
    }
}
