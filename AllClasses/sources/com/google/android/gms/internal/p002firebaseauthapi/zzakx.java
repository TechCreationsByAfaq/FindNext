package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzakz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzakx<T extends zzakz<T>> {
    private static final zzakx<?> zzb = null;
    final zzang<T, Object> zza;
    private boolean zzc;
    private boolean zzd;

    static {
        zzb = new zzakx(true);
    }

    private zzakx() {
        this.zza = new zzanf();
    }

    public static int zza(zzaog r12, int r22, Object r32) {
        int r23 = zzakn.zzh(r22);
        if (r12 != zzaog.zzj) goto L6;
        zzalh.zza((zzamm) r32);
        r23 = r23 << 1;
    L6:
        return r23 + zza(r12, r32);
    }

    public static <T extends zzakz<T>> zzakx<T> zzb() {
        return (zzakx<T>) zzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() {
        zzakx r02 = new zzakx();
        int r12 = this.zza.zzb();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        Map.Entry<K, Object> r32 = this.zza.zza(r22);
        r02.zzb((zzakz) r32.getKey(), r32.getValue());
        r22 = r22 + 1;
        goto L3
    L5:
        Iterator r13 = this.zza.zzc().iterator();
    L7:
        if (r13.hasNext() == false) goto L9;
        Map.Entry r23 = (Map.Entry) r13.next();
        r02.zzb((zzakz) r23.getKey(), r23.getValue());
        goto L7
    L9:
        r02.zzd = this.zzd;
        return r02;
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof zzakx) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzakx) r22).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> zzc() {
        if (this.zza.isEmpty() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.zzd == false) goto L11;
        return new zzals(this.zza.zzd().iterator());
    L11:
        return this.zza.zzd().iterator();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zza.isEmpty() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.zzd == false) goto L11;
        return new zzals(this.zza.entrySet().iterator());
    L11:
        return this.zza.entrySet().iterator();
    }

    public final void zze() {
        if (this.zzc == false) goto L5;
        return;
    L5:
        int r02 = this.zza.zzb();
        int r12 = 0;
    L6:
        if (r12 >= r02) goto L11;
        Object r22 = this.zza.zza(r12).getValue();
        if ((r22 instanceof zzalf) == false) goto L10;
        ((zzalf) r22).zzt();
    L10:
        r12 = r12 + 1;
        goto L6
    L11:
        Iterator r03 = this.zza.zzc().iterator();
    L13:
        if (r03.hasNext() == false) goto L17;
        Object r13 = ((Map.Entry) r03.next()).getValue();
        if ((r13 instanceof zzalf) == false) goto L13;
        ((zzalf) r13).zzt();
        goto L13
    L17:
        this.zza.zza();
        this.zzc = true;
    }

    public final boolean zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        int r02 = this.zza.zzb();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L8;
        if (zzc(this.zza.zza(r22)) == false) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return false;
    L8:
        Iterator r03 = this.zza.zzc().iterator();
    L10:
        if (r03.hasNext() == false) goto L14;
        if (zzc((Map.Entry) r03.next()) == true) goto L10;
        return false;
    L14:
        return true;
    }

    private final void zzb(Map.Entry<T, Object> r7) {
        T r02 = r7.getKey();
        Object r72 = r7.getValue();
        boolean r12 = r72 instanceof zzalq;
        if (r02.zze() == false) goto L16;
        if (r12 == true) goto L14;
        Object r13 = zza(r02);
        List r73 = (List) r72;
        int r22 = r73.size();
        if (r13 != null) goto L8;
        r13 = new ArrayList(r22);
    L8:
        List r32 = (List) r13;
        int r42 = 0;
    L9:
        if (r42 >= r22) goto L11;
        r32.add(zza(r73.get(r42)));
        r42 = r42 + 1;
        goto L9
    L11:
        this.zza.zza(r02, r13);
        return;
    L14:
        throw new IllegalStateException("Lazy fields can not be repeated");
    L16:
        if (r02.zzc() != zzaoj.zzi) goto L32;
        Object r23 = zza(r02);
        if (r23 != null) goto L23;
        this.zza.zza(r02, zza(r72));
        if (r12 == false) goto L38;
        this.zzd = true;
        return;
    L38:
        return;
    L23:
        if (r12 == true) goto L31;
        if ((r23 instanceof zzamr) == false) goto L27;
        zzamm r74 = r02.zza((zzamr) r23, (zzamr) r72);
    L28:
        this.zza.zza(r02, r74);
        return;
    L27:
        r74 = r02.zza(((zzamm) r23).zzr(), (zzamm) r72).zze();
        goto L28
    L31:
        throw new NoSuchMethodError();
    L32:
        if (r12 == true) goto L36;
        this.zza.zza(r02, zza(r72));
        return;
    L36:
        throw new IllegalStateException("Lazy fields must be message-valued");
    }

    private zzakx(zzang<T, Object> r12) {
        this.zza = r12;
        zze();
    }

    private static int zza(zzaog r12, Object r22) {
        switch(zzala.zzb[r12.ordinal()]) {
            case 1: goto L57;
            case 2: goto L55;
            case 3: goto L53;
            case 4: goto L51;
            case 5: goto L49;
            case 6: goto L47;
            case 7: goto L45;
            case 8: goto L43;
            case 9: goto L41;
            case 10: goto L35;
            case 11: goto L29;
            case 12: goto L23;
            case 13: goto L21;
            case 14: goto L19;
            case 15: goto L17;
            case 16: goto L15;
            case 17: goto L13;
            case 18: goto L7;
            default: goto L5;
        };
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L7:
        if ((r22 instanceof zzalk) == false) goto L11;
        return zzakn.zza(((zzalk) r22).zza());
    L11:
        return zzakn.zza(((Integer) r22).intValue());
    L13:
        return zzakn.zzd(((Long) r22).longValue());
    L15:
        return zzakn.zzg(((Integer) r22).intValue());
    L17:
        return zzakn.zzc(((Long) r22).longValue());
    L19:
        return zzakn.zzf(((Integer) r22).intValue());
    L21:
        return zzakn.zzi(((Integer) r22).intValue());
    L23:
        if ((r22 instanceof zzajv) == false) goto L27;
        return zzakn.zza((zzajv) r22);
    L27:
        return zzakn.zza((byte[]) r22);
    L29:
        if ((r22 instanceof zzajv) == false) goto L33;
        return zzakn.zza((zzajv) r22);
    L33:
        return zzakn.zza((String) r22);
    L35:
        if ((r22 instanceof zzalq) == false) goto L39;
        return zzakn.zza((zzalq) r22);
    L39:
        return zzakn.zza((zzamm) r22);
    L41:
        return ((zzamm) r22).zzl();
    L43:
        return zzakn.zza(((Boolean) r22).booleanValue());
    L45:
        return zzakn.zzb(((Integer) r22).intValue());
    L47:
        return zzakn.zza(((Long) r22).longValue());
    L49:
        return zzakn.zzc(((Integer) r22).intValue());
    L51:
        return zzakn.zze(((Long) r22).longValue());
    L53:
        return zzakn.zzb(((Long) r22).longValue());
    L55:
        return zzakn.zza(((Float) r22).floatValue());
    L57:
        return zzakn.zza(((Double) r22).doubleValue());
    }

    private static void zzc(T r52, Object r6) {
        zzaog r02 = r52.zzb();
        zzalh.zza(r6);
        switch(zzala.zza[r02.zzb().ordinal()]) {
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L20;
            case 7: goto L16;
            case 8: goto L11;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        boolean r03 = false;
    L26:
        if (r03 == false) goto L29;
        return;
    L29:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r52.zza()), r52.zzb().zzb(), r6.getClass().getName()}));
    L20:
        r03 = r6 instanceof String;
        goto L26
    L21:
        r03 = r6 instanceof Boolean;
        goto L26
    L22:
        r03 = r6 instanceof Double;
        goto L26
    L23:
        r03 = r6 instanceof Float;
        goto L26
    L24:
        r03 = r6 instanceof Long;
        goto L26
    L25:
        r03 = r6 instanceof Integer;
        goto L26
    L6:
        if ((r6 instanceof zzamm) == false) goto L8;
    L9:
        r03 = true;
        goto L26
    L8:
        if ((r6 instanceof zzalq) == false) goto L4;
    L11:
        if ((r6 instanceof Integer) == true) goto L9;
        if ((r6 instanceof zzalk) == false) goto L4;
    L16:
        if ((r6 instanceof zzajv) == true) goto L9;
        if ((r6 instanceof byte[]) == false) goto L4;
        goto L4
    }

    private zzakx(boolean r12) {
        this(new zzanf());
        zze();
    }

    private static <T extends zzakz<T>> boolean zzc(Map.Entry<T, Object> r42) {
        T r02 = r42.getKey();
        if (r02.zzc() == zzaoj.zzi) goto L5;
        return true;
    L5:
        if (r02.zze() == false) goto L13;
        List r43 = (List) r42.getValue();
        int r03 = r43.size();
        int r22 = 0;
    L7:
        if (r22 >= r03) goto L18;
        if (zzb(r43.get(r22)) == false) goto L10;
        r22 = r22 + 1;
        goto L7
    L10:
        return false;
    L18:
        return true;
    L13:
        return zzb(r42.getValue());
    }

    private final void zzb(T r52, Object r6) {
        if (r52.zze() == true) goto L5;
        zzc(r52, r6);
    L14:
        if ((r6 instanceof zzalq) == false) goto L16;
        this.zzd = true;
    L16:
        this.zza.zza(r52, r6);
        return;
    L5:
        if ((r6 instanceof List) == false) goto L11;
        List r62 = (List) r6;
        int r02 = r62.size();
        ArrayList r12 = new ArrayList(r02);
        int r22 = 0;
    L7:
        if (r22 >= r02) goto L9;
        Object r32 = r62.get(r22);
        zzc(r52, r32);
        r12.add(r32);
        r22 = r22 + 1;
        goto L7
    L9:
        r6 = r12;
        goto L14
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static int zza(zzakz<?> r52, Object r6) {
        zzaog r02 = r52.zzb();
        int r12 = r52.zza();
        if (r52.zze() == false) goto L19;
        List r62 = (List) r6;
        int r22 = r62.size();
        int r32 = 0;
        if (r52.zzd() == true) goto L7;
        int r53 = 0;
    L15:
        if (r32 >= r22) goto L17;
        r53 = r53 + zza(r02, r12, r62.get(r32));
        r32 = r32 + 1;
        goto L15
    L17:
        return r53;
    L7:
        if (r62.isEmpty() == false) goto L9;
        return 0;
    L9:
        int r54 = 0;
    L10:
        if (r32 >= r22) goto L13;
        r54 = r54 + zza(r02, r62.get(r32));
        r32 = r32 + 1;
        goto L10
    L13:
        return zzakn.zzi(r54) + (zzakn.zzh(r12) + r54);
    L19:
        return zza(r02, r12, r6);
    }

    private static boolean zzb(Object r12) {
        if ((r12 instanceof zzamo) == false) goto L7;
        return ((zzamo) r12).zzv();
    L7:
        if ((r12 instanceof zzalq) == false) goto L11;
        return true;
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public final int zza() {
        int r02 = this.zza.zzb();
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L5;
        r22 = r22 + zza(this.zza.zza(r12));
        r12 = r12 + 1;
        goto L3
    L5:
        Iterator r03 = this.zza.zzc().iterator();
    L7:
        if (r03.hasNext() == false) goto L9;
        r22 = r22 + zza((Map.Entry) r03.next());
        goto L7
    L9:
        return r22;
    }

    private static int zza(Map.Entry<T, Object> r42) {
        T r02 = r42.getKey();
        Object r12 = r42.getValue();
        if (r02.zzc() != zzaoj.zzi) goto L15;
        if (r02.zze() == true) goto L15;
        if (r02.zzd() == true) goto L15;
        if ((r12 instanceof zzalq) == false) goto L13;
        return zzakn.zza(r42.getKey().zza(), (zzalq) r12);
    L13:
        return zzakn.zza(r42.getKey().zza(), (zzamm) r12);
    L15:
        return zza(r02, r12);
    }

    private static Object zza(Object r32) {
        if ((r32 instanceof zzamr) == false) goto L7;
        return ((zzamr) r32).zza();
    L7:
        if ((r32 instanceof byte[]) == false) goto L10;
        byte[] r33 = (byte[]) r32;
        byte[] r02 = new byte[r33.length];
        System.arraycopy(r33, 0, r02, 0, r33.length);
        return r02;
    L10:
        return r32;
    }

    private final Object zza(T r22) {
        Object r23 = this.zza.get(r22);
        if ((r23 instanceof zzalq) == true) goto L6;
        return r23;
    L6:
        throw new NoSuchMethodError();
    }

    public final void zza(zzakx<T> r42) {
        int r02 = r42.zza.zzb();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        zzb(r42.zza.zza(r12));
        r12 = r12 + 1;
        goto L3
    L5:
        Iterator r43 = r42.zza.zzc().iterator();
    L7:
        if (r43.hasNext() == false) goto L9;
        zzb((Map.Entry) r43.next());
        goto L7
    }

    public static void zza(zzakn r12, zzaog r22, int r32, Object r42) {
        if (r22 != zzaog.zzj) goto L6;
        zzamm r43 = (zzamm) r42;
        zzalh.zza(r43);
        r12.zzj(r32, 3);
        r43.zza(r12);
        r12.zzj(r32, 4);
        return;
    L6:
        r12.zzj(r32, r22.zza());
        switch(zzala.zzb[r22.ordinal()]) {
            case 1: goto L55;
            case 2: goto L53;
            case 3: goto L51;
            case 4: goto L49;
            case 5: goto L47;
            case 6: goto L45;
            case 7: goto L43;
            case 8: goto L41;
            case 9: goto L39;
            case 10: goto L37;
            case 11: goto L32;
            case 12: goto L26;
            case 13: goto L23;
            case 14: goto L21;
            case 15: goto L19;
            case 16: goto L17;
            case 17: goto L15;
            case 18: goto L10;
            default: goto L57;
        };
    L15:
        r12.zzg(((Long) r42).longValue());
        return;
    L17:
        r12.zzl(((Integer) r42).intValue());
        return;
    L19:
        r12.zzf(((Long) r42).longValue());
        return;
    L21:
        r12.zzj(((Integer) r42).intValue());
        return;
    L23:
        r12.zzm(((Integer) r42).intValue());
        return;
    L37:
        r12.zzb((zzamm) r42);
        return;
    L39:
        ((zzamm) r42).zza(r12);
        return;
    L41:
        r12.zzb(((Boolean) r42).booleanValue());
        return;
    L43:
        r12.zzj(((Integer) r42).intValue());
        return;
    L45:
        r12.zzf(((Long) r42).longValue());
        return;
    L47:
        r12.zzk(((Integer) r42).intValue());
        return;
    L49:
        r12.zzh(((Long) r42).longValue());
        return;
    L51:
        r12.zzh(((Long) r42).longValue());
        return;
    L53:
        r12.zzb(((Float) r42).floatValue());
        return;
    L55:
        r12.zzb(((Double) r42).doubleValue());
        return;
    L57:
        return;
    L10:
        if ((r42 instanceof zzalk) == false) goto L13;
        r12.zzk(((zzalk) r42).zza());
        return;
    L13:
        r12.zzk(((Integer) r42).intValue());
        return;
    L26:
        if ((r42 instanceof zzajv) == false) goto L29;
        r12.zzb((zzajv) r42);
        return;
    L29:
        byte[] r44 = (byte[]) r42;
        r12.zzb(r44, 0, r44.length);
        return;
    L32:
        if ((r42 instanceof zzajv) == false) goto L35;
        r12.zzb((zzajv) r42);
        return;
    L35:
        r12.zzb((String) r42);
    }
}
