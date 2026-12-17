package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
final class u implements av {

    /* renamed from: a, reason: collision with root package name */
    private Context f10639a;

    private u() {
    }

    public final u a(Context r12) {
        r12.getClass();
        this.f10639a = r12;
        return this;
    }

    @Override // com.google.android.play.core.integrity.av
    public final aw b() {
        Context r02 = this.f10639a;
        if (r02 == null) goto L7;
        return new w(r02, null);
    L7:
        throw new IllegalStateException(String.valueOf(Context.class.getCanonicalName()).concat(" must be set"));
    }

    public /* synthetic */ u(t r12) {
    }
}
