package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import i3.E;
import java.util.ArrayList;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public class AuthorizationRequest extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f10093a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10094b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10095c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10096d;

    /* renamed from: e, reason: collision with root package name */
    public final Account f10097e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10098f;

    /* renamed from: l, reason: collision with root package name */
    public final String f10099l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f10100m;

    static {
        CREATOR = new E(17);
    }

    public AuthorizationRequest(ArrayList r32, String r42, boolean r52, boolean r6, Account r7, String r8, String r9, boolean r10) {
        boolean r02 = false;
        if (r32 != null) goto L5;
    L7:
        I.a("requestedScopes cannot be null or empty", r02);
        this.f10093a = r32;
        this.f10094b = r42;
        this.f10095c = r52;
        this.f10096d = r6;
        this.f10097e = r7;
        this.f10098f = r8;
        this.f10099l = r9;
        this.f10100m = r10;
        return;
    L5:
        if (r32.isEmpty() == true) goto L7;
        r02 = true;
        goto L7
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof AuthorizationRequest) == true) goto L5;
        return false;
    L5:
        AuthorizationRequest r53 = (AuthorizationRequest) r52;
        ArrayList r02 = this.f10093a;
        if (r02.size() == r53.f10093a.size()) goto L8;
    L26:
        return false;
    L8:
        if (r02.containsAll(r53.f10093a) == false) goto L26;
        if (this.f10095c != r53.f10095c) goto L26;
        if (this.f10100m != r53.f10100m) goto L26;
        if (this.f10096d != r53.f10096d) goto L26;
        if (I.j(this.f10094b, r53.f10094b) == false) goto L26;
        if (I.j(this.f10097e, r53.f10097e) == false) goto L26;
        if (I.j(this.f10098f, r53.f10098f) == false) goto L26;
        if (I.j(this.f10099l, r53.f10099l) == false) goto L26;
        return true;
    }

    public final int hashCode() {
        Boolean r02 = Boolean.valueOf(this.f10095c);
        Boolean r12 = Boolean.valueOf(this.f10100m);
        Boolean r22 = Boolean.valueOf(this.f10096d);
        String r32 = this.f10094b;
        Account r42 = this.f10097e;
        return Arrays.hashCode(new Object[]{this.f10093a, r32, r02, r12, r22, r42, this.f10098f, this.f10099l});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.q(r6, 1, this.f10093a, false);
        AbstractC1812s.m(r6, 2, this.f10094b, false);
        AbstractC1812s.r(r6, 3, 4);
        r6.writeInt(this.f10095c ? 1 : 0);
        AbstractC1812s.r(r6, 4, 4);
        r6.writeInt(this.f10096d ? 1 : 0);
        AbstractC1812s.l(r6, 5, this.f10097e, r7, false);
        AbstractC1812s.m(r6, 6, this.f10098f, false);
        AbstractC1812s.m(r6, 7, this.f10099l, false);
        AbstractC1812s.r(r6, 8, 4);
        r6.writeInt(this.f10100m ? 1 : 0);
        AbstractC1812s.t(r02, r6);
    }
}
