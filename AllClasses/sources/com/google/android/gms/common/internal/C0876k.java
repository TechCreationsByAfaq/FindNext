package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.common.zzc;
import y2.AbstractC1960a;

/* renamed from: com.google.android.gms.common.internal.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0876k extends AbstractC1960a {
    public static final Parcelable.Creator<C0876k> CREATOR = null;

    /* renamed from: t, reason: collision with root package name */
    public static final Scope[] f10405t = null;

    /* renamed from: u, reason: collision with root package name */
    public static final com.google.android.gms.common.c[] f10406u = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10407a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10408b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10409c;

    /* renamed from: d, reason: collision with root package name */
    public String f10410d;

    /* renamed from: e, reason: collision with root package name */
    public IBinder f10411e;

    /* renamed from: f, reason: collision with root package name */
    public Scope[] f10412f;

    /* renamed from: l, reason: collision with root package name */
    public Bundle f10413l;

    /* renamed from: m, reason: collision with root package name */
    public Account f10414m;

    /* renamed from: n, reason: collision with root package name */
    public com.google.android.gms.common.c[] f10415n;

    /* renamed from: o, reason: collision with root package name */
    public com.google.android.gms.common.c[] f10416o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f10417p;

    /* renamed from: q, reason: collision with root package name */
    public final int f10418q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f10419r;

    /* renamed from: s, reason: collision with root package name */
    public final String f10420s;

    static {
        CREATOR = new S4.c(16);
        f10405t = new Scope[0];
        f10406u = new com.google.android.gms.common.c[0];
    }

    public C0876k(int r13, int r14, int r15, String r16, IBinder r17, Scope[] r18, Bundle r19, Account r20, com.google.android.gms.common.c[] r21, com.google.android.gms.common.c[] r22, boolean r23, int r24, boolean r25, String r26) {
        if (r18 != null) goto L5;
        Scope[] r42 = f10405t;
    L6:
        if (r19 != null) goto L8;
        Bundle r52 = new Bundle();
    L9:
        com.google.android.gms.common.c[] r6 = f10406u;
        if (r21 != null) goto L12;
        com.google.android.gms.common.c[] r7 = r6;
    L13:
        if (r22 == null) goto L16;
        r6 = r22;
    L16:
        this.f10407a = r13;
        this.f10408b = r14;
        this.f10409c = r15;
        if ("com.google.android.gms".equals(r16) == false) goto L19;
        this.f10410d = "com.google.android.gms";
    L21:
        if (r13 >= 2) goto L38;
        Account r02 = null;
        if (r17 == null) goto L37;
        int r8 = AbstractBinderC0866a.f10387a;
        IInterface r9 = r17.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if ((r9 instanceof InterfaceC0880o) == false) goto L27;
        IInterface r92 = (InterfaceC0880o) r9;
    L28:
        if (r92 == null) goto L37;
        long r10 = Binder.clearCallingIdentity();
        X r93 = (X) r92;     // Catch: RemoteException -> L32 Throwable -> L34
        Parcel r27 = r93.zzB(2, r93.zza());     // Catch: RemoteException -> L32 Throwable -> L34
        Account r32 = (Account) zzc.zzb(r27, Account.CREATOR);     // Catch: RemoteException -> L32 Throwable -> L34
        r27.recycle();     // Catch: RemoteException -> L32 Throwable -> L34
        Binder.restoreCallingIdentity(r10);
        r02 = r32;
    L41:
        goto L37
    L34:
        th = move-exception;
        Binder.restoreCallingIdentity(r10);
        throw th;
    L32:
        Log.w("AccountAccessor", "Remote account accessor probably died");     // Catch: Throwable -> L34
        Binder.restoreCallingIdentity(r10);
        goto L41
    L27:
        r92 = new X(r17, "com.google.android.gms.common.internal.IAccountAccessor");
    L37:
        this.f10414m = r02;
        this.f10412f = r42;
        this.f10413l = r52;
        this.f10415n = r7;
        this.f10416o = r6;
        this.f10417p = r23;
        this.f10418q = r24;
        this.f10419r = r25;
        this.f10420s = r26;
        return;
    L38:
        this.f10411e = r17;
        r02 = r20;
        goto L37
    L19:
        this.f10410d = r16;
        goto L21
    L12:
        r7 = r21;
        goto L13
    L8:
        r52 = r19;
        goto L9
    L5:
        r42 = r18;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        S4.c.a(this, r12, r22);
    }
}
