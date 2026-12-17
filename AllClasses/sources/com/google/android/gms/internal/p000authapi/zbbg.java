package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.internal.C0849i;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Set;
import t2.C1711b;
import t2.c;
import t2.d;
import t2.e;
import t2.f;
import t2.g;
import t2.n;
import t2.o;
import t2.t;
import v.AbstractC1816w;
import y2.InterfaceC1961b;

/* loaded from: classes.dex */
public final class zbbg extends m implements n {
    private static final h zba = null;
    private static final AbstractC0838a zbb = null;
    private static final i zbc = null;
    private final String zbd;

    static {
        h r02 = new h();
        zba = r02;
        zbbb r12 = new zbbb();
        zbb = r12;
        zbc = new i("Auth.Api.Identity.SignIn.API", r12, r02);
    }

    public zbbg(Activity r7, t r8) {
        super(r7, r7, zbc, r8, l.f10309c);
        this.zbd = zbbj.zba();
    }

    @Override // t2.n
    public final Task<g> beginSignIn(f r11) {
        I.g(r11);
        C1711b r32 = r11.f15504b;
        I.g(r32);
        e r22 = r11.f15503a;
        I.g(r22);
        d r7 = r11.f15508f;
        I.g(r7);
        c r8 = r11.f15509l;
        I.g(r8);
        final f r9 = new f(r22, r32, this.zbd, r11.f15506d, r11.f15507e, r7, r8);
        A r112 = B.a();
        r112.f10172c = new com.google.android.gms.common.c[]{zbbi.zba};
        r112.f10170a = new zbax(this, r9);
        r112.f10171b = false;
        r112.f10173d = 1553;
        return doRead(r112.a());
    }

    public final String getPhoneNumberFromIntent(Intent r42) {
        Status r02 = Status.f10160l;
        if (r42 == null) goto L22;
        Parcelable.Creator<Status> r12 = Status.CREATOR;
        byte[] r22 = r42.getByteArrayExtra("status");
        if (r22 != null) goto L7;
        InterfaceC1961b r13 = null;
    L8:
        Status r14 = (Status) r13;
        if (r14 == null) goto L20;
        if (r14.b() == false) goto L18;
        String r43 = r42.getStringExtra("phone_number_hint_result");
        if (r43 == null) goto L16;
        return r43;
    L16:
        throw new j(r02);
    L18:
        throw new j(r14);
    L20:
        throw new j(Status.f10162n);
    L7:
        r13 = AbstractC1816w.d(r22, r12);
        goto L8
    L22:
        throw new j(r02);
    }

    public final Task<PendingIntent> getPhoneNumberHintIntent(final t2.i r52) {
        I.g(r52);
        A r02 = B.a();
        r02.f10172c = new com.google.android.gms.common.c[]{zbbi.zbh};
        r02.f10170a = new zbba(this, r52);
        r02.f10173d = 1653;
        return doRead(r02.a());
    }

    public final o getSignInCredentialFromIntent(Intent r52) {
        Status r02 = Status.f10160l;
        if (r52 == null) goto L26;
        Parcelable.Creator<Status> r12 = Status.CREATOR;
        byte[] r22 = r52.getByteArrayExtra("status");
        InterfaceC1961b r32 = null;
        if (r22 != null) goto L7;
        InterfaceC1961b r13 = null;
    L8:
        Status r14 = (Status) r13;
        if (r14 == null) goto L24;
        if (r14.b() == false) goto L22;
        Parcelable.Creator<o> r15 = o.CREATOR;
        byte[] r53 = r52.getByteArrayExtra("sign_in_credential");
        if (r53 == null) goto L16;
        r32 = AbstractC1816w.d(r53, r15);
    L16:
        o r33 = (o) r32;
        if (r33 == null) goto L20;
        return r33;
    L20:
        throw new j(r02);
    L22:
        throw new j(r14);
    L24:
        throw new j(Status.f10162n);
    L7:
        r13 = AbstractC1816w.d(r22, r12);
        goto L8
    L26:
        throw new j(r02);
    }

    @Override // t2.n
    public final Task<PendingIntent> getSignInIntent(t2.j r9) {
        I.g(r9);
        String r12 = r9.f15512a;
        I.g(r12);
        final t2.j r7 = new t2.j(r12, r9.f15513b, this.zbd, r9.f15515d, r9.f15516e, r9.f15517f);
        A r92 = B.a();
        r92.f10172c = new com.google.android.gms.common.c[]{zbbi.zbf};
        r92.f10170a = new zbay(this, r7);
        r92.f10173d = 1555;
        return doRead(r92.a());
    }

    public final Task<Void> signOut() {
        getApplicationContext().getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set r02 = p.f10312a;
        monitor-enter(r02);
        monitor-exit(r02);     // Catch: Throwable -> L11
        Iterator r03 = r02.iterator();
        if (r03.hasNext() == true) goto L9;
        C0849i.a();
        A r04 = B.a();
        r04.f10172c = new com.google.android.gms.common.c[]{zbbi.zbb};
        r04.f10170a = new zbaz(this);
        r04.f10171b = false;
        r04.f10173d = 1554;
        return doWrite(r04.a());
    L9:
        ((p) r03.next()).getClass();
        throw new UnsupportedOperationException();
    L11:
        th = move-exception;
        throw th;
    }

    public final /* synthetic */ void zba(t2.i r22, zbbh r32, TaskCompletionSource r42) {
        zbbf r02 = new zbbf(this, r42);
        ((zbam) r32.getService()).zbd(r02, r22, this.zbd);
    }

    public final /* synthetic */ void zbb(zbbh r22, TaskCompletionSource r32) {
        zbbd r02 = new zbbd(this, r32);
        ((zbam) r22.getService()).zbf(r02, this.zbd);
    }

    public zbbg(Context r7, t r8) {
        super(r7, null, zbc, r8, l.f10309c);
        this.zbd = zbbj.zba();
    }
}
