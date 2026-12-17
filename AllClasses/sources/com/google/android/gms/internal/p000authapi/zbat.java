package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.internal.C0874i;
import t2.r;

/* loaded from: classes.dex */
final class zbat extends AbstractC0838a {
    public zbat() {
    }

    @Override // com.google.android.gms.common.api.AbstractC0838a
    public final /* synthetic */ g buildClient(Context r8, Looper r9, C0874i r10, Object r11, InterfaceC0848h r12, InterfaceC0858s r13) {
        return new zbx(r8, r9, (r) r11, r10, r12, r13);
    }
}
