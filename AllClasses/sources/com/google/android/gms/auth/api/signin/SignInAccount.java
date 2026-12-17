package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import v.AbstractC1812s;
import w2.d;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public class SignInAccount extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f10135a;

    /* renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f10136b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10137c;

    static {
        CREATOR = new d(2);
    }

    public SignInAccount(String r12, GoogleSignInAccount r22, String r32) {
        this.f10136b = r22;
        I.f(r12, "8.3 and 8.4 SDKs require non-null email");
        this.f10135a = r12;
        I.f(r32, "8.3 and 8.4 SDKs require non-null userId");
        this.f10137c = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 4, this.f10135a, false);
        AbstractC1812s.l(r52, 7, this.f10136b, r6, false);
        AbstractC1812s.m(r52, 8, this.f10137c, false);
        AbstractC1812s.t(r02, r52);
    }
}
