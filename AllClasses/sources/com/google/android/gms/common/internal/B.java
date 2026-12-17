package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.InterfaceC0854n;

/* loaded from: classes.dex */
public final class B extends C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f10334a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0854n f10335b;

    public B(Intent r12, InterfaceC0854n r22) {
        this.f10334a = r12;
        this.f10335b = r22;
    }

    @Override // com.google.android.gms.common.internal.C
    public final void a() {
        Intent r02 = this.f10334a;
        if (r02 == null) goto L6;
        this.f10335b.startActivityForResult(r02, 2);
        return;
    }
}
