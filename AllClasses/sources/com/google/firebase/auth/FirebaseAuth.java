package com.google.firebase.auth;

import A2.a;
import B3.C0092q;
import B3.E;
import E3.b;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import c3.C0794f;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import com.google.android.gms.internal.p002firebaseauthapi.zzacq;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import i3.AbstractC1202c;
import i3.C;
import i3.C1201b;
import i3.C1203d;
import i3.C1205f;
import i3.C1206g;
import i3.D;
import i3.F;
import i3.H;
import i3.l;
import i3.r;
import i3.v;
import i3.y;
import j3.InterfaceC1230a;
import j3.c;
import j3.e;
import j3.f;
import j3.h;
import j3.m;
import j3.n;
import j3.q;
import j3.t;
import j3.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v.AbstractC1816w;

/* loaded from: classes.dex */
public class FirebaseAuth implements InterfaceC1230a {

    /* renamed from: a, reason: collision with root package name */
    public final C0794f f10652a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f10653b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f10654c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f10655d;

    /* renamed from: e, reason: collision with root package name */
    public final zzacq f10656e;

    /* renamed from: f, reason: collision with root package name */
    public l f10657f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f10658h;

    /* renamed from: i, reason: collision with root package name */
    public final String f10659i;
    public E j;

    /* renamed from: k, reason: collision with root package name */
    public final RecaptchaAction f10660k;

    /* renamed from: l, reason: collision with root package name */
    public final RecaptchaAction f10661l;

    /* renamed from: m, reason: collision with root package name */
    public final RecaptchaAction f10662m;

    /* renamed from: n, reason: collision with root package name */
    public final C0092q f10663n;

    /* renamed from: o, reason: collision with root package name */
    public final t f10664o;

    /* renamed from: p, reason: collision with root package name */
    public final b f10665p;

    /* renamed from: q, reason: collision with root package name */
    public final b f10666q;

    /* renamed from: r, reason: collision with root package name */
    public q f10667r;

    /* renamed from: s, reason: collision with root package name */
    public final Executor f10668s;

    /* renamed from: t, reason: collision with root package name */
    public final Executor f10669t;

