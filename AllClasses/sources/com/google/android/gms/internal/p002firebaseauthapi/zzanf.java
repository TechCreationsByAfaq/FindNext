package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzanf extends zzang {
    public zzanf() {
        super(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzang
    public final void zza() {
        if (zze() == true) goto L17;
        int r02 = 0;
    L6:
        if (r02 >= zzb()) goto L11;
        Map.Entry r12 = zza(r02);
        if (((zzakz) r12.getKey()).zze() == false) goto L10;
        r12.setValue(Collections.unmodifiableList((List) r12.getValue()));
    L10:
        r02 = r02 + 1;
        goto L6
    L11:
        Iterator r03 = zzc().iterator();
    L13:
        if (r03.hasNext() == false) goto L17;
        Map.Entry r13 = (Map.Entry) r03.next();
        if (((zzakz) r13.getKey()).zze() == false) goto L13;
        r13.setValue(Collections.unmodifiableList((List) r13.getValue()));
    L17:
        super.zza();
    }
}
