package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.K;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.t;
import com.google.android.gms.common.internal.I;
import q2.AbstractC1571b;
import s2.C1681a;

/* loaded from: classes.dex */
public final class zbl {
    public zbl() {
    }

    public final t delete(p r22, Credential r32) {
        I.h(r22, "client must not be null");
        I.h(r32, "credential must not be null");
        zbi r02 = new zbi(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final t disableAutoSignIn(p r22) {
        I.h(r22, "client must not be null");
        zbj r02 = new zbj(this, r22);
        return ((K) r22).f10202b.doWrite(r02);
    }

    public final PendingIntent getHintPickerIntent(p r22, HintRequest r32) {
        I.h(r22, "client must not be null");
        I.h(r32, "request must not be null");
        i r23 = AbstractC1571b.f14949a;
        throw new UnsupportedOperationException();
    }

    public final t request(p r22, C1681a r32) {
        I.h(r22, "client must not be null");
        I.h(r32, "request must not be null");
        zbg r02 = new zbg(this, r22, r32);
        return ((K) r22).f10202b.doRead(r02);
    }

    public final t save(p r22, Credential r32) {
        I.h(r22, "client must not be null");
        I.h(r32, "credential must not be null");
        zbh r02 = new zbh(this, r22, r32);
        return ((K) r22).f10202b.doWrite(r02);
    }
}
