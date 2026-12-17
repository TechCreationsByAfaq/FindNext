package com.google.android.recaptcha.internal;

import A.AbstractC0028w;
import com.google.android.recaptcha.internal.zzkn;
import com.google.android.recaptcha.internal.zzko;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class zzkn<MessageType extends zzko<MessageType, BuilderType>, BuilderType extends zzkn<MessageType, BuilderType>> implements zzoh {
    public zzkn() {
    }

    public static void zzd(Iterable r42, List r52) {
        byte[] r02 = zznl.zzb;
        r42.getClass();
        int r12 = 0;
        if ((r42 instanceof zznu) == false) goto L23;
        List r43 = ((zznu) r42).zza();
        zznu r03 = (zznu) r52;
        int r53 = r52.size();
        Iterator r44 = r43.iterator();
    L6:
        if (r44.hasNext() == false) goto L49;
        Object r22 = r44.next();
        if (r22 == null) goto L9;
        if ((r22 instanceof zzle) == true) goto L17;
        if ((r22 instanceof byte[]) == true) goto L20;
        r03.add((String) r22);
        goto L6
    L20:
        byte[] r23 = (byte[]) r22;
        zzle.zzk(r23, 0, r23.length);
        r03.zzb();
        goto L6
    L17:
        zzle r24 = (zzle) r22;
        r03.zzb();
        goto L6
    L9:
        String r45 = AbstractC0028w.o("Element at index ", r03.size() - r53, " is null.");
        int r13 = r03.size();
    L10:
        r13 = r13 - 1;
        if (r13 < r53) goto L14;
        r03.remove(r13);
        goto L10
    L14:
        throw new NullPointerException(r45);
    L49:
        return;
    L23:
        if ((r42 instanceof zzor) == false) goto L25;
        r52.addAll((Collection) r42);
        return;
    L25:
        if ((r42 instanceof Collection) == false) goto L32;
        int r04 = ((Collection) r42).size();
        if ((r52 instanceof ArrayList) == false) goto L30;
        ((ArrayList) r52).ensureCapacity(r52.size() + r04);
    L30:
        if ((r52 instanceof zzot) == false) goto L32;
        ((zzot) r52).zzf(r52.size() + r04);
    L32:
        int r05 = r52.size();
        if ((r42 instanceof List) == true) goto L35;
    L42:
        Iterator r46 = r42.iterator();
    L44:
        if (r46.hasNext() == false) goto L70;
        Object r14 = r46.next();
        if (r14 != null) goto L48;
        zze(r52, r05);
    L48:
        r52.add(r14);
        goto L44
    L70:
        return;
    L35:
        if ((r42 instanceof RandomAccess) == false) goto L42;
        List r47 = (List) r42;
        int r25 = r47.size();
    L37:
        if (r12 >= r25) goto L69;
        Object r32 = r47.get(r12);
        if (r32 != null) goto L41;
        zze(r52, r05);
    L41:
        r52.add(r32);
        r12 = r12 + 1;
        goto L37
    }

    private static void zze(List r32, int r42) {
        String r02 = AbstractC0028w.o("Element at index ", r32.size() - r42, " is null.");
        int r12 = r32.size();
    L3:
        r12 = r12 - 1;
        if (r12 < r42) goto L7;
        r32.remove(r12);
        goto L3
    L7:
        throw new NullPointerException(r02);
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return zza();
    }

    public abstract zzkn zza();

    public abstract zzkn zzb(zzko r12);

    @Override // com.google.android.recaptcha.internal.zzoh
    public final /* bridge */ /* synthetic */ zzoh zzc(zzoi r22) {
        if (zzm().getClass().isInstance(r22) == false) goto L7;
        return zzb((zzko) r22);
    L7:
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
