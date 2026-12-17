package V2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* renamed from: V2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0547b extends A {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ IBinder f7100l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ServiceConnectionC0549d f7101m;

    public C0547b(ServiceConnectionC0549d r12, IBinder r22) {
        this.f7101m = r12;
        this.f7100l = r22;
    }

    @Override // V2.A
    public final void b() {
        e r02 = this.f7101m.f7104a;
        r02.f7117n = (IInterface) r02.f7113i.a(this.f7100l);
        z r42 = r02.f7107b;
        r42.b("linkToDeath", new Object[0]);
        r02.f7117n.asBinder().linkToDeath(r02.f7114k, 0);     // Catch: RemoteException -> L5
    L7:
        r02.g = false;
        Iterator r12 = r02.f7109d.iterator();
    L9:
        if (r12.hasNext() == false) goto L11;
        ((Runnable) r12.next()).run();
        goto L9
    L11:
        r02.f7109d.clear();
        return;
    L5:
        e = move-exception;
        r42.a(e, "linkToDeath failed", new Object[0]);
        goto L7
    }
}
