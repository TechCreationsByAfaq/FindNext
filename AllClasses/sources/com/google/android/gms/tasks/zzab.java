package com.google.android.gms.tasks;

import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes.dex */
final class zzab implements Continuation {
    final /* synthetic */ Collection zza;

    public zzab(Collection r12) {
        this.zza = r12;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* bridge */ /* synthetic */ Object then(Task r22) {
        ArrayList r23 = new ArrayList();
        r23.addAll(this.zza);
        return Tasks.forResult(r23);
    }
}
