package B3;

import android.net.ConnectivityManager;
import android.net.Network;
import d5.C0986a;

/* renamed from: B3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0086k extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f633b;

    public /* synthetic */ C0086k(Object r12, int r22) {
        this.f632a = r22;
        this.f633b = r12;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network r22) {
        switch(this.f632a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((C0986a) this.f633b).f11127d.u();
        return;
    L6:
        ((I.v) this.f633b).P(true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network r22, boolean r32) {
        switch(this.f632a) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        super.onBlockedStatusChanged(r22, r32);
        return;
    L6:
        if (r32 == true) goto L9;
        ((C0986a) this.f633b).f11127d.u();
        return;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network r22) {
        switch(this.f632a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        super.onLost(r22);
        return;
    L6:
        ((I.v) this.f633b).P(false);
    }
}