    /* renamed from: u, reason: collision with root package name */
    public final Executor f10670u;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [i3.g, j3.s] */
    /* JADX WARN: Type inference failed for: r5v12, types: [i3.g, j3.s] */
    /* JADX WARN: Type inference failed for: r5v9, types: [i3.g, j3.s] */
    public FirebaseAuth(C0794f r13, b r14, b r15, Executor r16, Executor r17, ScheduledExecutorService r18, Executor r19) {
        zzacq r52 = new zzacq(r13, r16, r18);
        r13.a();
        Context r7 = r13.f9837a;
        String r8 = r13.e();
        C0092q r6 = new C0092q(12);
        I.g(r7);
        I.e(r8);
        r6.f648b = r8;
        Context r72 = r7.getApplicationContext();
        r6.f649c = r72;
        r6.f650d = r72.getSharedPreferences("com.google.firebase.auth.api.Store." + r8, 0);
        r6.f651e = new a("StorageHelpers", new String[0]);
        t r73 = t.f12771b;
        this.f10653b = new CopyOnWriteArrayList();
        this.f10654c = new CopyOnWriteArrayList();
        this.f10655d = new CopyOnWriteArrayList();
        this.g = new Object();
        this.f10658h = new Object();
        this.f10660k = RecaptchaAction.custom("getOobCode");
        this.f10661l = RecaptchaAction.custom("signInWithPassword");
        this.f10662m = RecaptchaAction.custom("signUpPassword");
        RecaptchaAction.custom("sendVerificationCode");
        RecaptchaAction.custom("mfaSmsEnrollment");
        RecaptchaAction.custom("mfaSmsSignIn");
        this.f10652a = r13;
        this.f10656e = r52;
        this.f10663n = r6;
        I.g(r73);
        this.f10664o = r73;
        this.f10665p = r14;
        this.f10666q = r15;
        this.f10668s = r16;
        this.f10669t = r17;
        this.f10670u = r19;
        String r22 = r6.M("com.google.firebase.auth.FIREBASE_USER");
        if (TextUtils.isEmpty(r22) == false) goto L121;
    L4:
        e r02 = null;
    L12:
        this.f10657f = r02;
        if (r02 == null) goto L22;
        C0092q r23 = this.f10663n;
        r23.getClass();
        String r03 = r23.M("com.google.firebase.auth.GET_TOKEN_RESPONSE." + r02.f12733b.f12724a);
        if (r03 != null) goto L119;
    L19:
        zzahv r04 = null;
    L20:
        if (r04 == null) goto L22;
        h(this, this.f10657f, r04, false, false);
        goto L22
    L119:
        r04 = zzahv.zzb(r03);     // Catch: zzaao -> L18
    L18:
        a r24 = (a) r23.f651e;
        Log.i(r24.f256a, r24.d("Failed to restore token data from persistent storage.", new Object[0]));
    L22:
        this.f10664o.f12772a.getClass();
        C0794f r05 = this.f10652a;
        r05.a();
        SharedPreferences r06 = r05.f9837a.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
        String r25 = r06.getString("firebaseAppName", "");
        C0794f r53 = this.f10652a;
        r53.a();
        if (r53.f9838b.equals(r25) == true) goto L26;
        return;
    L26:
        if (r06.contains("verifyAssertionRequest") == false) goto L105;
        String r26 = r06.getString("verifyAssertionRequest", "");
        Parcelable.Creator<zzajb> r82 = zzajb.CREATOR;
        if (r26 != null) goto L30;
        byte[] r27 = null;
    L31:
        zzajb r28 = (zzajb) AbstractC1816w.d(r27, r82);
        String r83 = r06.getString("operation", "");
        String r9 = r06.getString("tenantId", null);
        String r10 = r06.getString("firebaseUserUid", "");
        r06.getLong("timestamp", 0);
        if (r9 == null) goto L41;
        I.e(r9);
        Object r54 = this.f10658h;
        monitor-enter(r54);
        this.f10659i = r9;     // Catch: Throwable -> L38
        monitor-exit(r54);     // Catch: Throwable -> L38
        r28.zzb(r9);
    L38:
        th = move-exception;
        throw th;
    L41:
        r83.getClass();
        char r62 = 65535;
        switch(r83.hashCode()) {
            case -98509410: goto L53;
            case 175006864: goto L49;
            case 1450464913: goto L45;
            default: goto L56;
        };
    L56:
        switch(r62) {
            case 0: goto L80;
            case 1: goto L77;
            case 2: goto L58;
            default: goto L103;
        };
    L58:
        AbstractC1202c r29 = F.f(r28).d();
        if ((r29 instanceof C1203d) == false) goto L72;
        C1203d r210 = (C1203d) r29;
        if (TextUtils.isEmpty(r210.f12583c) == false) goto L63;
        String r32 = r210.f12582b;
        I.g(r32);
        String r42 = this.f10659i;
        new i3.I(this, r210.f12581a, false, null, r32, r42).Y(this, r42, this.f10661l);
        goto L103
    L63:
        String r33 = r210.f12583c;
        I.e(r33);
        int r63 = C1201b.f12578c;
        I.e(r33);
        C1201b r64 = new C1201b(r33);     // Catch: IllegalArgumentException -> L66
    L67:
        if (r64 != null) goto L69;
    L71:
        new C(this, false, null, r210).Y(this, this.f10659i, this.f10660k);
        goto L103
    L69:
        if (TextUtils.equals(this.f10659i, r64.f12580b) == true) goto L71;
        Tasks.forException(zzaen.zza(new Status(17072, null, null, null)));
    L66:
        r64 = null;
        goto L67
    L72:
        boolean r34 = r29 instanceof r;
        C0794f r43 = this.f10652a;
        zzacq r55 = this.f10656e;
        if (r34 == false) goto L75;
        r55.zza(r43, (r) r29, this.f10659i, new C1205f(this));
        goto L103
    L75:
        r55.zza(r43, r29, this.f10659i, new C1205f(this));
    L103:
        n.b(r06);
        return;
    L77:
        if (((e) this.f10657f).f12733b.f12724a.equals(r10) == false) goto L103;
        l r35 = this.f10657f;
        F r211 = F.f(r28);
        I.g(r35);
        this.f10656e.zza(this.f10652a, r35, r211.d(), null, new C1206g(this, 0));
        goto L103
    L80:
        if (((e) this.f10657f).f12733b.f12724a.equals(r10) == false) goto L103;
        l r65 = this.f10657f;
        F r212 = F.f(r28);
        I.g(r65);
        AbstractC1202c r213 = r212.d();
        if ((r213 instanceof C1203d) == false) goto L100;
        C1203d r214 = (C1203d) r213;
        if (TextUtils.isEmpty(r214.f12582b) == true) goto L86;
        String r44 = "password";
    L88:
        if ("password".equals(r44) == false) goto L90;
        String r36 = r214.f12582b;
        I.e(r36);
        String r45 = r65.b();
        new i3.I(this, r214.f12581a, true, r65, r36, r45).Y(this, r45, this.f10661l);
        goto L103
    L90:
        String r46 = r214.f12583c;
        I.e(r46);
        int r84 = C1201b.f12578c;
        I.e(r46);
        C1201b r85 = new C1201b(r46);     // Catch: IllegalArgumentException -> L93
    L94:
        if (r85 != null) goto L96;
    L98:
        new C(this, true, r65, r214).Y(this, this.f10659i, this.f10660k);
        goto L103
    L96:
        if (TextUtils.equals(this.f10659i, r85.f12580b) == true) goto L98;
        Tasks.forException(zzaen.zza(new Status(17072, null, null, null)));
    L93:
        r85 = null;
        goto L94
    L86:
        r44 = "emailLink";
        goto L88
    L100:
        if ((r213 instanceof r) == false) goto L102;
        String r37 = this.f10659i;
        ?? r56 = new C1206g(this, 0);
        this.f10656e.zzb(this.f10652a, r65, (r) r213, r37, r56);
        goto L103
    L102:
        this.f10656e.zzc(this.f10652a, r65, r213, r65.b(), new C1206g(this, 0));
        goto L103
    L45:
        if (r83.equals("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN") == false) goto L56;
        r62 = 2;
        goto L56
    L49:
        if (r83.equals("com.google.firebase.auth.internal.NONGMSCORE_LINK") == false) goto L56;
        r62 = 1;
        goto L56
    L53:
        if (r83.equals("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE") == false) goto L56;
        r62 = 0;
        goto L56
    L30:
        r27 = Base64.decode(r26, 10);
        goto L31
    L105:
        if (r06.contains("recaptchaToken") == false) goto L112;
        String r215 = r06.getString("recaptchaToken", "");
        String r38 = r06.getString("operation", "");
        r06.getLong("timestamp", 0);
        r38.getClass();
        if (r38.equals("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA") == false) goto L110;
        Tasks.forResult(r215);
    L110:
        n.b(r06);
        return;
    L112:
        if (r06.contains("statusCode") == false) goto L127;
        Status r47 = new Status(r06.getInt("statusCode", 17062), r06.getString("statusMessage", ""), null, null);
        r06.getLong("timestamp", 0);
        n.b(r06);
        Tasks.forException(zzaen.zza(r47));
        return;
    L127:
        return;
    L121:
        JSONObject r57 = new JSONObject(r22);     // Catch: Exception -> L11
        if (r57.has("type") == false) goto L4;
        if ("com.google.firebase.auth.internal.DefaultFirebaseUser".equalsIgnoreCase(r57.optString("type")) == false) goto L4;
        r02 = r6.L(r57);     // Catch: Exception -> L11
    L11:
        a r216 = (a) r6.f651e;
        Log.i(r216.f256a, r216.d("Failed to restore user data from persistent storage.", new Object[0]));
        goto L4
    }

