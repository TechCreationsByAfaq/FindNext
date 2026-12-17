package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class E extends AbstractC1960a {
    public static final Parcelable.Creator<E> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10338a;

    /* renamed from: b, reason: collision with root package name */
    public final Account f10339b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10340c;

    /* renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f10341d;

    static {
        CREATOR = new S4.c(11);
    }

    public E(int r12, Account r22, int r32, GoogleSignInAccount r42) {
        this.f10338a = r12;
        this.f10339b = r22;
        this.f10340c = r32;
        this.f10341d = r42;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f10338a);
        AbstractC1812s.l(r6, 2, this.f10339b, r7, false);
        AbstractC1812s.r(r6, 3, 4);
        r6.writeInt(this.f10340c);
        AbstractC1812s.l(r6, 4, this.f10341d, r7, false);
        AbstractC1812s.t(r02, r6);
    }
}
