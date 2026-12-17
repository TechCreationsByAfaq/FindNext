package com.findnext.app;

import D3.i;
import L5.E0;
import L5.F;
import L5.P;
import O5.S;
import Q5.c;
import Q5.m;
import S5.e;
import a2.C0626s0;
import a2.C0630t0;
import a2.C0638v0;
import a2.C0642w0;
import a2.W;
import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import com.google.firebase.firestore.FirebaseFirestore;
import d4.AbstractC0984a;
import f1.j;
import f1.k;
import kotlin.jvm.internal.l;
import t3.C1717e;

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
        E0 e0C = F.c();
        e eVar = P.f3565a;
        this.f10066a = F.b(AbstractC0984a.M(e0C, m.f5990a.f4068d));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(43:57|58|162|59|60|164|61|(1:63)|68|69|156|70|71|173|72|73|154|74|75|168|76|77|78|(1:80)|83|84|151|85|86|171|87|88|175|89|90|177|91|92|166|93|(2:95|150)|96|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:34|(2:183|36)(1:40)|160|41|(1:43)(2:44|(1:187)(9:47|179|48|(1:50)|52|123|101|144|(0)(0)))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x023c, code lost:
    
        r4 = r4;
        r7 = r7;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0243, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0244, code lost:
    
        r4 = r4;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0246, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0247, code lost:
    
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0248, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0249, code lost:
    
        r4 = r25;
        r6 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x024c, code lost:
    
        r12 = r17;
        r4 = r4;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0250, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0251, code lost:
    
        r4 = r25;
        r6 = r13;
        r12 = r17;
        r7 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x025a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x025b, code lost:
    
        r4 = r25;
        r6 = r13;
        r12 = r17;
        r7 = r19;
        r3 = r22;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0267, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0268, code lost:
    
        r4 = r25;
        r6 = r13;
        r12 = r17;
        r7 = r19;
        r3 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0271, code lost:
    
        r4 = r4;
        r7 = r7;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0275, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0276, code lost:
    
        r3 = r5;
        r6 = r13;
        r12 = r17;
        r7 = r19;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x027d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x027e, code lost:
    
        r3 = r5;
        r12 = r17;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x029e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x029f, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x017c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x017d, code lost:
    
        r3 = r5;
        r6 = r13;
        r12 = r17;
        r7 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0183, code lost:
    
        r4 = r4;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0184, code lost:
    
        r4 = r4;
        r7 = r7;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d9, code lost:
    
        r4 = r25;
        r6 = r13;
        r12 = r17;
        r7 = r19;
        r3 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x023b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:50:0x0119, B:52:0x012c], limit reached: 181 */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022f A[Catch: CancellationException -> 0x0075, Exception -> 0x023b, TryCatch #4 {CancellationException -> 0x0075, blocks: (B:32:0x00cb, B:34:0x00d3, B:36:0x00db, B:41:0x00eb, B:131:0x02b1, B:44:0x00f8, B:48:0x0115, B:50:0x0119, B:53:0x0131, B:55:0x013b, B:57:0x0143, B:59:0x0151, B:61:0x0158, B:68:0x0187, B:70:0x019f, B:72:0x01aa, B:74:0x01c2, B:76:0x01c5, B:78:0x01c8, B:80:0x01d2, B:83:0x01e3, B:85:0x01f4, B:87:0x01ff, B:89:0x020e, B:91:0x021a, B:93:0x021d, B:96:0x0227, B:98:0x022f, B:123:0x028b, B:17:0x0061, B:24:0x0084), top: B:158:0x002e }] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r9v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.findnext.app.LiveLocationService r24, com.google.firebase.firestore.FirebaseFirestore r25, a2.C0638v0 r26, u5.AbstractC1783c r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.findnext.app.LiveLocationService.a(com.findnext.app.LiveLocationService, com.google.firebase.firestore.FirebaseFirestore, a2.v0, u5.c):java.lang.Object");
    }

    public final void b(C0638v0 c0638v0) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            i.p();
            notificationManager.createNotificationChannel(i.b());
        }
        PendingIntent service = PendingIntent.getService(this, 41, new Intent(this, (Class<?>) LiveLocationService.class).setAction("STOP"), 201326592);
        PendingIntent activity = PendingIntent.getActivity(this, 42, new Intent(this, (Class<?>) MainActivity.class).addFlags(536870912), 201326592);
        k kVar = new k(this, "family_live");
        kVar.f11926p.icon = R.drawable.ic_menu_mylocation;
        kVar.c(2);
        kVar.f11917e = k.b("FindNext · Sharing live location");
        kVar.f11918f = k.b("Family updates every " + c0638v0.f8635c + "s · Tap Stop to end sharing");
        kVar.g = activity;
        kVar.f11914b.add(new j(R.drawable.ic_delete, "Stop", service));
        kVar.f11926p.when = c0638v0.a() + System.currentTimeMillis();
        kVar.j = true;
        if (kVar.f11923m == null) {
            kVar.f11923m = new Bundle();
        }
        kVar.f11923m.putBoolean("android.chronometerCountDown", true);
        kVar.c(8);
        Notification notificationA = kVar.a();
        l.f(notificationA, "build(...)");
        startForeground(917, notificationA);
    }

    @Override // android.app.Service
    public final /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        C1717e c1717e = this.f10067b;
        if (c1717e != null) {
            c1717e.a();
        }
        F.f(this.f10066a, null);
        if (this.f10068c != null) {
            S s6 = C0642w0.f8647a;
            if (C0642w0.f8647a.getValue() == this.f10068c) {
                C0642w0.b(this, null);
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        S s6 = C0642w0.f8647a;
        C0638v0 c0638v0 = (C0638v0) C0642w0.f8647a.getValue();
        if (c0638v0 != null) {
            if (!l.c(intent != null ? intent.getAction() : null, "STOP")) {
                if (this.f10068c != null) {
                    return 2;
                }
                this.f10068c = c0638v0;
                try {
                    b(c0638v0);
                    FirebaseFirestore firebaseFirestoreB = FirebaseFirestore.b();
                    this.f10067b = firebaseFirestoreB.a("findnextMemberships").c(c0638v0.f8633a).a(new W(1, c0638v0, this));
                    C0626s0 c0626s0 = new C0626s0(c0638v0, this, null);
                    c cVar = this.f10066a;
                    F.x(cVar, null, c0626s0, 3);
                    F.x(cVar, null, new C0630t0(this, firebaseFirestoreB, c0638v0, null), 3);
                    return 2;
                } catch (RuntimeException unused) {
                    S s7 = C0642w0.f8647a;
                    C0642w0.b(this, "Could not start the location service.");
                    return 2;
                }
            }
        }
        C0642w0.b(this, null);
        stopSelf();
        return 2;
    }
}