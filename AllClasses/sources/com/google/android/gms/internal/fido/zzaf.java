package com.google.android.gms.internal.fido;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzaf {
    public static final Appendable zza(Appendable r22, Iterator r32, zzag r42, String r52) {
        if (r32.hasNext() == false) goto L8;
        Map.Entry r53 = (Map.Entry) r32.next();
        r22.append(zzag.zzd(r53.getKey()));
        r22.append(" : ");
        r22.append(zzag.zzd(r53.getValue()));
    L6:
        if (r32.hasNext() == false) goto L8;
        r22.append(zzag.zzc(r42));
        Map.Entry r54 = (Map.Entry) r32.next();
        r22.append(zzag.zzd(r54.getKey()));
        r22.append(" : ");
        r22.append(zzag.zzd(r54.getValue()));
    L8:
        return r22;
    }
}
