package k3;

import B3.G;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.firestore.FirestoreRegistrar;
import java.util.concurrent.ScheduledExecutorService;
import m0.InterfaceC1342i;
import u.InterfaceC1772z;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements E3.a, d, InterfaceC1342i, InterfaceC1772z, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12951a;

    public /* synthetic */ o(int r12) {
        this.f12951a = r12;
    }

    @Override // E3.a
    public void a(E3.b r12) {
    }

    @Override // u.InterfaceC1772z
    public float b(float r12) {
        return r12;
    }

    @Override // m0.InterfaceC1342i
    public double c(double r52) {
        switch(this.f12951a) {
            case 5: goto L16;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return r52;
    L6:
        if (r52 >= 0.0d) goto L8;
        double r02 = -r52;
    L10:
        if (r02 < 0.04045d) goto L12;
        double r03 = Math.pow((0.9478672985781991d * r02) + 0.05213270142180095d, 2.4d);
    L14:
        return Math.copySign(r03, r52);
    L12:
        r03 = r02 * 0.07739938080495357d;
        goto L14
    L8:
        r02 = r52;
        goto L10
    L16:
        if (r52 >= 0.0d) goto L18;
        double r04 = -r52;
    L20:
        if (r04 < 0.0031308049535603718d) goto L23;
        r04 = Math.pow(r04, 0.4166666666666667d) - 0.05213270142180095d;
        double r22 = 0.9478672985781991d;
    L25:
        return Math.copySign(r04 / r22, r52);
    L23:
        r22 = 0.07739938080495357d;
        goto L25
    L18:
        r04 = r52;
        goto L20
    }

    @Override // k3.d
    public Object e(G r22) {
        switch(this.f12951a) {
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L6;
            default: goto L5;
        };
    L6:
        m r23 = ExecutorsRegistrar.f10677a;
        return l3.l.f13115a;
    L5:
        return FirestoreRegistrar.a(r22);
    L9:
        return (ScheduledExecutorService) ExecutorsRegistrar.f10678b.get();
    L11:
        return (ScheduledExecutorService) ExecutorsRegistrar.f10679c.get();
    L13:
        return (ScheduledExecutorService) ExecutorsRegistrar.f10677a.get();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r22) {
        if (r22.isSuccessful() == false) goto L6;
        return Tasks.forResult(null);
    L6:
        return Tasks.forException(r22.getException());
    }
}
