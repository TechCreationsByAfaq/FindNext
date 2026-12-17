package u3;

import B3.C0091p;
import c3.C0790b;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import i3.l;
import j3.InterfaceC1230a;
import k3.p;
import v3.m;

/* loaded from: classes.dex */
public final class d extends v0.c {

    /* renamed from: e, reason: collision with root package name */
    public final b f15869e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC1230a f15870f;
    public m g;

    /* renamed from: h, reason: collision with root package name */
    public int f15871h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15872i;

    public d(p r32) {
        this.f15869e = new b(this);
        r32.a(new C0091p(this, 23));
    }

    public final synchronized Task b0() {
        monitor-enter(this);
        InterfaceC1230a r02 = this.f15870f;     // Catch: Throwable -> L8
        if (r02 != null) goto L10;
        Task r03 = Tasks.forException(new C0790b("auth is not available"));     // Catch: Throwable -> L8
        monitor-exit(this);
        return r03;
    L10:
        FirebaseAuth r04 = (FirebaseAuth) r02;     // Catch: Throwable -> L8
        Task r05 = r04.b(this.f15872i);     // Catch: Throwable -> L8
        this.f15872i = false;     // Catch: Throwable -> L8
        int r12 = this.f15871h;     // Catch: Throwable -> L8
        Task r06 = r05.continueWithTask(C3.p.f946b, new c(this, r12));     // Catch: Throwable -> L8
        monitor-exit(this);
        return r06;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized e c0() {
        monitor-enter(this);
        InterfaceC1230a r02 = this.f15870f;     // Catch: Throwable -> L12
        String r12 = null;
        if (r02 == null) goto L10;
        l r03 = ((FirebaseAuth) r02).f10657f;     // Catch: Throwable -> L12
        if (r03 == null) goto L10;
        r12 = ((j3.e) r03).f12733b.f12724a;     // Catch: Throwable -> L12
    L10:
        if (r12 == null) goto L14;
        e r04 = new e(r12);     // Catch: Throwable -> L12
    L15:
        monitor-exit(this);
        return r04;
    L14:
        r04 = e.f15873b;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void d0() {
        monitor-enter(this);
        this.f15872i = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void e0() {
        monitor-enter(this);
        this.f15871h++;
        m r02 = this.g;     // Catch: Throwable -> L7
        if (r02 == null) goto L9;
        r02.a(c0());     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void f0(m r22) {
        monitor-enter(this);
        this.g = r22;     // Catch: Throwable -> L6
        r22.a(c0());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
