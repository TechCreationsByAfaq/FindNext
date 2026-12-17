package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.internal.base.zau;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class l0 extends AbstractC0853m implements DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f10284a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f10285b;

    /* renamed from: c, reason: collision with root package name */
    public final zau f10286c;

    /* renamed from: d, reason: collision with root package name */
    public final GoogleApiAvailability f10287d;

    public l0(InterfaceC0854n r22, GoogleApiAvailability r32) {
        super(r22);
        this.f10285b = new AtomicReference(null);
        this.f10286c = new zau(Looper.getMainLooper());
        this.f10287d = r32;
    }

    public abstract void a(com.google.android.gms.common.a r12, int r22);

    public abstract void b();

    public final void c(com.google.android.gms.common.a r32, int r42) {
        i0 r02 = new i0(r32, r42);
    L3:
        AtomicReference r33 = this.f10285b;
    L5:
        if (r33.compareAndSet(null, r02) == true) goto L6;
        if (r33.get() == null) goto L5;
        if (r33.get() == null) goto L3;
        return;
    L6:
        this.f10286c.post(new k0(0, this, r02));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0853m
    public final void onActivityResult(int r52, int r6, Intent r7) {
        AtomicReference r02 = this.f10285b;
        i0 r12 = (i0) r02.get();
        if (r52 == 1) goto L17;
        if (r52 != 2) goto L27;
        int r53 = this.f10287d.isGooglePlayServicesAvailable(getActivity());
        if (r53 != 0) goto L11;
        r02.set(null);
        b();
        return;
    L11:
        if (r12 != null) goto L13;
        return;
    L13:
        if (r12.f10277b.f10148b != 18) goto L27;
        if (r53 != 18) goto L27;
        return;
    L27:
        if (r12 == null) goto L32;
        r02.set(null);
        a(r12.f10277b, r12.f10276a);
        return;
    L32:
        return;
    L17:
        if (r6 != (-1)) goto L20;
        r02.set(null);
        b();
        return;
    L20:
        if (r6 != 0) goto L27;
        if (r12 == null) goto L31;
        int r54 = 13;
        if (r7 == null) goto L25;
        r54 = r7.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
    L25:
        com.google.android.gms.common.a r62 = new com.google.android.gms.common.a(1, r54, null, r12.f10277b.toString());
        r02.set(null);
        a(r62, r12.f10276a);
        return;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r42) {
        com.google.android.gms.common.a r43 = new com.google.android.gms.common.a(13, null);
        AtomicReference r02 = this.f10285b;
        i0 r22 = (i0) r02.get();
        if (r22 != null) goto L5;
        int r23 = -1;
    L6:
        r02.set(null);
        a(r43, r23);
        return;
    L5:
        r23 = r22.f10276a;
        goto L6
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0853m
    public final void onCreate(Bundle r52) {
        super.onCreate(r52);
        if (r52 == null) goto L10;
        AtomicReference r02 = this.f10285b;
        if (r52.getBoolean("resolving_error", false) == false) goto L7;
        i0 r22 = new i0(new com.google.android.gms.common.a(r52.getInt("failed_status"), (PendingIntent) r52.getParcelable("failed_resolution")), r52.getInt("failed_client_id", -1));
    L8:
        r02.set(r22);
        return;
    L7:
        r22 = null;
        goto L8
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0853m
    public final void onSaveInstanceState(Bundle r42) {
        super.onSaveInstanceState(r42);
        i0 r02 = (i0) this.f10285b.get();
        if (r02 != null) goto L5;
        return;
    L5:
        r42.putBoolean("resolving_error", true);
        r42.putInt("failed_client_id", r02.f10276a);
        com.google.android.gms.common.a r03 = r02.f10277b;
        r42.putInt("failed_status", r03.f10148b);
        r42.putParcelable("failed_resolution", r03.f10149c);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0853m
    public void onStart() {
        super.onStart();
        this.f10284a = true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0853m
    public void onStop() {
        this.f10284a = false;
    }
}
