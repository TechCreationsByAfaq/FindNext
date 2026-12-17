package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import com.google.android.gms.internal.p002firebaseauthapi.zzxh;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzbn {
    private final List<zzbq> zza;
    private zzok zzb;
    private boolean zzc;

    public zzbn() {
        this.zza = new ArrayList();
        this.zzb = zzok.zza;
        this.zzc = false;
    }

    public static /* synthetic */ void zza(zzbn r02) {
        r02.zzb();
    }

    private final void zzb() {
        Iterator<zzbq> r02 = this.zza.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        zzbq.zza(r02.next(), false);
        goto L4
    }

    public final zzbn zza(zzbq r22) {
        if (zzbq.zzc(r22) != null) goto L10;
        if (zzbq.zze(r22) == false) goto L7;
        zzb();
    L7:
        zzbq.zza(r22, this);
        this.zza.add(r22);
        return this;
    L10:
        throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
    }

    public final zzbm zza() {
        if (this.zzc == true) goto L59;
        this.zzc = true;
        zzxh.zza r22 = zzxh.zzc();
        ArrayList r32 = new ArrayList(this.zza.size());
        List<zzbq> r42 = this.zza;
        int r6 = 0;
    L6:
        if (r6 >= (r42.size() - 1)) goto L15;
        if (zzbq.zzb(r42.get(r6)) != zzbp.zza()) goto L14;
        if (zzbq.zzb(r42.get(r6 + 1)) == zzbp.zza()) goto L14;
        throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
    L14:
        r6 = r6 + 1;
        goto L6
    L15:
        HashSet r12 = new HashSet();
        Iterator<zzbq> r43 = this.zza.iterator();
        Integer r7 = null;
    L17:
        if (r43.hasNext() == false) goto L53;
        zzbq r8 = r43.next();
        if (zzbq.zza(r8) == null) goto L52;
        if (zzbq.zzb(r8) == null) goto L50;
        if (zzbq.zzb(r8) != zzbp.zza()) goto L29;
        int r9 = 0;
    L25:
        if (r9 == 0) goto L28;
        if (r12.contains(Integer.valueOf(r9)) == true) goto L28;
    L31:
        if (r12.contains(Integer.valueOf(r9)) == true) goto L48;
        r12.add(Integer.valueOf(r9));
        if (zzbq.zzd(r8).zza() == false) goto L35;
        Integer r10 = Integer.valueOf(r9);
    L36:
        zzbi r15 = zzop.zza().zza(zzbq.zzd(r8), r10);
        boolean r19 = false;
        int r13 = r9;
        zzbs r14 = new zzbs(r15, zzbm.zza(zzbq.zza(r8)), r13, zzbq.zze(r8), r19, zzbs.zzd(), null);
        r22.zza(zzbm.zza(r15, zzbm.zza(zzbq.zza(r8)), r9));
        if (zzbq.zze(r8) == false) goto L46;
        if (r7 != null) goto L45;
        r7 = Integer.valueOf(r9);
        if (zzbq.zza(r8) == zzbk.zza) goto L46;
        throw new GeneralSecurityException("Primary key is not enabled");
    L45:
        throw new GeneralSecurityException("Two primaries were set");
    L46:
        r32.add(r14);
        goto L17
    L35:
        r10 = null;
        goto L36
    L48:
        throw new GeneralSecurityException(AbstractC0028w.o("Id ", r9, " is used twice in the keyset"));
    L28:
        r9 = zzqn.zza();
        goto L25
    L29:
        r9 = zzbp.zza(zzbq.zzb(r8));
        goto L31
    L50:
        throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
    L52:
        throw new GeneralSecurityException("Key Status not set.");
    L53:
        if (r7 == null) goto L57;
        r22.zza(r7.intValue());
        zzxh r16 = (zzxh) ((zzalf) r22.zze());
        zzbm.zzb(r16);
        return zzbm.zza(new zzbm(r16, r32, this.zzb, null));
    L57:
        throw new GeneralSecurityException("No primary was set");
    L59:
        throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
    }
}
