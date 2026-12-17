package com.google.android.gms.common.api.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.google.android.gms.common.internal.C0874i;
import com.google.android.gms.internal.base.zac;
import java.util.Set;
import x2.C1930b;

/* loaded from: classes.dex */
public final class Y extends U2.c implements com.google.android.gms.common.api.n, com.google.android.gms.common.api.o {

    /* renamed from: i, reason: collision with root package name */
    public static final C2.g f10224i = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f10225a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f10226b;

    /* renamed from: c, reason: collision with root package name */
    public final C2.g f10227c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f10228d;

    /* renamed from: e, reason: collision with root package name */
    public final C0874i f10229e;

    /* renamed from: f, reason: collision with root package name */
    public U2.a f10230f;

    /* renamed from: h, reason: collision with root package name */
    public C.G f10231h;

    static {
        f10224i = T2.b.f6872a;
    }

    public Y(Context r22, Handler r32, C0874i r42) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f10225a = r22;
        this.f10226b = r32;
        this.f10229e = r42;
        this.f10228d = r42.f10393a;
        this.f10227c = f10224i;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0848h
    public final void b(int r32) {
        C.G r02 = this.f10231h;
        I r03 = (I) ((C0849i) r02.g).j.get((C0842b) r02.f724d);
        if (r03 != null) goto L5;
        return;
    L5:
        if (r03.j == false) goto L7;
        r03.q(new com.google.android.gms.common.a(17));
        return;
    L7:
        r03.b(r32);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0848h
    public final void c() {
        U2.a r02 = this.f10230f;
        r02.getClass();
        r02.f7032b.getClass();     // Catch: RemoteException -> L8
        Account r42 = new Account(AbstractC0871f.DEFAULT_ACCOUNT, "com.google");     // Catch: RemoteException -> L8
        if (AbstractC0871f.DEFAULT_ACCOUNT.equals(r42.name) == false) goto L10;
        GoogleSignInAccount r32 = C1930b.a(r02.getContext()).b();     // Catch: RemoteException -> L8
    L11:
        Integer r6 = r02.f7034d;     // Catch: RemoteException -> L8
        com.google.android.gms.common.internal.I.g(r6);     // Catch: RemoteException -> L8
        com.google.android.gms.common.internal.E r52 = new com.google.android.gms.common.internal.E(2, r42, r6.intValue(), r32);     // Catch: RemoteException -> L8
        U2.d r03 = (U2.d) r02.getService();     // Catch: RemoteException -> L8
        U2.f r33 = new U2.f(1, r52);     // Catch: RemoteException -> L8
        Parcel r43 = r03.zaa();     // Catch: RemoteException -> L8
        zac.zac(r43, r33);     // Catch: RemoteException -> L8
        zac.zad(r43, this);     // Catch: RemoteException -> L8
        r03.zac(12, r43);     // Catch: RemoteException -> L8
        return;
    L10:
        r32 = null;
    L8:
        e = move-exception;
        Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
        this.f10226b.post(new k0(3, this, new U2.g(1, new com.google.android.gms.common.a(8, null), null)));     // Catch: RemoteException -> L16
        return;
    L16:
        Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0858s
    public final void e(com.google.android.gms.common.a r22) {
        this.f10231h.e(r22);
    }
}
