package B3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import d5.C0986a;

/* renamed from: B3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0087l extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f634a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f635b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f636c;

    public /* synthetic */ C0087l(Object r12, int r22) {
        this.f634a = r22;
        this.f636c = r12;
        this.f635b = false;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r22, Intent r32) {
        switch(this.f634a) {
            case 0: goto L15;
            default: goto L4;
        };
    L4:
        NetworkInfo r23 = ((ConnectivityManager) r22.getSystemService("connectivity")).getActiveNetworkInfo();
        boolean r33 = this.f635b;
        if (r23 != null) goto L7;
    L9:
        boolean r24 = false;
    L10:
        this.f635b = r24;
        if (r24 == false) goto L26;
        if (r33 == true) goto L27;
        ((C0986a) this.f636c).f11127d.u();
        return;
    L27:
        return;
    L26:
        return;
    L7:
        if (r23.isConnected() == false) goto L9;
        r24 = true;
        goto L10
    L15:
        I.v r25 = (I.v) this.f636c;
        boolean r34 = r25.N();
        if (r25.N() == true) goto L18;
    L20:
        if (r34 == false) goto L22;
    L24:
        this.f635b = r34;
        return;
    L22:
        if (this.f635b == false) goto L24;
        r25.P(false);
        goto L24
    L18:
        if (this.f635b == true) goto L20;
        r25.P(true);
        goto L24
    }
}
