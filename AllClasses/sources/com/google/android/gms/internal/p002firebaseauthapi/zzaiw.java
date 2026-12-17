package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zzaiw {
    private List<String> zza;

    public zzaiw() {
        this(null);
    }

    public static zzaiw zza() {
        return new zzaiw(null);
    }

    public final List<String> zzb() {
        return this.zza;
    }

    private zzaiw(List<String> r12) {
        this.zza = new ArrayList();
    }

    public zzaiw(int r22, List<String> r32) {
        if (r32 != null) goto L5;
    L13:
        this.zza = Collections.emptyList();
        return;
    L5:
        if (r32.isEmpty() == true) goto L13;
        int r23 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        r32.set(r23, e.a(r32.get(r23)));
        r23 = r23 + 1;
        goto L9
    L11:
        this.zza = Collections.unmodifiableList(r32);
    }
}
