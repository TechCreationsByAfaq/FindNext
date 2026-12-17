package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
final class bj extends y {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ bk f10596a;

    public bj(bk r12, String r22, long r32) {
        this.f10596a = r12;
        super(r22, r32);
    }

    @Override // com.google.android.play.core.integrity.y
    public final Task b(Activity r52, Bundle r6) {
        r6.putLong("cloud.prj", bk.f(this.f10596a));
        return this.f10596a.f10597c.c(r52, r6);
    }
}
