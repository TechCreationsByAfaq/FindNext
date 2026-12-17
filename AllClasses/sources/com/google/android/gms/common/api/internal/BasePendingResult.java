package com.google.android.gms.common.api.internal;

import E0.C0195j0;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;
import com.google.android.gms.common.internal.InterfaceC0882q;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.v> extends com.google.android.gms.common.api.t {
    static final ThreadLocal zaa = null;
    public static final /* synthetic */ int zad = 0;
    private m0 resultGuardian;
    protected final HandlerC0847g zab;
    protected final WeakReference zac;
    private final Object zae;
    private final CountDownLatch zaf;
    private final ArrayList zag;
    private com.google.android.gms.common.api.w zah;
    private final AtomicReference zai;
    private com.google.android.gms.common.api.v zaj;
    private Status zak;
    private volatile boolean zal;
    private boolean zam;
    private boolean zan;
    private InterfaceC0882q zao;
    private volatile b0 zap;
    private boolean zaq;

    static {
        zaa = new C0195j0(3);
    }

    public BasePendingResult(com.google.android.gms.common.api.p r32) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        if (r32 == null) goto L5;
        Looper r02 = ((K) r32).f10202b.getLooper();
    L6:
        this.zab = new HandlerC0847g(r02);
        this.zac = new WeakReference(r32);
        return;
    L5:
        r02 = Looper.getMainLooper();
        goto L6
    }

    public static /* bridge */ /* synthetic */ com.google.android.gms.common.api.v zaj(BasePendingResult r02) {
        return r02.zaj;
    }

    public static void zal(com.google.android.gms.common.api.v r02) {
    }

    public final com.google.android.gms.common.api.v a() {
        Object r02 = this.zae;
        monitor-enter(r02);
        com.google.android.gms.common.internal.I.i("Result has already been consumed.", !this.zal);     // Catch: Throwable -> L12
        com.google.android.gms.common.internal.I.i("Result is not ready.", isReady());     // Catch: Throwable -> L12
        com.google.android.gms.common.api.v r12 = this.zaj;     // Catch: Throwable -> L12
        this.zaj = null;     // Catch: Throwable -> L12
        this.zah = null;     // Catch: Throwable -> L12
        this.zal = true;     // Catch: Throwable -> L12
        monitor-exit(r02);     // Catch: Throwable -> L12
        if (this.zai.getAndSet(null) != null) goto L11;
        com.google.android.gms.common.internal.I.g(r12);
        return r12;
    L11:
        throw new ClassCastException();
    L12:
        th = move-exception;
        throw th;
    }

    public final void addStatusListener(com.google.android.gms.common.api.s r32) {
        if (r32 == null) goto L4;
        boolean r02 = true;
    L5:
        com.google.android.gms.common.internal.I.a("Callback cannot be null.", r02);
        Object r03 = this.zae;
        monitor-enter(r03);
    L10:
        th = move-exception;
        throw th;
    L8:
        if (isReady() == false) goto L12;
        r32.a(this.zak);     // Catch: Throwable -> L10
    L13:
        monitor-exit(r03);     // Catch: Throwable -> L10
        return;
    L12:
        this.zag.add(r32);     // Catch: Throwable -> L10
        goto L13
    L4:
        r02 = false;
        goto L5
    }

    @ResultIgnorabilityUnspecified
    public final R await() {
        if (Looper.getMainLooper() == Looper.myLooper()) goto L15;
        boolean r12 = true;
        com.google.android.gms.common.internal.I.i("Result has already been consumed", !this.zal);
        if (this.zap == null) goto L8;
        r12 = false;
    L8:
        com.google.android.gms.common.internal.I.i("Cannot await if then() has been called.", r12);
        this.zaf.await();     // Catch: InterruptedException -> L11
    L12:
        com.google.android.gms.common.internal.I.i("Result is not ready.", isReady());
        return (R) a();
    L11:
        forceFailureUnlessReady(Status.f10159f);
        goto L12
    L15:
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    public final void b(com.google.android.gms.common.api.v r52) {
        this.zaj = r52;
        this.zak = r52.getStatus();
        this.zao = null;
        this.zaf.countDown();
        if (this.zam == false) goto L5;
        this.zah = null;
    L9:
        ArrayList r53 = this.zag;
        int r02 = r53.size();
        int r12 = 0;
    L10:
        if (r12 >= r02) goto L12;
        ((com.google.android.gms.common.api.s) r53.get(r12)).a(this.zak);
        r12 = r12 + 1;
        goto L10
    L12:
        this.zag.clear();
        return;
    L5:
        com.google.android.gms.common.api.w r54 = this.zah;
        if (r54 == null) goto L9;
        this.zab.removeMessages(2);
        this.zab.a(r54, a());
        goto L9
    }

    public void cancel() {
        Object r02 = this.zae;
        monitor-enter(r02);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.zam == false) goto L7;
    L17:
        monitor-exit(r02);     // Catch: Throwable -> L15
        return;
    L7:
        if (this.zal == true) goto L17;
        InterfaceC0882q r12 = this.zao;     // Catch: Throwable -> L15
        if (r12 != null) goto L22;
    L12:
        zal(this.zaj);     // Catch: Throwable -> L15
        this.zam = true;     // Catch: Throwable -> L15
        b(createFailedResult(Status.f10162n));     // Catch: Throwable -> L15
        monitor-exit(r02);     // Catch: Throwable -> L15
        return;
    L22:
        com.google.android.gms.common.internal.Y r13 = (com.google.android.gms.common.internal.Y) r12;     // Catch: RemoteException -> L21 Throwable -> L15
        r13.zzC(2, r13.zza());     // Catch: RemoteException -> L21 Throwable -> L15
        goto L12
    }

    public abstract R createFailedResult(Status r12);

    @Deprecated
    public final void forceFailureUnlessReady(Status r32) {
        Object r02 = this.zae;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (isReady() == true) goto L9;
        setResult(createFailedResult(r32));     // Catch: Throwable -> L7
        this.zan = true;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
    }

    public final boolean isCanceled() {
        Object r02 = this.zae;
        monitor-enter(r02);
        boolean r12 = this.zam;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean isReady() {
        if (this.zaf.getCount() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final void setCancelToken(InterfaceC0882q r22) {
        Object r02 = this.zae;
        monitor-enter(r02);
        this.zao = r22;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public /* bridge */ /* synthetic */ void setResult(Object r12) {
        setResult((com.google.android.gms.common.api.v) r12);
    }

    public final void setResultCallback(com.google.android.gms.common.api.w r52) {
        Object r02 = this.zae;
        monitor-enter(r02);
        if (r52 == null) goto L6;
        boolean r22 = true;
        com.google.android.gms.common.internal.I.i("Result has already been consumed.", !this.zal);     // Catch: Throwable -> L9
        if (this.zap == null) goto L15;
        r22 = false;
    L15:
        com.google.android.gms.common.internal.I.i("Cannot set callbacks if then() has been called.", r22);     // Catch: Throwable -> L9
        if (isCanceled() == false) goto L20;
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L20:
        if (isReady() == false) goto L22;
        this.zab.a(r52, a());     // Catch: Throwable -> L9
    L23:
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L22:
        this.zah = r52;     // Catch: Throwable -> L9
        goto L23
    L6:
        this.zah = null;     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final <S extends com.google.android.gms.common.api.v> com.google.android.gms.common.api.y then(com.google.android.gms.common.api.x r52) {
        com.google.android.gms.common.internal.I.i("Result has already been consumed.", !this.zal);
        Object r53 = this.zae;
        monitor-enter(r53);
        boolean r22 = false;
        if (this.zap != null) goto L7;
        boolean r12 = true;
    L8:
        com.google.android.gms.common.internal.I.i("Cannot call then() twice.", r12);     // Catch: Throwable -> L14
        if (this.zah != null) goto L11;
        r22 = true;
    L11:
        com.google.android.gms.common.internal.I.i("Cannot call then() if callbacks are set.", r22);     // Catch: Throwable -> L14
        com.google.android.gms.common.internal.I.i("Cannot call then() if result was canceled.", !this.zam);     // Catch: Throwable -> L14
        this.zaq = true;     // Catch: Throwable -> L14
        this.zap = new b0(this.zac);     // Catch: Throwable -> L14
        b0 r02 = this.zap.a();     // Catch: Throwable -> L14
        if (isReady() == false) goto L16;
        this.zab.a(this.zap, a());     // Catch: Throwable -> L14
    L17:
        monitor-exit(r53);     // Catch: Throwable -> L14
        return r02;
    L16:
        this.zah = this.zap;     // Catch: Throwable -> L14
        goto L17
    L7:
        r12 = false;
    L14:
        th = move-exception;
        throw th;
    }

    public final void zak() {
        boolean r12 = true;
        if (this.zaq == false) goto L5;
    L8:
        this.zaq = r12;
        return;
    L5:
        if (((Boolean) zaa.get()).booleanValue() == true) goto L8;
        r12 = false;
        goto L8
    }

    public final boolean zam() {
        Object r02 = this.zae;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (((com.google.android.gms.common.api.p) this.zac.get()) != null) goto L7;
    L11:
        cancel();     // Catch: Throwable -> L9
    L12:
        boolean r12 = isCanceled();     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r12;
    L7:
        if (this.zaq == true) goto L12;
        goto L12
    }

    public final void zan(c0 r22) {
        this.zai.set(r22);
    }

    public final void setResult(R r42) {
        Object r02 = this.zae;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.zan == false) goto L7;
    L13:
        zal(r42);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        return;
    L7:
        if (this.zam == true) goto L13;
        isReady();     // Catch: Throwable -> L11
        com.google.android.gms.common.internal.I.i("Results have already been set", !isReady());     // Catch: Throwable -> L11
        com.google.android.gms.common.internal.I.i("Result has already been consumed", !this.zal);     // Catch: Throwable -> L11
        b(r42);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
    }

    public final void setResultCallback(com.google.android.gms.common.api.w r52, long r6, TimeUnit r8) {
        Object r02 = this.zae;
        monitor-enter(r02);
        if (r52 == null) goto L6;
        boolean r22 = true;
        com.google.android.gms.common.internal.I.i("Result has already been consumed.", !this.zal);     // Catch: Throwable -> L9
        if (this.zap == null) goto L15;
        r22 = false;
    L15:
        com.google.android.gms.common.internal.I.i("Cannot set callbacks if then() has been called.", r22);     // Catch: Throwable -> L9
        if (isCanceled() == false) goto L20;
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L20:
        if (isReady() == false) goto L22;
        this.zab.a(r52, a());     // Catch: Throwable -> L9
    L23:
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L22:
        this.zah = r52;     // Catch: Throwable -> L9
        HandlerC0847g r53 = this.zab;     // Catch: Throwable -> L9
        r53.sendMessageDelayed(r53.obtainMessage(2, this), r8.toMillis(r6));     // Catch: Throwable -> L9
        goto L23
    L6:
        this.zah = null;     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @ResultIgnorabilityUnspecified
    public final R await(long r42, TimeUnit r6) {
        if (r42 > 0) goto L5;
    L9:
        boolean r12 = true;
        com.google.android.gms.common.internal.I.i("Result has already been consumed.", !this.zal);
        if (this.zap == null) goto L13;
        r12 = false;
    L13:
        com.google.android.gms.common.internal.I.i("Cannot await if then() has been called.", r12);
    L18:
        forceFailureUnlessReady(Status.f10159f);
    L19:
        com.google.android.gms.common.internal.I.i("Result is not ready.", isReady());
        return (R) a();
    L15:
        if (this.zaf.await(r42, r6) == true) goto L19;
        forceFailureUnlessReady(Status.f10161m);     // Catch: InterruptedException -> L18
        goto L19
    L5:
        if (Looper.getMainLooper() != Looper.myLooper()) goto L9;
        throw new IllegalStateException("await must not be called on the UI thread when time is greater than zero.");
    }
}
