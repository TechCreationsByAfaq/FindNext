package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import i3.E;
import v.AbstractC1812s;
import y2.AbstractC1960a;

@Deprecated
/* loaded from: classes.dex */
public final class IdToken extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<IdToken> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f10091a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10092b;

    static {
        CREATOR = new E(16);
    }

    public IdToken(String r32, String r42) {
        I.a("account type string cannot be null or empty", !TextUtils.isEmpty(r32));
        I.a("id token string cannot be null or empty", !TextUtils.isEmpty(r42));
        this.f10091a = r32;
        this.f10092b = r42;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof IdToken) == true) goto L8;
        return false;
    L8:
        IdToken r53 = (IdToken) r52;
        String r12 = r53.f10091a;
        if (I.j(this.f10091a, r12) == true) goto L11;
    L13:
        return false;
    L11:
        if (I.j(this.f10092b, r53.f10092b) == false) goto L13;
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f10091a, false);
        AbstractC1812s.m(r42, 2, this.f10092b, false);
        AbstractC1812s.t(r53, r42);
    }
}
