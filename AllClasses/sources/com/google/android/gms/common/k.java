package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.IntentSender;
import f.AbstractC1102c;

/* loaded from: classes.dex */
public final class k implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f10456a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10457b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1102c f10458c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GoogleApiAvailability f10459d;

    public k(GoogleApiAvailability r12, Activity r22, int r32, AbstractC1102c r42) {
        this.f10459d = r12;
        this.f10456a = r22;
        this.f10457b = r32;
        this.f10458c = r42;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r32, int r42) {
        r32.dismiss();
        PendingIntent r33 = this.f10459d.getErrorResolutionPendingIntent(this.f10456a, this.f10457b, 0);
        if (r33 != null) goto L5;
        return;
    L5:
        IntentSender r34 = r33.getIntentSender();
        kotlin.jvm.internal.l.g(r34, "intentSender");
        f.j r43 = new f.j(r34, null, 0, 0);
        this.f10458c.a(r43);
    }
}
