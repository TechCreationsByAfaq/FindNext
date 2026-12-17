package com.google.android.gms.internal.fido;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.C0874i;

/* loaded from: classes.dex */
public final class zzx extends AbstractC0838a {
    public zzx() {
    }

    @Override // com.google.android.gms.common.api.AbstractC0838a
    public final /* synthetic */ g buildClient(Context r7, Looper r8, C0874i r9, Object r10, n r11, o r12) {
        d r102 = (d) r10;
        return new zzy(r7, r8, r9, r11, r12);
    }
}
