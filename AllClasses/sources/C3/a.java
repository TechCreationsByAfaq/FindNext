package C3;

import B3.C0091p;
import C.y;
import T3.A;
import android.content.Context;
import c3.C0803o;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.mapbox.common.LifecycleMonitorAndroid;
import com.mapbox.common.LifecycleMonitoringState;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import t3.C1727o;
import v3.C1824A;
import v3.C1826b;
import v3.z;
import x3.C1942c;
import x3.C1944e;
import x3.F;
import x3.H;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f903a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f904b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f905c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f906d;

    public /* synthetic */ a(Object r12, Object r22, Object r32, int r42) {
        this.f903a = r42;
        this.f904b = r12;
        this.f905c = r22;
        this.f906d = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f903a) {
            case 0: goto L45;
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L21;
            case 4: goto L12;
            default: goto L4;
        };
    L4:
        C1944e r02 = (C1944e) this.f904b;
        K2.k r12 = r02.f16905l;
        int r42 = r12.f3472a;
        r12.f3472a = r42 + 2;
        x3.j r13 = (x3.j) this.f905c;
        r13.f16915a = r42;
        H r8 = new H((C1824A) this.f906d, r42, r02.f16896a.f().a(), x3.n.f16924a);
        r13.f16916b = r8;
        F r03 = r02.f16903i;
        r03.d(r8);
        int r14 = r03.f16870c;
        int r22 = r8.f16875b;
        if (r22 <= r14) goto L7;
        r03.f16870c = r22;
    L7:
        long r15 = r03.f16871d;
        long r32 = r8.f16876c;
        if (r32 <= r15) goto L10;
        r03.f16871d = r32;
    L10:
        r03.f16873f++;
        r03.f();
        return;
    L12:
        z r04 = ((v3.o) this.f904b).f16228e;
        r04.a("writeMutations");
        C1944e r16 = r04.f16264a;
        C0803o r23 = new C0803o(new Date());
        HashSet r33 = new HashSet();
        ArrayList r43 = (ArrayList) this.f905c;
        Iterator r52 = r43.iterator();
    L14:
        if (r52.hasNext() == false) goto L16;
        r33.add(((z3.h) r52.next()).f17143a);
        goto L14
    L16:
        C1942c r17 = (C1942c) r16.f16896a.h("Locally write mutations", new v3.m(r16, r33, r43, r23));
        int r24 = r17.f16891a;
        HashMap r34 = r04.f16271i;
        Map r44 = (Map) r34.get(r04.f16273l);
        if (r44 != null) goto L19;
        r44 = new HashMap();
        r34.put(r04.f16273l, r44);
    L19:
        r44.put(Integer.valueOf(r24), (TaskCompletionSource) this.f906d);
        r04.b(r17.f16892b, null);
        r04.f16265b.c();
        return;
    L21:
        C1826b r05 = (C1826b) this.f904b;
        Object r18 = this.f905c;
        C1727o r25 = (C1727o) this.f906d;
        if (r05.f16179c == true) goto L61;
        r05.f16178b.a(r18, r25);
        return;
    L61:
        return;
    L25:
        LifecycleMonitorAndroid.c((Map.Entry) this.f904b, (LifecycleMonitoringState) this.f905c, (String) this.f906d);
        return;
    L27:
        y r06 = (y) this.f904b;
        A r19 = (A) this.f905c;
        ThreadPoolExecutor r26 = (ThreadPoolExecutor) this.f906d;
        r06.getClass();
        I1.s r07 = K2.h.r((Context) r06.f877b);     // Catch: Throwable -> L36
        if (r07 == null) goto L42;
        I1.r r35 = (I1.r) r07.f2975a;     // Catch: Throwable -> L36
        Object r45 = r35.f2969d;     // Catch: Throwable -> L36
        monitor-enter(r45);     // Catch: Throwable -> L36
        r35.f2971f = r26;     // Catch: Throwable -> L38
        monitor-exit(r45);     // Catch: Throwable -> L38
        r07.f2975a.a(new I1.l(r19, r26));     // Catch: Throwable -> L36
        return;
    L38:
        th = move-exception;
        throw th;     // Catch: Throwable -> L36
    L42:
        throw new RuntimeException("EmojiCompat font provider not available on this device.");     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        r19.E(th);
        r26.shutdown();
        return;
    L45:
        N3.d r08 = (N3.d) this.f904b;
        Executor r110 = (Executor) this.f905c;
        TaskCompletionSource r27 = (TaskCompletionSource) this.f906d;
        ((Task) r08.call()).continueWith(r110, new C0091p(r27, 2));     // Catch: Throwable -> L48 Exception -> L50
    L64:
        return;
    L50:
        e = move-exception;
        r27.setException(e);
        return;
    L48:
        th = move-exception;
        r27.setException(new IllegalStateException("Unhandled throwable in callTask.", th));
    }
}
