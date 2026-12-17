package com.google.android.gms.fido.u2f.api.common;

import P2.c;
import P2.g;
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
public class RegisterRequestParams extends RequestParams {
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final Integer f10477a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f10478b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f10479c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f10480d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f10481e;

    /* renamed from: f, reason: collision with root package name */
    public final c f10482f;

    /* renamed from: l, reason: collision with root package name */
    public final String f10483l;

    static {
        CREATOR = new i(5);
    }

    public RegisterRequestParams(Integer r42, Double r52, Uri r6, ArrayList r7, ArrayList r8, c r9, String r10) {
        this.f10477a = r42;
        this.f10478b = r52;
        this.f10479c = r6;
        boolean r43 = false;
        if (r7 != null) goto L5;
    L7:
        boolean r02 = false;
    L8:
        I.a("empty list of register requests is provided", r02);
        this.f10480d = r7;
        this.f10481e = r8;
        this.f10482f = r9;
        HashSet r92 = new HashSet();
        if (r6 == null) goto L11;
        r92.add(r6);
    L11:
        Iterator r72 = r7.iterator();
    L13:
        if (r72.hasNext() == false) goto L23;
        g r03 = (g) r72.next();
        if (r6 == null) goto L17;
    L18:
        boolean r12 = true;
    L20:
        I.a("register request has null appId and no request appId is provided", r12);
        String r04 = r03.f5585d;
        if (r04 == null) goto L13;
        r92.add(Uri.parse(r04));
        goto L13
    L17:
        if (r03.f5585d != null) goto L18;
        r12 = false;
        goto L20
    L23:
        Iterator r73 = r8.iterator();
    L25:
        if (r73.hasNext() == false) goto L35;
        h r82 = (h) r73.next();
        if (r6 == null) goto L29;
    L30:
        boolean r05 = true;
    L32:
        I.a("registered key has null appId and no request appId is provided", r05);
        String r83 = r82.f5587b;
        if (r83 == null) goto L25;
        r92.add(Uri.parse(r83));
        goto L25
    L29:
        if (r82.f5587b != null) goto L30;
        r05 = false;
        goto L32
    L35:
        if (r10 != null) goto L37;
    L38:
        r43 = true;
    L39:
        I.a("Display Hint cannot be longer than 80 characters", r43);
        this.f10483l = r10;
        return;
    L37:
        if (r10.length() > 80) goto L39;
    L5:
        if (r7.isEmpty() == true) goto L7;
        r02 = true;
        goto L8
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof RegisterRequestParams) == true) goto L8;
        return false;
    L8:
        RegisterRequestParams r62 = (RegisterRequestParams) r6;
        Integer r12 = r62.f10477a;
        if (I.j(this.f10477a, r12) == true) goto L11;
    L30:
        return false;
    L11:
        if (I.j(this.f10478b, r62.f10478b) == false) goto L30;
        if (I.j(this.f10479c, r62.f10479c) == false) goto L30;
        if (I.j(this.f10480d, r62.f10480d) == false) goto L30;
        ArrayList r13 = this.f10481e;
        ArrayList r32 = r62.f10481e;
        if (r13 != null) goto L19;
        if (r32 != null) goto L19;
    L26:
        if (I.j(this.f10482f, r62.f10482f) == false) goto L30;
        if (I.j(this.f10483l, r62.f10483l) == false) goto L30;
        return true;
    L19:
        if (r13 == null) goto L30;
        if (r32 == null) goto L30;
        if (r13.containsAll(r32) == false) goto L30;
        if (r32.containsAll(r13) == false) goto L30;
        goto L30
    }

    public final int hashCode() {
        ArrayList r02 = this.f10480d;
        ArrayList r12 = this.f10481e;
        return Arrays.hashCode(new Object[]{this.f10477a, this.f10479c, this.f10478b, r02, r12, this.f10482f, this.f10483l});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.j(r52, 2, this.f10477a);
        AbstractC1812s.g(r52, 3, this.f10478b);
        AbstractC1812s.l(r52, 4, this.f10479c, r6, false);
        AbstractC1812s.q(r52, 5, this.f10480d, false);
        AbstractC1812s.q(r52, 6, this.f10481e, false);
        AbstractC1812s.l(r52, 7, this.f10482f, r6, false);
        AbstractC1812s.m(r52, 8, this.f10483l, false);
        AbstractC1812s.t(r02, r52);
    }
}
