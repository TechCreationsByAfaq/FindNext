package N3;

import B3.C0095u;
import B3.RunnableC0079d;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileOutputStream;
import java.util.concurrent.Callable;
import v3.C;
import v3.z;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4146a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4147b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4148c;

    public /* synthetic */ d(int r12, Object r22, Object r32) {
        this.f4146a = r12;
        this.f4147b = r22;
        this.f4148c = r32;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch(this.f4146a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        v3.o r02 = (v3.o) this.f4147b;
        z r12 = r02.f16228e;
        r12.getClass();
        C r22 = new C();
        TaskCompletionSource r32 = new TaskCompletionSource();
        r22.f16159f = r32;
        C3.g r52 = r02.f16227d;
        r22.f16155b = r52;
        r22.f16156c = r12.f16265b;
        r22.f16157d = (C0095u) this.f4148c;
        r22.f16154a = 5;
        C3.q r03 = new C3.q(r52, C3.f.f922m, 1000, 60000);
        r22.f16158e = r03;
        r22.f16154a--;
        r03.a(new RunnableC0079d(r22, 28));
        return r32.getTask();
    L6:
        e r04 = (e) this.f4147b;
        g r13 = (g) this.f4148c;
        q r05 = r04.f4152b;
        monitor-enter(r05);
        FileOutputStream r23 = r05.f4218a.openFileOutput(r05.f4219b, 0);     // Catch: Throwable -> L14
        r23.write(r13.f4161a.toString().getBytes("UTF-8"));     // Catch: Throwable -> L16
        r23.close();     // Catch: Throwable -> L14
        monitor-exit(r05);
        return null;
    L16:
        th = move-exception;
        r23.close();     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }
}
