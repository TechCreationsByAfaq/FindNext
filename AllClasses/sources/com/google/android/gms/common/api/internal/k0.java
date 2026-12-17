package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.AbstractBinderC0866a;
import com.google.android.gms.common.internal.InterfaceC0880o;
import java.util.Set;

/* loaded from: classes.dex */
public final class k0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10280a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10281b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10282c;

    public /* synthetic */ k0(int r12, Object r22, Object r32) {
        this.f10280a = r12;
        this.f10282c = r22;
        this.f10281b = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0880o r22 = null;
        switch(this.f10280a) {
            case 0: goto L56;
            case 1: goto L37;
            case 2: goto L29;
            default: goto L4;
        };
    L4:
        U2.g r02 = (U2.g) this.f10281b;
        com.google.android.gms.common.a r32 = r02.f7043b;
        boolean r42 = r32.b();
        Y r52 = (Y) this.f10282c;
        if (r42 == false) goto L26;
        com.google.android.gms.common.internal.F r03 = r02.f7044c;
        com.google.android.gms.common.internal.I.g(r03);
        com.google.android.gms.common.a r33 = r03.f10344c;
        if (r33.b() == true) goto L9;
        String r04 = String.valueOf(r33);
        Exception r12 = new Exception();
        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(r04), r12);
        r52.f10231h.e(r33);
        r52.f10230f.disconnect();
        return;
    L9:
        C.G r34 = r52.f10231h;
        IBinder r05 = r03.f10343b;
        if (r05 == null) goto L17;
        int r23 = AbstractBinderC0866a.f10387a;
        IInterface r43 = r05.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if ((r43 instanceof InterfaceC0880o) == false) goto L16;
        InterfaceC0880o r44 = (InterfaceC0880o) r43;
    L15:
        r22 = r44;
        goto L17
    L16:
        r44 = new com.google.android.gms.common.internal.X(r05, "com.google.android.gms.common.internal.IAccountAccessor");
    L17:
        r34.getClass();
        if (r22 == null) goto L25;
        Set r06 = r52.f10228d;
        if (r06 == null) goto L25;
        r34.f725e = r22;
        r34.f726f = r06;
        if (r34.f722b == false) goto L27;
        ((com.google.android.gms.common.api.g) r34.f723c).getRemoteService(r22, r06);
    L27:
        r52.f10230f.disconnect();
        return;
    L25:
        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
        r34.e(new com.google.android.gms.common.a(4));
        goto L27
    L26:
        r52.f10231h.e(r32);
        goto L27
    L29:
        C0857q r07 = (C0857q) this.f10281b;
        InterfaceC0856p r13 = (InterfaceC0856p) this.f10282c;
        Object r08 = r07.f10295b;
        if (r08 != null) goto L73;
        r13.onNotifyListenerFailed();
        return;
    L73:
        r13.notifyListener(r08);     // Catch: RuntimeException -> L34
        return;
    L34:
        e = move-exception;
        r13.onNotifyListenerFailed();
        throw e;
    L37:
        C.G r35 = (C.G) this.f10282c;
        I r45 = (I) ((C0849i) r35.g).j.get((C0842b) r35.f724d);
        if (r45 == null) goto L81;
        com.google.android.gms.common.a r53 = (com.google.android.gms.common.a) this.f10281b;
        if (r53.b() == false) goto L53;
        r35.f722b = true;
        com.google.android.gms.common.api.g r09 = (com.google.android.gms.common.api.g) r35.f723c;
        if (r09.requiresSignIn() == true) goto L45;
        r09.getRemoteService(null, r09.getScopesForConnectionlessNonSignIn());     // Catch: SecurityException -> L51
        return;
    L51:
        e = move-exception;
        Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
        r09.disconnect("Failed to get service from broker.");
        r45.p(new com.google.android.gms.common.a(10), null);
        return;
    L45:
        if (r35.f722b == false) goto L77;
        InterfaceC0880o r14 = (InterfaceC0880o) r35.f725e;
        if (r14 == null) goto L78;
        r09.getRemoteService(r14, (Set) r35.f726f);
        return;
    L78:
        return;
    L77:
        return;
    L53:
        r45.p(r53, null);
        return;
    L81:
        return;
    L56:
        if (((l0) this.f10282c).f10284a == false) goto L86;
        com.google.android.gms.common.a r15 = ((i0) this.f10281b).f10277b;
        if (r15.f10148b != 0) goto L61;
    L63:
        l0 r010 = (l0) this.f10282c;
        Activity r36 = r010.getActivity();
        int r46 = r15.f10148b;
        if (r010.f10287d.getErrorResolutionIntent(r36, r46, null) == null) goto L67;
        l0 r011 = (l0) this.f10282c;
        Activity r37 = r011.getActivity();
        InterfaceC0854n r47 = r011.mLifecycleFragment;
        int r54 = r15.f10148b;
        l0 r7 = (l0) this.f10282c;
        r011.f10287d.zag(r37, r47, r54, 2, r7);
        return;
    L67:
        if (r15.f10148b != 18) goto L69;
        l0 r012 = (l0) this.f10282c;
        Dialog r013 = r012.f10287d.zab(r012.getActivity(), r012);
        l0 r16 = (l0) this.f10282c;
        Context r24 = r16.getActivity().getApplicationContext();
        j0 r38 = new j0(this, r013);
        r16.f10287d.zac(r24, r38);
        return;
    L69:
        l0 r014 = (l0) this.f10282c;
        int r39 = ((i0) this.f10281b).f10276a;
        r014.f10285b.set(null);
        r014.a(r15, r39);
        return;
    L61:
        if (r15.f10149c == null) goto L63;
        l0 r25 = (l0) this.f10282c;
        InterfaceC0854n r310 = r25.mLifecycleFragment;
        Activity r26 = r25.getActivity();
        PendingIntent r17 = r15.f10149c;
        com.google.android.gms.common.internal.I.g(r17);
        int r48 = ((i0) this.f10281b).f10276a;
        int r55 = GoogleApiActivity.f10154b;
        Intent r56 = new Intent(r26, GoogleApiActivity.class);
        r56.putExtra("pending_intent", r17);
        r56.putExtra("failing_client_id", r48);
        r56.putExtra("notify_manager", false);
        r310.startActivityForResult(r56, 1);
        return;
    }

    public /* synthetic */ k0(C0857q r22, InterfaceC0856p r32) {
        this.f10280a = 2;
        this.f10281b = r22;
        this.f10282c = r32;
    }
}
