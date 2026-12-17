package com.google.android.recaptcha.internal;

import S0.r;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzmt {
    private static final zzmt zzb = null;
    final zzpe zza;
    private boolean zzc;
    private boolean zzd;

    static {
        zzb = new zzmt(true);
    }

    private zzmt() {
        this.zza = new zzoz();
    }

    public static int zza(zzms r42, Object r52) {
        zzpw r02 = r42.zzd();
        int r12 = r42.zza();
        r42.zzg();
        int r43 = zzln.zzA(r12 << 3);
        if (r02 != zzpw.zzj) goto L9;
        byte[] r22 = zznl.zzb;
        if ((((zzoi) r52) instanceof zzkp) == true) goto L8;
        r43 = r43 + r43;
        goto L9
    L8:
        throw null;
    L9:
        zzpx r13 = zzpx.zza;
        int r14 = 4;
        switch(r02.ordinal()) {
            case 0: goto L44;
            case 1: goto L43;
            case 2: goto L42;
            case 3: goto L41;
            case 4: goto L40;
            case 5: goto L39;
            case 6: goto L38;
            case 7: goto L37;
            case 8: goto L34;
            case 9: goto L32;
            case 10: goto L29;
            case 11: goto L24;
            case 12: goto L22;
            case 13: goto L19;
            case 14: goto L17;
            case 15: goto L15;
            case 16: goto L14;
            case 17: goto L13;
            default: goto L12;
        };
    L13:
        long r03 = ((Long) r52).longValue();
        r14 = zzln.zzB((r03 >> 63) ^ (r03 + r03));
    L46:
        return r43 + r14;
    L14:
        int r53 = ((Integer) r52).intValue();
        r14 = zzln.zzA((r53 >> 31) ^ (r53 + r53));
        goto L46
    L15:
        ((Long) r52).getClass();
    L16:
        r14 = 8;
        goto L46
    L17:
        ((Integer) r52).getClass();
        goto L46
    L22:
        r14 = zzln.zzA(((Integer) r52).intValue());
        goto L46
    L32:
        r14 = ((zzoi) r52).zzo();
        goto L46
    L37:
        ((Boolean) r52).getClass();
        r14 = 1;
        goto L46
    L38:
        ((Integer) r52).getClass();
        goto L46
    L39:
        ((Long) r52).getClass();
        goto L16
    L40:
        r14 = zzln.zzB(((Integer) r52).intValue());
        goto L46
    L41:
        r14 = zzln.zzB(((Long) r52).longValue());
        goto L46
    L42:
        r14 = zzln.zzB(((Long) r52).longValue());
        goto L46
    L43:
        ((Float) r52).getClass();
        goto L46
    L44:
        ((Double) r52).getClass();
        goto L16
    L12:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L19:
        if ((r52 instanceof zznf) == false) goto L21;
        r14 = zzln.zzB(((zznf) r52).zza());
        goto L46
    L21:
        r14 = zzln.zzB(((Integer) r52).intValue());
        goto L46
    L24:
        if ((r52 instanceof zzle) == false) goto L27;
        int r54 = ((zzle) r52).zzd();
        int r04 = zzln.zzA(r54);
    L26:
        r14 = r04 + r54;
        goto L46
    L27:
        r54 = ((byte[]) r52).length;
        r04 = zzln.zzA(r54);
        goto L26
    L29:
        if ((r52 instanceof zzns) == false) goto L31;
        r54 = ((zzns) r52).zza();
        r04 = zzln.zzA(r54);
        goto L26
    L31:
        r14 = zzln.zzx((zzoi) r52);
        goto L46
    L34:
        if ((r52 instanceof zzle) == false) goto L36;
        r54 = ((zzle) r52).zzd();
        r04 = zzln.zzA(r54);
        goto L26
    L36:
        r14 = zzln.zzz((String) r52);
        goto L46
    }

    public static zzmt zzd() {
        return zzb;
    }

    private static Object zzl(Object r32) {
        if ((r32 instanceof zzon) == false) goto L7;
        return ((zzon) r32).zzd();
    L7:
        if ((r32 instanceof byte[]) == false) goto L10;
        byte[] r33 = (byte[]) r32;
        int r02 = r33.length;
        byte[] r12 = new byte[r02];
        System.arraycopy(r33, 0, r12, 0, r02);
        return r12;
    L10:
        return r32;
    }

    private final void zzm(Map.Entry r52) {
        zzms r02 = (zzms) r52.getKey();
        Object r53 = r52.getValue();
        boolean r12 = r53 instanceof zzns;
        r02.zzg();
        if (r02.zze() != zzpx.zzi) goto L19;
        Object r22 = zze(r02);
        if (r22 != null) goto L10;
        this.zza.zzf(r02, zzl(r53));
        if (r12 == false) goto L24;
        this.zzd = true;
        return;
    L24:
        return;
    L10:
        if (r12 == true) goto L18;
        if ((r22 instanceof zzon) == false) goto L14;
        zzoi r54 = r02.zzc((zzon) r22, (zzon) r53);
    L15:
        this.zza.zzf(r02, r54);
        return;
    L14:
        r54 = r02.zzb(((zzoi) r22).zzae(), (zzoi) r53).zzk();
        goto L15
    L18:
        throw null;
    L19:
        if (r12 == true) goto L23;
        this.zza.zzf(r02, zzl(r53));
        return;
    L23:
        throw new IllegalStateException("Lazy fields must be message-valued");
    }

    private static boolean zzn(Map.Entry r42) {
        zzms r02 = (zzms) r42.getKey();
        if (r02.zze() != zzpx.zzi) goto L12;
        r02.zzg();
        Object r43 = r42.getValue();
        if ((r43 instanceof zzoj) == false) goto L8;
        return ((zzoj) r43).zzp();
    L8:
        if ((r43 instanceof zzns) == false) goto L11;
        return true;
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    L12:
        return true;
    }

    private static final int zzo(Map.Entry r52) {
        zzms r02 = (zzms) r52.getKey();
        Object r12 = r52.getValue();
        if (r02.zze() != zzpx.zzi) goto L11;
        r02.zzg();
        r02.zzf();
        if ((r12 instanceof zzns) == false) goto L9;
        int r53 = ((zzms) r52.getKey()).zza();
        int r03 = zzln.zzA(8);
        int r04 = r03 + r03;
        int r32 = zzln.zzA(16);
        int r54 = zzln.zzA(r53) + r32;
        int r22 = zzln.zzA(24);
        int r13 = ((zzns) r12).zza();
        int r14 = r.j(r13, r13, r22);
    L8:
        return (r04 + r54) + r14;
    L9:
        int r55 = ((zzms) r52.getKey()).zza();
        int r05 = zzln.zzA(8);
        r04 = r05 + r05;
        int r33 = zzln.zzA(16);
        r54 = zzln.zzA(r55) + r33;
        int r23 = zzln.zzA(24);
        r14 = zzln.zzx((zzoi) r12) + r23;
        goto L8
    L11:
        return zza(r02, r12);
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return zzc();
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof zzmt) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzmt) r22).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        int r02 = this.zza.zzc();
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L5;
        r22 = r22 + zzo(this.zza.zzg(r12));
        r12 = r12 + 1;
        goto L3
    L5:
        Iterator r03 = this.zza.zzd().iterator();
    L7:
        if (r03.hasNext() == false) goto L9;
        r22 = r22 + zzo((Map.Entry) r03.next());
        goto L7
    L9:
        return r22;
    }

    public final zzmt zzc() {
        zzmt r02 = new zzmt();
        int r12 = this.zza.zzc();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        Map.Entry r32 = this.zza.zzg(r22);
        r02.zzi((zzms) ((zzpa) r32).zza(), r32.getValue());
        r22 = r22 + 1;
        goto L3
    L5:
        Iterator r13 = this.zza.zzd().iterator();
    L7:
        if (r13.hasNext() == false) goto L9;
        Map.Entry r23 = (Map.Entry) r13.next();
        r02.zzi((zzms) r23.getKey(), r23.getValue());
        goto L7
    L9:
        r02.zzd = this.zzd;
        return r02;
    }

    public final Object zze(zzms r22) {
        Object r23 = this.zza.get(r22);
        if ((r23 instanceof zzns) == true) goto L6;
        return r23;
    L6:
        throw null;
    }

    public final Iterator zzf() {
        if (this.zza.isEmpty() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.zzd == false) goto L11;
        return new zznq(this.zza.entrySet().iterator());
    L11:
        return this.zza.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc == false) goto L5;
        return;
    L5:
        int r02 = this.zza.zzc();
        int r12 = 0;
    L6:
        if (r12 >= r02) goto L11;
        Object r22 = this.zza.zzg(r12).getValue();
        if ((r22 instanceof zznd) == false) goto L10;
        ((zznd) r22).zzG();
    L10:
        r12 = r12 + 1;
        goto L6
    L11:
        Iterator r03 = this.zza.zzd().iterator();
    L13:
        if (r03.hasNext() == false) goto L17;
        Object r13 = ((Map.Entry) r03.next()).getValue();
        if ((r13 instanceof zznd) == false) goto L13;
        ((zznd) r13).zzG();
        goto L13
    L17:
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzh(zzmt r42) {
        int r02 = r42.zza.zzc();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        zzm(r42.zza.zzg(r12));
        r12 = r12 + 1;
        goto L3
    L5:
        Iterator r43 = r42.zza.zzd().iterator();
    L7:
        if (r43.hasNext() == false) goto L9;
        zzm((Map.Entry) r43.next());
        goto L7
    }

    public final void zzi(zzms r6, Object r7) {
        r6.zzg();
        zzpw r12 = r6.zzd();
        byte[] r22 = zznl.zzb;
        r7.getClass();
        zzpw r23 = zzpw.zza;
        zzpx r24 = zzpx.zza;
        switch(r12.zza().ordinal()) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L6;
            default: goto L33;
        };
    L20:
        boolean r13 = r7 instanceof String;
    L26:
        if (r13 == false) goto L33;
    L28:
        if ((r7 instanceof zzns) == false) goto L30;
        this.zzd = true;
    L30:
        this.zza.zzf(r6, r7);
        return;
    L21:
        r13 = r7 instanceof Boolean;
        goto L26
    L22:
        r13 = r7 instanceof Double;
        goto L26
    L23:
        r13 = r7 instanceof Float;
        goto L26
    L24:
        r13 = r7 instanceof Long;
        goto L26
    L25:
        r13 = r7 instanceof Integer;
        goto L26
    L6:
        if ((r7 instanceof zzoi) == true) goto L28;
        if ((r7 instanceof zzns) == false) goto L33;
    L11:
        if ((r7 instanceof Integer) == true) goto L28;
        if ((r7 instanceof zznf) == false) goto L33;
    L16:
        if ((r7 instanceof zzle) == true) goto L28;
        if ((r7 instanceof byte[]) == true) goto L28;
    L33:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r6.zza()), r6.zzd().zza(), r7.getClass().getName()}));
    }

    public final boolean zzj() {
        return this.zzc;
    }

    public final boolean zzk() {
        int r02 = this.zza.zzc();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L8;
        if (zzn(this.zza.zzg(r22)) == false) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return false;
    L8:
        Iterator r03 = this.zza.zzd().iterator();
    L10:
        if (r03.hasNext() == false) goto L14;
        if (zzn((Map.Entry) r03.next()) == true) goto L10;
        return false;
    L14:
        return true;
    }

    private zzmt(boolean r12) {
        this.zza = new zzoz();
        zzg();
        zzg();
    }
}
