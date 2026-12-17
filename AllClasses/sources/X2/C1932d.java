package x2;

import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.A;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.p;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p.C1516a;
import u.AbstractC1756i;

/* renamed from: x2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1932d {

    /* renamed from: a, reason: collision with root package name */
    public R1.a f16836a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16837b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16838c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16839d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16840e;

    /* renamed from: f, reason: collision with root package name */
    public final ThreadPoolExecutor f16841f;
    public volatile S1.a g;

    /* renamed from: h, reason: collision with root package name */
    public volatile S1.a f16842h;

    /* renamed from: i, reason: collision with root package name */
    public final Semaphore f16843i;
    public final Set j;

    public C1932d(SignInHubActivity r42, Set r52) {
        ThreadPoolExecutor r02 = S1.a.f6713m;
        this.f16837b = false;
        this.f16838c = false;
        this.f16839d = true;
        this.f16840e = false;
        r42.getApplicationContext();
        this.f16841f = r02;
        this.f16843i = new Semaphore(0);
        this.j = r52;
    }

    public final void a() {
        if (this.g != null) goto L5;
        return;
    L5:
        if (this.f16837b == true) goto L8;
        this.f16840e = true;
    L8:
        if (this.f16842h == null) goto L10;
        this.g.getClass();
        this.g = null;
        return;
    L10:
        this.g.getClass();
        S1.a r02 = this.g;
        r02.f6719d.set(true);
        if (r02.f6717b.cancel(false) == false) goto L13;
        this.f16842h = this.g;
    L13:
        this.g = null;
    }

    public final void b(S1.a r42, Object r52) {
        if (this.g == r42) goto L8;
        if (this.f16842h != r42) goto L29;
        SystemClock.uptimeMillis();
        this.f16842h = null;
        c();
        return;
    L29:
        return;
    L8:
        if (this.f16838c == true) goto L36;
        SystemClock.uptimeMillis();
        this.g = null;
        R1.a r43 = this.f16836a;
        if (r43 != null) goto L13;
        return;
    L13:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L15;
        r43.h(r52);
        return;
    L15:
        Object r02 = r43.f9309a;
        monitor-enter(r02);
    L26:
        th = move-exception;
        throw th;
    L18:
        if (r43.f9314f != A.f9308k) goto L20;
        boolean r12 = true;
    L21:
        r43.f9314f = r52;     // Catch: Throwable -> L26
        monitor-exit(r02);     // Catch: Throwable -> L26
        if (r12 == false) goto L37;
        C1516a.a0().b0(r43.j);
        return;
    L37:
        return;
    L20:
        r12 = false;
        goto L21
    }

    public final void c() {
        if (this.f16842h == null) goto L5;
        return;
    L5:
        if (this.g == null) goto L20;
        this.g.getClass();
        S1.a r02 = this.g;
        ThreadPoolExecutor r12 = this.f16841f;
        if (r02.f6718c == 1) goto L17;
        int r03 = AbstractC1756i.e(r02.f6718c);
        if (r03 == 1) goto L16;
        if (r03 == 2) goto L14;
        throw new IllegalStateException("We should never reach this state");
    L14:
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    L16:
        throw new IllegalStateException("Cannot execute task: the task is already running.");
    L17:
        r02.f6718c = 2;
        r02.f6716a.getClass();
        r12.execute(r02.f6717b);
        return;
    }

    public final void d() {
        Iterator r02 = this.j.iterator();
        if (r02.hasNext() == false) goto L11;
        ((p) r02.next()).getClass();
        throw new UnsupportedOperationException();
    L11:
        this.f16843i.tryAcquire(0, 5, TimeUnit.SECONDS);     // Catch: InterruptedException -> L6
        return;
    L6:
        e = move-exception;
        Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
        Thread.currentThread().interrupt();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder(64);
        K2.h.m(this, r02);
        r02.append(" id=");
        r02.append(0);
        r02.append("}");
        return r02.toString();
    }
}
