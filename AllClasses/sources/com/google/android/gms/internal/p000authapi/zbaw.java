package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import t2.h;
import t2.k;
import t2.r;
import v.AbstractC1816w;
import y2.InterfaceC1961b;

/* loaded from: classes.dex */
public final class zbaw extends m implements h {
    private static final com.google.android.gms.common.api.h zba = null;
    private static final AbstractC0838a zbb = null;
    private static final i zbc = null;
    private final String zbd;

    static {
        com.google.android.gms.common.api.h r02 = new com.google.android.gms.common.api.h();
        zba = r02;
        zbat r12 = new zbat();
        zbb = r12;
        zbc = new i("Auth.Api.Identity.CredentialSaving.API", r12, r02);
    }

    public zbaw(Activity r7, r r8) {
        super(r7, r7, zbc, r8, l.f10309c);
        this.zbd = zbbj.zba();
    }

    public final Status getStatusFromIntent(Intent r42) {
        Status r02 = Status.f10160l;
        if (r42 != null) goto L5;
        return r02;
    L5:
        Parcelable.Creator<Status> r12 = Status.CREATOR;
        byte[] r43 = r42.getByteArrayExtra("status");
        if (r43 != null) goto L8;
        InterfaceC1961b r44 = null;
    L9:
        Status r45 = (Status) r44;
        if (r45 != null) goto L12;
        return r02;
    L12:
        return r45;
    L8:
        r44 = AbstractC1816w.d(r43, r12);
        goto L9
    }

    public final Task<k> saveAccountLinkingToken(SaveAccountLinkingTokenRequest r11) {
        I.g(r11);
        new ArrayList();
        TextUtils.isEmpty(r11.f10105e);
        String r8 = this.zbd;
        PendingIntent r42 = r11.f10101a;
        if (r42 == null) goto L5;
        boolean r22 = true;
    L6:
        I.a("Consent PendingIntent cannot be null", r22);
        String r52 = r11.f10102b;
        I.a("Invalid tokenType", "auth_code".equals(r52));
        String r6 = r11.f10103c;
        I.a("serviceId cannot be null or empty", !TextUtils.isEmpty(r6));
        ArrayList r7 = r11.f10104d;
        if (r7 == null) goto L9;
        boolean r23 = true;
    L10:
        I.a("scopes cannot be null", r23);
        final SaveAccountLinkingTokenRequest r24 = new SaveAccountLinkingTokenRequest(r42, r52, r6, r7, r8, r11.f10106f);
        A r112 = B.a();
        r112.f10172c = new c[]{zbbi.zbg};
        r112.f10170a = new zbar(this, r24);
        r112.f10171b = false;
        r112.f10173d = 1535;
        return doRead(r112.a());
    L9:
        r23 = false;
        goto L10
    L5:
        r22 = false;
        goto L6
    }

    @Override // t2.h
    public final Task<t2.m> savePassword(t2.l r52) {
        I.g(r52);
        final t2.l r22 = new t2.l(r52.f15519a, this.zbd, r52.f15521c);
        A r53 = B.a();
        r53.f10172c = new c[]{zbbi.zbe};
        r53.f10170a = new zbas(this, r22);
        r53.f10171b = false;
        r53.f10173d = 1536;
        return doRead(r53.a());
    }

    public zbaw(Context r7, r r8) {
        super(r7, null, zbc, r8, l.f10309c);
        this.zbd = zbbj.zba();
    }
}
