package B3;

import T3.C0525e;
import T3.C0530j;
import a2.AbstractC0623r1;
import android.database.sqlite.SQLiteStatement;
import android.util.Log;
import android.util.SparseArray;
import c3.C0790b;
import c5.AbstractC0817e;
import c5.AbstractC0819g;
import c5.C0815c;
import c5.C0827o;
import c5.Z;
import c5.j0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0909j;
import com.mapbox.bindgen.Expected;
import com.mapbox.maps.CameraChanged;
import com.mapbox.maps.CameraChangedCallback;
import com.mapbox.maps.MapView;
import com.mapbox.maps.SnapshotCompleteCallback;
import com.mapbox.maps.SnapshotOverlayCallback;
import com.mapbox.maps.SnapshotResultCallback;
import com.mapbox.maps.Snapshotter;
import e5.InterfaceC1079t;
import e5.InterfaceC1088w;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import m3.C1369d;
import m3.C1370e;
import u.AbstractC1756i;
import x3.C1944e;
import y3.C1969h;
import y3.C1972k;
import y3.C1975n;

/* renamed from: B3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0095u implements OnCompleteListener, Continuation, CameraChangedCallback, SnapshotCompleteCallback, C3.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f665a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f666b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f667c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f668d;

    public /* synthetic */ C0095u(Task r22, L r32, Task r42) {
        this.f665a = 0;
        this.f666b = r22;
        this.f668d = r32;
        this.f667c = r42;
    }

    @Override // C3.r
    public Object get() {
        C1944e r42 = (C1944e) this.f666b;
        G r52 = (G) this.f667c;
        x3.y r6 = r42.f16896a;
        long r7 = r6.f().a();
        Iterator r9 = ((Map) r52.f538c).entrySet().iterator();
    L3:
        boolean r10 = r9.hasNext();
        x3.F r11 = r42.f16903i;
        if (r10 == false) goto L26;
        Map.Entry r102 = (Map.Entry) r9.next();
        Integer r12 = (Integer) r102.getKey();
        int r13 = r12.intValue();
        O r103 = (O) r102.getValue();
        SparseArray r14 = r42.j;
        x3.H r15 = (x3.H) r14.get(r13);
        if (r15 == null) goto L3;
        C1370e r16 = r103.f570e;
        x3.y r22 = r11.f16868a;
        Iterator r162 = r9;
        SQLiteStatement r32 = r22.g.compileStatement("DELETE FROM target_documents WHERE target_id = ? AND path = ?");
        Iterator r17 = r16.iterator();
    L9:
        C1369d r92 = (C1369d) r17;
        Iterator r172 = r17;
        if (((Iterator) r92.f13415b).hasNext() == false) goto L12;
        C1969h r18 = (C1969h) r92.next();
        C1944e r19 = r42;
        Object[] r43 = {Integer.valueOf(r13), v.U.e(r18.f17072a)};
        r32.clearBindings();
        x3.y.a(r32, r43);
        r32.executeUpdateDelete();
        r22.f16972e.c(r18);
        r17 = r172;
        r42 = r19;
        goto L9
    L12:
        C1944e r192 = r42;
        C1370e r02 = r103.f568c;
        x3.y r110 = r11.f16868a;
        SQLiteStatement r23 = r110.g.compileStatement("INSERT OR IGNORE INTO target_documents (target_id, path) VALUES (?, ?)");
        Iterator r03 = r02.iterator();
    L13:
        C1369d r33 = (C1369d) r03;
        if (((Iterator) r33.f13415b).hasNext() == false) goto L16;
        C1969h r34 = (C1969h) r33.next();
        x3.y r182 = r6;
        Object[] r62 = {Integer.valueOf(r13), v.U.e(r34.f17072a)};
        r23.clearBindings();
        x3.y.a(r23, r62);
        r23.executeUpdateDelete();
        r110.f16972e.c(r34);
        r03 = r03;
        r6 = r182;
        goto L13
    L16:
        x3.y r183 = r6;
        x3.H r04 = r15.b(r7);
        if (((Map) r52.f539d).containsKey(r12) == false) goto L19;
        C0909j r111 = AbstractC0911k.f10824b;
        C1975n r24 = C1975n.f17088b;
        x3.H r05 = r04.a(r111, r24);
        long r30 = r7;
        r04 = new x3.H(r05.f16874a, r05.f16875b, r05.f16876c, r05.f16877d, r05.f16878e, r24, r05.g, null);
    L22:
        r14.put(r13, r04);
        if (C1944e.d(r15, r04, r103) == false) goto L25;
        r11.e(r04);
    L25:
        r9 = r162;
        r6 = r183;
        r42 = r192;
        r7 = r30;
        goto L3
    L19:
        r30 = r7;
        AbstractC0911k r112 = r103.f566a;
        if (r112.isEmpty() == true) goto L22;
        r04 = r04.a(r112, (C1975n) r52.f537b);
        goto L22
    L26:
        C1944e r193 = r42;
        x3.y r184 = r6;
        Map r06 = (Map) r52.f540e;
        Iterator r113 = r06.keySet().iterator();
    L28:
        if (r113.hasNext() == false) goto L32;
        C1969h r25 = (C1969h) r113.next();
        if (((Set) r52.f541f).contains(r25) == false) goto L28;
        r184.f().c(r25);
        goto L28
    L32:
        HashMap r114 = new HashMap();
        ArrayList r26 = new ArrayList();
        HashSet r35 = new HashSet();
        Set r44 = r06.keySet();
        C0092q r63 = r193.f16900e;
        HashMap r45 = r63.B(r44);
        Iterator r07 = r06.entrySet().iterator();
    L34:
        if (r07.hasNext() == false) goto L56;
        Map.Entry r72 = (Map.Entry) r07.next();
        C1969h r8 = (C1969h) r72.getKey();
        C1972k r73 = (C1972k) r72.getValue();
        C1972k r93 = (C1972k) r45.get(r8);
        if (r73.d() == r93.d()) goto L39;
        r35.add(r8);
    L39:
        if (r73.e() == false) goto L44;
        if (r73.f17079c.equals(C1975n.f17088b) == false) goto L44;
        r26.add(r73.f17077a);
        r114.put(r8, r73);
    L44:
        if (r93.f() == false) goto L55;
        if (r73.f17079c.a(r93.f17079c) > 0) goto L55;
        if (r73.f17079c.a(r93.f17079c) != 0) goto L54;
        if (r93.c() == true) goto L55;
        if (AbstractC1756i.c(r93.f17082f, 2) == true) goto L55;
    L54:
        I2.b.z(1, "LocalStore", "Ignoring outdated watch update for %s.Current version: %s  Watch version: %s", new Object[]{r8, r93.f17079c, r73.f17079c});
    L55:
        D5.b.B(!C1975n.f17088b.equals(r73.f17080d), "Cannot add a document when the remote version is zero", new Object[0]);
        r63.t(r73, r73.f17080d);
        r114.put(r8, r73);
        goto L34
    L56:
        r63.J(r26);
        C1975n r08 = r11.b();
        C1975n r27 = C1975n.f17088b;
        C1975n r64 = (C1975n) this.f668d;
        if (r64.equals(r27) == true) goto L64;
        if (r64.a(r08) < 0) goto L61;
        boolean r28 = true;
    L62:
        D5.b.B(r28, "Watch stream reverted to previous snapshot?? (%s < %s)", new Object[]{r64, r08});
        r11.f16872e = r64;
        r11.f();
        goto L64
    L61:
        r28 = false;
    L64:
        return r193.f16901f.y(r114, r35);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r10) {
        Object r12 = this.f668d;
        Object r22 = this.f667c;
        Object r32 = this.f666b;
        int r42 = 0;
        switch(this.f665a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        A r33 = (A) r32;
        r33.getClass();
        AbstractC0817e r102 = (AbstractC0817e) r10.getResult();
        AbstractC0817e[] r23 = (AbstractC0817e[]) r22;
        r23[0] = r102;
        B.K r13 = (B.K) r12;
        r102.e(new C0097w(r33, r13, r23), r33.a());
        ((C0077b) r13.f295c).a(new RunnableC0079d(r13, r42));
        r23[0].c(1);
        return;
    L6:
        A r34 = (A) r32;
        r34.getClass();
        AbstractC0817e r103 = (AbstractC0817e) r10.getResult();
        r103.e(new z(r34, (TaskCompletionSource) r22), r34.a());
        r103.c(2);
        r103.d((C0530j) r12);
        r103.b();
        return;
    L8:
        A r35 = (A) r32;
        r35.getClass();
        AbstractC0817e r104 = (AbstractC0817e) r10.getResult();
        r104.e(new z((C0092q) r22, r104), r35.a());
        r104.c(1);
        r104.d((C0525e) r12);
        r104.b();
        return;
    L10:
        Z r105 = new Z();
        Task r36 = (Task) r32;
        L r14 = (L) r12;
        if (r36.isSuccessful() == false) goto L15;
        String r37 = (String) r36.getResult();
        I2.b.z(1, "FirestoreCallCredentials", "Successfully fetched auth token.", new Object[0]);
        if (r37 == null) goto L21;
        r105.f(C0096v.f669c, "Bearer ".concat(r37));
    L21:
        Task r24 = (Task) r22;
        if (r24.isSuccessful() == false) goto L28;
        String r02 = (String) r24.getResult();
        if (r02 != null) goto L26;
    L31:
        v0.c.z("apply() or fail() already called", !r14.f550a);
        Z r03 = (Z) r14.f553d;
        r03.d(r105);
        C0827o r106 = (C0827o) r14.f555f;
        C0827o r25 = r106.a();
        InterfaceC1079t r04 = ((InterfaceC1088w) r14.f551b).c((C.G) r14.f552c, r03, (C0815c) r14.f554e, (AbstractC0819g[]) r14.f556h);     // Catch: Throwable -> L34
        r106.c(r25);
        r14.d(r04);
        return;
    L34:
        th = move-exception;
        r106.c(r25);
        throw th;
    L26:
        if (r02.isEmpty() == true) goto L31;
        I2.b.z(1, "FirestoreCallCredentials", "Successfully fetched AppCheck token.", new Object[0]);
        r105.f(C0096v.f670d, r02);
        goto L31
    L28:
        Exception r26 = r24.getException();
        if ((r26 instanceof C0790b) == false) goto L37;
        I2.b.z(1, "FirestoreCallCredentials", "Firebase AppCheck API not available.", new Object[0]);
        goto L31
    L37:
        I2.b.z(2, "FirestoreCallCredentials", "Failed to get AppCheck token: %s.", new Object[]{r26});
        r14.b(j0.j.f(r26));
        return;
    L15:
        Exception r38 = r36.getException();
        if ((r38 instanceof C0790b) == false) goto L19;
        I2.b.z(1, "FirestoreCallCredentials", "Firebase Auth API not available, not using authentication.", new Object[0]);
        goto L21
    L19:
        if ((r38 instanceof K3.a) == false) goto L38;
        I2.b.z(1, "FirestoreCallCredentials", "No user signed in, not using authentication.", new Object[0]);
        goto L21
    L38:
        I2.b.z(2, "FirestoreCallCredentials", "Failed to get auth token: %s.", new Object[]{r38});
        r14.b(j0.j.f(r38));
    }

    @Override // com.mapbox.maps.SnapshotCompleteCallback
    public void run(Expected r42) {
        SnapshotResultCallback r02 = (SnapshotResultCallback) this.f667c;
        Snapshotter.b((Snapshotter) this.f666b, r02, (SnapshotOverlayCallback) this.f668d, r42);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r7) {
        switch(this.f665a) {
            case 4: goto L18;
            default: goto L4;
        };
    L4:
        N3.n r72 = (N3.n) this.f668d;
        r72.getClass();
        Task r02 = (Task) this.f666b;
        if (r02.isSuccessful() == false) goto L38;
        Task r12 = (Task) this.f667c;
        if (r12.isSuccessful() == false) goto L39;
        URL r22 = new URL(r72.c(r72.f4204n));     // Catch: MalformedURLException -> L12 IOException -> L15
    L13:
        HttpURLConnection r23 = (HttpURLConnection) r22.openConnection();     // Catch: IOException -> L15
        String r03 = ((F3.a) r02.getResult()).f2252a;     // Catch: IOException -> L15
        r72.l(r23, (String) r12.getResult(), r03);     // Catch: IOException -> L15
        return Tasks.forResult(r23);
    L12:
        Log.e("FirebaseRemoteConfig", "URL is malformed");     // Catch: IOException -> L15
        r22 = null;
        goto L13
    L39:
        return Tasks.forException(new M3.c("Firebase Installations failed to get installation ID for config update listener connection.", r12.getException()));
    L15:
        e = move-exception;
        return Tasks.forException(new M3.c("Failed to open HTTP stream connection", e));
    L38:
        return Tasks.forException(new M3.c("Firebase Installations failed to get installation auth token for config update listener connection.", r02.getException()));
    L18:
        M3.b r73 = (M3.b) this.f668d;
        r73.getClass();
        Task r04 = (Task) this.f666b;
        if (r04.isSuccessful() == false) goto L33;
        if (r04.getResult() == null) goto L33;
        N3.g r05 = (N3.g) r04.getResult();
        Task r13 = (Task) this.f667c;
        if (r13.isSuccessful() == false) goto L31;
        N3.g r14 = (N3.g) r13.getResult();
        if (r14 == null) goto L31;
        if (r05.f4163c.equals(r14.f4163c) == false) goto L31;
        return Tasks.forResult(Boolean.FALSE);
    L31:
        N3.e r15 = r73.f4046d;
        r15.getClass();
        N3.d r24 = new N3.d(0, r15, r05);
        Executor r32 = r15.f4151a;
        Task r06 = Tasks.call(r32, r24).onSuccessTask(r32, new D(2, r15, r05));
        M3.a r16 = new M3.a(r73);
        return r06.continueWith(r73.f4044b, r16);
    L33:
        return Tasks.forResult(Boolean.FALSE);
    }

    public /* synthetic */ C0095u(Object r12, Task r22, Task r32, int r42) {
        this.f665a = r42;
        this.f668d = r12;
        this.f666b = r22;
        this.f667c = r32;
    }

    @Override // com.mapbox.maps.CameraChangedCallback
    public void run(CameraChanged r32) {
        kotlin.jvm.internal.l.g(r32, "it");
        S.X r33 = (S.X) this.f667c;
        MapView r02 = (MapView) this.f666b;
        AbstractC0623r1.d(r33, (S.X) this.f668d, r02);
    }

    public /* synthetic */ C0095u(Object r12, Object r22, Object r32, int r42) {
        this.f665a = r42;
        this.f666b = r12;
        this.f667c = r22;
        this.f668d = r32;
    }
}
