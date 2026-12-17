package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.internal.common.zzg;
import java.util.Objects;

/* loaded from: classes.dex */
public final class L extends zzg {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0871f f10359a;

    public L(AbstractC0871f r12, Looper r22) {
        Objects.requireNonNull(r12);
        this.f10359a = r12;
        super(r22);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r11) {
        AbstractC0871f r02 = this.f10359a;
        if (r02.zzd.get() == r11.arg1) goto L14;
        int r03 = r11.what;
        if (r03 == 2) goto L10;
        if (r03 == 1) goto L10;
        if (r03 == 7) goto L10;
        return;
    L10:
        G r112 = (G) r11.obj;
        if (r112 == null) goto L110;
        r112.c();
        return;
    L110:
        return;
    L14:
        int r12 = r11.what;
        if (r12 == 1) goto L23;
        if (r12 == 7) goto L23;
        if (r12 != 4) goto L21;
        if (r02.enableLocalFallback() == false) goto L23;
    L21:
        if (r11.what == 5) goto L23;
    L24:
        int r13 = r11.what;
        PendingIntent r7 = null;
        if (r13 != 4) goto L39;
        r02.zzn(new com.google.android.gms.common.a(r11.arg2));
        if (r02.zzg() == false) goto L34;
        if (r02.zzo() == true) goto L34;
        r02.zzd(3, null);
        return;
    L34:
        if (r02.zzm() == null) goto L36;
        com.google.android.gms.common.a r113 = r02.zzm();
    L37:
        r02.zzc.a(r113);
        r02.onConnectionFailed(r113);
        return;
    L36:
        r113 = new com.google.android.gms.common.a(8);
        goto L37
    L39:
        if (r13 == 5) goto L41;
        if (r13 != 3) goto L53;
        Object r14 = r11.obj;
        if ((r14 instanceof PendingIntent) == false) goto L50;
        r7 = (PendingIntent) r14;
    L50:
        com.google.android.gms.common.a r15 = new com.google.android.gms.common.a(r11.arg2, r7);
        r02.zzc.a(r15);
        r02.onConnectionFailed(r15);
        return;
    L53:
        if (r13 != 6) goto L59;
        r02.zzd(5, null);
        if (r02.zzk() == null) goto L57;
        int r16 = r11.arg2;
        ((InterfaceC0848h) ((C0885u) r02.zzk()).f10441a).b(r16);
    L57:
        r02.onConnectionSuspended(r11.arg2);
        r02.zze(5, 1, null);
        return;
    L59:
        if (r13 == 2) goto L61;
    L67:
        int r04 = r11.what;
        if (r04 == 2) goto L74;
        if (r04 == 1) goto L74;
        if (r04 == 7) goto L74;
        StringBuilder r17 = new StringBuilder(String.valueOf(r04).length() + 34);
        r17.append("Don't know how to handle message: ");
        r17.append(r04);
        Log.wtf("GmsClient", r17.toString(), new Exception());
        return;
    L74:
        G r05 = (G) r11.obj;
        monitor-enter(r05);
        Boolean r22 = r05.f10347a;     // Catch: Throwable -> L79
        if (r05.f10348b == false) goto L81;
        String r42 = r05.toString();     // Catch: Throwable -> L79
        StringBuilder r9 = new StringBuilder(r42.length() + 47);     // Catch: Throwable -> L79
        r9.append("Callback proxy ");     // Catch: Throwable -> L79
        r9.append(r42);     // Catch: Throwable -> L79
        r9.append(" being reused. This is not safe.");     // Catch: Throwable -> L79
        Log.w("GmsClient", r9.toString());     // Catch: Throwable -> L79
    L81:
        monitor-exit(r05);     // Catch: Throwable -> L79
        if (r22 == null) goto L92;
        AbstractC0871f r114 = r05.f10352f;
        int r18 = r05.f10350d;
        if (r18 == 0) goto L86;
        r114.zzd(1, null);
        Bundle r115 = r05.f10351e;
        if (r115 == null) goto L91;
        r7 = (PendingIntent) r115.getParcelable(AbstractC0871f.KEY_PENDING_INTENT);
    L91:
        r05.b(new com.google.android.gms.common.a(r18, r7));
        goto L92
    L86:
        if (r05.a() == true) goto L92;
        r114.zzd(1, null);
        r05.b(new com.google.android.gms.common.a(8, null));
    L92:
        monitor-enter(r05);
        r05.f10348b = true;     // Catch: Throwable -> L97
        monitor-exit(r05);     // Catch: Throwable -> L97
        r05.c();
        return;
    L97:
        th = move-exception;
        throw th;
    L79:
        th = move-exception;
        throw th;
    L61:
        if (r02.isConnected() == true) goto L67;
        G r116 = (G) r11.obj;
        if (r116 == null) goto L111;
        r116.c();
        return;
    L111:
        return;
    L41:
        if (r02.zzm() == null) goto L43;
        com.google.android.gms.common.a r117 = r02.zzm();
    L44:
        r02.zzc.a(r117);
        r02.onConnectionFailed(r117);
        return;
    L43:
        r117 = new com.google.android.gms.common.a(8);
    L23:
        if (r02.isConnecting() == true) goto L24;
        G r118 = (G) r11.obj;
        if (r118 == null) goto L112;
        r118.c();
        return;
    }
}
