package com.google.android.gms.fido.u2f.api.common;

import P2.c;
import P2.h;
import P2.i;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import v.AbstractC1812s;

@Deprecated
/* loaded from: classes.dex */
public class SignRequestParams extends RequestParams {
    public static final Parcelable.Creator<SignRequestParams> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final Integer f10484a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f10485b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f10486c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f10487d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f10488e;

    /* renamed from: f, reason: collision with root package name */
    public final c f10489f;

    /* renamed from: l, reason: collision with root package name */
    public final String f10490l;

    static {
        CREATOR = new i(7);
    }

    public SignRequestParams(Integer r32, Double r42, Uri r52, byte[] r6, ArrayList r7, c r8, String r9) {
        this.f10484a = r32;
        this.f10485b = r42;
        this.f10486c = r52;
        this.f10487d = r6;
        boolean r33 = false;
        if (r7 != null) goto L5;
    L7:
        boolean r62 = false;
    L8:
        I.a("registeredKeys must not be null or empty", r62);
        this.f10488e = r7;
        this.f10489f = r8;
        HashSet r63 = new HashSet();
        if (r52 == null) goto L11;
        r63.add(r52);
    L11:
        Iterator r72 = r7.iterator();
    L13:
        if (r72.hasNext() == false) goto L22;
        h r82 = (h) r72.next();
        if (r82.f5587b != null) goto L17;
        if (r52 != null) goto L17;
        boolean r02 = false;
    L19:
        I.a("registered key has null appId and no request appId is provided", r02);
        String r83 = r82.f5587b;
        if (r83 == null) goto L13;
        r63.add(Uri.parse(r83));
    L17:
        r02 = true;
        goto L19
    L22:
        if (r9 != null) goto L24;
    L25:
        r33 = true;
    L26:
        I.a("Display Hint cannot be longer than 80 characters", r33);
        this.f10490l = r9;
        return;
    L24:
        if (r9.length() > 80) goto L26;
    L5:
        if (r7.isEmpty() == true) goto L7;
        r62 = true;
        goto L8
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof SignRequestParams) == true) goto L8;
        return false;
    L8:
        SignRequestParams r62 = (SignRequestParams) r6;
        Integer r12 = r62.f10484a;
        if (I.j(this.f10484a, r12) == true) goto L11;
    L25:
        return false;
    L11:
        if (I.j(this.f10485b, r62.f10485b) == false) goto L25;
        if (I.j(this.f10486c, r62.f10486c) == false) goto L25;
        if (Arrays.equals(this.f10487d, r62.f10487d) == false) goto L25;
        ArrayList r13 = this.f10488e;
        ArrayList r32 = r62.f10488e;
        if (r13.containsAll(r32) == false) goto L25;
        if (r32.containsAll(r13) == false) goto L25;
        if (I.j(this.f10489f, r62.f10489f) == false) goto L25;
        if (I.j(this.f10490l, r62.f10490l) == false) goto L25;
        return true;
    }

    public final int hashCode() {
        Integer r02 = Integer.valueOf(Arrays.hashCode(this.f10487d));
        c r12 = this.f10489f;
        String r22 = this.f10490l;
        return Arrays.hashCode(new Object[]{this.f10484a, this.f10486c, this.f10485b, this.f10488e, r12, r22, r02});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.j(r52, 2, this.f10484a);
        AbstractC1812s.g(r52, 3, this.f10485b);
        AbstractC1812s.l(r52, 4, this.f10486c, r6, false);
        AbstractC1812s.f(r52, 5, this.f10487d, false);
        AbstractC1812s.q(r52, 6, this.f10488e, false);
        AbstractC1812s.l(r52, 7, this.f10489f, r6, false);
        AbstractC1812s.m(r52, 8, this.f10490l, false);
        AbstractC1812s.t(r02, r52);
    }
}
