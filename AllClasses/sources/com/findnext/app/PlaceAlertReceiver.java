package com.findnext.app;

import D3.i;
import K2.h;
import L5.F;
import L5.P;
import Q2.C0457l;
import Q2.InterfaceC0456k;
import S0.r;
import S5.d;
import S5.e;
import a2.C0594k;
import a2.C0647x1;
import a2.C0651y1;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.location.zzek;
import com.neartrack.familygps.R;
import f1.k;
import f1.u;
import f1.x;
import f1.y;
import g1.AbstractC1126h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import p5.C1553s;

/* loaded from: classes.dex */
public final class PlaceAlertReceiver extends BroadcastReceiver {
    public PlaceAlertReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r17, Intent r18) {
        l.g(r17, "context");
        l.g(r18, "intent");
        String r32 = r18.getAction();
        if (r32 == null) goto L112;
        int r42 = r32.hashCode();
        if (r42 == (-1024848721)) goto L22;
        if (r42 == 798292259) goto L15;
        if (r42 == 1737074039) goto L12;
        return;
    L12:
        if (r32.equals("android.intent.action.MY_PACKAGE_REPLACED") == true) goto L18;
        return;
    L18:
        if (h.C(r17) == true) goto L20;
        return;
    L20:
        BroadcastReceiver.PendingResult r12 = goAsync();
        e r22 = P.f3565a;
        F.x(F.b(d.f6792a), null, new C0651y1(r17, r12, null), 3);
        return;
    L15:
        if (r32.equals("android.intent.action.BOOT_COMPLETED") == true) goto L18;
        return;
    L22:
        if (r32.equals("com.findnext.app.PLACE_TRANSITION") == false) goto L134;
        int r33 = r18.getIntExtra("gms_error_code", -1);
        int r52 = r18.getIntExtra("com.google.android.location.intent.extra.transition", -1);
        if (r52 != (-1)) goto L27;
    L26:
        r52 = -1;
    L32:
        ArrayList r8 = (ArrayList) r18.getSerializableExtra("com.google.android.location.intent.extra.geofence_list");
        if (r8 != null) goto L35;
        ArrayList r10 = null;
    L38:
        Location r13 = (Location) r18.getParcelableExtra("com.google.android.location.intent.extra.triggering_location");
        if (r10 != null) goto L43;
        if (r33 != (-1)) goto L43;
        C0457l r14 = null;
    L44:
        if (r14 != null) goto L47;
        return;
    L47:
        if (r14.f5799b == (-1)) goto L49;
        r17.getSharedPreferences("findnext_places", 0).edit().putBoolean("monitoringUnavailable", true).apply();
        return;
    L49:
        int r34 = r14.f5800c;
        if (r34 == 1) goto L54;
        if (r34 != 2) goto L136;
        String r35 = "Left";
    L55:
        Iterable r15 = (ArrayList) r14.f5801d;
        if (r15 != null) goto L58;
        r15 = C1553s.f14914a;
    L58:
        ArrayList r43 = new ArrayList(AbstractC1547m.i0(r15));
        Iterator r16 = r15.iterator();
    L60:
        if (r16.hasNext() == false) goto L62;
        r43.add(((InterfaceC0456k) r16.next()).getRequestId());
        goto L60
    L62:
        Set r19 = AbstractC1545k.N0(r43);
        List r44 = h.h(r17);
        ArrayList r53 = new ArrayList();
        Iterator r45 = r44.iterator();
    L64:
        if (r45.hasNext() == false) goto L68;
        Object r7 = r45.next();
        if (r19.contains(((C0594k) r7).f8376a) == false) goto L64;
        r53.add(r7);
        goto L64
    L68:
        ArrayList r110 = new ArrayList(AbstractC1547m.i0(r53));
        Iterator r46 = r53.iterator();
    L70:
        if (r46.hasNext() == false) goto L73;
        r110.add(new C0647x1(r.r(r35, " ", ((C0594k) r46.next()).f8377b), System.currentTimeMillis()));
        goto L70
    L73:
        if (r110.isEmpty() == true) goto L137;
        JSONArray r36 = new JSONArray();
        Iterator r47 = AbstractC1545k.F0(30, AbstractC1545k.C0(r110, h.L(r17))).iterator();
    L77:
        if (r47.hasNext() == false) goto L79;
        C0647x1 r54 = (C0647x1) r47.next();
        r36.put(new JSONObject().put("message", r54.f8664a).put("time", r54.f8665b));
        goto L77
    L79:
        r17.getSharedPreferences("findnext_places", 0).edit().putString("activity", r36.toString()).apply();
        Iterator r111 = r110.iterator();
        int r37 = 0;
    L81:
        if (r111.hasNext() == false) goto L138;
        Object r48 = r111.next();
        int r55 = r37 + 1;
        if (r37 < 0) goto L110;
        C0647x1 r49 = (C0647x1) r48;
        int r72 = Build.VERSION.SDK_INT;
        if (r72 < 33) goto L90;
        if (AbstractC1126h.checkSelfPermission(r17, "android.permission.POST_NOTIFICATIONS") == 0) goto L90;
    L109:
        r37 = r55;
    L90:
        if (r72 < 26) goto L92;
        NotificationManager r73 = (NotificationManager) r17.getSystemService(NotificationManager.class);
        i.p();
        i.r(r73, i.D());
    L92:
        PendingIntent r74 = PendingIntent.getActivity(r17, 1, new Intent(r17, MainActivity.class), 201326592);
        k r82 = new k(r17, "findnext_place_alerts");
        r82.f11926p.icon = R.drawable.ic_findnext;
        r82.f11917e = k.b(r49.f8664a);
        r82.f11918f = k.b("FindNext place alert");
        r82.g = r74;
        r82.c(16);
        Notification r75 = r82.a();
        l.f(r75, "build(...)");
        y r83 = new y(r17);
        long r102 = r49.f8665b;
        int r410 = ((int) (r102 ^ (r102 >>> 32))) + r37;
        Bundle r38 = r75.extras;
        if (r38 != null) goto L95;
    L108:
        r83.f11947b.notify(null, r410, r75);
        goto L109
    L95:
        if (r38.getBoolean("android.support.useSideChannel") == false) goto L108;
        u r39 = new u(r17.getPackageName(), r410, r75);
        Object r103 = y.f11945f;
        monitor-enter(r103);
        if (y.g != null) goto L103;
        y.g = new x(r17.getApplicationContext());     // Catch: Throwable -> L101
    L103:
        y.g.f11939b.obtainMessage(0, r39).sendToTarget();     // Catch: Throwable -> L101
        monitor-exit(r103);     // Catch: Throwable -> L101
        r83.f11947b.cancel(null, r410);
    L101:
        th = move-exception;
        throw th;
    L110:
        AbstractC1546l.h0();
        throw null;
    L138:
        return;
    L137:
        return;
    L136:
        return;
    L54:
        r35 = "Arrived at";
    L43:
        r14 = new C0457l(r33, r52, r10);
        goto L44
    L35:
        r10 = new ArrayList(r8.size());
        int r11 = r8.size();
        int r122 = 0;
    L36:
        if (r122 >= r11) goto L38;
        byte[] r132 = (byte[]) r8.get(r122);
        Parcel r142 = Parcel.obtain();
        r142.unmarshall(r132, 0, r132.length);
        r142.setDataPosition(0);
        zzek r133 = zzek.CREATOR.createFromParcel(r142);
        r142.recycle();
        r10.add(r133);
        r122 = r122 + 1;
        goto L36
    L27:
        if (r52 == 1) goto L32;
        if (r52 == 2) goto L32;
        if (r52 != 4) goto L26;
        r52 = 4;
        goto L32
    L134:
        return;
    }
}
