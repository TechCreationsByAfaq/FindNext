package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import v.AbstractC1812s;
import w2.c;
import w2.d;
import x2.C1929a;
import y2.AbstractC1960a;

@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractC1960a implements e, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR = null;

    /* renamed from: p, reason: collision with root package name */
    public static final GoogleSignInOptions f10120p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final Scope f10121q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final Scope f10122r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final Scope f10123s = null;

    /* renamed from: t, reason: collision with root package name */
    public static final c f10124t = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10125a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10126b;

    /* renamed from: c, reason: collision with root package name */
    public final Account f10127c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10128d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f10129e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f10130f;

    /* renamed from: l, reason: collision with root package name */
    public final String f10131l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10132m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f10133n;

    /* renamed from: o, reason: collision with root package name */
    public final String f10134o;

    static {
        Scope r02 = new Scope(1, "profile");
        new Scope(1, "email");
        Scope r12 = new Scope(1, "openid");
        f10121q = r12;
        Scope r32 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f10122r = r32;
        f10123s = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet r22 = new HashSet();
        HashMap r13 = new HashMap();
        r22.add(r12);
        r22.add(r02);
        if (r22.contains(f10123s) == false) goto L7;
        Scope r03 = f10122r;
        if (r22.contains(r03) == false) goto L7;
        r22.remove(r03);
    L7:
        f10120p = new GoogleSignInOptions(3, new ArrayList(r22), null, false, false, false, null, null, r13, null);
        HashSet r04 = new HashSet();
        HashMap r132 = new HashMap();
        r04.add(r32);
        r04.addAll(Arrays.asList(new Scope[0]));
        if (r04.contains(f10123s) == false) goto L12;
        Scope r14 = f10122r;
        if (r04.contains(r14) == false) goto L12;
        r04.remove(r14);
    L12:
        new GoogleSignInOptions(3, new ArrayList(r04), null, false, false, false, null, null, r132, null);
        CREATOR = new d(1);
        f10124t = new c(1);
    }

    public GoogleSignInOptions(int r12, ArrayList r22, Account r32, boolean r42, boolean r52, boolean r6, String r7, String r8, HashMap r9, String r10) {
        this.f10125a = r12;
        this.f10126b = r22;
        this.f10127c = r32;
        this.f10128d = r42;
        this.f10129e = r52;
        this.f10130f = r6;
        this.f10131l = r7;
        this.f10132m = r8;
        this.f10133n = new ArrayList(r9.values());
        this.f10134o = r10;
    }

    public static GoogleSignInOptions b(String r17) {
        String r12 = null;
        if (TextUtils.isEmpty(r17) == false) goto L5;
        return null;
    L5:
        JSONObject r02 = new JSONObject(r17);
        HashSet r22 = new HashSet();
        JSONArray r32 = r02.getJSONArray("scopes");
        int r42 = r32.length();
        int r52 = 0;
    L6:
        if (r52 >= r42) goto L9;
        r22.add(new Scope(1, r32.getString(r52)));
        r52 = r52 + 1;
        goto L6
    L9:
        if (r02.has("accountName") == false) goto L11;
        String r33 = r02.optString("accountName");
    L13:
        if (TextUtils.isEmpty(r33) == true) goto L15;
        Account r9 = new Account(r33, "com.google");
    L16:
        ArrayList r8 = new ArrayList(r22);
        boolean r10 = r02.getBoolean("idTokenRequested");
        boolean r11 = r02.getBoolean("serverAuthRequested");
        boolean r122 = r02.getBoolean("forceCodeForRefreshToken");
        if (r02.has("serverClientId") == false) goto L19;
        String r13 = r02.optString("serverClientId");
    L21:
        if (r02.has("hostedDomain") == false) goto L24;
        r12 = r02.optString("hostedDomain");
    L24:
        return new GoogleSignInOptions(3, r8, r9, r10, r11, r122, r13, r12, new HashMap(), null);
    L19:
        r13 = null;
        goto L21
    L15:
        r9 = null;
        goto L16
    L11:
        r33 = null;
        goto L13
    }

    public static HashMap d(ArrayList r32) {
        HashMap r02 = new HashMap();
        if (r32 == null) goto L9;
        Iterator r33 = r32.iterator();
    L7:
        if (r33.hasNext() == false) goto L9;
        C1929a r12 = (C1929a) r33.next();
        r02.put(Integer.valueOf(r12.f16827b), r12);
    L9:
        return r02;
    }

    public final boolean equals(Object r9) {
        String r02 = this.f10131l;
        ArrayList r12 = this.f10126b;
        if (r9 != null) goto L41;
        return false;
    L41:
        GoogleSignInOptions r92 = (GoogleSignInOptions) r9;     // Catch: ClassCastException -> L40
        ArrayList r32 = r92.f10126b;     // Catch: ClassCastException -> L40
        String r42 = r92.f10131l;     // Catch: ClassCastException -> L40
        Account r52 = r92.f10127c;     // Catch: ClassCastException -> L40
        if (this.f10133n.isEmpty() == false) goto L39;
        if (r92.f10133n.isEmpty() == false) goto L39;
        if (r12.size() != new ArrayList(r32).size()) goto L39;
        if (r12.containsAll(new ArrayList(r32)) == false) goto L39;
        Account r13 = this.f10127c;     // Catch: ClassCastException -> L40
        if (r13 != null) goto L20;
        if (r52 != null) goto L39;
    L22:
        if (TextUtils.isEmpty(r02) == false) goto L27;
        if (TextUtils.isEmpty(r42) == false) goto L39;
    L30:
        if (this.f10130f != r92.f10130f) goto L39;
        if (this.f10128d != r92.f10128d) goto L39;
        if (this.f10129e != r92.f10129e) goto L39;
        if (TextUtils.equals(this.f10134o, r92.f10134o) == false) goto L39;
        return true;
    L27:
        if (r02.equals(r42) == true) goto L30;
    L20:
        if (r13.equals(r52) == true) goto L22;
    L39:
        return false;
    }

    public final int hashCode() {
        ArrayList r02 = new ArrayList();
        ArrayList r12 = this.f10126b;
        int r22 = r12.size();
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r42 >= r22) goto L5;
        r02.add(((Scope) r12.get(r42)).f10157b);
        r42 = r42 + 1;
        goto L3
    L5:
        Collections.sort(r02);
        int r03 = r02.hashCode() + (1 * 31);
        Account r13 = this.f10127c;
        int r04 = r03 * 31;
        if (r13 != null) goto L8;
        int r14 = 0;
    L9:
        int r05 = r04 + r14;
        String r15 = this.f10131l;
        int r06 = r05 * 31;
        if (r15 != null) goto L12;
        int r16 = 0;
    L13:
        int r07 = ((((((r06 + r16) * 31) + (this.f10130f ? 1 : 0)) * 31) + (this.f10128d ? 1 : 0)) * 31) + (this.f10129e ? 1 : 0);
        String r17 = this.f10134o;
        int r08 = r07 * 31;
        if (r17 == null) goto L18;
        r32 = r17.hashCode();
    L18:
        return r08 + r32;
    L12:
        r16 = r15.hashCode();
        goto L13
    L8:
        r14 = r13.hashCode();
        goto L9
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f10125a);
        AbstractC1812s.q(r6, 2, new ArrayList(this.f10126b), false);
        AbstractC1812s.l(r6, 3, this.f10127c, r7, false);
        AbstractC1812s.r(r6, 4, 4);
        r6.writeInt(this.f10128d ? 1 : 0);
        AbstractC1812s.r(r6, 5, 4);
        r6.writeInt(this.f10129e ? 1 : 0);
        AbstractC1812s.r(r6, 6, 4);
        r6.writeInt(this.f10130f ? 1 : 0);
        AbstractC1812s.m(r6, 7, this.f10131l, false);
        AbstractC1812s.m(r6, 8, this.f10132m, false);
        AbstractC1812s.q(r6, 9, this.f10133n, false);
        AbstractC1812s.m(r6, 10, this.f10134o, false);
        AbstractC1812s.t(r02, r6);
    }
}
