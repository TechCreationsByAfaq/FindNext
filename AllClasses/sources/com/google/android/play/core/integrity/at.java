package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class at {

    /* renamed from: a, reason: collision with root package name */
    private final V2.j f10564a;

    /* renamed from: b, reason: collision with root package name */
    private final V2.j f10565b;

    public at(V2.j r12, V2.j r22) {
        this.f10564a = r12;
        this.f10565b = r22;
    }

    public final as a(Activity r9, TaskCompletionSource r10, V2.e r11) {
        Object r02 = this.f10564a.a();
        r02.getClass();
        k r32 = (k) this.f10565b.a();
        r32.getClass();
        r9.getClass();
        r11.getClass();
        return new as((Context) r02, r32, r9, r10, r11);
    }
}
