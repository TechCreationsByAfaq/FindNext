package u3;

import B3.C0092q;
import C3.r;
import android.database.Cursor;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import i3.m;
import l0.C1278f;
import v3.C;
import x3.C1944e;
import x3.y;
import z3.i;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Continuation, r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15868b;

    public /* synthetic */ c(Object r12, int r22) {
        this.f15868b = r12;
        this.f15867a = r22;
    }

    @Override // C3.r
    public Object get() {
        boolean r02 = true;
        C1944e r22 = (C1944e) this.f15868b;
        C r32 = r22.f16898c;
        int r42 = this.f15867a;
        C1278f r52 = ((y) r32.f16155b).g("SELECT SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id = ?");
        r52.i(new Object[]{1000000, (String) r32.f16158e, Integer.valueOf(r42)});
        Cursor r53 = r52.O();
    L13:
        th = move-exception;
        if (r53 != null) goto L22;
    L19:
        throw th;
    L22:
        r53.close();     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        th.addSuppressed(th);
        goto L19
    L4:
        if (r53.moveToFirst() == false) goto L7;
        i r33 = r32.a(r53.getBlob(0), r42);     // Catch: Throwable -> L13
        r53.close();
    L8:
        if (r33 != null) goto L11;
        r02 = false;
    L11:
        D5.b.B(r02, "Attempt to reject nonexistent batch!", new Object[0]);
        r22.f16898c.f(r33);
        r22.f16898c.d();
        r22.f16899d.H(r42);
        C1278f r03 = r22.f16901f;
        r03.F(((C0092q) r03.f13045a).B(r33.b()));
        return r22.f16901f.r(r33.b());
    L7:
        r53.close();
        r33 = null;
        goto L8
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r52) {
        d r02 = (d) this.f15868b;
        int r12 = this.f15867a;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r12 == r02.f15871h) goto L12;
        I2.b.z(1, "FirebaseAuthCredentialsProvider", "getToken aborted due to token change", new Object[0]);     // Catch: Throwable -> L9
        Task r53 = r02.b0();     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
    L18:
        return r53;
    L12:
        if (r52.isSuccessful() == false) goto L16;
        r53 = Tasks.forResult(((m) r52.getResult()).f12591a);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        goto L18
    L16:
        r53 = Tasks.forException(r52.getException());     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        goto L18
    }
}
