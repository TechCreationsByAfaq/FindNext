package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
final class q implements x {

    /* renamed from: a, reason: collision with root package name */
    private Context f10632a;

    private q() {
    }

    public final q a(Context r12) {
        r12.getClass();
        this.f10632a = r12;
        return this;
    }

    @Override // com.google.android.play.core.integrity.x
    public final s b() {
        Context r02 = this.f10632a;
        if (r02 == null) goto L7;
        return new s(r02, null);
    L7:
        throw new IllegalStateException(String.valueOf(Context.class.getCanonicalName()).concat(" must be set"));
    }

    public /* synthetic */ q(p r12) {
    }
}
