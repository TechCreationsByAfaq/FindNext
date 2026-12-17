package com.google.android.play.core.integrity;

import V2.A;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class be extends A {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f10579a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ bn f10580b;

    public be(bn r12, TaskCompletionSource r22, Context r32) {
        this.f10580b = r12;
        this.f10579a = r32;
        super(r22);
    }

    @Override // V2.A
    public final void b() {
        Context r02 = this.f10579a;
        TaskCompletionSource r12 = bn.f(this.f10580b);
        V2.z r22 = V2.g.f7118a;
        PackageInfo r03 = r02.getPackageManager().getPackageInfo(com.google.android.gms.common.d.GOOGLE_PLAY_STORE_PACKAGE, 64);     // Catch: PackageManager.NameNotFoundException -> L15
        ApplicationInfo r23 = r03.applicationInfo;
        if (r23 == null) goto L12;
        if (r23.enabled == false) goto L12;
        if (V2.g.a(r03.signatures) == false) goto L12;
        int r04 = r03.versionCode;
    L13:
        r12.trySetResult(Integer.valueOf(r04));
        return;
    L12:
        r04 = 0;
        goto L13
    }
}
