package v3;

import B.C0032a;
import B3.C0094t;
import B3.C0096v;
import B3.H;
import B3.L;
import O5.K;
import S.N;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabaseLockedException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.C1278f;
import u.q0;
import u3.C1778a;
import x3.C1941b;
import x3.C1944e;
import x3.G;
import x3.RunnableC1943d;
import x3.RunnableC1947h;
import y3.C1967f;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final H f16224a;

    /* renamed from: b, reason: collision with root package name */
    public final u3.d f16225b;

    /* renamed from: c, reason: collision with root package name */
    public final C1778a f16226c;

    /* renamed from: d, reason: collision with root package name */
    public final C3.g f16227d;

    /* renamed from: e, reason: collision with root package name */
    public z f16228e;

    /* renamed from: f, reason: collision with root package name */
    public K f16229f;
    public G g;

    public o(final Context r14, H r15, u3.d r16, C1778a r17, C3.g r18, final C0094t r19, final x r20) {
        this.f16224a = r15;
        this.f16225b = r16;
        this.f16226c = r17;
        this.f16227d = r18;
        H.n(r15.f543b).c();
        SimpleDateFormat r02 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        GregorianCalendar r12 = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        r12.setGregorianChange(new Date(Long.MIN_VALUE));
        r02.setCalendar(r12);
        final TaskCompletionSource r10 = new TaskCompletionSource();
        AtomicBoolean r11 = new AtomicBoolean(false);
        r18.b(new l(this, r10, r14, r20, r19));
        r16.f0(new m(this, r11, r10, r18));
        monitor-enter(r17);
        monitor-exit(r17);
    }

    public final void a(Context r26, u3.e r27, x r28, C0094t r29) {
        int r9 = 0;
        I2.b.z(1, "FirestoreClient", "Initializing. user=%s", new Object[]{r27.f15874a});
        H r7 = this.f16224a;
        u3.d r6 = this.f16225b;
        C1778a r52 = this.f16226c;
        C3.g r42 = this.f16227d;
        C1278f r8 = new C1278f(r26, r42, r7, r27, r6, r52, r29);
        B3.G r22 = r28.f16255b;
        C1967f r43 = r7.f543b;
        r22.f538c = new H(r43);
        C0096v r32 = new C0096v(r6, r52);
        B3.E r72 = new B3.E();
        r72.f525b = r42;
        r72.f528e = r26;
        r72.f529f = r32;
        r72.f524a = Tasks.call(C3.p.f947c, new B3.B(r72, r9));
        r22.f537b = r72;
        B3.E r73 = (B3.E) r22.f537b;
        D5.b.C(r73, "grpcCallProvider not initialized yet", new Object[0]);
        r22.f539d = new B3.A(r42, r6, r52, r43, r29, r73);
        H r53 = (H) r22.f538c;
        D5.b.C(r53, "remoteSerializer not initialized yet", new Object[0]);
        B3.A r62 = (B3.A) r22.f539d;
        D5.b.C(r62, "firestoreChannel not initialized yet", new Object[0]);
        r22.f540e = new B3.r(r42, r53, r62);
        r22.f541f = new I.v(r26);
        H r33 = (H) r28.f16255b.f538c;
        D5.b.C(r33, "remoteSerializer not initialized yet", new Object[0]);
        C2.f r02 = new C2.f(r33, 28);
        r28.f16254a.getClass();
        W3.a r20 = new W3.a();
        H r63 = (H) r8.f13047c;
        x3.y r34 = new x3.y((Context) r8.f13045a, r63.f544c, r63.f543b, r02, r20);
        r28.f16256c = r34;
        D5.b.B(!r34.f16974h, "SQLitePersistence double-started!", new Object[0]);
        r34.f16974h = true;
        r34.g = r34.f16968a.getWritableDatabase();     // Catch: SQLiteDatabaseLockedException -> L27
        x3.F r03 = r34.f16970c;
        C1278f r64 = r03.f16868a.g("SELECT highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos, target_count FROM target_globals LIMIT 1");
        x3.q r74 = new x3.q(r03, 2);
        Cursor r65 = r64.O();
    L9:
        th = move-exception;
        if (r65 == null) goto L37;
        r65.close();     // Catch: Throwable -> L24
        throw th;
    L24:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L37:
        throw th;
    L6:
        if (r65.moveToFirst() == false) goto L11;
        r74.accept(r65);     // Catch: Throwable -> L9
        r65.close();
        boolean r66 = true;
        boolean r92 = true;
    L12:
        if (r92 != r66) goto L14;
        boolean r93 = true;
    L15:
        D5.b.B(r93, "Missing target_globals entry", new Object[0]);
        long r67 = r03.f16871d;
        x3.t r04 = r34.f16972e;
        r04.getClass();
        C0032a r35 = new C0032a();
        r35.f325a = r67;
        r04.f16955b = r35;
        x3.y r36 = r28.f16256c;
        D5.b.C(r36, "persistence not initialized yet", new Object[0]);
        r28.f16257d = new C1944e(r36, new K.K(8), r27);
        x2.i r37 = new x2.i(r28, 28);
        C1944e r19 = r28.a();
        B3.r r68 = (B3.r) r22.f540e;
        D5.b.C(r68, "datastore not initialized yet", new Object[0]);
        I.v r23 = (I.v) r22.f541f;
        D5.b.C(r23, "connectivityMonitor not initialized yet", new Object[0]);
        r28.f16259f = new L(r43, r37, r19, r68, r42, r23);
        C1944e r24 = r28.a();
        L r38 = r28.f16259f;
        D5.b.C(r38, "remoteStore not initialized yet", new Object[0]);
        r28.f16258e = new z(r24, r38, r27);
        r28.g = new K(r28.b());
        C1944e r05 = r28.f16257d;
        x3.y r25 = r05.f16896a;
        r25.getClass();
        q0 r39 = new q0(r25);
        ((x3.y) r39.f15815a).i("build overlays", new RunnableC1947h(r39, 1));
        RunnableC1943d r210 = new RunnableC1943d(r05, r9);
        x3.y r44 = r05.f16896a;
        r44.i("Start IndexManager", r210);
        r44.i("Start MutationQueue", new RunnableC1943d(r05, 1));
        r28.f16259f.a();
        x3.y r06 = r28.f16256c;
        D5.b.C(r06, "persistence not initialized yet", new Object[0]);
        x3.k r07 = r06.f16972e.f16957d;
        C1944e r211 = r28.a();
        r07.getClass();
        r28.f16261i = new N(r07, (C3.g) r8.f13046b, r211);
        x3.y r212 = r28.f16256c;
        D5.b.C(r212, "persistence not initialized yet", new Object[0]);
        r28.f16260h = new C1941b(r212, (C3.g) r8.f13046b, r28.a());
        D5.b.C(r28.f16256c, "persistence not initialized yet", new Object[0]);
        this.g = r28.f16261i;
        r28.a();
        D5.b.C(r28.f16259f, "remoteStore not initialized yet", new Object[0]);
        this.f16228e = r28.b();
        K r08 = r28.g;
        D5.b.C(r08, "eventManager not initialized yet", new Object[0]);
        this.f16229f = r08;
        C1941b r09 = r28.f16260h;
        G r213 = this.g;
        if (r213 == null) goto L18;
        r213.start();
    L18:
        if (r09 == null) goto L36;
        r09.f16886a.start();
        return;
    L36:
        return;
    L14:
        r93 = false;
        goto L15
    L11:
        r65.close();
        r92 = false;
        r66 = true;
    L27:
        e = move-exception;
        throw new RuntimeException("Failed to gain exclusive lock to the Cloud Firestore client's offline persistence. This generally means you are using Cloud Firestore from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing Cloud Firestore in your Application class. If you are intentionally using Cloud Firestore from multiple processes, you can only enable offline persistence (that is, call setPersistenceEnabled(true)) in one of them.", e);
    }

    public final v b(u r22, g r32, C1826b r42) {
        c();
        v r02 = new v(r22, r32, r42);
        n r23 = new n(this, r02, 1);
        this.f16227d.b(r23);
        return r02;
    }

    public final void c() {
        C3.e r02 = this.f16227d.f926a;
        monitor-enter(r02);
        monitor-exit(r02);
    }
}
