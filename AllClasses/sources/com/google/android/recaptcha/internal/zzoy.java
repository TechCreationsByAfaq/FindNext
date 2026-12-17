package com.google.android.recaptcha.internal;

import S0.r;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class zzoy {
    public static final /* synthetic */ int zza = 0;
    private static final zzpl zzb = null;

    static {
        int r02 = zzos.zza;
        zzb = new zzpn();
    }

    public static void zzA(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzA(r12, r22, r42);
        return;
    }

    public static void zzB(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzC(r12, r22, r42);
        return;
    }

    public static void zzC(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzE(r12, r22, r42);
        return;
    }

    public static void zzD(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzJ(r12, r22, r42);
        return;
    }

    public static void zzE(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzL(r12, r22, r42);
        return;
    }

    public static boolean zzF(Object r22, Object r32) {
        if (r22 != r32) goto L5;
        return true;
    L5:
        if (r22 == null) goto L11;
        if (r22.equals(r32) == true) goto L13;
        return false;
    L13:
        return true;
    L11:
        return false;
    }

    public static int zza(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof zzne) == false) goto L10;
        zzne r53 = (zzne) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzB(r53.zze(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzB(((Integer) r52.get(r12)).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzb(int r02, List r12, boolean r22) {
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        return 0;
    L7:
        return (zzln.zzA(r02 << 3) + 4) * r13;
    }

    public static int zzc(List r02) {
        return r02.size() * 4;
    }

    public static int zzd(int r02, List r12, boolean r22) {
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        return 0;
    L7:
        return (zzln.zzA(r02 << 3) + 8) * r13;
    }

    public static int zze(List r02) {
        return r02.size() * 8;
    }

    public static int zzf(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof zzne) == false) goto L10;
        zzne r53 = (zzne) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzB(r53.zze(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzB(((Integer) r52.get(r12)).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzg(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof zznx) == false) goto L10;
        zznx r53 = (zznx) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzB(r53.zze(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzB(((Long) r52.get(r12)).longValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzh(int r12, Object r22, zzow r32) {
        int r13 = r12 << 3;
        if ((r22 instanceof zznt) == false) goto L6;
        int r14 = zzln.zzA(r13);
        int r23 = ((zznt) r22).zza();
        return r.j(r23, r23, r14);
    L6:
        int r15 = zzln.zzA(r13);
        return zzln.zzy((zzoi) r22, r32) + r15;
    }

    public static int zzi(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof zzne) == false) goto L10;
        zzne r53 = (zzne) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        int r32 = r53.zze(r12);
        r22 = r22 + zzln.zzA((r32 >> 31) ^ (r32 + r32));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        int r33 = ((Integer) r52.get(r12)).intValue();
        r22 = r22 + zzln.zzA((r33 >> 31) ^ (r33 + r33));
        r12 = r12 + 1;
        goto L11
    }

    public static int zzj(List r8) {
        int r02 = r8.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r8 instanceof zznx) == false) goto L10;
        zznx r82 = (zznx) r8;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        long r42 = r82.zze(r12);
        r22 = r22 + zzln.zzB((r42 >> 63) ^ (r42 + r42));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        long r43 = ((Long) r8.get(r12)).longValue();
        r22 = r22 + zzln.zzB((r43 >> 63) ^ (r43 + r43));
        r12 = r12 + 1;
        goto L11
    }

    public static int zzk(List r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r42 instanceof zzne) == false) goto L10;
        zzne r43 = (zzne) r42;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzA(r43.zze(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzA(((Integer) r42.get(r12)).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int zzl(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof zznx) == false) goto L10;
        zznx r53 = (zznx) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzB(r53.zze(r12));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + zzln.zzB(((Long) r52.get(r12)).longValue());
        r12 = r12 + 1;
        goto L11
    }

    public static zzpl zzm() {
        return zzb;
    }

    public static Object zzn(Object r6, int r7, List r8, zznh r9, Object r10, zzpl r11) {
        if (r9 != null) goto L5;
        return r10;
    L5:
        if ((r8 instanceof RandomAccess) == false) goto L18;
        int r02 = r8.size();
        int r12 = 0;
        int r22 = 0;
    L7:
        if (r12 >= r02) goto L15;
        Integer r32 = (Integer) r8.get(r12);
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
        r10 = zzo(r6, r7, r42, r10, r11);
        goto L14
    L15:
        if (r22 == r02) goto L24;
        r8.subList(r22, r02).clear();
        return r10;
    L24:
        return r10;
    L18:
        Iterator r82 = r8.iterator();
    L20:
        if (r82.hasNext() == false) goto L24;
        int r03 = ((Integer) r82.next()).intValue();
        if (r9.zza(r03) == true) goto L20;
        r10 = zzo(r6, r7, r03, r10, r11);
        r82.remove();
        goto L20
    }

    public static Object zzo(Object r22, int r32, int r42, Object r52, zzpl r6) {
        if (r52 != null) goto L4;
        r52 = r6.zza(r22);
    L4:
        r6.zzh(r52, r32, r42);
        return r52;
    }

    public static void zzp(zzmp r02, Object r12, Object r22) {
        zzmt r03 = ((zzna) r22).zzb;
        if (r03.zza.isEmpty() == true) goto L6;
        ((zzna) r12).zzi().zzh(r03);
        return;
    }

    public static void zzq(zzpl r12, Object r22, Object r32) {
        zznd r23 = (zznd) r22;
        zzpm r13 = r23.zzc;
        zzpm r33 = ((zznd) r32).zzc;
        if (zzpm.zzc().equals(r33) == false) goto L5;
    L8:
        r23.zzc = r13;
        return;
    L5:
        if (zzpm.zzc().equals(r13) == false) goto L7;
        r13 = zzpm.zze(r13, r33);
        goto L8
    L7:
        r13.zzd(r33);
        goto L8
    }

    public static void zzr(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzc(r12, r22, r42);
        return;
    }

    public static void zzs(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzg(r12, r22, r42);
        return;
    }

    public static void zzt(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzj(r12, r22, r42);
        return;
    }

    public static void zzu(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzl(r12, r22, r42);
        return;
    }

    public static void zzv(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzn(r12, r22, r42);
        return;
    }

    public static void zzw(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzp(r12, r22, r42);
        return;
    }

    public static void zzx(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzs(r12, r22, r42);
        return;
    }

    public static void zzy(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzu(r12, r22, r42);
        return;
    }

    public static void zzz(int r12, List r22, zzpy r32, boolean r42) {
        if (r22 != null) goto L4;
        return;
    L4:
        if (r22.isEmpty() == true) goto L8;
        r32.zzy(r12, r22, r42);
        return;
    }
}
