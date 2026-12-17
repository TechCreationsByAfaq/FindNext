package L5;

import B3.C0086k;
import B3.C0087l;
import B3.C0089n;
import a2.C0620q1;
import android.animation.ValueAnimator;
import android.app.Application;
import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import c3.C0794f;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.net.CronetProviderInstaller;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import d5.C0986a;
import f1.AbstractC1108d;
import f1.C1107c;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import s5.C1697k;

/* loaded from: classes.dex */
public final class C0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3533a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3534b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3535c;

    public /* synthetic */ C0(int r12, Object r22, Object r32) {
        this.f3533a = r12;
        this.f3534b = r22;
        this.f3535c = r32;
    }

    public void a() {
        boolean r02 = false;
        boolean r12 = false;
    L46:
        ArrayDeque r22 = ((l3.k) this.f3535c).f13111b;     // Catch: Throwable -> L29
        monitor-enter(r22);     // Catch: Throwable -> L29
        if (r02 == false) goto L45;
    L16:
        Runnable r42 = (Runnable) ((l3.k) this.f3535c).f13111b.poll();     // Catch: Throwable -> L13
        this.f3534b = r42;     // Catch: Throwable -> L13
        if (r42 == null) goto L18;
        monitor-exit(r22);     // Catch: Throwable -> L13
        r12 = r12 | Thread.interrupted();
        ((Runnable) this.f3534b).run();     // Catch: Throwable -> L31 RuntimeException -> L33
    L27:
        this.f3534b = null;     // Catch: Throwable -> L29
    L31:
        th = move-exception;
        this.f3534b = null;     // Catch: Throwable -> L29
        throw th;     // Catch: Throwable -> L29
    L33:
        e = move-exception;
        l3.k.f13109f.log(Level.SEVERE, "Exception while executing runnable " + ((Runnable) this.f3534b), e);     // Catch: Throwable -> L31
        goto L27
    L18:
        ((l3.k) this.f3535c).f13112c = 1;     // Catch: Throwable -> L13
        monitor-exit(r22);     // Catch: Throwable -> L13
        if (r12 == false) goto L52;
        Thread.currentThread().interrupt();
        return;
    L52:
        return;
    L45:
        l3.k r03 = (l3.k) this.f3535c;     // Catch: Throwable -> L13
        if (r03.f13112c == 4) goto L9;
        r03.f13113d++;
        r03.f13112c = 4;     // Catch: Throwable -> L13
        r02 = true;
        goto L16
    L9:
        monitor-exit(r22);     // Catch: Throwable -> L13
        if (r12 == false) goto L51;
        Thread.currentThread().interrupt();
        return;
    L51:
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        if (r12 == false) goto L42;
        Thread.currentThread().interrupt();
    L42:
        throw th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r12 = 0;
        switch(this.f3533a) {
            case 0: goto L96;
            case 1: goto L103;
            case 2: goto L77;
            case 3: goto L68;
            case 4: goto L60;
            case 5: goto L58;
            case 6: goto L56;
            case 7: goto L54;
            case 8: goto L52;
            case 9: goto L112;
            case 10: goto L29;
            case 11: goto L27;
            case 12: goto L23;
            case 13: goto L105;
            case 14: goto L8;
            case 15: goto L6;
            default: goto L4;
        };
    L4:
        r1.b0.g((View) this.f3534b);
        ((ValueAnimator) this.f3535c).start();
        return;
    L6:
        ((C0620q1) this.f3534b).accept(this.f3535c);
        return;
    L8:
        C0089n r02 = (C0089n) ((C2.f) this.f3534b).f898b;
        if (r02 == null) goto L127;
        r02.j((Typeface) this.f3535c);
        return;
    L127:
        return;
    L23:
        FirebaseAuth r03 = FirebaseAuth.getInstance(C0794f.d((String) this.f3534b));
        if (r03.f10657f == null) goto L128;
        Task r04 = r03.b(true);
        j3.h.f12752f.e("Token refreshing started", new Object[0]);
        r04.addOnFailureListener(new C2.f(this, 17));
        return;
    L128:
        return;
    L27:
        int r05 = JobInfoSchedulerService.f10070a;
        ((JobInfoSchedulerService) this.f3534b).jobFinished((JobParameters) this.f3535c, false);
        return;
    L29:
        a2.X r06 = (a2.X) this.f3534b;
        FirebaseAuth r22 = (FirebaseAuth) this.f3535c;
        kotlin.jvm.internal.l.g(r22, "it");
        r06.f8098a.setValue(r22.f10657f);
        return;
    L52:
        ((Application) this.f3534b).unregisterActivityLifecycleCallbacks((C1107c) this.f3535c);
        return;
    L54:
        ((C1107c) this.f3534b).f11893a = this.f3535c;
        return;
    L56:
        ((C0986a) this.f3535c).f11128e.unregisterReceiver((C0087l) this.f3534b);
        return;
    L58:
        ((C0986a) this.f3535c).f11129f.unregisterNetworkCallback((C0086k) this.f3534b);
        return;
    L60:
        Callable r07 = (Callable) this.f3534b;
        TaskCompletionSource r13 = (TaskCompletionSource) this.f3535c;
        r13.setResult(r07.call());
        return;
    L65:
        e = move-exception;
        r13.setException(e);
        return;
    L63:
        e = move-exception;
        r13.setException(new U3.a(e));
        return;
    L68:
        ReferenceQueue r08 = (ReferenceQueue) this.f3534b;
    L70:
        if (((Set) this.f3535c).isEmpty() == true) goto L76;
        Y3.m r14 = (Y3.m) r08.remove();     // Catch: InterruptedException -> L98
        if (r14.f7513a.remove(r14) == false) goto L70;
        r14.clear();     // Catch: InterruptedException -> L98
        r14.f7514b.getClass();     // Catch: InterruptedException -> L98
        goto L70
    L76:
        return;
    L77:
        Context r09 = (Context) this.f3534b;
        TaskCompletionSource r15 = (TaskCompletionSource) this.f3535c;
        CronetProviderInstaller.zzc(r09);     // Catch: Exception -> L80
        r15.setResult(null);     // Catch: Exception -> L80
        return;
    L80:
        e = move-exception;
        r15.setException(e);
        return;
    L96:
        ((C0309n) this.f3535c).C((C0290d0) this.f3534b);
        return;
    L103:
        ((Runnable) this.f3534b).run();     // Catch: Throwable -> L85
    L87:
        Q5.g r010 = (Q5.g) this.f3535c;
        Runnable r32 = r010.e();
        if (r32 == null) goto L136;
        this.f3534b = r32;
        r12 = r12 + 1;
        if (r12 < 16) goto L103;
        if (Q5.a.j(r010.f5973b, r010) == false) goto L103;
        Q5.a.i(r010.f5973b, r010, this);
        return;
    L136:
        return;
    L85:
        th = move-exception;
        F.q(th, C1697k.f15469a);
        goto L87
    L105:
        a();     // Catch: Error -> L14
        return;
    L14:
        e = move-exception;
        monitor-enter(((l3.k) this.f3535c).f13111b);
        ((l3.k) this.f3535c).f13112c = 1;     // Catch: Throwable -> L20
        throw e;
    L20:
        th = move-exception;
        throw th;
    L112:
        Method r33 = AbstractC1108d.f11902d;     // Catch: Throwable -> L36 RuntimeException -> L38
        Object r42 = this.f3535c;
        Object r52 = this.f3534b;
        if (r33 != null) goto L35;
        AbstractC1108d.f11903e.invoke(r52, new Object[]{r42, Boolean.FALSE});     // Catch: Throwable -> L36 RuntimeException -> L38
    L111:
        return;
    L35:
        r33.invoke(r52, new Object[]{r42, Boolean.FALSE, "AppCompat recreation"});     // Catch: Throwable -> L36 RuntimeException -> L38
    L38:
        e = move-exception;
        if (e.getClass() == RuntimeException.class) goto L46;
        return;
    L46:
        if (e.getMessage() != null) goto L48;
        return;
    L48:
        if (e.getMessage().startsWith("Unable to stop") == false) goto L132;
        throw e;
    L132:
        return;
    L36:
        th = move-exception;
        Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
    }

    public String toString() {
        switch(this.f3533a) {
            case 13: goto L6;
            default: goto L5;
        };
    L6:
        Runnable r02 = (Runnable) this.f3534b;
        if (r02 != null) goto L24;
        StringBuilder r03 = new StringBuilder("SequentialExecutorWorker{state=");
        int r22 = ((l3.k) this.f3535c).f13112c;
        if (r22 != 1) goto L12;
        String r23 = "IDLE";
    L22:
        r03.append(r23);
        r03.append("}");
        return r03.toString();
    L12:
        if (r22 != 2) goto L14;
        r23 = "QUEUING";
        goto L22
    L14:
        if (r22 != 3) goto L16;
        r23 = "QUEUED";
        goto L22
    L16:
        if (r22 == 4) goto L18;
        r23 = "null";
        goto L22
    L18:
        r23 = "RUNNING";
        goto L22
    L24:
        return "SequentialExecutorWorker{running=" + r02 + "}";
    L5:
        return super.toString();
    }

    public /* synthetic */ C0(int r12, Object r22, Object r32, boolean r42) {
        this.f3533a = r12;
        this.f3535c = r22;
        this.f3534b = r32;
    }

    public C0(j3.h r22, String r32) {
        this.f3533a = 12;
        Objects.requireNonNull(r22);
        this.f3535c = r22;
        com.google.android.gms.common.internal.I.e(r32);
        this.f3534b = r32;
    }

    public C0(l3.k r22) {
        this.f3533a = 13;
        this.f3535c = r22;
    }

    public C0(View r12, r1.f0 r22, c5.p0 r32, ValueAnimator r42) {
        this.f3533a = 16;
        this.f3534b = r12;
        this.f3535c = r42;
    }
}
