package com.google.android.gms.internal.p001authapiphone;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.internal.C0874i;

/* loaded from: classes.dex */
final class zzt extends AbstractC0838a {
    public zzt() {
    }

    @Override // com.google.android.gms.common.api.AbstractC0838a
    public final /* synthetic */ g buildClient(Context r7, Looper r8, C0874i r9, Object r10, InterfaceC0848h r11, InterfaceC0858s r12) {
        d r102 = (d) r10;
        return new zzw(r7, r8, r9, r11, r12);
    }
}
