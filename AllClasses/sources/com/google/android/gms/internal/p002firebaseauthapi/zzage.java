package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.tasks.OnFailureListener;
import f5.f;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzage implements OnFailureListener {
    public zzage(zzagc r12) {
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception r32) {
        zzagc.zza().c(f.r("SmsRetrieverClient failed to start: ", r32.getMessage()), new Object[0]);
    }
}
