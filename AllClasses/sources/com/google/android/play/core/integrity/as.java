package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* loaded from: classes.dex */
final class as extends V2.x {

    /* renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f10558a;

    /* renamed from: b, reason: collision with root package name */
    final V2.e f10559b;

    /* renamed from: c, reason: collision with root package name */
    private final V2.z f10560c;

    /* renamed from: d, reason: collision with root package name */
    private final String f10561d;

    /* renamed from: e, reason: collision with root package name */
    private final k f10562e;

    /* renamed from: f, reason: collision with root package name */
    private final Activity f10563f;

    public as(Context r32, k r42, Activity r52, TaskCompletionSource r6, V2.e r7) {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
        this.f10560c = new V2.z("RequestDialogCallbackImpl");
        this.f10561d = r32.getPackageName();
        this.f10562e = r42;
        this.f10558a = r6;
        this.f10563f = r52;
        this.f10559b = r7;
    }

    @Override // V2.y
    public final void b(Bundle r6) {
        this.f10559b.d(this.f10558a);
        this.f10560c.b("onRequestDialog(%s)", new Object[]{this.f10561d});
        com.google.android.gms.common.api.j r02 = this.f10562e.a(r6);
        if (r02 == null) goto L6;
        this.f10558a.trySetException(r02);
        return;
    L6:
        PendingIntent r62 = (PendingIntent) r6.getParcelable("dialog.intent");
        if (r62 != null) goto L13;
        V2.z r63 = this.f10560c;
        Object[] r12 = {this.f10561d};
        r63.getClass();
        if (Log.isLoggable("PlayCore", 6) == false) goto L11;
        Log.e("PlayCore", V2.z.c(r63.f7127a, "onRequestDialog(%s): got null dialog intent", r12));
    L11:
        this.f10558a.trySetResult(0);
        return;
    L13:
        Intent r22 = new Intent(this.f10563f, PlayCoreDialogWrapperActivity.class);
        r22.putExtra("confirmation_intent", r62);
        r22.setFlags(536870912);
        r22.putExtra("result_receiver", new ar(this, this.f10559b.a()));
        V2.z r64 = this.f10560c;
        Object[] r13 = new Object[0];
        r64.getClass();
        if (Log.isLoggable("PlayCore", 3) == false) goto L16;
        Log.d("PlayCore", V2.z.c(r64.f7127a, "Starting dialog intent...", r13));
    L16:
        this.f10563f.startActivityForResult(r22, 0);
    }
}
