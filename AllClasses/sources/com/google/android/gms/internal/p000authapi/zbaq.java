package com.google.android.gms.internal.p000authapi;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import t2.C1710a;
import t2.q;
import v.AbstractC1816w;
import y2.InterfaceC1961b;

/* loaded from: classes.dex */
public final class zbaq extends m {
    private static final h zba = null;
    private static final AbstractC0838a zbb = null;
    private static final i zbc = null;

    static {
        h r02 = new h();
        zba = r02;
        zbao r12 = new zbao();
        zbb = r12;
        zbc = new i("Auth.Api.Identity.Authorization.API", r12, r02);
    }

    public zbaq(Activity r7, q r8) {
        i r32 = zbc;
        String r82 = r8.f15534a;
        if (r82 == null) goto L5;
        I.e(r82);
    L5:
        String r83 = zbbj.zba();
        I.e(r83);
        super(r7, r7, r32, new q(r83), l.f10309c);
    }

    public final Task<C1710a> authorize(AuthorizationRequest r12) {
        I.g(r12);
        ArrayList r32 = r12.f10093a;
        if (r32 != null) goto L5;
    L7:
        boolean r22 = false;
    L8:
        I.a("requestedScopes cannot be null or empty", r22);
        String r23 = null;
        String r42 = r12.f10098f;
        if (r42 == null) goto L11;
        I.e(r42);
        String r8 = r42;
    L12:
        Account r43 = r12.f10097e;
        if (r43 == null) goto L15;
        Account r7 = r43;
    L16:
        boolean r44 = r12.f10096d;
        String r52 = r12.f10094b;
        if (r44 == false) goto L20;
        if (r52 == null) goto L20;
        boolean r6 = true;
        r23 = r52;
    L22:
        if (r12.f10095c == false) goto L30;
        if (r52 == null) goto L30;
        if (r23 != null) goto L26;
    L27:
        boolean r24 = true;
    L29:
        I.a("two different server client ids provided", r24);
        boolean r10 = r12.f10100m;
        String r45 = r52;
        boolean r53 = true;
    L31:
        final AuthorizationRequest r122 = new AuthorizationRequest(r32, r45, r53, r6, r7, r8, ((q) getApiOptions()).f15534a, r10);
        A r25 = B.a();
        r25.f10172c = new c[]{zbbi.zbc};
        r25.f10170a = new zban(this, r122);
        r25.f10171b = false;
        r25.f10173d = 1534;
        return doRead(r25.a());
    L26:
        if (r23.equals(r52) == true) goto L27;
        r24 = false;
    L30:
        r53 = false;
        r10 = false;
        r45 = r23;
    L20:
        r6 = false;
        goto L22
    L15:
        r7 = null;
        goto L16
    L11:
        r8 = null;
        goto L12
    L5:
        if (r32.isEmpty() == true) goto L7;
        r22 = true;
        goto L8
    }

    public final C1710a getAuthorizationResultFromIntent(Intent r52) {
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
        Parcelable.Creator<C1710a> r15 = C1710a.CREATOR;
        byte[] r53 = r52.getByteArrayExtra("authorization_result");
        if (r53 == null) goto L16;
        r32 = AbstractC1816w.d(r53, r15);
    L16:
        C1710a r33 = (C1710a) r32;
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

    public zbaq(Context r7, q r8) {
        i r32 = zbc;
        String r82 = r8.f15534a;
        if (r82 == null) goto L5;
        I.e(r82);
    L5:
        String r83 = zbbj.zba();
        I.e(r83);
        super(r7, null, r32, new q(r83), l.f10309c);
    }
}
