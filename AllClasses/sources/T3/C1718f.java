package t3;

import a2.W;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.concurrent.Executor;
import l0.C1278f;
import v3.C1826b;
import y3.C1969h;
import y3.C1974m;

/* renamed from: t3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1718f {

    /* renamed from: a, reason: collision with root package name */
    public final C1969h f15547a;

    /* renamed from: b, reason: collision with root package name */
    public final FirebaseFirestore f15548b;

    public C1718f(C1969h r12, FirebaseFirestore r22) {
        this.f15547a = r12;
        this.f15548b = r22;
    }

    public final C1717e a(InterfaceC1720h r42) {
        Executor r02 = C3.p.f945a;
        T3.A.p(r02, "Provided executor must not be null.");
        v3.g r12 = new v3.g();
        r12.f16192a = false;
        r12.f16193b = false;
        r12.f16194c = false;
        return b(r02, r12, r42);
    }

    public final C1717e b(Executor r42, v3.g r52, InterfaceC1720h r6) {
        C1826b r62 = new C1826b(r42, new W(2, this, r6));
        v3.u r43 = v3.u.a(this.f15547a.f17072a);
        C1278f r02 = this.f15548b.f10688i;
        monitor-enter(r02);
        r02.m();     // Catch: Throwable -> L7
        v3.o r12 = (v3.o) r02.f13046b;     // Catch: Throwable -> L7
        C1717e r53 = new C1717e(r62, r12, r12.b(r43, r52, r62), 0);     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r53;
    L7:
        th = move-exception;
        throw th;
    }

    public final C1714b c(String r32) {
        C1969h r12 = this.f15547a;
        C1974m r33 = C1974m.k(r32);
        return new C1714b((C1974m) r12.f17072a.b(r33), this.f15548b);
    }

    public final Task d() {
        TaskCompletionSource r02 = new TaskCompletionSource();
        TaskCompletionSource r12 = new TaskCompletionSource();
        v3.g r22 = new v3.g();
        r22.f16192a = true;
        r22.f16193b = true;
        r22.f16194c = true;
        r12.setResult(b(C3.p.f946b, r22, new C1716d(r02, r12, 0)));
        return r02.getTask();
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1718f) == true) goto L8;
        return false;
    L8:
        C1718f r53 = (C1718f) r52;
        C1969h r12 = r53.f15547a;
        if (this.f15547a.equals(r12) == false) goto L14;
        if (this.f15548b.equals(r53.f15548b) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f15547a.f17072a.hashCode() * 31;
        return this.f15548b.hashCode() + r02;
    }
}
