package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import com.google.android.gms.internal.p002firebaseauthapi.zzwx;
import com.google.android.gms.internal.p002firebaseauthapi.zzxh;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzbm implements zzob {
    private final List<zzbs> zza;
    private final zzok zzb;
    private final zzbm zzc;

    public /* synthetic */ zzbm(zzxh r12, List r22, zzok r32, zzbt r42) {
        this(r12, r22, r32);
    }

    public static /* synthetic */ zzbm zza(zzbm r02) {
        return zzb(r02);
    }

    public static /* synthetic */ void zzb(zzxh r02) {
        zzd(r02);
    }

    private final zzbm zze() {
        zzbm r02 = this.zzc;
        if (r02 != null) goto L5;
        return this;
    L5:
        return r02;
    }

    public final String toString() {
        return zzcm.zza(zzd()).toString();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob
    public final /* synthetic */ zzoa zzc() {
        Iterator<zzbs> r02 = this.zza.iterator();
    L4:
        if (r02.hasNext() == false) goto L15;
        zzbs r12 = r02.next();
        if (r12 == null) goto L4;
        if (r12.zze() == false) goto L4;
        if (r12.zzc() != zzbk.zza) goto L13;
        return r12;
    L13:
        throw new IllegalStateException("Keyset has primary which isn't enabled");
    L15:
        throw new IllegalStateException("Keyset has no valid primary");
    }

    public final zzxh zzd() {
        zzxh.zza r02 = zzxh.zzc();     // Catch: GeneralSecurityException -> L8
        Iterator<zzbs> r12 = this.zza.iterator();     // Catch: GeneralSecurityException -> L8
    L4:
        if (r12.hasNext() == false) goto L10;
        zzbs r22 = r12.next();     // Catch: GeneralSecurityException -> L8
        r02.zza(zzb(r22.zzb(), zzbs.zzc(r22), r22.zza()));     // Catch: GeneralSecurityException -> L8
        if (r22.zze() == false) goto L4;
        r02.zza(r22.zza());     // Catch: GeneralSecurityException -> L8
        goto L4
    L10:
        return (zzxh) ((zzalf) r02.zze());
    L8:
        e = move-exception;
        throw new zzql(e);
    }

    private zzbm(zzxh r32, List<zzbs> r42, zzok r52) {
        this.zza = r42;
        this.zzb = r52;
        if (zziu.zza.zza() == false) goto L17;
        HashSet r43 = new HashSet();
        Iterator<zzxh.zzb> r53 = r32.zze().iterator();
    L6:
        if (r53.hasNext() == false) goto L13;
        zzxh.zzb r02 = r53.next();
        if (r43.contains(Integer.valueOf(r02.zza())) == true) goto L11;
        r43.add(Integer.valueOf(r02.zza()));
        goto L6
    L11:
        throw new GeneralSecurityException(AbstractC0028w.o("KeyID ", r02.zza(), " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
    L13:
        if (r43.contains(Integer.valueOf(r32.zzb())) == true) goto L17;
        throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
    L17:
        this.zzc = null;
    }

    public static /* synthetic */ zzxh.zzb zza(zzbi r02, zzxc r12, int r22) {
        return zzb(r02, r12, r22);
    }

    private static zzbm zzb(final zzbm r13) {
        final zzok r02 = r13.zzb;
        if (r02.zza() == false) goto L5;
        return r13;
    L5:
        zzbu r12 = new zzbl(r13, r02);
        ArrayList r10 = new ArrayList(r13.zza.size());
        Iterator<zzbs> r11 = r13.zza.iterator();
    L7:
        if (r11.hasNext() == false) goto L10;
        zzbs r22 = r11.next();
        r10.add(new zzbs(zzbs.zzb(r22), zzbs.zzc(r22), zzbs.zza(r22), zzbs.zze(r22), zzbs.zzf(r22), r12, null));
        goto L7
    L10:
        return new zzbm(r10, r02, r13);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob
    public final int zza() {
        return this.zza.size();
    }

    private static zzbi zza(zzxh.zzb r32) {
        zzqb r33 = zzb(r32);
        zzoz r02 = zzoz.zza();
        zzch r12 = zzch.zza();
        if (r02.zzb(r33) == true) goto L7;
        return new zzof(r33, r12);
    L7:
        return r02.zza(r33, r12);
    }

    private static List<zzbs> zzc(zzxh r12) {
        ArrayList r02 = new ArrayList(r12.zza());
        Iterator<zzxh.zzb> r13 = r12.zze().iterator();
    L4:
        if (r13.hasNext() == false) goto L26;
        zzxh.zzb r22 = r13.next();
        int r6 = r22.zza();
        zzbi r52 = zza(r22);     // Catch: GeneralSecurityException -> L8
        boolean r8 = false;
    L13:
        if (zziu.zza.zza() == true) goto L15;
    L19:
        zzxc r23 = r22.zzc();
        if (r6 != r12.zzb()) goto L22;
        boolean r7 = true;
    L23:
        r02.add(new zzbs(r52, r23, r6, r7, r8, zzbs.zzd(), null));
        goto L4
    L22:
        r7 = false;
        goto L23
    L15:
        if (zza(r22.zzc()) == true) goto L19;
        throw new GeneralSecurityException("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
    L8:
        e = move-exception;
        if (zziu.zza.zza() == true) goto L24;
        r52 = new zzof(zzb(r22), zzch.zza());
        r8 = true;
        goto L13
    L24:
        throw e;
    L26:
        return Collections.unmodifiableList(r02);
    }

    private static void zzd(zzxh r12) {
        if (r12 == null) goto L7;
        if (r12.zza() <= 0) goto L7;
        return;
    L7:
        throw new GeneralSecurityException("empty keyset");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.google.android.gms.internal.firebase-auth-api.zzbi] */
    public final zzbm zzb() {
        zzxh r22 = zzd();
        zzxh.zza r32 = zzxh.zzc();
        ArrayList r42 = new ArrayList(this.zza.size());
        Iterator<zzbs> r52 = this.zza.iterator();
        int r7 = 0;
    L4:
        if (r52.hasNext() == false) goto L26;
        zzbs r8 = r52.next();
        if ((r8.zzb() instanceof zzce) == false) goto L8;
        zzbi r02 = ((zzce) r8.zzb()).zzc();
        zzbs r17 = new zzbs(r02, zzbs.zzc(r8), r8.zza(), r8.zze(), false, zzbs.zzd(), null);
        zzxh.zzb r03 = zzb(r02, zzbs.zzc(r8), r8.zza());
        zzbs r11 = r17;
    L22:
        r32.zza(r03);
        r42.add(r11);
        r7 = r7 + 1;
        goto L4
    L8:
        zzxh.zzb r04 = r22.zza(r7);
        zzwx r9 = r04.zzb();
        if (r9.zzb() != zzwx.zzb.zzc) goto L25;
        zzxh.zzb r92 = (zzxh.zzb) ((zzalf) r04.zzn().zza(zzci.zza(r9.zzf(), r9.zze())).zze());
        zzof r14 = zza(r92);     // Catch: GeneralSecurityException -> L13
        boolean r18 = false;
    L17:
        int r05 = r92.zza();
        zzxc r15 = zzbs.zzc(r8);
        if (r05 != r22.zzb()) goto L20;
        boolean r172 = true;
    L21:
        r11 = new zzbs(r14, r15, r05, r172, r18, zzbs.zzd(), null);
        r03 = r92;
        goto L22
    L20:
        r172 = false;
    L13:
        e = move-exception;
        if (zziu.zza.zza() == true) goto L23;
        r14 = new zzof(zzb(r92), zzch.zza());
        r18 = true;
        goto L17
    L23:
        throw e;
    L25:
        throw new GeneralSecurityException("The keyset contains a non-private key");
    L26:
        r32.zza(r22.zzb());
        return zzb(new zzbm((zzxh) ((zzalf) r32.zze()), r42, this.zzb));
    }

    public static final zzbm zza(zzxh r32) {
        zzd(r32);
        return new zzbm(r32, zzc(r32), zzok.zza);
    }

    public static final zzbm zza(zzbj r32) {
        zzcb r33 = r32.zza();
        return new zzbn().zza(new zzbq(r33, null).zzb().zza()).zza();
    }

    @Deprecated
    public static final zzbm zza(zzbv r12, zzba r22, byte[] r32) {
        zzvv r13 = r12.zza();
        if (r13 == null) goto L9;
        if (r13.zzc().zzb() == 0) goto L9;
        return zza(zza(r13, r22, r32));
    L9:
        throw new GeneralSecurityException("empty keyset");
    }

    private zzbm(List<zzbs> r12, zzok r22, zzbm r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob
    public final /* synthetic */ zzoa zza(int r52) {
        if (r52 < 0) goto L16;
        if (r52 >= zza()) goto L16;
        zzbs r02 = this.zza.get(r52);
        if (zza(zzbs.zzc(r02)) == false) goto L14;
        if (zzbs.zzf(r02) == true) goto L12;
        return this.zza.get(r52);
    L12:
        throw new IllegalStateException(AbstractC0028w.o("Keyset-Entry at position ", r52, " didn't parse correctly"));
    L14:
        throw new IllegalStateException(AbstractC0028w.o("Keyset-Entry at position ", r52, " has wrong status"));
    L16:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("Invalid index ", r52, zza(), " for keyset of size "));
    }

    private static zzqb zzb(zzxh.zzb r42) {
        int r02 = r42.zza();
        if (r42.zzf() != zzxz.zzd) goto L5;
        Integer r03 = null;
    L7:
        return zzqb.zza(r42.zzb().zzf(), r42.zzb().zze(), r42.zzb().zzb(), r42.zzf(), r03);
    L5:
        r03 = Integer.valueOf(r02);
        goto L7
    }

    private static zzxh.zzb zzb(zzbi r32, zzxc r42, int r52) {
        zzqb r33 = (zzqb) zzoz.zza().zza(r32, zzqb.class, zzch.zza());
        Integer r02 = r33.zze();
        if (r02 == null) goto L10;
        if (r02.intValue() == r52) goto L10;
        throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
    L10:
        return (zzxh.zzb) ((zzalf) zzxh.zzb.zzd().zza(zzwx.zza().zza(r33.zzf()).zza(r33.zzd()).zza(r33.zza())).zza(r42).zza(r52).zza(r33.zzb()).zze());
    }

    public static /* synthetic */ zzxc zza(zzbk r12) {
        if (zzbk.zza.equals(r12) == false) goto L7;
        return zzxc.zzb;
    L7:
        if (zzbk.zzb.equals(r12) == false) goto L11;
        return zzxc.zzc;
    L11:
        if (zzbk.zzc.equals(r12) == false) goto L15;
        return zzxc.zzd;
    L15:
        throw new IllegalStateException("Unknown key status");
    }

    private static zzxh zza(zzvv r02, zzba r12, byte[] r22) {
        zzxh r03 = zzxh.zza(r12.zza(r02.zzc().zzd(), r22), zzaku.zza());     // Catch: zzall -> L4
        zzd(r03);     // Catch: zzall -> L4
        return r03;
    L5:
        throw new GeneralSecurityException("invalid keyset, corrupted key material");
    }

    public final <P> P zza(zzbb r42, Class<P> r52) {
        if ((r42 instanceof zznp) == false) goto L17;
        zznp r43 = (zznp) r42;
        zzxh r02 = zze().zzd();
        zzcm.zzb(r02);
        int r12 = 0;
    L6:
        if (r12 >= zza()) goto L15;
        if (zzbs.zzf(this.zza.get(r12)) == true) goto L13;
        if (zza(zzbs.zzc(this.zza.get(r12))) == false) goto L13;
        r12 = r12 + 1;
    L13:
        throw new GeneralSecurityException("Key parsing of key with index " + r12 + " and type_url " + r02.zza(r12).zzb().zzf() + " failed, unable to get primitive");
    L15:
        return (P) r43.zza(zze(), this.zzb, r52);
    L17:
        throw new GeneralSecurityException("Currently only subclasses of InternalConfiguration are accepted");
    }

    @Deprecated
    public final void zza(zzby r6) {
        zzxh r02 = zzd();
        Iterator<zzxh.zzb> r12 = r02.zze().iterator();
    L4:
        if (r12.hasNext() == false) goto L14;
        zzxh.zzb r22 = r12.next();
        if (r22.zzb().zzb() == zzwx.zzb.zza) goto L13;
        if (r22.zzb().zzb() == zzwx.zzb.zzb) goto L13;
        if (r22.zzb().zzb() != zzwx.zzb.zzc) goto L4;
    L13:
        throw new GeneralSecurityException("keyset contains key material of type " + r22.zzb().zzb().name() + " for type url " + r22.zzb().zzf());
    L14:
        r6.zza(r02);
    }

    @Deprecated
    public final void zza(zzby r32, zzba r42, byte[] r52) {
        zzxh r02 = zzd();
        byte[] r43 = r42.zzb(r02.zzk(), r52);
        r32.zza((zzvv) ((zzalf) zzvv.zza().zza(zzajv.zza(r43)).zza(zzcm.zza(r02)).zze()));
    }

    private static boolean zza(zzxc r22) {
        int r23 = zzbo.zza[r22.ordinal()];
        if (r23 != 1) goto L5;
    L10:
        return true;
    L5:
        if (r23 == 2) goto L10;
        if (r23 == 3) goto L10;
        return false;
    }
}
