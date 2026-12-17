package f1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import b.AbstractBinderC0711b;
import b.C0710a;
import b.InterfaceC0712c;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class x implements Handler.Callback, ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11938a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f11939b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f11940c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f11941d;

    public x(Context r22) {
        this.f11940c = new HashMap();
        this.f11941d = new HashSet();
        this.f11938a = r22;
        HandlerThread r23 = new HandlerThread("NotificationManagerCompat");
        r23.start();
        this.f11939b = new Handler(r23.getLooper(), this);
    }

    public final void a(w r8) {
        boolean r22 = Log.isLoggable("NotifManCompat", 3);
        ComponentName r32 = r8.f11933a;
        if (r22 == false) goto L6;
        Log.d("NotifManCompat", "Processing component " + r32 + ", " + r8.f11936d.size() + " queued tasks");
    L6:
        if (r8.f11936d.isEmpty() == false) goto L9;
        return;
    L9:
        if (r8.f11934b == false) goto L11;
        boolean r23 = true;
    L16:
        if (r23 == true) goto L18;
    L38:
        b(r8);
        return;
    L18:
        if (r8.f11935c == null) goto L38;
    L20:
        ArrayDeque r24 = r8.f11936d;
        u r42 = (u) r24.peek();
        if (r42 == null) goto L35;
        if (Log.isLoggable("NotifManCompat", 3) == false) goto L28;
        Log.d("NotifManCompat", "Sending task " + r42);     // Catch: RemoteException -> L26 DeadObjectException -> L31
    L28:
        r42.a(r8.f11935c);     // Catch: RemoteException -> L26 DeadObjectException -> L31
        r24.remove();     // Catch: RemoteException -> L26 DeadObjectException -> L31
        goto L20
    L26:
        e = move-exception;
        Log.w("NotifManCompat", "RemoteException communicating with " + r32, e);
    L32:
        if (Log.isLoggable("NotifManCompat", 3) == false) goto L35;
        Log.d("NotifManCompat", "Remote service has died: " + r32);
    L35:
        if (r24.isEmpty() == true) goto L45;
        b(r8);
        return;
    L45:
        return;
    L11:
        Intent r25 = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(r32);
        Context r52 = this.f11938a;
        boolean r26 = r52.bindService(r25, this, 33);
        r8.f11934b = r26;
        if (r26 == false) goto L14;
        r8.f11937e = 0;
    L15:
        r23 = r8.f11934b;
        goto L16
    L14:
        Log.w("NotifManCompat", "Unable to bind to listener " + r32);
        r52.unbindService(this);
        goto L15
    }

    public final void b(w r8) {
        Handler r02 = this.f11939b;
        ComponentName r22 = r8.f11933a;
        if (r02.hasMessages(3, r22) == false) goto L5;
        return;
    L5:
        int r32 = r8.f11937e;
        int r42 = r32 + 1;
        r8.f11937e = r42;
        if (r42 <= 6) goto L9;
        StringBuilder r03 = new StringBuilder("Giving up on delivering ");
        ArrayDeque r12 = r8.f11936d;
        r03.append(r12.size());
        r03.append(" tasks to ");
        r03.append(r22);
        r03.append(" after ");
        r03.append(r8.f11937e);
        r03.append(" retries");
        Log.w("NotifManCompat", r03.toString());
        r12.clear();
        return;
    L9:
        int r82 = (1 << r32) * 1000;
        if (Log.isLoggable("NotifManCompat", 3) == false) goto L12;
        Log.d("NotifManCompat", "Scheduling retry for " + r82 + " ms");
    L12:
        r02.sendMessageDelayed(r02.obtainMessage(3, r22), r82);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r12) {
        int r13 = r12.what;
        InterfaceC0712c r22 = null;
        if (r13 == 0) goto L33;
        if (r13 != 1) goto L6;
        v r122 = (v) r12.obj;
        ComponentName r14 = r122.f11931a;
        IBinder r123 = r122.f11932b;
        w r15 = (w) this.f11940c.get(r14);
        if (r15 == null) goto L32;
        int r42 = AbstractBinderC0711b.f9428a;
        if (r123 == null) goto L31;
        IInterface r23 = r123.queryLocalInterface(InterfaceC0712c.g);
        if (r23 != null) goto L28;
    L30:
        C0710a r24 = new C0710a();
        r24.f9427a = r123;
        r22 = r24;
        goto L31
    L28:
        if ((r23 instanceof InterfaceC0712c) == false) goto L30;
        r22 = (InterfaceC0712c) r23;
    L31:
        r15.f11935c = r22;
        r15.f11937e = 0;
        a(r15);
    L32:
        return true;
    L6:
        if (r13 == 2) goto L13;
        if (r13 == 3) goto L9;
        return false;
    L9:
        w r124 = (w) this.f11940c.get((ComponentName) r12.obj);
        if (r124 == null) goto L12;
        a(r124);
    L12:
        return true;
    L13:
        w r125 = (w) this.f11940c.get((ComponentName) r12.obj);
        if (r125 != null) goto L16;
    L19:
        return true;
    L16:
        if (r125.f11934b == false) goto L18;
        this.f11938a.unbindService(this);
        r125.f11934b = false;
    L18:
        r125.f11935c = null;
        goto L19
    L33:
        u r126 = (u) r12.obj;
        String r16 = Settings.Secure.getString(this.f11938a.getContentResolver(), "enabled_notification_listeners");
        Object r52 = y.f11942c;
        monitor-enter(r52);
        if (r16 != null) goto L90;
    L47:
        HashSet r17 = y.f11944e;     // Catch: Throwable -> L43
        monitor-exit(r52);     // Catch: Throwable -> L43
        if (r17.equals(this.f11941d) == true) goto L83;
        this.f11941d = r17;
        List<ResolveInfo> r53 = this.f11938a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
        HashSet r6 = new HashSet();
        Iterator<ResolveInfo> r54 = r53.iterator();
    L54:
        if (r54.hasNext() == false) goto L62;
        ResolveInfo r7 = r54.next();
        if (r17.contains(r7.serviceInfo.packageName) == false) goto L54;
        ServiceInfo r9 = r7.serviceInfo;
        ComponentName r8 = new ComponentName(r9.packageName, r9.name);
        if (r7.serviceInfo.permission != null) goto L60;
        r6.add(r8);
        goto L54
    L60:
        Log.w("NotifManCompat", "Permission present on component " + r8 + ", not adding listener record.");
        goto L54
    L62:
        Iterator r18 = r6.iterator();
    L64:
        if (r18.hasNext() == false) goto L71;
        ComponentName r55 = (ComponentName) r18.next();
        if (this.f11940c.containsKey(r55) == true) goto L64;
        if (Log.isLoggable("NotifManCompat", 3) == false) goto L70;
        Log.d("NotifManCompat", "Adding listener record for " + r55);
    L70:
        this.f11940c.put(r55, new w(r55));
        goto L64
    L71:
        Iterator r19 = this.f11940c.entrySet().iterator();
    L73:
        if (r19.hasNext() == false) goto L83;
        Map.Entry r56 = (Map.Entry) r19.next();
        if (r6.contains(r56.getKey()) == true) goto L73;
        if (Log.isLoggable("NotifManCompat", 3) == false) goto L79;
        Log.d("NotifManCompat", "Removing listener record for " + r56.getKey());
    L79:
        w r57 = (w) r56.getValue();
        if (r57.f11934b == false) goto L82;
        this.f11938a.unbindService(this);
        r57.f11934b = false;
    L82:
        r57.f11935c = null;
        r19.remove();
    L83:
        Iterator r110 = this.f11940c.values().iterator();
    L85:
        if (r110.hasNext() == false) goto L87;
        w r25 = (w) r110.next();
        r25.f11936d.add(r126);
        a(r25);
        goto L85
    L87:
        return true;
    L43:
        th = move-exception;
        throw th;
    L90:
        if (r16.equals(y.f11943d) == true) goto L47;
        String[] r62 = r16.split(":", -1);     // Catch: Throwable -> L43
        HashSet r72 = new HashSet(r62.length);     // Catch: Throwable -> L43
        int r82 = r62.length;     // Catch: Throwable -> L43
        int r92 = 0;
    L39:
        if (r92 >= r82) goto L46;
        ComponentName r10 = ComponentName.unflattenFromString(r62[r92]);     // Catch: Throwable -> L43
        if (r10 == null) goto L45;
        r72.add(r10.getPackageName());     // Catch: Throwable -> L43
    L45:
        r92 = r92 + 1;     // Catch: Throwable -> L43
        goto L39
    L46:
        y.f11944e = r72;     // Catch: Throwable -> L43
        y.f11943d = r16;     // Catch: Throwable -> L43
        goto L47
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r42, IBinder r52) {
        if (Log.isLoggable("NotifManCompat", 3) == false) goto L5;
        Log.d("NotifManCompat", "Connected to service " + r42);
    L5:
        this.f11939b.obtainMessage(1, new v(r42, r52)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r42) {
        if (Log.isLoggable("NotifManCompat", 3) == false) goto L5;
        Log.d("NotifManCompat", "Disconnected from service " + r42);
    L5:
        this.f11939b.obtainMessage(2, r42).sendToTarget();
    }
}
