package com.google.gson.internal;

import com.google.android.gms.tasks.OnFailureListener;
import com.mapbox.common.movement.GoogleActivityRecognition;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements ObjectConstructor, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10702b;

    public /* synthetic */ b(String r12, int r22) {
        this.f10701a = r22;
        this.f10702b = r12;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch(this.f10701a) {
            case 0: goto L15;
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L7;
            default: goto L5;
        };
    L5:
        return ConstructorConstructor.u(this.f10702b);
    L7:
        return ConstructorConstructor.d(this.f10702b);
    L9:
        return ConstructorConstructor.q(this.f10702b);
    L11:
        return ConstructorConstructor.k(this.f10702b);
    L13:
        return ConstructorConstructor.n(this.f10702b);
    L15:
        return ConstructorConstructor.o(this.f10702b);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception r22) {
        GoogleActivityRecognition.Companion.a(this.f10702b, r22);
    }
}
