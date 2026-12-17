package V2;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: o, reason: collision with root package name */
    public static final HashMap f7105o = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f7106a;

    /* renamed from: b, reason: collision with root package name */
    public final z f7107b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7108c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f7109d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f7110e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f7111f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final Intent f7112h;

    /* renamed from: i, reason: collision with root package name */
    public final D f7113i;
    public final WeakReference j;

    /* renamed from: k, reason: collision with root package name */
    public final B f7114k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f7115l;

    /* renamed from: m, reason: collision with root package name */
    public ServiceConnectionC0549d f7116m;

    /* renamed from: n, reason: collision with root package name */
    public IInterface f7117n;

    static {
        f7105o = new HashMap();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [V2.B] */
    public e(Context r32, z r42, String r52, Intent r6, D r7) {
        this.f7109d = new ArrayList();
        this.f7110e = new HashSet();
        this.f7111f = new Object();
        this.f7114k = new B(this);
        this.f7115l = new AtomicInteger(0);
        this.f7106a = r32;
        this.f7107b = r42;
        this.f7108c = r52;
        this.f7112h = r6;
        this.f7113i = r7;
        this.j = new WeakReference(null);
    }

    public static void b(e r6, A r7) {
        IInterface r02 = r6.f7117n;
        ArrayList r12 = r6.f7109d;
        z r32 = r6.f7107b;
        if (r02 != null) goto L15;
        if (r6.g == true) goto L15;
        r32.b("Initiate binding to the service.", new Object[0]);
        r12.add(r7);
        ServiceConnectionC0549d r72 = new ServiceConnectionC0549d(r6);
        r6.f7116m = r72;
        r6.g = true;
        if (r6.f7106a.bindService(r6.f7112h, r72, 1) == true) goto L21;
        r32.b("Failed to bind to the service.", new Object[0]);
        r6.g = false;
        Iterator r62 = r12.iterator();
    L10:
        if (r62.hasNext() == false) goto L12;
        ((A) r62.next()).a(new f("Failed to bind to the service."));
        goto L10
    L12:
        r12.clear();
        return;
    L21:
        return;
    L15:
        if (r6.g == false) goto L18;
        r32.b("Waiting to bind to the service.", new Object[0]);
        r12.add(r7);
        return;
    L18:
        r7.run();
    }

    public final Handler a() {
        HashMap r02 = f7105o;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r02.containsKey(this.f7108c) == true) goto L9;
        HandlerThread r12 = new HandlerThread(this.f7108c, 10);     // Catch: Throwable -> L7
        r12.start();     // Catch: Throwable -> L7
        r02.put(this.f7108c, new Handler(r12.getLooper()));     // Catch: Throwable -> L7
    L9:
        Handler r13 = (Handler) r02.get(this.f7108c);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r13;
    }

    public final void c(A r32, TaskCompletionSource r42) {
        C r02 = new C(this, r32.c(), r42, r32);
        a().post(r02);
    }

    public final void d(TaskCompletionSource r32) {
        Object r02 = this.f7111f;
        monitor-enter(r02);
        this.f7110e.remove(r32);     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        C0548c r33 = new C0548c(this, 1);
        a().post(r33);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void e() {
        HashSet r02 = this.f7110e;
        Iterator r12 = r02.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        ((TaskCompletionSource) r12.next()).trySetException(new RemoteException(String.valueOf(this.f7108c).concat(" : Binder has died.")));
        goto L4
    L6:
        r02.clear();
    }
}
