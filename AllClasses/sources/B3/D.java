package B3;

import T3.C0529i;
import T3.C0530j;
import T3.C0531k;
import T3.w0;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import c5.C0815c;
import c5.a0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0930u;
import j5.AbstractC1235c;
import j5.C1234b;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;
import l0.C1278f;
import m3.AbstractC1368c;
import x3.C1944e;
import x3.C1946g;
import y3.C1969h;
import y3.C1972k;
import y3.C1974m;
import y3.C1975n;

/* loaded from: classes.dex */
public final /* synthetic */ class D implements Continuation, k3.d, SuccessContinuation, E3.a, OnCompleteListener, C3.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f521a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f522b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f523c;

    public /* synthetic */ D(int r12, Object r22, Object r32) {
        this.f521a = r12;
        this.f522b = r22;
        this.f523c = r32;
    }

    private final Object b(Task r7) {
        N3.k r02 = (N3.k) this.f522b;
        Date r12 = (Date) this.f523c;
        r02.getClass();
        if (r7.isSuccessful() == false) goto L12;
        N3.p r03 = r02.g;
        Object r22 = r03.f4214b;
        monitor-enter(r22);
        r03.f4213a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", r12.getTime()).apply();     // Catch: Throwable -> L9
        monitor-exit(r22);     // Catch: Throwable -> L9
    L19:
        return r7;
    L9:
        th = move-exception;
        throw th;
    L12:
        Exception r13 = r7.getException();
        if (r13 == null) goto L19;
        if ((r13 instanceof M3.e) == false) goto L18;
        r02.g.i();
        goto L19
    L18:
        r02.g.h();
        goto L19
    }

    @Override // E3.a
    public void a(E3.b r22) {
        ((E3.a) this.f522b).a(r22);
        ((E3.a) this.f523c).a(r22);
    }

    @Override // k3.d
    public Object e(G r42) {
        switch(this.f521a) {
            case 1: goto L11;
            default: goto L4;
        };
    L4:
        String r02 = (String) this.f522b;
        k3.b r12 = (k3.b) this.f523c;
        Trace.beginSection(r02);     // Catch: Throwable -> L8
        Object r43 = r12.f12926f.e(r42);     // Catch: Throwable -> L8
        Trace.endSection();
        return r43;
    L8:
        th = move-exception;
        Trace.endSection();
        throw th;
    L11:
        Context r44 = (Context) r42.b(Context.class);
        switch(((C0098x) this.f523c).f676a) {
            case 14: goto L38;
            case 15: goto L32;
            case 16: goto L17;
            default: goto L13;
        };
    L13:
        String r45 = r44.getPackageManager().getInstallerPackageName(r44.getPackageName());
        if (r45 == null) goto L16;
        String r46 = FirebaseCommonRegistrar.a(r45);
    L43:
        return new L3.a((String) this.f522b, r46);
    L16:
        r46 = "";
        goto L43
    L17:
        int r03 = Build.VERSION.SDK_INT;
        if (r44.getPackageManager().hasSystemFeature("android.hardware.type.television") == false) goto L21;
        r46 = "tv";
        goto L43
    L21:
        if (r44.getPackageManager().hasSystemFeature("android.hardware.type.watch") == false) goto L24;
        r46 = "watch";
        goto L43
    L24:
        if (r44.getPackageManager().hasSystemFeature("android.hardware.type.automotive") == false) goto L27;
        r46 = "auto";
        goto L43
    L27:
        if (r03 >= 26) goto L29;
    L31:
        r46 = "";
        goto L43
    L29:
        if (r44.getPackageManager().hasSystemFeature("android.hardware.type.embedded") == false) goto L31;
        r46 = "embedded";
        goto L43
    L32:
        ApplicationInfo r47 = r44.getApplicationInfo();
        if (r47 != null) goto L35;
    L37:
        r46 = "";
        goto L43
    L35:
        if (Build.VERSION.SDK_INT < 24) goto L37;
        r46 = String.valueOf(AbstractC0083h.a(r47));
        goto L43
    L38:
        ApplicationInfo r48 = r44.getApplicationInfo();
        if (r48 == null) goto L41;
        r46 = String.valueOf(r48.targetSdkVersion);
        goto L43
    L41:
        r46 = "";
        goto L43
    }

    @Override // C3.r
    public Object get() {
        Long r22 = null;
        Object r32 = this.f523c;
        Object r42 = this.f522b;
        final int r52 = 1;
        final int r6 = 0;
        switch(this.f521a) {
            case 10: goto L92;
            default: goto L4;
        };
    L4:
        SparseArray r43 = ((C1944e) r42).j;
        x3.k r33 = (x3.k) r32;
        W3.a r7 = r33.f16920b;
        Object r34 = r33.f16919a;
        x3.y r72 = ((x3.t) r34).f16954a;
        Cursor r8 = r72.g("PRAGMA page_count").O();
    L84:
        th = move-exception;
        if (r8 == null) goto L170;
        r8.close();     // Catch: Throwable -> L89
        throw th;
    L89:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L170:
        throw th;
    L6:
        if (r8.moveToFirst() == false) goto L10;
        Long r9 = Long.valueOf(r8.getLong(0));     // Catch: Throwable -> L84
        r8.close();
    L11:
        long r82 = r9.longValue();
        Cursor r73 = r72.g("PRAGMA page_size").O();
    L76:
        th = move-exception;
        if (r73 == null) goto L168;
        r73.close();     // Catch: Throwable -> L81
        throw th;
    L81:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L168:
        throw th;
    L13:
        if (r73.moveToFirst() == false) goto L17;
        Long r10 = Long.valueOf(r73.getLong(0));     // Catch: Throwable -> L76
        r73.close();
    L18:
        long r102 = r10.longValue() * r82;
        String r83 = "LruGarbageCollector";
        if (r102 >= 104857600) goto L21;
        I2.b.z(1, "LruGarbageCollector", "Garbage collection skipped; Cache size " + r102 + " is lower than threshold 104857600", new Object[0]);
        return new x3.i();
    L21:
        long r92 = System.currentTimeMillis();
        x3.y r74 = ((x3.t) r34).f16954a;
        long r11 = r74.f16970c.f16873f;
        Cursor r75 = r74.g("SELECT COUNT(*) FROM (SELECT sequence_number FROM target_documents GROUP BY path HAVING COUNT(*) = 1 AND target_id = 0)").O();
    L68:
        th = move-exception;
        if (r75 == null) goto L166;
        r75.close();     // Catch: Throwable -> L73
        throw th;
    L73:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L166:
        throw th;
    L23:
        if (r75.moveToFirst() == false) goto L25;
        r22 = Long.valueOf(r75.getLong(0));     // Catch: Throwable -> L68
    L25:
        r75.close();
        int r23 = (int) ((10 / 100.0f) * (r22.longValue() + r11));
        if (r23 <= 1000) goto L30;
        I2.b.z(1, "LruGarbageCollector", f5.f.q(r23, "Capping sequence numbers to collect down to the maximum of 1000 from "), new Object[0]);
        r23 = 1000;
    L30:
        long r112 = System.currentTimeMillis();
        if (r23 != 0) goto L33;
        long r13 = -1;
    L46:
        long r17 = System.currentTimeMillis();
        x3.F r02 = ((x3.t) r34).f16954a.f16970c;
        int[] r76 = new int[1];
        C1278f r62 = r02.f16868a.g("SELECT target_id FROM targets WHERE last_listen_sequence_number <= ?");
        r62.i(new Object[]{Long.valueOf(r13)});
        r62.n(new x3.u(r02, r43, r76, r52));
        r02.f();
        int r03 = r76[0];
        long r63 = System.currentTimeMillis();
        final x3.t r35 = (x3.t) r34;
        r35.getClass();
        final int[] r12 = new int[1];
        final ArrayList r44 = new ArrayList();
        final C1974m[] r15 = {C1974m.f17087b};
    L47:
        x3.y r53 = r35.f16954a;
        String r21 = r83;
        C1278f r84 = r53.g("select path from target_documents group by path having COUNT(*) = 1 AND target_id = 0 AND sequence_number <= ? AND path > ? LIMIT ?");
        long r24 = r13;
        r84.i(new Object[]{Long.valueOf(r13), v.U.e(r15[0]), 100});
        if (r84.n(new x3.s(r35, r12, r44, r15)) != 100) goto L50;
        r83 = r21;
        r13 = r24;
        goto L47
    L50:
        r53.f16971d.J(r44);
        int r14 = r12[0];
        long r36 = System.currentTimeMillis();
        StringBuilder r132 = new StringBuilder();
        r132.append("LRU Garbage Collection:\n\tCounted targets in " + (r112 - r92) + "ms\n");
        Locale r54 = Locale.ROOT;
        r132.append("\tDetermined least recently used " + r23 + " sequence numbers in " + (r17 - r112) + "ms\n");
        String r25 = r132.toString();
        StringBuilder r55 = new StringBuilder();
        r55.append(r25);
        r55.append("\tRemoved " + r03 + " targets in " + (r63 - r17) + "ms\n");
        String r04 = r55.toString();
        StringBuilder r26 = new StringBuilder();
        r26.append(r04);
        r26.append("\tRemoved " + r14 + " documents in " + (r36 - r63) + "ms\n");
        String r05 = r26.toString();
        StringBuilder r16 = new StringBuilder();
        r16.append(r05);
        r16.append("Total Duration: " + (r36 - r92) + "ms");
        I2.b.z(1, r21, r16.toString(), new Object[0]);
        return new x3.i();
    L33:
        final x3.j r77 = new x3.j();
        r77.f16915a = r23;
        r77.f16916b = new PriorityQueue(r23, x3.j.f16914c);
        C3.l r133 = new C1946g(r77, r6);
        x3.F r142 = ((x3.t) r34).f16954a.f16970c;
        Cursor r152 = r142.f16868a.g("SELECT target_proto FROM targets").O();
    L132:
        if (r152.moveToNext() == false) goto L39;
        r133.accept(r142.a(r152.getBlob(0)));     // Catch: Throwable -> L60
        goto L132
    L39:
        r152.close();
        C3.l r06 = new C1946g(r77, r52);
        Cursor r134 = ((x3.t) r34).f16954a.g("select sequence_number from target_documents group by path having COUNT(*) = 1 AND target_id = 0").O();
    L134:
        if (r134.moveToNext() == false) goto L45;
        r06.accept(Long.valueOf(r134.getLong(0)));     // Catch: Throwable -> L52
        goto L134
    L45:
        r134.close();
        r13 = ((Long) ((PriorityQueue) r77.f16916b).peek()).longValue();
    L52:
        th = move-exception;
        if (r134 == null) goto L162;
        r134.close();     // Catch: Throwable -> L57
        throw th;
    L57:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L162:
        throw th;
    L60:
        th = move-exception;
        if (r152 == null) goto L164;
        r152.close();     // Catch: Throwable -> L65
        throw th;
    L65:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L164:
        throw th;
    L17:
        r73.close();
        r10 = null;
        goto L18
    L10:
        r8.close();
        r9 = null;
        goto L11
    L92:
        C1944e r45 = (C1944e) r42;
        G r37 = (G) r32;
        z3.i r07 = (z3.i) r37.f537b;
        v3.C r18 = r45.f16898c;
        AbstractC0911k r27 = (AbstractC0911k) r37.f540e;
        r18.getClass();
        r27.getClass();
        r18.f16159f = r27;
        r18.g();
        Iterator r19 = r07.b().iterator();
    L93:
        boolean r28 = r19.hasNext();
        ArrayList r56 = r07.f17149d;
        ArrayList r64 = (ArrayList) r37.f539d;
        if (r28 == false) goto L115;
        C1969h r29 = (C1969h) r19.next();
        C0092q r78 = r45.f16900e;
        C1972k r85 = r78.z(r29);
        C1975n r210 = (C1975n) ((AbstractC1368c) r37.f541f).c(r29);
        if (r210 == null) goto L98;
        boolean r93 = true;
    L99:
        D5.b.B(r93, "docVersions should contain every doc in the write.", new Object[0]);
        if (r85.f17079c.a(r210) >= 0) goto L93;
        int r211 = r56.size();
        if (r64.size() != r211) goto L104;
        boolean r94 = true;
    L105:
        D5.b.B(r94, "Mismatch between mutations length (%d) and results length (%d)", new Object[]{Integer.valueOf(r211), Integer.valueOf(r64.size())});
        int r95 = 0;
    L106:
        if (r95 >= r211) goto L112;
        z3.h r103 = (z3.h) r56.get(r95);
        if (r103.f17143a.equals(r85.f17077a) == false) goto L110;
        r103.b(r85, (z3.j) r64.get(r95));
    L110:
        r95 = r95 + 1;
        goto L106
    L112:
        if (r85.f() == false) goto L93;
        r78.t(r85, (C1975n) r37.f538c);
        goto L93
    L104:
        r94 = false;
        goto L105
    L98:
        r93 = false;
        goto L99
    L115:
        r45.f16898c.f(r07);
        r45.f16898c.d();
        r45.f16899d.H(r07.f17146a);
        C1278f r110 = r45.f16901f;
        HashSet r212 = new HashSet();
        int r38 = 0;
    L117:
        if (r38 >= r64.size()) goto L122;
        if (((z3.j) r64.get(r38)).f17151b.isEmpty() == true) goto L121;
        r212.add(((z3.h) r56.get(r38)).f17143a);
    L121:
        r38 = r38 + 1;
        goto L117
    L122:
        r110.F(((C0092q) r110.f13045a).B(r212));
        return r45.f16901f.r(r07.b());
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r15) {
        int r02 = 0;
        switch(this.f521a) {
            case 8: goto L9;
            default: goto L4;
        };
    L4:
        v3.C r03 = (v3.C) this.f522b;
        r03.getClass();
        if (r15.isSuccessful() == false) goto L7;
        ((TaskCompletionSource) r03.f16159f).setResult(((Task) this.f523c).getResult());
        return;
    L7:
        r03.c(r15);
        return;
    L9:
        v3.C r12 = (v3.C) this.f522b;
        v3.B r22 = (v3.B) this.f523c;
        r12.getClass();
        if (r15.isSuccessful() == true) goto L12;
        r12.c(r15);
        return;
    L12:
        D5.b.B(!r22.f16152d, "A transaction object cannot be used after its update callback has been invoked.", new Object[0]);
        HashSet r32 = new HashSet(r22.f16150b.keySet());
        Iterator r42 = r22.f16151c.iterator();
    L14:
        if (r42.hasNext() == false) goto L16;
        r32.remove(((z3.h) r42.next()).f17143a);
        goto L14
    L16:
        Iterator r33 = r32.iterator();
    L18:
        if (r33.hasNext() == false) goto L20;
        C1969h r43 = (C1969h) r33.next();
        r22.f16151c.add(new z3.q(r43, r22.a(r43)));
        goto L18
    L20:
        r22.f16152d = true;
        r r34 = r22.f16149a;
        ArrayList r23 = r22.f16151c;
        r34.getClass();
        C0529i r44 = C0530j.y();
        String r52 = r34.f653a.f544c;
        r44.f();
        C0530j.v((C0530j) r44.f10708b, r52);
        Iterator r24 = r23.iterator();
    L22:
        if (r24.hasNext() == false) goto L24;
        w0 r53 = r34.f653a.j((z3.h) r24.next());
        r44.f();
        C0530j.w((C0530j) r44.f10708b, r53);
        goto L22
    L24:
        A r25 = r34.f655c;
        C.G r54 = T3.A.f6874b;
        if (r54 == null) goto L27;
    L37:
        C0530j r45 = (C0530j) r44.b();
        r25.getClass();
        TaskCompletionSource r6 = new TaskCompletionSource();
        E r7 = r25.f513d;
        ((Task) r7.f524a).continueWithTask(((C3.g) r7.f525b).f926a, new D(r02, r7, r54)).addOnCompleteListener(r25.f510a.f926a, new C0095u(r25, r6, r45, 2));
        r6.getTask().continueWith(r34.f654b.f926a, new C0091p(r34, r02)).continueWithTask(C3.p.f946b, new k3.o(13)).addOnCompleteListener(((C3.g) r12.f16155b).f926a, new D(9, r12, r15));
        return;
    L27:
        monitor-enter(T3.A.class);
        r54 = T3.A.f6874b;     // Catch: Throwable -> L31
        if (r54 != null) goto L33;
        a0 r9 = a0.f9922a;     // Catch: Throwable -> L31
        String r10 = C.G.b("google.firestore.v1.Firestore", "Commit");     // Catch: Throwable -> L31
        C0530j r55 = C0530j.x();     // Catch: Throwable -> L31
        C0930u r72 = AbstractC1235c.f12807a;     // Catch: Throwable -> L31
        r54 = new C.G(r9, r10, new C1234b(r55), new C1234b(C0531k.w()), true);     // Catch: Throwable -> L31
        T3.A.f6874b = r54;     // Catch: Throwable -> L31
    L33:
        monitor-exit(T3.A.class);     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object r32) {
        N3.e r02 = (N3.e) this.f522b;
        N3.g r12 = (N3.g) this.f523c;
        Void r33 = (Void) r32;
        monitor-enter(r02);
        r02.f4153c = Tasks.forResult(r12);     // Catch: Throwable -> L8
        monitor-exit(r02);
        return Tasks.forResult(r12);
    L8:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v26, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v31, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r14v44, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r14v48, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v7, types: [com.google.android.gms.tasks.Task] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r3v1, types: [N3.n] */
    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r14) {
        switch(this.f521a) {
            case 0: goto L101;
            case 1: goto L4;
            case 2: goto L4;
            case 3: goto L100;
            case 4: goto L97;
            default: goto L4;
        };
    L4:
        ?? r142 = (Task) this.f523c;
        ?? r32 = (N3.n) this.f522b;
        G2.a r42 = r32.f4206p;
    L17:
        Throwable th = th;
    L79:
        r32.b(r142, r8);
        r32.j(false);
        if (r32.f4197e == true) goto L85;
        if (r10 != null) goto L83;
    L84:
        boolean r143 = true;
    L86:
        if (r143 == false) goto L88;
        r42.getClass();
        r32.n(new Date(System.currentTimeMillis()));
    L88:
        if (r143 == false) goto L90;
    L95:
        r32.i();
    L96:
        throw th;
    L90:
        if (r10.intValue() == 200) goto L95;
        String r144 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", new Object[]{r10});
        if (r10.intValue() != 403) goto L94;
        r144 = N3.n.f(r32.f4198f.getErrorStream());
    L94:
        new M3.f(r10.intValue(), r144, 0);
        r32.g();
        goto L96
    L83:
        if (N3.n.d(r10.intValue()) == true) goto L84;
    L85:
        r143 = false;
    L52:
        e = e;
        r142 = 0;
        InputStream r8 = null;
    L49:
        ?? r10 = r8;
    L57:
        if (r32.f4197e == false) goto L59;
        r32.h();     // Catch: Throwable -> L17
    L60:
        r32.b(r142, r8);
        r32.j(false);
        if (r32.f4197e == true) goto L66;
        if (r10 != 0) goto L64;
    L65:
        boolean r145 = true;
    L67:
        if (r145 == false) goto L69;
        r42.getClass();
        r32.n(new Date(System.currentTimeMillis()));
    L69:
        if (r145 == false) goto L71;
    L40:
        r32.i();
    L77:
        r32.f4198f = null;
        r32.g = null;
        return Tasks.forResult(null);
    L71:
        if (r10.intValue() == 200) goto L40;
        String r146 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", new Object[]{r10});
        if (r10.intValue() != 403) goto L76;
        r146 = N3.n.f(r32.f4198f.getErrorStream());
    L76:
        new M3.f(r10.intValue(), r146, 0);
    L39:
        r32.g();
        goto L77
    L64:
        if (N3.n.d(r10.intValue()) == true) goto L65;
    L66:
        r145 = false;
        goto L67
    L59:
        Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);     // Catch: Throwable -> L17
    L50:
        th = move-exception;
        r8 = null;
        Integer r102 = null;
        th = th;
        r142 = 0;
        goto L79
    L6:
        if (r142.isSuccessful() == false) goto L55;
        HttpURLConnection r147 = (HttpURLConnection) r142.getResult();     // Catch: Throwable -> L50 IOException -> L52
        r32.f4198f = r147;     // Catch: Throwable -> L50 IOException -> L52
        r142 = r147.getInputStream();     // Catch: Throwable -> L50 IOException -> L52
        r8 = r32.f4198f.getErrorStream();     // Catch: Throwable -> L45 IOException -> L47
    L109:
        int r9 = r32.f4198f.getResponseCode();     // Catch: Throwable -> L41 IOException -> L43
        r10 = Integer.valueOf(r9);     // Catch: Throwable -> L41 IOException -> L43
        if (r9 == 200) goto L103;
    L24:
        r32.b(r142, r8);
        r32.j(false);
        if (r32.f4197e == false) goto L27;
    L29:
        boolean r148 = false;
    L30:
        if (r148 == false) goto L32;
        r42.getClass();
        r32.n(new Date(System.currentTimeMillis()));
    L32:
        if (r148 == true) goto L40;
        if (r9 == 200) goto L40;
        String r149 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", new Object[]{r10});
        if (r9 != 403) goto L38;
        r149 = N3.n.f(r32.f4198f.getErrorStream());
    L38:
        new M3.f(r9, r149, 0);
        goto L39
    L27:
        if (N3.n.d(r9) == false) goto L29;
        r148 = true;
        goto L30
    L103:
        monitor-enter(r32);     // Catch: Throwable -> L17 IOException -> L19
        r32.f4195c = 8;     // Catch: Throwable -> L21
        monitor-exit(r32);     // Catch: Throwable -> L17 IOException -> L19
        r32.f4207q.g(0, N3.p.f4212f);     // Catch: Throwable -> L17 IOException -> L19
        N3.c r11 = r32.m(r32.f4198f);     // Catch: Throwable -> L17 IOException -> L19
        r32.g = r11;     // Catch: Throwable -> L17 IOException -> L19
        r11.c();     // Catch: Throwable -> L17 IOException -> L19
    L21:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17 IOException -> L19
    L19:
        e = e;
        goto L57
    L43:
        e = e;
        r10 = 0;
    L41:
        th = move-exception;
        r102 = null;
        th = th;
    L47:
        e = e;
        r8 = null;
        r142 = r142;
    L45:
        th = move-exception;
        r102 = null;
        th = th;
        r8 = null;
        goto L79
    L55:
        throw new IOException(r142.getException());     // Catch: Throwable -> L50 IOException -> L52
    L97:
        b(r14);
        return r14;
    L101:
        E r02 = (E) this.f522b;
        r02.getClass();
        return Tasks.forResult(((c5.P) r14.getResult()).o((C.G) this.f523c, (C0815c) r02.f526c));
    L100:
        return ((N3.k) this.f522b).b(r14, 0, (HashMap) this.f523c);
    }
}
