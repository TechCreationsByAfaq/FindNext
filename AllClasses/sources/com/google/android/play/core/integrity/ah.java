package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
final class ah extends y {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f10536a;

    public ah(ai r12, String r22, long r32) {
        this.f10536a = r12;
        super(r22, r32);
    }

    @Override // com.google.android.play.core.integrity.y
    public final Task b(Activity r22, Bundle r32) {
        return this.f10536a.f10537a.b(r22, r32);
    }
}
