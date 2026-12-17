package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* loaded from: classes.dex */
abstract class y {

    /* renamed from: a, reason: collision with root package name */
    private final V2.z f10646a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10647b;

    /* renamed from: c, reason: collision with root package name */
    private final long f10648c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f10649d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f10650e;

    public y(String r32, long r42) {
        this.f10646a = new V2.z("IntegrityDialogWrapper");
        this.f10649d = new Object();
        this.f10647b = r32;
        this.f10648c = r42;
    }

    public final Task a(Activity r9, int r10) {
        Object r22 = this.f10649d;
        monitor-enter(r22);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f10650e == false) goto L11;
        Task r92 = Tasks.forResult(0);     // Catch: Throwable -> L9
        monitor-exit(r22);     // Catch: Throwable -> L9
        return r92;
    L11:
        this.f10650e = true;     // Catch: Throwable -> L9
        monitor-exit(r22);     // Catch: Throwable -> L9
        V2.z r23 = this.f10646a;
        Object[] r42 = {Integer.valueOf(r10)};
        r23.getClass();
        if (Log.isLoggable("PlayCore", 3) == false) goto L16;
        Log.d("PlayCore", V2.z.c(r23.f7127a, "checkAndShowDialog(%s)", r42));
    L16:
        Bundle r24 = new Bundle();
        r24.putInt("dialog.intent.type", r10);
        r24.putString("package.name", this.f10647b);
        r24.putInt("playcore.integrity.version.major", 1);
        r24.putInt("playcore.integrity.version.minor", 3);
        r24.putInt("playcore.integrity.version.patch", 0);
        r24.putLong("request.token.sid", this.f10648c);
        return b(r9, r24);
    }

    public abstract Task b(Activity r12, Bundle r22);
}
