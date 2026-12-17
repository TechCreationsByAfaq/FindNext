package V2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: V2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC0549d implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f7104a;

    public /* synthetic */ ServiceConnectionC0549d(e r12) {
        this.f7104a = r12;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r52, IBinder r6) {
        e r02 = this.f7104a;
        r02.f7107b.b("ServiceConnectionImpl.onServiceConnected(%s)", new Object[]{r52});
        r02.a().post(new C0547b(this, r6));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r52) {
        e r12 = this.f7104a;
        r12.f7107b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", new Object[]{r52});
        r12.a().post(new C0548c(this, 0));
    }
}
