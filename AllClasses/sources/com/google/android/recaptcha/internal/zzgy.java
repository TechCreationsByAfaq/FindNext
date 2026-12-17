package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;
import p5.AbstractC1547m;
import p5.C1553s;
import v0.c;

/* loaded from: classes.dex */
public final class zzgy implements zzgx {
    public static final zzgy zza = null;

    static {
        zza = new zzgy();
    }

    private zzgy() {
    }

    private static final List zzc(Object r52) {
        boolean r02 = r52 instanceof byte[];
        C1553s r12 = C1553s.f14914a;
        int r22 = 0;
        if (r02 == false) goto L12;
        byte[] r53 = (byte[]) r52;
        l.g(r53, "<this>");
        int r03 = r53.length;
        if (r03 == 0) goto L58;
        if (r03 == 1) goto L59;
        ArrayList r13 = new ArrayList(r53.length);
        int r04 = r53.length;
    L8:
        if (r22 >= r04) goto L67;
        r13.add(Byte.valueOf(r53[r22]));
        r22 = r22 + 1;
        goto L8
    L67:
        return r13;
    L59:
        return c.W(Byte.valueOf(r53[0]));
    L58:
        return r12;
    L12:
        if ((r52 instanceof short[]) == false) goto L21;
        short[] r54 = (short[]) r52;
        l.g(r54, "<this>");
        int r05 = r54.length;
        if (r05 == 0) goto L60;
        if (r05 == 1) goto L61;
        ArrayList r14 = new ArrayList(r54.length);
        int r06 = r54.length;
    L17:
        if (r22 >= r06) goto L68;
        r14.add(Short.valueOf(r54[r22]));
        r22 = r22 + 1;
        goto L17
    L68:
        return r14;
    L61:
        return c.W(Short.valueOf(r54[0]));
    L60:
        return r12;
    L21:
        if ((r52 instanceof int[]) == false) goto L30;
        int[] r55 = (int[]) r52;
        l.g(r55, "<this>");
        int r07 = r55.length;
        if (r07 == 0) goto L62;
        if (r07 == 1) goto L63;
        ArrayList r15 = new ArrayList(r55.length);
        int r08 = r55.length;
    L26:
        if (r22 >= r08) goto L69;
        r15.add(Integer.valueOf(r55[r22]));
        r22 = r22 + 1;
        goto L26
    L69:
        return r15;
    L63:
        return c.W(Integer.valueOf(r55[0]));
    L62:
        return r12;
    L30:
        if ((r52 instanceof long[]) == false) goto L33;
        return AbstractC1544j.j0((long[]) r52);
    L33:
        if ((r52 instanceof float[]) == false) goto L42;
        float[] r56 = (float[]) r52;
        l.g(r56, "<this>");
        int r09 = r56.length;
        if (r09 == 0) goto L65;
        if (r09 == 1) goto L66;
        ArrayList r16 = new ArrayList(r56.length);
        int r010 = r56.length;
    L38:
        if (r22 >= r010) goto L70;
        r16.add(Float.valueOf(r56[r22]));
        r22 = r22 + 1;
        goto L38
    L70:
        return r16;
    L66:
        return c.W(Float.valueOf(r56[0]));
    L65:
        return r12;
    L42:
        if ((r52 instanceof double[]) == true) goto L45;
        return null;
    L45:
        double[] r57 = (double[]) r52;
        l.g(r57, "<this>");
        int r011 = r57.length;
        if (r011 == 0) goto L71;
        if (r011 == 1) goto L52;
        ArrayList r17 = new ArrayList(r57.length);
        int r012 = r57.length;
    L49:
        if (r22 >= r012) goto L72;
        r17.add(Double.valueOf(r57[r22]));
        r22 = r22 + 1;
        goto L49
    L72:
        return r17;
    L52:
        return c.W(Double.valueOf(r57[0]));
    L71:
        return r12;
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
        List r02 = zzc(r9);
        List r12 = zzc(r10);
        int r32 = 0;
        if ((r9 instanceof Number) == true) goto L5;
    L13:
        if (r02 != null) goto L15;
    L21:
        if (r02 == null) goto L29;
        if (r12 == null) goto L29;
        zzgw.zza(this, r02.size(), r12.size());
        int r92 = r02.size();
        Double[] r102 = new Double[r92];
    L24:
        if (r32 >= r92) goto L27;
        r102[r32] = Double.valueOf(Math.pow(((Number) r02.get(r32)).doubleValue(), ((Number) r12.get(r32)).doubleValue()));
        r32 = r32 + 1;
        goto L24
    L27:
        return r102;
    L29:
        throw new zzce(4, 5, null);
    L15:
        if ((r10 instanceof Number) == false) goto L21;
        ArrayList r93 = new ArrayList(AbstractC1547m.i0(r02));
        Iterator r03 = r02.iterator();
    L18:
        if (r03.hasNext() == false) goto L35;
        r93.add(Double.valueOf(Math.pow(((Number) r03.next()).doubleValue(), ((Number) r10).doubleValue())));
        goto L18
    L35:
        return r93.toArray(new Double[0]);
    L5:
        if ((r10 instanceof Number) == true) goto L33;
        if (r12 == null) goto L13;
        ArrayList r103 = new ArrayList(AbstractC1547m.i0(r12));
        Iterator r04 = r12.iterator();
    L10:
        if (r04.hasNext() == false) goto L34;
        r103.add(Double.valueOf(Math.pow(((Number) r04.next()).doubleValue(), ((Number) r9).doubleValue())));
        goto L10
    L34:
        return r103.toArray(new Double[0]);
    L33:
        return Double.valueOf(Math.pow(((Number) r9).doubleValue(), ((Number) r10).doubleValue()));
    }
}
