package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes.dex */
public final class A extends C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10330a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f10331b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10332c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10333d;

    public /* synthetic */ A(Intent r12, Object r22, int r32, int r42) {
        this.f10330a = r42;
        this.f10331b = r12;
        this.f10333d = r22;
        this.f10332c = r32;
    }

    @Override // com.google.android.gms.common.internal.C
    public final void a() {
        switch(this.f10330a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        Intent r02 = this.f10331b;
        if (r02 == null) goto L12;
        ((M1.l) this.f10333d).startActivityForResult(r02, this.f10332c);
        return;
    L12:
        return;
    L8:
        Intent r03 = this.f10331b;
        if (r03 == null) goto L13;
        ((Activity) this.f10333d).startActivityForResult(r03, this.f10332c);
        return;
    }
}
