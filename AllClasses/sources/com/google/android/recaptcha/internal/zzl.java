package com.google.android.recaptcha.internal;

import K2.h;
import L5.F;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.f;
import o5.C1510j;
import p5.AbstractC1551q;
import p5.C1553s;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzl {
    private final List zza;
    private zzek zzb;

    /* JADX WARN: Multi-variable type inference failed */
    public zzl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static final /* synthetic */ zzek zza(zzl r02) {
        return r02.zzb;
    }

    public static final /* synthetic */ void zze(zzl r02, zzek r12) {
        r02.zzb = r12;
    }

    private final void zzh(zze... r22) {
        AbstractC1551q.l0(this.zza, r22);
    }

    public final Object zzb(String r8, long r9, InterfaceC1690d r11) {
        return F.h(new zzh(this, r8, r9, null), r11);
    }

    public final Object zzc(long r13, zzsc r15, zzek r16, InterfaceC1690d r17) {
        if ((r17 instanceof zzi) == false) goto L7;
        zzi r12 = (zzi) r17;
        int r22 = r12.zzc;
        if ((r22 & Integer.MIN_VALUE) == 0) goto L7;
        r12.zzc = r22 - Integer.MIN_VALUE;
    L8:
        Object r02 = r12.zza;
        EnumC1740a r10 = EnumC1740a.f15587a;
        int r23 = r12.zzc;
        if (r23 == 0) goto L14;
        if (r23 != 1) goto L13;
        h.R(r02);
    L18:
        return ((C1510j) r02).f14129a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r02);
        zzk r03 = new zzk(this, r16, r13, r15, null);
        r12.zzc = 1;
        r02 = F.h(r03, r12);
        if (r02 != r10) goto L18;
        return r10;
    L7:
        r12 = new zzi(this, r17);
        goto L8
    }

    public final List zzd() {
        return this.zza;
    }

    public final void zzf(zze... r22) {
        zzh((zze[]) Arrays.copyOf(r22, 1));
    }

    public final void zzg(zzsr r32) {
        Iterator r02 = this.zza.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((zze) r02.next()).zzk(r32);
        goto L4
    }

    public /* synthetic */ zzl(List r12, int r22, f r32) {
        C1553s r13 = C1553s.f14914a;
        this.zza = new ArrayList();
        zze[] r14 = (zze[]) r13.toArray(new zze[0]);
        zzh((zze[]) Arrays.copyOf(r14, r14.length));
    }
}
