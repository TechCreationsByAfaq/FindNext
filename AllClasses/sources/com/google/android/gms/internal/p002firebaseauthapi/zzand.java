package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzand {
    private static final zzanu<?, ?> zza = null;

    static {
        zza = new zzanw();
    }

    @Deprecated
    public static int zza(int r02, zzamm r12, zzanb r22) {
        int r03 = zzakn.zzh(r02) << 1;
        return ((zzajm) r12).zza(r22) + r03;
    }

    public static int zzb(int r02, List<Integer> r12, boolean r22) {
        int r23 = r12.size();
        if (r23 != 0) goto L6;
        return 0;
    L6:
        int r13 = zzb(r12);
        return (zzakn.zzh(r02) * r23) + r13;
    }

    public static int zzc(int r02, List<?> r12, boolean r22) {
        int r13 = r12.size();
        if (r13 != 0) goto L6;
        return 0;
    L6:
        return zzakn.zzb(r02, 0) * r13;
    }

    public static int zzd(int r22, List<?> r32, boolean r42) {
        int r33 = r32.size();
        if (r33 != 0) goto L7;
        return 0;
    L7:
        return zzakn.zza(r22, 0) * r33;
    }

    public static int zze(int r02, List<Integer> r12, boolean r22) {
        int r23 = r12.size();
        if (r23 != 0) goto L6;
        return 0;
    L6:
        int r13 = zze(r12);
        return (zzakn.zzh(r02) * r23) + r13;
    }

    public static int zzf(int r02, List<Long> r12, boolean r22) {
        if (r12.size() != 0) goto L6;
        return 0;
    L6:
        int r23 = zzf(r12);
        int r13 = r12.size();
        return (zzakn.zzh(r02) * r13) + r23;
    }

    public static int zzg(int r02, List<Integer> r12, boolean r22) {
        int r23 = r12.size();
        if (r23 != 0) goto L6;
        return 0;
    L6:
        int r13 = zzg(r12);
        return (zzakn.zzh(r02) * r23) + r13;
    }

    public static int zzh(int r02, List<Long> r12, boolean r22) {
        int r23 = r12.size();
        if (r23 != 0) goto L6;
        return 0;
    L6:
        int r13 = zzh(r12);
        return (zzakn.zzh(r02) * r23) + r13;
    }

    public static int zzi(int r02, List<Integer> r12, boolean r22) {
        int r23 = r12.size();
        if (r23 != 0) goto L6;
        return 0;
    L6:
        int r13 = zzi(r12);
        return (zzakn.zzh(r02) * r23) + r13;
    }

    public static int zzj(int r02, List<Long> r12, boolean r22) {
        int r23 = r12.size();
        if (r23 != 0) goto L6;
        return 0;
    L6:
        int r13 = zzj(r12);
        return (zzakn.zzh(r02) * r23) + r13;
    }

    public static void zzk(int r12, List<Integer> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzk(r12, r22, r42);
        return;
    }

    public static void zzl(int r12, List<Long> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzl(r12, r22, r42);
        return;
    }

    public static void zzm(int r12, List<Integer> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzm(r12, r22, r42);
        return;
    }

    public static void zzn(int r12, List<Long> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzn(r12, r22, r42);
        return;
    }

    private static int zza(zzajm r02, zzanb r12) {
        return zzakn.zzd(r02.zza(r12));
    }

    public static int zzc(List<?> r02) {
        return r02.size() << 2;
    }

    public static int zzd(List<?> r02) {
        return r02.size() << 3;
    }

    public static int zzb(List<Integer> r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r42 instanceof zzali) == false) goto L10;
        zzali r43 = (zzali) r42;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zza(r43.zzb(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zza(r42.get(r12).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static void zzc(int r12, List<Integer> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzc(r12, r22, r42);
        return;
    }

    public static void zzd(int r12, List<Integer> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzd(r12, r22, r42);
        return;
    }

    public static int zze(List<Integer> r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r42 instanceof zzali) == false) goto L10;
        zzali r43 = (zzali) r42;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzc(r43.zzb(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzc(r42.get(r12).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzf(List<Long> r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof zzalx) == false) goto L10;
        zzalx r53 = (zzalx) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzb(r53.zzb(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzb(r52.get(r12).longValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzg(List<Integer> r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r42 instanceof zzali) == false) goto L10;
        zzali r43 = (zzali) r42;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzg(r43.zzb(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzg(r42.get(r12).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzh(List<Long> r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof zzalx) == false) goto L10;
        zzalx r53 = (zzalx) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzd(r53.zzb(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzd(r52.get(r12).longValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzi(List<Integer> r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r42 instanceof zzali) == false) goto L10;
        zzali r43 = (zzali) r42;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzi(r43.zzb(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zzi(r42.get(r12).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzj(List<Long> r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof zzalx) == false) goto L10;
        zzalx r53 = (zzalx) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zze(r53.zzb(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzakn.zze(r52.get(r12).longValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zza(int r02, List<?> r12, boolean r22) {
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        return 0;
    L7:
        return zzakn.zza(r02, true) * r13;
    }

    public static int zza(List<?> r02) {
        return r02.size();
    }

    public static int zza(int r22, List<zzajv> r32) {
        int r02 = r32.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r23 = zzakn.zzh(r22) * r02;
    L7:
        if (r12 >= r32.size()) goto L9;
        r23 = r23 + zzakn.zza(r32.get(r12));
        r12 = r12 + 1;
        goto L7
    L9:
        return r23;
    }

    public static int zzb(int r42, List<?> r52, zzanb<?> r6) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r43 = zzakn.zzh(r42) * r02;
    L6:
        if (r12 >= r02) goto L12;
        Object r22 = r52.get(r12);
        if ((r22 instanceof zzalu) == false) goto L10;
        r43 = zzakn.zza((zzalu) r22) + r43;
    L11:
        r12 = r12 + 1;
        goto L6
    L10:
        r43 = r43 + zza((zzajm) r22, r6);
        goto L11
    L12:
        return r43;
    }

    public static void zze(int r12, List<Long> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zze(r12, r22, r42);
        return;
    }

    public static void zzf(int r12, List<Float> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzf(r12, r22, r42);
        return;
    }

    public static void zzg(int r12, List<Integer> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzg(r12, r22, r42);
        return;
    }

    public static void zzh(int r12, List<Long> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzh(r12, r22, r42);
        return;
    }

    public static void zzi(int r12, List<Integer> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzi(r12, r22, r42);
        return;
    }

    public static void zzj(int r12, List<Long> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzj(r12, r22, r42);
        return;
    }

    public static int zza(int r42, List<zzamm> r52, zzanb<?> r6) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        r22 = r22 + zza(r42, r52.get(r12), r6);
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static int zza(int r12, Object r22, zzanb<?> r32) {
        if ((r22 instanceof zzalu) == false) goto L7;
        return zzakn.zzb(r12, (zzalu) r22);
    L7:
        return zzakn.zzh(r12) + zza((zzajm) r22, r32);
    }

    public static int zzb(int r42, List<?> r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r43 = zzakn.zzh(r42) * r02;
        if ((r52 instanceof zzalt) == false) goto L15;
        zzalt r53 = (zzalt) r52;
    L8:
        if (r12 >= r02) goto L22;
        Object r22 = r53.zza(r12);
        if ((r22 instanceof zzajv) == false) goto L13;
        int r23 = zzakn.zza((zzajv) r22);
    L12:
        r43 = r23 + r43;
        r12 = r12 + 1;
        goto L8
    L13:
        r23 = zzakn.zza((String) r22);
    L22:
        return r43;
    L15:
        if (r12 >= r02) goto L22;
        Object r24 = r52.get(r12);
        if ((r24 instanceof zzajv) == false) goto L20;
        int r25 = zzakn.zza((zzajv) r24);
    L19:
        r43 = r25 + r43;
        r12 = r12 + 1;
        goto L15
    L20:
        r25 = zzakn.zza((String) r24);
        goto L19
    }

    public static zzanu<?, ?> zza() {
        return zza;
    }

    public static <UT, UB> UB zza(Object r6, int r7, List<Integer> r8, zzalj r9, UB r10, zzanu<UT, UB> r11) {
        if (r9 != null) goto L5;
        return r10;
    L5:
        if ((r8 instanceof RandomAccess) == false) goto L17;
        int r02 = r8.size();
        int r12 = 0;
        int r22 = 0;
    L7:
        if (r12 >= r02) goto L15;
        Integer r32 = r8.get(r12);
        int r42 = r32.intValue();
        if (r9.zza(r42) == false) goto L13;
        if (r12 == r22) goto L12;
        r8.set(r22, r32);
    L12:
        r22 = r22 + 1;
    L14:
        r12 = r12 + 1;
        goto L7
    L13:
        r10 = (UB) zza(r6, r7, r42, r10, r11);
        goto L14
    L15:
        if (r22 == r02) goto L23;
        r8.subList(r22, r02).clear();
    L23:
        return r10;
    L17:
        Iterator<Integer> r82 = r8.iterator();
    L19:
        if (r82.hasNext() == false) goto L23;
        int r03 = r82.next().intValue();
        if (r9.zza(r03) == true) goto L19;
        r10 = (UB) zza(r6, r7, r03, r10, r11);
        r82.remove();
        goto L19
    }

    public static void zzb(int r12, List<Double> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzb(r12, r22, r42);
        return;
    }

    public static void zzb(int r12, List<?> r22, zzaol r32, zzanb<?> r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzb(r12, r22, r42);
        return;
    }

    public static <UT, UB> UB zza(Object r22, int r32, int r42, UB r52, zzanu<UT, UB> r6) {
        if (r52 != null) goto L4;
        r52 = r6.zzc(r22);
    L4:
        r6.zzb(r52, r32, r42);
        return r52;
    }

    public static void zzb(int r12, List<String> r22, zzaol r32) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzb(r12, r22);
        return;
    }

    public static <T, FT extends zzakz<FT>> void zza(zzakw<FT> r12, T r22, T r32) {
        zzakx<T> r33 = r12.zza(r32);
        if (r33.zza.isEmpty() == true) goto L6;
        r12.zzb(r22).zza(r33);
        return;
    }

    public static <T> void zza(zzamf r12, T r22, T r32, long r42) {
        zzanz.zza(r22, r42, r12.zza(zzanz.zze(r22, r42), zzanz.zze(r32, r42)));
    }

    public static <T, UT, UB> void zza(zzanu<UT, UB> r12, T r22, T r32) {
        r12.zzc(r22, r12.zza(r12.zzd(r22), r12.zzd(r32)));
    }

    public static void zza(Class<?> r12) {
        zzalf.class.isAssignableFrom(r12);
    }

    public static void zza(int r12, List<Boolean> r22, zzaol r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zza(r12, r22, r42);
        return;
    }

    public static void zza(int r12, List<zzajv> r22, zzaol r32) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zza(r12, r22);
        return;
    }

    public static void zza(int r12, List<?> r22, zzaol r32, zzanb<?> r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zza(r12, r22, r42);
        return;
    }

    public static boolean zza(Object r02, Object r12) {
        if (r02 == r12) goto L9;
        if (r02 != null) goto L5;
        return false;
    L5:
        if (r02.equals(r12) == true) goto L12;
        return false;
    L12:
        return true;
    L9:
        return true;
    }
}
