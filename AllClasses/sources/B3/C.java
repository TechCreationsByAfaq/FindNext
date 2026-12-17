package B3;

import com.google.android.gms.tasks.Tasks;
import d5.C0986a;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f518a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f519b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0986a f520c;

    public /* synthetic */ C(E r12, C0986a r22, int r32) {
        this.f518a = r32;
        this.f519b = r12;
        this.f520c = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f518a) {
            case 0: goto L15;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        E r02 = this.f519b;
        r02.getClass();
        this.f520c.x();
        r02.f524a = Tasks.call(C3.p.f947c, new B(r02, 0));
        return;
    L6:
        C0986a r03 = this.f520c;
        this.f519b.k(r03);
        return;
    L8:
        E r04 = this.f519b;
        r04.getClass();
        C r12 = new C(r04, this.f520c, 3);
        ((C3.g) r04.f525b).b(r12);
        return;
    L10:
        E r05 = this.f519b;
        r05.getClass();
        I2.b.z(1, "GrpcCallProvider", "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
        if (((B.O) r05.f527d) == null) goto L13;
        I2.b.z(1, "GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
        ((B.O) r05.f527d).k();
        r05.f527d = null;
    L13:
        C r13 = new C(r05, this.f520c, 4);
        ((C3.g) r05.f525b).b(r13);
        return;
    L15:
        C0986a r06 = this.f520c;
        this.f519b.k(r06);
    }
}
