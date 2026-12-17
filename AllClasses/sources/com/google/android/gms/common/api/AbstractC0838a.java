package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.internal.C0874i;

/* renamed from: com.google.android.gms.common.api.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0838a extends f {
    @Deprecated
    public g buildClient(Context r12, Looper r22, C0874i r32, Object r42, n r52, o r6) {
        return buildClient(r12, r22, r32, r42, r52, r6);
    }

    public g buildClient(Context r12, Looper r22, C0874i r32, Object r42, InterfaceC0848h r52, InterfaceC0858s r6) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }
}
