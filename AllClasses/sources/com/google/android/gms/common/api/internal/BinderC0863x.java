package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.common.api.internal.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0863x extends AbstractBinderC0850j {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0846f f10307a;

    public BinderC0863x(InterfaceC0846f r12) {
        this.f10307a = r12;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0851k
    public final void onResult(Status r22) {
        this.f10307a.setResult(r22);
    }
}
