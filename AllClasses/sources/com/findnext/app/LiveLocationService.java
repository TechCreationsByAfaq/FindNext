package com.findnext.app;

import D3.i;
import K.K;
import K2.h;
import K5.f;
import L5.E0;
import L5.F;
import L5.P;
import O5.S;
import Q5.c;
import Q5.m;
import S5.e;
import a.AbstractC0552a;
import a2.AbstractC0623r1;
import a2.C0626s0;
import a2.C0630t0;
import a2.C0634u0;
import a2.C0638v0;
import a2.C0642w0;
import a2.EnumC0554a;
import a2.W;
import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import c3.C0803o;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import d4.AbstractC0984a;
import f1.j;
import f1.k;
import i3.l;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import o5.C1507g;
import o5.C1514n;
import p5.AbstractC1557w;
import t3.AbstractC1725m;
import t3.C1714b;
import t3.C1717e;
import t3.C1718f;
import t3.C1724l;
import t3.C1727o;
import t3.C1730r;
import t3.EnumC1726n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class LiveLocationService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f10065d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final c f10066a;

    /* renamed from: b, reason: collision with root package name */
    public C1717e f10067b;

    /* renamed from: c, reason: collision with root package name */
    public C0638v0 f10068c;

    public LiveLocationService() {
        E0 r02 = F.c();
        e r12 = P.f3565a;
        this.f10066a = F.b(AbstractC0984a.M(r02, m.f5990a.f4068d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r9v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final Object a(LiveLocationService r24, FirebaseFirestore r25, C0638v0 r26, AbstractC1783c r27) {
        int r22 = 1;
        char r32 = 2;
        ?? r42 = 3;
        String r52 = "updatedAt";
        if ((r27 instanceof C0634u0) == false) goto L7;
        C0634u0 r6 = (C0634u0) r27;
        int r7 = r6.f8624n;
        if ((r7 & Integer.MIN_VALUE) == 0) goto L7;
        r6.f8624n = r7 - Integer.MIN_VALUE;
        LiveLocationService r72 = r24;
    L8:
        Object r12 = r6.f8622l;
        EnumC1740a r8 = EnumC1740a.f15587a;
        ?? r9 = r6.f8624n;
        C1514n r10 = C1514n.f14137a;
        String r11 = null;
        if (r9 != 0) goto L153;
        h.R(r12);
        FirebaseFirestore r43 = r25;
        C1718f r13 = r43.a("findnextCircles").c(r26.f8634b);
        C1714b r92 = r13.c("locations");
        String r122 = r26.f8633a;
        C1718f r93 = r92.c(r122);
        C1718f r14 = r13.c("signals").c(r122);
        C1718f r123 = r93;
        C1718f r94 = r14;
        C0638v0 r15 = r26;
    L27:
        S r02 = C0642w0.f8647a;
        if (C0642w0.f8647a.getValue() != r15) goto L186;
        if (r15.a() <= 0) goto L186;
        long r132 = SystemClock.elapsedRealtime();
        EnumC0554a r03 = AbstractC0623r1.j(r72);     // Catch: CancellationException -> L21 Exception -> L128
        if (r03 == EnumC0554a.f8161a) goto L130;
        l r152 = FirebaseAuth.getInstance().f10657f;     // Catch: CancellationException -> L21 Exception -> L128
        if (r152 != null) goto L183;
        String r153 = r11;
    L160:
        if (kotlin.jvm.internal.l.c(r153, r15.f8633a) == true) goto L44;
        String r33 = r52;
    L170:
        C0642w0.b(r72, "Sharing stopped. Check location access and your account.");     // Catch: CancellationException -> L21 Exception -> L133
    L133:
        e = e;
    L125:
        FirebaseFirestore r154 = r43;
        LiveLocationService r44 = r72;
        Object r73 = r94;
        C1718f r95 = r123;
        long r124 = r132;
        C0638v0 r142 = r15;
    L135:
        S r16 = C0642w0.f8647a;
        if (C0642w0.f8647a.getValue() != r142) goto L186;
        if ((e instanceof C1727o) == true) goto L141;
    L143:
        S r04 = C0642w0.f8649c;
        r04.getClass();
        r11 = null;
        r04.h(null, "Update delayed. Retrying automatically.");
        C1718f r05 = r73;
        C1718f r74 = r95;
        LiveLocationService r45 = r44;
    L144:
        String r222 = r33;
        C0634u0 r17 = r6;
        long r23 = AbstractC0984a.q((r142.f8635c * 1000) - (SystemClock.elapsedRealtime() - r124), 1000);
        r17.f8616a = r45;
        r17.f8617b = r154;
        r17.f8618c = r142;
        r17.f8619d = r74;
        r17.f8620e = r05;
        r17.f8624n = 3;
        if (F.i(r23, r17) == r8) goto L188;
        r94 = r05;
        r6 = r17;
        r123 = r74;
        r15 = r142;
        r72 = r45;
        r43 = r154;
        r52 = r222;
        r22 = 1;
        r32 = 2;
        goto L27
    L188:
        return r8;
    L141:
        if (((C1727o) e).f15570a != EnumC1726n.f15561l) goto L143;
        C0642w0.b(r44, "Sharing unavailable. Check circle membership and server permissions.");
        goto L186
    L44:
        r6.f8616a = r72;     // Catch: CancellationException -> L21 Exception -> L126
        r6.f8617b = r43;     // Catch: CancellationException -> L21 Exception -> L126
        r6.f8618c = r15;     // Catch: CancellationException -> L21 Exception -> L126
        r6.f8619d = r123;     // Catch: CancellationException -> L21 Exception -> L126
        r6.f8620e = r94;     // Catch: CancellationException -> L21 Exception -> L126
        r6.f8621f = r132;     // Catch: CancellationException -> L21 Exception -> L126
        r6.f8624n = r22;     // Catch: CancellationException -> L21 Exception -> L126
        Object r06 = AbstractC0623r1.i(r72, r03, r6);     // Catch: CancellationException -> L21 Exception -> L126
        if (r06 == r8) goto L187;
        r154 = r43;
        LiveLocationService r46 = r72;
        C1718f r75 = r94;
        C1718f r96 = r123;
        r124 = r132;
        r142 = r15;
        r12 = r06;
    L179:
        Location r18 = (Location) r12;     // Catch: CancellationException -> L21 Exception -> L120
        if (r18 != null) goto L51;
    L52:
        r33 = r52;
        S r07 = C0642w0.f8649c;     // Catch: CancellationException -> L21 Exception -> L99
        r07.getClass();     // Catch: CancellationException -> L21 Exception -> L99
        r07.h(null, "Waiting for a recent location fix.");     // Catch: CancellationException -> L21 Exception -> L99
        LiveLocationService r47 = r46;
        C1718f r76 = r75;
        C1718f r97 = r96;
    L101:
        r05 = r76;
        r74 = r97;
        r11 = null;
        r45 = r47;
        goto L144
    L51:
        if ((SystemClock.elapsedRealtimeNanos() - r18.getElapsedRealtimeNanos()) > 90000000000L) goto L52;
        if (r142.a() > 1500) goto L56;
    L122:
        r33 = r52;
        r47 = r46;
        r76 = r75;
        r97 = r96;
        goto L101
    L56:
        if (C0642w0.f8647a.getValue() != r142) goto L122;
        S r08 = C0642w0.f8648b;     // Catch: CancellationException -> L21 Exception -> L120
        r08.getClass();     // Catch: CancellationException -> L21 Exception -> L120
        r08.h(r11, r18);     // Catch: CancellationException -> L21 Exception -> L120
        long r172 = r124;
        C0634u0 r133 = r6;
        C1718f r19 = r75;
        C1507g r110 = new C1507g("point", new C1730r(r18.getLatitude(), r18.getLongitude()));     // Catch: CancellationException -> L21 Exception -> L64
        String r34 = Build.MODEL;     // Catch: CancellationException -> L21 Exception -> L64
        kotlin.jvm.internal.l.f(r34, "MODEL");     // Catch: CancellationException -> L21 Exception -> L64
        String r35 = f.B0(80, r34);     // Catch: CancellationException -> L21 Exception -> L64
        if (f.t0(r35) == false) goto L68;
        r35 = "Android phone";
    L68:
        C1507g r62 = new C1507g("device", r35);     // Catch: CancellationException -> L21 Exception -> L64
        C1724l r09 = AbstractC1725m.f15555a;     // Catch: CancellationException -> L21 Exception -> L64
        C1507g r36 = new C1507g(r52, r09);     // Catch: CancellationException -> L21 Exception -> L64
        LiveLocationService r252 = r46;
        String r223 = r52;
        C1507g r28 = new C1507g("expiresAt", new C0803o(new Date(System.currentTimeMillis() + Math.min(r142.a(), 120000))));     // Catch: CancellationException -> L21 Exception -> L113
        C1507g[] r37 = new C1507g[4];     // Catch: CancellationException -> L21 Exception -> L113
        r37[0] = r110;     // Catch: CancellationException -> L21 Exception -> L113
        r37[1] = r62;     // Catch: CancellationException -> L21 Exception -> L81
        r37[2] = r36;     // Catch: CancellationException -> L21 Exception -> L111
        r37[3] = r28;     // Catch: CancellationException -> L21 Exception -> L81
        LinkedHashMap r111 = AbstractC1557w.a0(r37);     // Catch: CancellationException -> L21 Exception -> L81
        String r29 = r142.f8637e;     // Catch: CancellationException -> L21 Exception -> L81
        if (r29 == null) goto L83;
        r111.put("number", r29);     // Catch: CancellationException -> L21 Exception -> L81
    L83:
        r154.f10688i.m();     // Catch: CancellationException -> L21 Exception -> L81
        K r210 = new K(r154);     // Catch: CancellationException -> L21 Exception -> L81
        r210.n(r96, r111);     // Catch: CancellationException -> L21 Exception -> L81
        r33 = r223;
        C1718f r77 = r19;
        r210.n(r77, AbstractC1557w.Y(new C1507g(r33, r09)));     // Catch: CancellationException -> L21 Exception -> L106
        Task r010 = r210.f();     // Catch: CancellationException -> L21 Exception -> L106
        kotlin.jvm.internal.l.f(r010, "commit(...)");     // Catch: CancellationException -> L21 Exception -> L106
        LiveLocationService r48 = r252;
        r6 = r133;
        r6.f8616a = r48;     // Catch: CancellationException -> L21 Exception -> L104
        r6.f8617b = r154;     // Catch: CancellationException -> L21 Exception -> L104
        r6.f8618c = r142;     // Catch: CancellationException -> L21 Exception -> L104
        r6.f8619d = r96;     // Catch: CancellationException -> L21 Exception -> L104
        r6.f8620e = r77;     // Catch: CancellationException -> L21 Exception -> L104
        r124 = r172;
        r6.f8621f = r124;     // Catch: CancellationException -> L21 Exception -> L102
        r6.f8624n = 2;     // Catch: CancellationException -> L21 Exception -> L99
        LiveLocationService r49 = r48;
        C1718f r78 = r77;
        C1718f r98 = r96;
        if (AbstractC0552a.w(r010, r6) == r8) goto L150;
    L96:
        r47 = r49;
        r76 = r78;
        r97 = r98;
        if (C0642w0.f8647a.getValue() != r142) goto L101;
        S r011 = C0642w0.f8649c;     // Catch: CancellationException -> L21 Exception -> L99
        r011.getClass();     // Catch: CancellationException -> L21 Exception -> L99
        r011.h(null, "Latest update saved to your circle.");     // Catch: CancellationException -> L21 Exception -> L99
        r47 = r49;
        r76 = r78;
        r97 = r98;
        goto L101
    L150:
        return r8;
    L99:
        e = e;
        r44 = r48;
        r73 = r77;
        r95 = r96;
    L102:
        e = e;
        LiveLocationService r410 = r48;
        C1718f r79 = r77;
    L67:
        r44 = r410;
        r73 = r79;
        r95 = r96;
    L104:
        e = e;
        LiveLocationService r411 = r48;
    L108:
        r124 = r172;
        r410 = r411;
        r79 = r77;
    L106:
        e = e;
        r411 = r252;
        r6 = r133;
    L109:
        e = e;
        r410 = r252;
        r6 = r133;
        r124 = r172;
        r79 = r19;
    L111:
        e = e;
        r44 = r252;
        r6 = r133;
        r124 = r172;
        r73 = r19;
        r33 = r223;
        r95 = r96;
    L81:
        e = e;
        r410 = r252;
        r6 = r133;
        r124 = r172;
        r79 = r19;
        r33 = r223;
    L113:
        e = e;
        LiveLocationService r412 = r252;
        r6 = r133;
        r124 = r172;
        C1718f r710 = r19;
        r33 = r223;
    L115:
        r44 = r412;
        r73 = r710;
        r95 = r96;
    L116:
        e = e;
        r33 = r52;
        r6 = r133;
        r124 = r172;
        r710 = r19;
        r412 = r46;
    L64:
        e = e;
        r33 = r52;
        r6 = r133;
        r124 = r172;
        C1718f r711 = r19;
    L66:
        r410 = r46;
        r79 = r711;
    L118:
        e = e;
        r33 = r52;
        r124 = r172;
        r711 = r75;
    L120:
        e = e;
        r33 = r52;
        r711 = r75;
        goto L66
    L187:
        return r8;
    L126:
        e = e;
        r33 = r52;
        goto L125
    L183:
        r153 = ((j3.e) r152).f12733b.f12724a;     // Catch: CancellationException -> L21 Exception -> L38
    L38:
        e = e;
        r154 = r43;
        r42 = r72;
        r72 = r94;
        r9 = r123;
        r124 = r132;
        r142 = r15;
    L20:
        r33 = r52;
        r44 = r42;
        r73 = r72;
        r95 = r9;
        goto L135
    L130:
        r33 = r52;
    L128:
        e = e;
        r33 = r52;
    L186:
        return r10;
    L153:
        if (r9 == 1) goto L23;
        if (r9 == 2) goto L16;
        if (r9 != 3) goto L15;
        C1718f r012 = r6.f8620e;
        C1718f r712 = r6.f8619d;
        C0638v0 r99 = r6.f8618c;
        FirebaseFirestore r125 = r6.f8617b;
        LiveLocationService r134 = r6.f8616a;
        h.R(r12);
        r15 = r99;
        r94 = r012;
        r43 = r125;
        r123 = r712;
        r72 = r134;
        r52 = "updatedAt";
        r22 = 1;
        r32 = 2;
        goto L27
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r124 = r6.f8621f;
        C1718f r713 = r6.f8620e;
        C1718f r910 = r6.f8619d;
        r142 = r6.f8618c;
        r154 = r6.f8617b;
        LiveLocationService r413 = r6.f8616a;
        h.R(r12);     // Catch: Exception -> L19 CancellationException -> L21
        r33 = "updatedAt";
        r49 = r413;
        r78 = r713;
        r98 = r910;
        goto L96
    L23:
        r124 = r6.f8621f;
        C1718f r714 = r6.f8620e;
        C1718f r911 = r6.f8619d;
        r142 = r6.f8618c;
        r154 = r6.f8617b;
        LiveLocationService r414 = r6.f8616a;
        h.R(r12);     // Catch: Exception -> L19 CancellationException -> L21
        r46 = r414;
        r75 = r714;
        r96 = r911;
    L19:
        e = e;
    L21:
        e = move-exception;
        throw e;
    L7:
        LiveLocationService r715 = r24;
        r6 = new C0634u0(r715, r27);
        r72 = r715;
        goto L8
    }

    public final void b(C0638v0 r7) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        NotificationManager r02 = (NotificationManager) getSystemService(NotificationManager.class);
        i.p();
        i.r(r02, i.b());
    L5:
        PendingIntent r03 = PendingIntent.getService(this, 41, new Intent(this, LiveLocationService.class).setAction("STOP"), 201326592);
        PendingIntent r12 = PendingIntent.getActivity(this, 42, new Intent(this, MainActivity.class).addFlags(536870912), 201326592);
        k r22 = new k(this, "family_live");
        r22.f11926p.icon = R.drawable.ic_menu_mylocation;
        r22.c(2);
        r22.f11917e = k.b("FindNext · Sharing live location");
        r22.f11918f = k.b("Family updates every " + r7.f8635c + "s · Tap Stop to end sharing");
        r22.g = r12;
        r22.f11914b.add(new j(R.drawable.ic_delete, "Stop", r03));
        r22.f11926p.when = r7.a() + System.currentTimeMillis();
        r22.j = true;
        if (r22.f11923m != null) goto L8;
        r22.f11923m = new Bundle();
    L8:
        r22.f11923m.putBoolean("android.chronometerCountDown", true);
        r22.c(8);
        Notification r72 = r22.a();
        kotlin.jvm.internal.l.f(r72, "build(...)");
        startForeground(917, r72);
    }

    @Override // android.app.Service
    public final /* bridge */ /* synthetic */ IBinder onBind(Intent r12) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        C1717e r02 = this.f10067b;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        F.f(this.f10066a, null);
        if (this.f10068c == null) goto L10;
        S r03 = C0642w0.f8647a;
        if (C0642w0.f8647a.getValue() != this.f10068c) goto L10;
        C0642w0.b(this, null);
    L10:
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent r52, int r6, int r7) {
        S r62 = C0642w0.f8647a;
        C0638v0 r63 = (C0638v0) C0642w0.f8647a.getValue();
        if (r63 == null) goto L19;
        if (r52 == null) goto L6;
        String r53 = r52.getAction();
    L8:
        if (kotlin.jvm.internal.l.c(r53, "STOP") == true) goto L19;
        if (this.f10068c == null) goto L13;
        return 2;
    L13:
        this.f10068c = r63;
        b(r63);     // Catch: RuntimeException -> L17
        FirebaseFirestore r54 = FirebaseFirestore.b();
        this.f10067b = r54.a("findnextMemberships").c(r63.f8633a).a(new W(1, r63, this));
        C0626s0 r12 = new C0626s0(r63, this, null);
        c r22 = this.f10066a;
        F.x(r22, null, r12, 3);
        F.x(r22, null, new C0630t0(this, r54, r63, null), 3);
        return 2;
    L17:
        S r55 = C0642w0.f8647a;
        C0642w0.b(this, "Could not start the location service.");
        return 2;
    L6:
        r53 = null;
    L19:
        C0642w0.b(this, null);
        stopSelf();
        return 2;
    }
}
