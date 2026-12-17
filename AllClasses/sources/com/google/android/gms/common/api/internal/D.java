package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Map;

/* loaded from: classes.dex */
public final class D implements com.google.android.gms.common.api.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f10178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f10179b;

    public D(E r12, BasePendingResult r22) {
        this.f10179b = r12;
        this.f10178a = r22;
    }

    @Override // com.google.android.gms.common.api.s
    public final void a(Status r22) {
        ((Map) this.f10179b.f10180a).remove(this.f10178a);
    }
}
