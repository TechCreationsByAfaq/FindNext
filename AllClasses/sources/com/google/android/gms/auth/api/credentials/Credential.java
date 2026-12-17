package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import i3.E;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import v.AbstractC1812s;
import y2.AbstractC1960a;

@Deprecated
/* loaded from: classes.dex */
public class Credential extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<Credential> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f10071a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10072b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f10073c;

    /* renamed from: d, reason: collision with root package name */
    public final List f10074d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10075e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10076f;

    /* renamed from: l, reason: collision with root package name */
    public final String f10077l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10078m;

    static {
        CREATOR = new E(12);
    }

    public Credential(String r42, String r52, Uri r6, ArrayList r7, String r8, String r9, String r10, String r11) {
        I.h(r42, "credential identifier cannot be null");
        String r43 = r42.trim();
        I.f(r43, "credential identifier cannot be empty");
        if (r8 != null) goto L5;
    L9:
        if (r9 == null) goto L36;
        if (TextUtils.isEmpty(r9) == false) goto L13;
        Boolean r02 = Boolean.FALSE;
    L31:
        if (r02.booleanValue() == true) goto L36;
        throw new IllegalArgumentException("Account type must be a valid Http/Https URI");
    L13:
        Uri r03 = Uri.parse(r9);
        if (r03.isAbsolute() == true) goto L16;
    L29:
        r02 = Boolean.FALSE;
        goto L31
    L16:
        if (r03.isHierarchical() == false) goto L29;
        if (TextUtils.isEmpty(r03.getScheme()) == true) goto L29;
        if (TextUtils.isEmpty(r03.getAuthority()) == true) goto L29;
        boolean r22 = true;
        if ("http".equalsIgnoreCase(r03.getScheme()) == false) goto L25;
    L28:
        r02 = Boolean.valueOf(r22);
        goto L31
    L25:
        if ("https".equalsIgnoreCase(r03.getScheme()) == true) goto L28;
        r22 = false;
    L36:
        if (TextUtils.isEmpty(r9) == false) goto L38;
    L42:
        if (r52 != null) goto L44;
    L46:
        this.f10072b = r52;
        this.f10073c = r6;
        if (r7 != null) goto L49;
        List r53 = Collections.emptyList();
    L50:
        this.f10074d = r53;
        this.f10071a = r43;
        this.f10075e = r8;
        this.f10076f = r9;
        this.f10077l = r10;
        this.f10078m = r11;
        return;
    L49:
        r53 = Collections.unmodifiableList(r7);
        goto L50
    L44:
        if (TextUtils.isEmpty(r52.trim()) == false) goto L46;
        r52 = null;
        goto L46
    L38:
        if (TextUtils.isEmpty(r8) == true) goto L42;
        throw new IllegalArgumentException("Password and AccountType are mutually exclusive");
    L5:
        if (TextUtils.isEmpty(r8) == false) goto L9;
        throw new IllegalArgumentException("Password must not be empty if set");
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof Credential) == true) goto L8;
        return false;
    L8:
        Credential r53 = (Credential) r52;
        String r12 = r53.f10071a;
        if (TextUtils.equals(this.f10071a, r12) == true) goto L11;
    L19:
        return false;
    L11:
        if (TextUtils.equals(this.f10072b, r53.f10072b) == false) goto L19;
        if (I.j(this.f10073c, r53.f10073c) == false) goto L19;
        if (TextUtils.equals(this.f10075e, r53.f10075e) == false) goto L19;
        if (TextUtils.equals(this.f10076f, r53.f10076f) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        String r02 = this.f10075e;
        String r12 = this.f10076f;
        return Arrays.hashCode(new Object[]{this.f10071a, this.f10072b, this.f10073c, r02, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f10071a, false);
        AbstractC1812s.m(r52, 2, this.f10072b, false);
        AbstractC1812s.l(r52, 3, this.f10073c, r6, false);
        AbstractC1812s.q(r52, 4, this.f10074d, false);
        AbstractC1812s.m(r52, 5, this.f10075e, false);
        AbstractC1812s.m(r52, 6, this.f10076f, false);
        AbstractC1812s.m(r52, 9, this.f10077l, false);
        AbstractC1812s.m(r52, 10, this.f10078m, false);
        AbstractC1812s.t(r02, r52);
    }
}
