package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;
import v.AbstractC1812s;
import w2.d;
import y2.AbstractC1960a;

@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10107a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10108b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10109c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10110d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10111e;

    /* renamed from: f, reason: collision with root package name */
    public final Uri f10112f;

    /* renamed from: l, reason: collision with root package name */
    public String f10113l;

    /* renamed from: m, reason: collision with root package name */
    public final long f10114m;

    /* renamed from: n, reason: collision with root package name */
    public final String f10115n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f10116o;

    /* renamed from: p, reason: collision with root package name */
    public final String f10117p;

    /* renamed from: q, reason: collision with root package name */
    public final String f10118q;

    /* renamed from: r, reason: collision with root package name */
    public final HashSet f10119r;

    static {
        CREATOR = new d(0);
    }

    public GoogleSignInAccount(int r22, String r32, String r42, String r52, String r6, Uri r7, String r8, long r9, String r11, ArrayList r12, String r13, String r14) {
        this.f10119r = new HashSet();
        this.f10107a = r22;
        this.f10108b = r32;
        this.f10109c = r42;
        this.f10110d = r52;
        this.f10111e = r6;
        this.f10112f = r7;
        this.f10113l = r8;
        this.f10114m = r9;
        this.f10115n = r11;
        this.f10116o = r12;
        this.f10117p = r13;
        this.f10118q = r14;
    }

    public static GoogleSignInAccount b(String r18) {
        String r12 = null;
        if (TextUtils.isEmpty(r18) == false) goto L5;
        return null;
    L5:
        JSONObject r02 = new JSONObject(r18);
        String r22 = r02.optString("photoUrl");
        if (TextUtils.isEmpty(r22) == true) goto L8;
        Uri r9 = Uri.parse(r22);
    L9:
        long r11 = Long.parseLong(r02.getString("expirationTime"));
        HashSet r23 = new HashSet();
        JSONArray r32 = r02.getJSONArray("grantedScopes");
        int r42 = r32.length();
        int r52 = 0;
    L10:
        if (r52 >= r42) goto L12;
        r23.add(new Scope(1, r32.getString(r52)));
        r52 = r52 + 1;
        goto L10
    L12:
        String r53 = r02.optString("id");
        if (r02.has("tokenId") == false) goto L15;
        String r6 = r02.optString("tokenId");
    L17:
        if (r02.has("email") == false) goto L19;
        String r7 = r02.optString("email");
    L21:
        if (r02.has("displayName") == false) goto L23;
        String r8 = r02.optString("displayName");
    L25:
        if (r02.has("givenName") == false) goto L27;
        String r15 = r02.optString("givenName");
    L29:
        if (r02.has("familyName") == false) goto L31;
        String r16 = r02.optString("familyName");
    L32:
        String r13 = r02.getString("obfuscatedIdentifier");
        I.e(r13);
        GoogleSignInAccount r14 = new GoogleSignInAccount(3, r53, r6, r7, r8, r9, null, r11, r13, new ArrayList(r23), r15, r16);
        if (r02.has("serverAuthCode") == false) goto L35;
        r12 = r02.optString("serverAuthCode");
    L35:
        r14.f10113l = r12;
        return r14;
    L31:
        r16 = null;
        goto L32
    L27:
        r15 = null;
        goto L29
    L23:
        r8 = null;
        goto L25
    L19:
        r7 = null;
        goto L21
    L15:
        r6 = null;
        goto L17
    L8:
        r9 = null;
        goto L9
    }

    public final boolean equals(Object r52) {
        if (r52 != null) goto L6;
        return false;
    L6:
        if (r52 != this) goto L9;
        return true;
    L9:
        if ((r52 instanceof GoogleSignInAccount) == true) goto L11;
        return false;
    L11:
        GoogleSignInAccount r53 = (GoogleSignInAccount) r52;
        if (r53.f10115n.equals(this.f10115n) == false) goto L16;
        HashSet r22 = new HashSet(r53.f10116o);
        r22.addAll(r53.f10119r);
        HashSet r54 = new HashSet(this.f10116o);
        r54.addAll(this.f10119r);
        if (r22.equals(r54) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f10115n.hashCode() + 527;
        HashSet r12 = new HashSet(this.f10116o);
        r12.addAll(this.f10119r);
        int r03 = r02 * 31;
        return r03 + r12.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f10107a);
        AbstractC1812s.m(r6, 2, this.f10108b, false);
        AbstractC1812s.m(r6, 3, this.f10109c, false);
        AbstractC1812s.m(r6, 4, this.f10110d, false);
        AbstractC1812s.m(r6, 5, this.f10111e, false);
        AbstractC1812s.l(r6, 6, this.f10112f, r7, false);
        AbstractC1812s.m(r6, 7, this.f10113l, false);
        AbstractC1812s.r(r6, 8, 8);
        r6.writeLong(this.f10114m);
        AbstractC1812s.m(r6, 9, this.f10115n, false);
        AbstractC1812s.q(r6, 10, this.f10116o, false);
        AbstractC1812s.m(r6, 11, this.f10117p, false);
        AbstractC1812s.m(r6, 12, this.f10118q, false);
        AbstractC1812s.t(r02, r6);
    }
}
