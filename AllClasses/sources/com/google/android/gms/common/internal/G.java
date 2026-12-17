package com.google.android.gms.common.internal;

import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f10347a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10348b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0871f f10349c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10350d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f10351e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0871f f10352f;

    public G(AbstractC0871f r22, int r32, Bundle r42) {
        this.f10352f = r22;
        Boolean r02 = Boolean.TRUE;
        this.f10349c = r22;
        this.f10347a = r02;
        this.f10348b = false;
        this.f10350d = r32;
        this.f10351e = r42;
    }

    public abstract boolean a();

    public abstract void b(com.google.android.gms.common.a r12);

    public final void c() {
        d();
        AbstractC0871f r02 = this.f10349c;
        ArrayList r12 = r02.zzj();
        monitor-enter(r12);
        r02.zzj().remove(this);     // Catch: Throwable -> L7
        monitor-exit(r12);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void d() {
        monitor-enter(this);
        this.f10347a = null;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
