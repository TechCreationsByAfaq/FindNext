package com.google.android.gms.internal.fido;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class zzag {
    private final String zza;

    private zzag(String r12) {
        this.zza = ",\n  ";
    }

    public static zzag zza(String r12) {
        return new zzag(",\n  ");
    }

    public static /* bridge */ /* synthetic */ String zzc(zzag r02) {
        return r02.zza;
    }

    public static final CharSequence zzd(Object r12) {
        r12.getClass();
        if ((r12 instanceof CharSequence) == false) goto L6;
        return (CharSequence) r12;
    L6:
        return r12.toString();
    }

    public final Appendable zzb(Appendable r22, Iterator r32) {
        if (r32.hasNext() == false) goto L8;
        r22.append(zzd(r32.next()));
    L6:
        if (r32.hasNext() == false) goto L8;
        r22.append(this.zza);
        r22.append(zzd(r32.next()));
    L8:
        return r22;
    }
}
