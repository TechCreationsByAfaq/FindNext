package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.StandardIntegrityManager;

/* loaded from: classes.dex */
final class az implements StandardIntegrityManager {

    /* renamed from: a, reason: collision with root package name */
    private final bn f10571a;

    /* renamed from: b, reason: collision with root package name */
    private final bt f10572b;

    public az(bn r12, bt r22) {
        this.f10571a = r12;
        this.f10572b = r22;
    }

    public final /* synthetic */ Task a(StandardIntegrityManager.PrepareIntegrityTokenRequest r8, Long r9) {
        final long r22 = r8.b();
        final long r42 = r9.longValue();
        r8.a();
        final bt r12 = this.f10572b;
        final int r6 = 0;
        return Tasks.forResult(new bs(r12, r22, r42, r6));
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager
    public final Task<StandardIntegrityManager.StandardIntegrityTokenProvider> prepareIntegrityToken(final StandardIntegrityManager.PrepareIntegrityTokenRequest r52) {
        long r02 = r52.b();
        r52.a();
        return this.f10571a.e(r02, 0).onSuccessTask(new ay(this, r52));
    }
}
