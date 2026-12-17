package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes.dex */
public final class B extends BasePendingResult {

    /* renamed from: a, reason: collision with root package name */
    public final Status f10152a;

    public B(Status r22) {
        super(null);
        this.f10152a = r22;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final v createFailedResult(Status r12) {
        return this.f10152a;
    }
}
