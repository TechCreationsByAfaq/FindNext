package com.google.android.recaptcha.internal;

import K2.h;
import L5.D;
import L5.F;
import android.content.Context;
import com.google.android.gms.common.d;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.f;
import o5.C1510j;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import p5.C1554t;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzv extends zze {
    private final zzek zza;
    private final List zzb;
    private zzle zzc;
    private final Map zzd;

    public /* synthetic */ zzv(Context r17, zzek r18, zzbi r19, List r20, int r21, f r22) {
        zzab r12 = new zzab(r18.zza());
        zzp r23 = new zzp(r18.zza());
        zzm r32 = new zzm(r18.zza(), r17.getContentResolver());
        zzn r42 = new zzn(r18.zza());
        zzek r13 = r18.zza();
        D r14 = r19.zzc();
        List r15 = AbstractC1546l.e0(new zzy[]{r12, r23, r32, r42, new zzae(r13, r17, r14, new zzan(r17, r14, r13, IntegrityManagerFactory.createStandard(r17), 28800000), new zzbs(d.getInstance()))});
        this.zza = r18;
        this.zzb = r15;
        this.zzd = new LinkedHashMap();
    }

    public static final /* synthetic */ zzsi zzm(zzv r02, String r12) {
        return r02.zzq(r12);
    }

    public static final /* synthetic */ List zzn(zzv r02) {
        return r02.zzb;
    }

    public static final /* synthetic */ void zzp(zzv r02, zzle r12) {
        r02.zzc = r12;
    }

    private final zzsi zzq(String r6) {
        List r02 = (List) this.zzd.remove(r6);
        if (r02 == null) goto L11;
        int r12 = AbstractC1557w.X(AbstractC1547m.i0(r02));
        if (r12 >= 16) goto L7;
        r12 = 16;
    L7:
        Map r22 = new LinkedHashMap(r12);
        Iterator r03 = r02.iterator();
    L9:
        if (r03.hasNext() == false) goto L12;
        zzaa r13 = (zzaa) r03.next();
        r22.put(Integer.valueOf(r13.zzb()), r13);
    L12:
        zzsz r04 = zzs(r22, r6);
        zzsh r14 = zzsi.zzf();
        r14.zze(r6);
        zzsf r62 = zzsg.zzf();
        byte[] r05 = r04.zzd();
        r62.zze(zzkh.zzh().zzi(r05, 0, r05.length));
        r14.zzf(r62);
        return (zzsi) r14.zzi();
    L11:
        r22 = C1554t.f14915a;
        goto L12
    }

    private final zzsx zzr(zzaa r6) {
        zzsv r02 = zzsx.zzf();
        r02.zzq(3);
        zzle r32 = null;
        if ((r6 instanceof zzx) == false) goto L10;
        zzti r62 = ((zzx) r6).zza();
        zzle r12 = this.zzc;
        if (r12 == null) goto L8;
        r32 = r12;
    L8:
        byte[] r63 = r62.zzd();
        int r13 = r63.length;
        r02.zzf(zzcf.zza(zzkh.zzh().zzi(r63, 0, r13), r32));
    L17:
        return (zzsx) r02.zzi();
    L10:
        if ((r6 instanceof zzw) == false) goto L19;
        zzte r64 = ((zzw) r6).zza();
        zzle r14 = this.zzc;
        if (r14 == null) goto L15;
        r32 = r14;
    L15:
        byte[] r65 = r64.zzd();
        int r15 = r65.length;
        r02.zze(zzcf.zza(zzkh.zzh().zzi(r65, 0, r15), r32));
        goto L17
    L19:
        throw new I0.f();
    }

    private final zzsz zzs(Map r6, String r7) {
        zzsy r02 = zzsz.zzf();
        r02.zzq(r7);
        List r72 = this.zzb;
        ArrayList r12 = new ArrayList();
        Iterator r73 = r72.iterator();
    L4:
        if (r73.hasNext() == false) goto L8;
        Object r22 = r73.next();
        if (((zzy) r22).zzf() == false) goto L4;
        r12.add(r22);
        goto L4
    L8:
        Iterator r74 = r12.iterator();
    L10:
        if (r74.hasNext() == false) goto L14;
        zzy r13 = (zzy) r74.next();
        if (r6.containsKey(Integer.valueOf(r13.zza())) == true) goto L10;
        int r14 = r13.zza();
        zztd r32 = zzte.zzf();
        r32.zzf(r14);
        r32.zzr(13);
        r32.zzq(27);
        r02.zzf(zzr(new zzw(r14, (zzte) r32.zzi())));
        goto L10
    L14:
        Collection r62 = r6.values();
        ArrayList r75 = new ArrayList(AbstractC1547m.i0(r62));
        Iterator r63 = r62.iterator();
    L16:
        if (r63.hasNext() == false) goto L18;
        r75.add(zzr((zzaa) r63.next()));
        goto L16
    L18:
        r02.zze(r75);
        return (zzsz) r02.zzi();
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final zzen zza(String r22) {
        zzek r02 = this.zza;
        r02.zzc(r22);
        return r02.zzf(35);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final zzen zzb() {
        zzek r02 = this.zza;
        r02.zzc(r02.zzd());
        return r02.zzf(34);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzd(String r12, InterfaceC1690d r22) {
        return zzq(r12);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzf(String r52, InterfaceC1690d r6) {
        if ((r6 instanceof zzq) == false) goto L7;
        zzq r02 = (zzq) r6;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        h.R(r62);
    L18:
        return ((C1510j) r62).f14129a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r62);
        zzs r63 = new zzs(this, r52, null);
        r02.zzc = 1;
        r62 = F.h(r63, r02);
        if (r62 != r13) goto L18;
        return r13;
    L7:
        r02 = new zzq(this, r6);
        goto L8
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzh(zzsc r52, InterfaceC1690d r6) {
        if ((r6 instanceof zzt) == false) goto L7;
        zzt r02 = (zzt) r6;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        h.R(r62);
    L18:
        return ((C1510j) r62).f14129a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r62);
        zzu r63 = new zzu(r52, this, null);
        r02.zzc = 1;
        r62 = F.h(r63, r02);
        if (r62 != r13) goto L18;
        return r13;
    L7:
        r02 = new zzt(this, r6);
        goto L8
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final void zzk(zzsr r32) {
        Iterator r02 = this.zzb.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((zzy) r02.next()).zze(r32);
        goto L4
    }

    public final Map zzo() {
        return this.zzd;
    }
}
