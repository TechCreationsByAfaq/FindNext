package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import t2.s;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class SignInConfiguration extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f10138a;

    /* renamed from: b, reason: collision with root package name */
    public final GoogleSignInOptions f10139b;

    static {
        CREATOR = new s(7);
    }

    public SignInConfiguration(String r12, GoogleSignInOptions r22) {
        I.e(r12);
        this.f10138a = r12;
        this.f10139b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof SignInConfiguration) == true) goto L5;
        return false;
    L5:
        SignInConfiguration r43 = (SignInConfiguration) r42;
        String r02 = r43.f10138a;
        if (this.f10138a.equals(r02) == false) goto L16;
        GoogleSignInOptions r44 = r43.f10139b;
        GoogleSignInOptions r03 = this.f10139b;
        if (r03 != null) goto L12;
        if (r44 != null) goto L16;
        return true;
    L12:
        if (r03.equals(r44) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        int r02 = 1 * 31;
        int r12 = 0;
        String r22 = this.f10138a;
        if (r22 != null) goto L5;
        int r23 = 0;
    L6:
        int r03 = (r02 + r23) * 31;
        GoogleSignInOptions r24 = this.f10139b;
        if (r24 == null) goto L11;
        r12 = r24.hashCode();
    L11:
        return r03 + r12;
    L5:
        r23 = r22.hashCode();
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 2, this.f10138a, false);
        AbstractC1812s.l(r52, 5, this.f10139b, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