    public static void g(FirebaseAuth r32, l r42) {
        if (r42 == null) goto L5;
        Log.d("FirebaseAuth", "Notifying auth state listeners about user ( " + ((e) r42).f12733b.f12724a + " ).");
    L6:
        r32.f10670u.execute(new H(r32));
        return;
    L5:
        Log.d("FirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        goto L6
    }

    public static FirebaseAuth getInstance() {
        C0794f r02 = C0794f.c();
        r02.a();
        return (FirebaseAuth) r02.f9840d.b(FirebaseAuth.class);
    }

    public static void h(FirebaseAuth r18, l r19, zzahv r20, boolean r21, boolean r22) {
        I.g(r19);
        I.g(r20);
        l r32 = r18.f10657f;
        if (r32 != null) goto L5;
    L7:
        boolean r33 = false;
    L8:
        if (r33 == true) goto L11;
        if (r22 == false) goto L11;
        return;
    L11:
        l r6 = r18.f10657f;
        if (r6 != null) goto L14;
        boolean r34 = true;
        boolean r62 = true;
    L22:
        l r7 = r18.f10657f;
        String r8 = null;
        if (r7 == null) goto L49;
        e r9 = (e) r19;
        String r10 = r9.f12733b.f12724a;
        if (r7 != null) goto L27;
        String r72 = null;
    L29:
        if (r10.equals(r72) == false) goto L49;
        r18.f10657f.f(r9.f12736e);
        if (r19.d() == true) goto L34;
        ((e) r18.f10657f).f12739m = Boolean.FALSE;
    L34:
        m r73 = r9.f12743q;
        if (r73 == null) goto L44;
        ArrayList r102 = new ArrayList();
        Iterator r11 = r73.f12760a.iterator();
    L38:
        if (r11.hasNext() == false) goto L40;
        r102.add((v) r11.next());
        goto L38
    L40:
        Iterator r74 = r73.f12761b.iterator();
    L42:
        if (r74.hasNext() == false) goto L45;
        r102.add((y) r74.next());
    L45:
        List r75 = r9.f12744r;
        r18.f10657f.g(r102);
        e r92 = (e) r18.f10657f;
        if (r75 != null) goto L48;
        r92.getClass();
        r75 = new ArrayList();
    L48:
        r92.f12744r = r75;
    L50:
        if (r21 == false) goto L138;
        C0092q r76 = r18.f10663n;
        l r93 = r18.f10657f;
        r76.getClass();
        I.g(r93);
        a r103 = (a) r76.f651e;
        JSONObject r112 = new JSONObject();
        if ((r93 instanceof e) == false) goto L134;
        e r94 = (e) r93;
        r112.put("cachedTokenState", r94.f12732a.zzf());     // Catch: Exception -> L74
        C0794f r12 = C0794f.d(r94.f12734c);     // Catch: Exception -> L74
        r12.a();     // Catch: Exception -> L74
        r112.put("applicationName", r12.f9838b);     // Catch: Exception -> L74
        r112.put("type", "com.google.firebase.auth.internal.DefaultFirebaseUser");     // Catch: Exception -> L74
        if (r94.f12736e == null) goto L97;
        JSONArray r82 = new JSONArray();     // Catch: Exception -> L74
        ArrayList r122 = r94.f12736e;     // Catch: Exception -> L74
        int r13 = r122.size();     // Catch: Exception -> L74
        if (r122.size() > 30) goto L173;
    L63:
        int r14 = 0;
        boolean r15 = false;
    L65:
        if (r14 >= r13) goto L76;
        c r23 = (c) r122.get(r14);     // Catch: Exception -> L74
        if (r23.f12725b.equals("firebase") == false) goto L69;
        int r52 = 1;
        r15 = true;
    L71:
        if (r14 != (r13 - 1)) goto L73;
        if (r15 == false) goto L76;
    L73:
        r82.put(r23.zzb());     // Catch: Exception -> L74
        r14 = r14 + r52;     // Catch: Exception -> L74
        goto L65
    L69:
        r52 = 1;
    L76:
        if (r15 == true) goto L96;
        int r24 = r13 - 1;
    L79:
        if (r24 >= r122.size()) goto L88;
        if (r24 < 0) goto L88;
        c r16 = (c) r122.get(r24);     // Catch: Exception -> L74
        if (r16.f12725b.equals("firebase") == true) goto L83;
        if (r24 != (r122.size() - 1)) goto L87;
        r82.put(r16.zzb());     // Catch: Exception -> L74
    L87:
        r24 = r24 + 1;     // Catch: Exception -> L74
        goto L79
    L83:
        r82.put(r16.zzb());     // Catch: Exception -> L74
        r15 = true;
    L88:
        if (r15 == true) goto L96;
        r103.f("Malformed user object! No Firebase Auth provider id found. Provider user info list size: %d, trimmed size: %d", new Object[]{Integer.valueOf(r122.size()), Integer.valueOf(r13)});     // Catch: Exception -> L74
        if (r122.size() >= 5) goto L96;
        StringBuilder r17 = new StringBuilder("Provider user info list:\n");     // Catch: Exception -> L74
        Iterator r25 = r122.iterator();     // Catch: Exception -> L74
    L93:
        if (r25.hasNext() == false) goto L95;
        r17.append("Provider - " + ((c) r25.next()).f12725b + "\n");     // Catch: Exception -> L74
        goto L93
    L95:
        r103.f(r17.toString(), new Object[0]);     // Catch: Exception -> L74
    L96:
        r112.put("userInfos", r82);     // Catch: Exception -> L74
        goto L97
    L173:
        r103.f("Provider user info list size larger than max size, truncating list to %d. Actual list size: %d", new Object[]{30, Integer.valueOf(r122.size())});     // Catch: Exception -> L61
        r13 = 30;
    L61:
        e = e;
        int r110 = 0;
    L132:
        Log.wtf(r103.f256a, r103.d("Failed to turn object into JSON", new Object[r110]), e);
        throw new zzaao(e);
    L97:
        r112.put("anonymous", r94.d());     // Catch: Exception -> L74
        r112.put("version", "2");     // Catch: Exception -> L74
        f r111 = r94.f12740n;     // Catch: Exception -> L74
        if (r111 == null) goto L102;
        JSONObject r42 = new JSONObject();     // Catch: Exception -> L74
        r42.put("lastSignInTimestamp", r111.f12745a);     // Catch: Exception -> L74 JSONException -> L170
        r42.put("creationTimestamp", r111.f12746b);     // Catch: Exception -> L74 JSONException -> L170
    L101:
        r112.put("userMetadata", r42);     // Catch: Exception -> L74
    L102:
        m r113 = r94.f12743q;     // Catch: Exception -> L74
        if (r113 == null) goto L112;
        ArrayList r26 = new ArrayList();     // Catch: Exception -> L74
        Iterator r43 = r113.f12760a.iterator();     // Catch: Exception -> L74
    L106:
        if (r43.hasNext() == false) goto L108;
        r26.add((v) r43.next());     // Catch: Exception -> L74
        goto L106
    L108:
        Iterator r114 = r113.f12761b.iterator();     // Catch: Exception -> L74
    L110:
        if (r114.hasNext() == false) goto L114;
        r26.add((y) r114.next());     // Catch: Exception -> L74
    L114:
        if (r26.isEmpty() == true) goto L120;
        JSONArray r115 = new JSONArray();     // Catch: Exception -> L74
        int r132 = 0;
    L117:
        if (r132 >= r26.size()) goto L119;
        r115.put(((i3.q) r26.get(r132)).d());     // Catch: Exception -> L74
        r132 = r132 + 1;     // Catch: Exception -> L74
        goto L117
    L119:
        r112.put("userMultiFactorInfo", r115);     // Catch: Exception -> L74
    L120:
        List r116 = r94.f12744r;     // Catch: Exception -> L74
        if (r116 != null) goto L123;
    L129:
        boolean r44 = true;
    L130:
        r8 = r112.toString();     // Catch: Exception -> L74
        boolean r117 = false;
    L136:
        if (TextUtils.isEmpty(r8) == true) goto L139;
        r76.N("com.google.firebase.auth.FIREBASE_USER", r8);
    L139:
        if (r62 == false) goto L146;
        l r27 = r18.f10657f;
        if (r27 == null) goto L144;
        ((e) r27).f12732a = r20;
    L144:
        j(r18, r27);
    L146:
        if (r34 == false) goto L148;
        g(r18, r18.f10657f);
    L148:
        if (r21 == false) goto L150;
        C0092q r28 = r18.f10663n;
        r28.getClass();
        r28.N(f5.f.r("com.google.firebase.auth.GET_TOKEN_RESPONSE.", ((e) r19).f12733b.f12724a), r20.zzf());
    L150:
        l r29 = r18.f10657f;
        if (r29 != null) goto L153;
        return;
    L153:
        if (r18.f10667r != null) goto L155;
        C0794f r35 = r18.f10652a;
        I.g(r35);
        r18.f10667r = new q(r35);
    L155:
        q r02 = r18.f10667r;
        zzahv r210 = ((e) r29).f12732a;
        r02.getClass();
        if (r210 == null) goto L195;
        long r53 = r210.zza();
        if (r53 > 0) goto L161;
        r53 = 3600;
    L161:
        long r54 = (r53 * 1000) + r210.zzb();
        h r211 = r02.f12768b;
        r211.f12753a = r54;
        r211.f12754b = -1;
        if (r02.f12767a > 0) goto L164;
    L166:
        r44 = r117;
    L167:
        if (r44 == false) goto L194;
        r02.f12768b.a();
        return;
    L194:
        return;
    L164:
        if (r02.f12769c == true) goto L166;
    L195:
        return;
    L123:
        if (r116.isEmpty() == true) goto L129;
        JSONArray r212 = new JSONArray();     // Catch: Exception -> L74
        int r133 = 0;
    L126:
        if (r133 >= r116.size()) goto L128;
        D r45 = (D) r116.get(r133);     // Catch: Exception -> L74
        JSONObject r55 = new JSONObject();     // Catch: Exception -> L74
        r55.put("credentialId", r45.f12545a);     // Catch: Exception -> L74
        r55.put("name", r45.f12546b);     // Catch: Exception -> L74
        r55.put("displayName", r45.f12547c);     // Catch: Exception -> L74
        r212.put(r55);     // Catch: Exception -> L74
        r133 = r133 + 1;     // Catch: Exception -> L74
        goto L126
    L128:
        r44 = true;
        r112.put("passkeyInfo", r212);     // Catch: Exception -> L74
        goto L130
    L112:
        r26 = new ArrayList();     // Catch: Exception -> L74
    L74:
        e = e;
        r110 = 0;
        goto L132
    L134:
        r117 = false;
        r44 = true;
        goto L136
    L138:
        r117 = false;
        r44 = true;
        goto L139
    L44:
        r102 = new ArrayList();
        goto L45
    L27:
        r72 = ((e) r7).f12733b.f12724a;
    L49:
        r18.f10657f = r19;
        goto L50
    L14:
        boolean r63 = ((e) r6).f12732a.zzc().equals(r20.zzc());
        if (r33 == false) goto L18;
        if (r63 == false) goto L18;
        r62 = false;
    L19:
        if (r33 == true) goto L21;
        r34 = true;
        goto L22
    L21:
        r34 = false;
    L18:
        r62 = true;
        goto L19
    L5:
        if (((e) r19).f12733b.f12724a.equals(((e) r32).f12733b.f12724a) == false) goto L7;
        r33 = true;
        goto L8
    }

    public static void j(FirebaseAuth r42, l r52) {
        if (r52 == null) goto L5;
        Log.d("FirebaseAuth", "Notifying id token listeners about user ( " + ((e) r52).f12733b.f12724a + " ).");
    L6:
        if (r52 == null) goto L8;
        String r53 = ((e) r52).f12732a.zzc();
    L9:
        J3.a r02 = new J3.a();
        r02.f3112a = r53;
        r42.f10670u.execute(new H(r42, r02));
        return;
    L8:
        r53 = null;
        goto L9
    L5:
        Log.d("FirebaseAuth", "Notifying id token listeners about a sign-out event.");
        goto L6
    }

    public final void a(u3.b r42) {
        this.f10655d.add(r42);
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L5:
        if (this.f10667r != null) goto L7;
        C0794f r43 = this.f10652a;     // Catch: Throwable -> L26
        I.g(r43);     // Catch: Throwable -> L26
        this.f10667r = new q(r43);     // Catch: Throwable -> L26
    L7:
        q r44 = this.f10667r;     // Catch: Throwable -> L26
        monitor-exit(this);
        int r02 = this.f10655d.size();
        if (r02 > 0) goto L12;
    L18:
        if (r02 == 0) goto L20;
    L22:
        r44.f12767a = r02;
        return;
    L20:
        if (r44.f12767a == 0) goto L22;
        h r12 = r44.f12768b;
        r12.f12756d.removeCallbacks(r12.f12757e);
        goto L22
    L12:
        if (r44.f12767a != 0) goto L18;
        r44.f12767a = r02;
        if (r44.f12767a <= 0) goto L22;
        if (r44.f12769c == true) goto L22;
        r44.f12768b.a();
        goto L22
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [i3.g, j3.s] */
    public final Task b(boolean r52) {
        l r02 = this.f10657f;
        if (r02 == null) goto L11;
        zzahv r12 = ((e) r02).f12732a;
        if (r12.zzg() == false) goto L9;
        if (r52 == true) goto L9;
        return Tasks.forResult(j3.l.a(r12.zzc()));
    L9:
        String r53 = r12.zzd();
        ?? r13 = new C1206g(this, 1);
        return this.f10656e.zza(this.f10652a, r02, r53, r13);
    L11:
        return Tasks.forException(zzaen.zza(new Status(17495, null, null, null)));
    }

    public final void c() {
        Object r02 = this.g;
        monitor-enter(r02);
        monitor-exit(r02);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final String d() {
        Object r02 = this.f10658h;
        monitor-enter(r02);
        String r12 = this.f10659i;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final Task e() {
        l r02 = this.f10657f;
        if (r02 != null) goto L5;
    L8:
        C1205f r03 = new C1205f(this);
        String r12 = this.f10659i;
        return this.f10656e.zza(this.f10652a, r03, r12);
    L5:
        if (r02.d() == false) goto L8;
        e r04 = (e) this.f10657f;
        r04.f12741o = false;
        return Tasks.forResult(new z(r04));
    }

    public final void f() {
        C0092q r02 = this.f10663n;
        I.g(r02);
        l r12 = this.f10657f;
        if (r12 == null) goto L5;
        String r13 = f5.f.r("com.google.firebase.auth.GET_TOKEN_RESPONSE.", ((e) r12).f12733b.f12724a);
        ((SharedPreferences) r02.f650d).edit().remove(r13).apply();
        this.f10657f = null;
    L5:
        ((SharedPreferences) r02.f650d).edit().remove("com.google.firebase.auth.FIREBASE_USER").apply();
        j(this, null);
        g(this, null);
        q r03 = this.f10667r;
        if (r03 == null) goto L9;
        h r04 = r03.f12768b;
        r04.f12756d.removeCallbacks(r04.f12757e);
        return;
    }

    public final synchronized E i() {
        monitor-enter(this);
        E r02 = this.j;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    public static FirebaseAuth getInstance(C0794f r12) {
        r12.a();
        return (FirebaseAuth) r12.f9840d.b(FirebaseAuth.class);
    }
}
