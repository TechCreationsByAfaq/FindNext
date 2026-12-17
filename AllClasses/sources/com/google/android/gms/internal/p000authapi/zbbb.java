package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.internal.C0874i;
import t2.t;

/* loaded from: classes.dex */
final class zbbb extends AbstractC0838a {
    public zbbb() {
    }

    @Override // com.google.android.gms.common.api.AbstractC0838a
    public final /* synthetic */ g buildClient(Context r8, Looper r9, C0874i r10, Object r11, InterfaceC0848h r12, InterfaceC0858s r13) {
        return new zbbh(r8, r9, (t) r11, r10, r12, r13);
    }
}
