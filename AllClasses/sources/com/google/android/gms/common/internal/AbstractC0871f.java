package com.google.android.gms.common.internal;

import B3.RunnableC0078c;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.common.internal.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0871f {
    public static final int CONNECT_STATE_CONNECTED = 4;
    public static final int CONNECT_STATE_DISCONNECTED = 1;
    public static final int CONNECT_STATE_DISCONNECTING = 5;
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = null;
    public static final String KEY_PENDING_INTENT = "pendingIntent";
    private static final com.google.android.gms.common.c[] zze = null;
    private volatile String zzA;
    private volatile I2.a zzB;
    private com.google.android.gms.common.a zzC;
    private boolean zzD;
    private volatile Q zzE;
    W zza;
    final Handler zzb;
    protected InterfaceC0869d zzc;
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final AbstractC0878m zzn;
    private final com.google.android.gms.common.d zzo;
    private final Object zzp;
    private final Object zzq;
    private r zzr;
    private IInterface zzs;
    private final ArrayList zzt;
    private N zzu;
    private int zzv;
    private final InterfaceC0867b zzw;
    private final InterfaceC0868c zzx;
    private final int zzy;
    private final String zzz;

    static {
        zze = new com.google.android.gms.common.c[0];
        GOOGLE_PLUS_REQUIRED_FEATURES = new String[]{"service_esmobile", "service_googleme"};
    }

    public AbstractC0871f(Context r32, Looper r42, V r52, GoogleApiAvailability r6, int r7, C0885u r8, C0885u r9, String r10) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzC = null;
        this.zzD = false;
        this.zzE = null;
        this.zzd = new AtomicInteger(0);
        I.h(r32, "Context must not be null");
        this.zzl = r32;
        I.h(r42, "Looper must not be null");
        this.zzm = r42;
        I.h(r52, "Supervisor must not be null");
        this.zzn = r52;
        I.h(r6, "API availability must not be null");
        this.zzo = r6;
        this.zzb = new L(this, r42);
        this.zzy = r7;
        this.zzw = r8;
        this.zzx = r9;
        this.zzz = r10;
    }

    public final void a(int r13, IInterface r14) {
        if (r13 == 4) goto L5;
        boolean r32 = false;
    L6:
        if (r14 != null) goto L8;
        boolean r42 = false;
    L9:
        if (r32 != r42) goto L11;
        boolean r33 = true;
    L12:
        I.b(r33);
        Object r34 = this.zzp;
        monitor-enter(r34);
        this.zzv = r13;     // Catch: Throwable -> L22
        this.zzs = r14;     // Catch: Throwable -> L22
        Bundle r43 = null;
        if (r13 != 1) goto L17;
        N r132 = this.zzu;     // Catch: Throwable -> L22
        if (r132 == null) goto L54;
        AbstractC0878m r142 = this.zzn;     // Catch: Throwable -> L22
        String r02 = this.zza.f10384a;     // Catch: Throwable -> L22
        I.g(r02);     // Catch: Throwable -> L22
        String r12 = this.zza.f10385b;     // Catch: Throwable -> L22
        zza();     // Catch: Throwable -> L22
        r142.c(r02, r12, r132, this.zza.f10386c);     // Catch: Throwable -> L22
        this.zzu = null;     // Catch: Throwable -> L22
    L54:
        monitor-exit(r34);     // Catch: Throwable -> L22
        return;
    L17:
        if (r13 == 2) goto L24;
        if (r13 == 3) goto L24;
        if (r13 != 4) goto L54;
        I.g(r14);     // Catch: Throwable -> L22
        onConnectedLocked(r14);     // Catch: Throwable -> L22
    L24:
        N r6 = this.zzu;     // Catch: Throwable -> L22
        if (r6 == null) goto L29;
        W r7 = this.zza;     // Catch: Throwable -> L22
        if (r7 == null) goto L29;
        String r9 = r7.f10384a;     // Catch: Throwable -> L22
        String r72 = r7.f10385b;     // Catch: Throwable -> L22
        StringBuilder r11 = new StringBuilder((String.valueOf(r9).length() + 70) + String.valueOf(r72).length());     // Catch: Throwable -> L22
        r11.append("Calling connect() while still connected, missing disconnect() for ");     // Catch: Throwable -> L22
        r11.append(r9);     // Catch: Throwable -> L22
        r11.append(" on ");     // Catch: Throwable -> L22
        r11.append(r72);     // Catch: Throwable -> L22
        Log.e("GmsClient", r11.toString());     // Catch: Throwable -> L22
        AbstractC0878m r133 = this.zzn;     // Catch: Throwable -> L22
        String r73 = this.zza.f10384a;     // Catch: Throwable -> L22
        I.g(r73);     // Catch: Throwable -> L22
        String r8 = this.zza.f10385b;     // Catch: Throwable -> L22
        zza();     // Catch: Throwable -> L22
        r133.c(r73, r8, r6, this.zza.f10386c);     // Catch: Throwable -> L22
        this.zzd.incrementAndGet();     // Catch: Throwable -> L22
    L29:
        N r134 = new N(this, this.zzd.get());     // Catch: Throwable -> L22
        this.zzu = r134;     // Catch: Throwable -> L22
        if (this.zzv == 3) goto L32;
    L34:
        W r52 = new W(getStartServicePackage(), getStartServiceAction(), getUseDynamicLookup());     // Catch: Throwable -> L22
    L35:
        this.zza = r52;     // Catch: Throwable -> L22
        if (r52.f10386c == true) goto L38;
    L42:
        AbstractC0878m r03 = this.zzn;     // Catch: Throwable -> L22
        String r15 = this.zza.f10384a;     // Catch: Throwable -> L22
        I.g(r15);     // Catch: Throwable -> L22
        String r53 = this.zza.f10385b;     // Catch: Throwable -> L22
        String r62 = zza();     // Catch: Throwable -> L22
        boolean r74 = this.zza.f10386c;     // Catch: Throwable -> L22
        com.google.android.gms.common.a r135 = r03.b(new S(r15, r53, r74), r134, r62, getBindServiceExecutor());     // Catch: Throwable -> L22
        if (r135.b() == true) goto L54;
        W r16 = this.zza;     // Catch: Throwable -> L22
        String r54 = r16.f10384a;     // Catch: Throwable -> L22
        String r17 = r16.f10385b;     // Catch: Throwable -> L22
        StringBuilder r75 = new StringBuilder((String.valueOf(r54).length() + 34) + String.valueOf(r17).length());     // Catch: Throwable -> L22
        r75.append("unable to connect to service: ");     // Catch: Throwable -> L22
        r75.append(r54);     // Catch: Throwable -> L22
        r75.append(" on ");     // Catch: Throwable -> L22
        r75.append(r17);     // Catch: Throwable -> L22
        Log.w("GmsClient", r75.toString());     // Catch: Throwable -> L22
        int r143 = r135.f10148b;     // Catch: Throwable -> L22
        if (r143 != (-1)) goto L48;
        r143 = 16;
    L48:
        if (r135.f10149c == null) goto L50;
        r43 = new Bundle();     // Catch: Throwable -> L22
        r43.putParcelable(KEY_PENDING_INTENT, r135.f10149c);     // Catch: Throwable -> L22
    L50:
        zzb(r143, r43, this.zzd.get());     // Catch: Throwable -> L22
        goto L54
    L38:
        if (getMinApkVersion() >= 17895000) goto L42;
        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.f10384a)));     // Catch: Throwable -> L22
    L32:
        if (getLocalStartServiceAction() == null) goto L34;
        r52 = new W(getContext().getPackageName(), getLocalStartServiceAction(), false);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L11:
        r33 = false;
        goto L12
    L8:
        r42 = true;
        goto L9
    L5:
        r32 = true;
        goto L6
    }

    public void checkAvailabilityAndConnect() {
        int r02 = this.zzo.isGooglePlayServicesAvailable(this.zzl, getMinApkVersion());
        if (r02 == 0) goto L6;
        a(1, null);
        triggerNotAvailable(new C0885u(this), r02, null);
        return;
    L6:
        connect(new C0885u(this));
    }

    public final void checkConnected() {
        if (isConnected() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    public void connect(InterfaceC0869d r22) {
        I.h(r22, "Connection progress callbacks cannot be null.");
        this.zzc = r22;
        a(2, null);
    }

    public abstract IInterface createServiceInterface(IBinder r12);

    public void disconnect() {
        this.zzd.incrementAndGet();
        ArrayList r02 = this.zzt;
        monitor-enter(r02);
        int r12 = r02.size();     // Catch: Throwable -> L7
        int r22 = 0;
    L5:
        if (r22 >= r12) goto L9;
        ((G) r02.get(r22)).d();     // Catch: Throwable -> L7
        r22 = r22 + 1;     // Catch: Throwable -> L7
        goto L5
    L9:
        r02.clear();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        Object r13 = this.zzq;
        monitor-enter(r13);
        this.zzr = null;     // Catch: Throwable -> L18
        monitor-exit(r13);     // Catch: Throwable -> L18
        a(1, null);
        return;
    L18:
        th = move-exception;
        throw th;
    L7:
        th = move-exception;
        throw th;
    }

    public void dump(String r17, FileDescriptor r18, PrintWriter r19, String[] r20) {
        Object r32 = this.zzp;
        monitor-enter(r32);
        int r42 = this.zzv;     // Catch: Throwable -> L54
        IInterface r52 = this.zzs;     // Catch: Throwable -> L54
        monitor-exit(r32);     // Catch: Throwable -> L54
        Object r6 = this.zzq;
        monitor-enter(r6);
        r r33 = this.zzr;     // Catch: Throwable -> L51
        monitor-exit(r6);     // Catch: Throwable -> L51
        r19.append(r17).append("mConnectState=");
        if (r42 == 1) goto L23;
        if (r42 == 2) goto L22;
        if (r42 != 3) goto L15;
        r19.print("LOCAL_CONNECTING");
    L24:
        r19.append(" mService=");
        if (r52 != null) goto L27;
        r19.append("null");
    L28:
        r19.append(" mServiceBroker=");
        if (r33 != null) goto L31;
        r19.println("null");
    L32:
        SimpleDateFormat r34 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh <= 0) goto L36;
        PrintWriter r43 = r19.append(r17).append("lastConnectedTime=");
        long r11 = this.zzh;
        String r13 = r34.format(new Date(r11));
        StringBuilder r62 = new StringBuilder((String.valueOf(r11).length() + 1) + String.valueOf(r13).length());
        r62.append(r11);
        r62.append(" ");
        r62.append(r13);
        r43.println(r62.toString());
    L36:
        if (this.zzg <= 0) goto L48;
        r19.append(r17).append("lastSuspendedCause=");
        int r44 = this.zzf;
        if (r44 == 1) goto L45;
        if (r44 != 2) goto L41;
        r19.append("CAUSE_NETWORK_LOST");
    L46:
        PrintWriter r45 = r19.append(" lastSuspendedTime=");
        long r63 = this.zzg;
        String r112 = r34.format(new Date(r63));
        StringBuilder r14 = new StringBuilder((String.valueOf(r63).length() + 1) + String.valueOf(r112).length());
        r14.append(r63);
        r14.append(" ");
        r14.append(r112);
        r45.println(r14.toString());
        goto L48
    L41:
        if (r44 == 3) goto L43;
        r19.append(String.valueOf(r44));
        goto L46
    L43:
        r19.append("CAUSE_DEAD_OBJECT_EXCEPTION");
        goto L46
    L45:
        r19.append("CAUSE_SERVICE_DISCONNECTED");
    L48:
        if (this.zzj <= 0) goto L61;
        r19.append(r17).append("lastFailedStatus=").append(Q2.C.a(this.zzi));
        PrintWriter r02 = r19.append(" lastFailedTime=");
        long r64 = this.zzj;
        String r22 = r34.format(new Date(r64));
        StringBuilder r8 = new StringBuilder((String.valueOf(r64).length() + 1) + String.valueOf(r22).length());
        r8.append(r64);
        r8.append(" ");
        r8.append(r22);
        r02.println(r8.toString());
        return;
    L61:
        return;
    L31:
        r19.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(((H) r33).asBinder())));
        goto L32
    L27:
        r19.append(getServiceDescriptor()).append("@").append(Integer.toHexString(System.identityHashCode(r52.asBinder())));
        goto L28
    L15:
        if (r42 != 4) goto L17;
        r19.print("CONNECTED");
        goto L24
    L17:
        if (r42 == 5) goto L19;
        r19.print("UNKNOWN");
        goto L24
    L19:
        r19.print("DISCONNECTING");
        goto L24
    L22:
        r19.print("REMOTE_CONNECTING");
        goto L24
    L23:
        r19.print("DISCONNECTED");
    L51:
        th = move-exception;
        throw th;
    L54:
        th = move-exception;
        throw th;
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public abstract Account getAccount();

    public com.google.android.gms.common.c[] getApiFeatures() {
        return zze;
    }

    public I2.a getAttributionSourceWrapper() {
        return null;
    }

    public final com.google.android.gms.common.c[] getAvailableFeatures() {
        Q r02 = this.zzE;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.f10366b;
    }

    public abstract Executor getBindServiceExecutor();

    public Bundle getConnectionHint() {
        return null;
    }

    public final Context getContext() {
        return this.zzl;
    }

    public String getEndpointPackageName() {
        if (isConnected() == false) goto L9;
        W r02 = this.zza;
        if (r02 == null) goto L9;
        return r02.f10385b;
    L9:
        throw new RuntimeException("Failed to connect when checking package");
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    public final Looper getLooper() {
        return this.zzm;
    }

    public abstract int getMinApkVersion();

    public void getRemoteService(InterfaceC0880o r21, Set<Scope> r22) {
        Bundle r23 = getGetServiceRequestExtraArgs();
        if (Build.VERSION.SDK_INT >= 31) goto L6;
        String r32 = this.zzA;
    L5:
        String r17 = r32;
        int r52 = this.zzy;
        int r6 = com.google.android.gms.common.d.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        Scope[] r9 = C0876k.f10405t;
        Bundle r10 = new Bundle();
        com.google.android.gms.common.c[] r13 = C0876k.f10406u;
        C0876k r15 = new C0876k(6, r52, r6, null, null, r9, r10, null, r13, r13, true, 0, false, r17);
        r15.f10410d = this.zzl.getPackageName();
        r15.f10413l = r23;
        if (r22 == null) goto L11;
        r15.f10412f = (Scope[]) r22.toArray(new Scope[0]);
    L11:
        if (requiresSignIn() == false) goto L19;
        Account r02 = getAccount();
        if (r02 != null) goto L15;
        r02 = new Account(DEFAULT_ACCOUNT, "com.google");
    L15:
        r15.f10414m = r02;
        if (r21 == null) goto L21;
        r15.f10411e = r21.asBinder();
    L21:
        r15.f10415n = zze;
        r15.f10416o = getApiFeatures();
        if (usesClientTelemetry() == false) goto L51;
        r15.f10419r = true;
    L51:
        Object r24 = this.zzq;     // Catch: RuntimeException -> L36 RemoteException -> L38 SecurityException -> L40 DeadObjectException -> L42
        monitor-enter(r24);     // Catch: RuntimeException -> L36 RemoteException -> L38 SecurityException -> L40 DeadObjectException -> L42
        r r03 = this.zzr;     // Catch: Throwable -> L29
        if (r03 == null) goto L31;
        H r04 = (H) r03;     // Catch: Throwable -> L29
        r04.b(new M(this, this.zzd.get()), r15);     // Catch: Throwable -> L29
    L32:
        monitor-exit(r24);     // Catch: Throwable -> L29
        return;
    L31:
        Log.w("GmsClient", "mServiceBroker is null, client disconnected");     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L36 RemoteException -> L38 SecurityException -> L40 DeadObjectException -> L42
    L42:
        e = move-exception;
        Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
        triggerConnectionSuspended(3);
        return;
    L38:
        e = e;
    L44:
        Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
        onPostInitHandler(8, null, null, this.zzd.get());
        return;
    L40:
        e = move-exception;
        throw e;
    L36:
        e = e;
        goto L44
    L19:
        if (requiresAccount() == false) goto L21;
        r15.f10414m = getAccount();
        goto L21
    L6:
        r32 = this.zzA;
        goto L5
    }

    public abstract Set getScopes();

    public final IInterface getService() {
        Object r02 = this.zzp;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv == 5) goto L12;
        checkConnected();     // Catch: Throwable -> L9
        IInterface r12 = this.zzs;     // Catch: Throwable -> L9
        I.h(r12, "Client is connected but service is null");     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r12;
    L12:
        throw new DeadObjectException();     // Catch: Throwable -> L9
    }

    public IBinder getServiceBrokerBinder() {
        Object r02 = this.zzq;
        monitor-enter(r02);
        r r12 = this.zzr;     // Catch: Throwable -> L9
        if (r12 != null) goto L11;
        monitor-exit(r02);     // Catch: Throwable -> L9
        return null;
    L11:
        IBinder r13 = ((H) r12).asBinder();     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r13;
    L9:
        th = move-exception;
        throw th;
    }

    public abstract String getServiceDescriptor();

    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public abstract String getStartServiceAction();

    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public C0875j getTelemetryConfiguration() {
        Q r02 = this.zzE;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.f10368d;
    }

    public boolean getUseDynamicLookup() {
        if (getMinApkVersion() < 211700000) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean hasConnectionInfo() {
        if (this.zzE == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isConnected() {
        Object r02 = this.zzp;
        monitor-enter(r02);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv != 4) goto L7;
        boolean r12 = true;
    L8:
        monitor-exit(r02);     // Catch: Throwable -> L10
        return r12;
    L7:
        r12 = false;
        goto L8
    }

    public boolean isConnecting() {
        Object r02 = this.zzp;
        monitor-enter(r02);
        int r12 = this.zzv;     // Catch: Throwable -> L12
        boolean r32 = true;
        if (r12 != 2) goto L7;
    L10:
        monitor-exit(r02);     // Catch: Throwable -> L12
        return r32;
    L7:
        if (r12 == 3) goto L10;
        r32 = false;
    L12:
        th = move-exception;
        throw th;
    }

    public void onConnectedLocked(IInterface r32) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(com.google.android.gms.common.a r32) {
        this.zzi = r32.f10148b;
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int r32) {
        this.zzf = r32;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int r22, IBinder r32, Bundle r42, int r52) {
        O r02 = new O(this, r22, r32, r42);
        Handler r23 = this.zzb;
        r23.sendMessage(r23.obtainMessage(1, r52, -1, r02));
    }

    public void onUserSignOut(InterfaceC0870e r42) {
        C.y r43 = (C.y) r42;
        ((com.google.android.gms.common.api.internal.I) r43.f877b).f10199n.f10274n.post(new RunnableC0078c(r43, 7));
    }

    public boolean providesSignIn() {
        return false;
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionTag(String r12) {
        this.zzA = r12;
    }

    public void triggerConnectionSuspended(int r42) {
        int r02 = this.zzd.get();
        Handler r12 = this.zzb;
        r12.sendMessage(r12.obtainMessage(6, r02, r42));
    }

    public void triggerNotAvailable(InterfaceC0869d r32, int r42, PendingIntent r52) {
        I.h(r32, "Connection progress callbacks cannot be null.");
        this.zzc = r32;
        int r33 = this.zzd.get();
        Handler r02 = this.zzb;
        r02.sendMessage(r02.obtainMessage(3, r33, r42, r52));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    public final String zza() {
        String r02 = this.zzz;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return this.zzl.getClass().getName();
    }

    public final void zzb(int r32, Bundle r42, int r52) {
        P r02 = new P(this, r32, r42);
        Handler r33 = this.zzb;
        r33.sendMessage(r33.obtainMessage(7, r52, -1, r02));
    }

    public final void zzc(Q r42) {
        this.zzE = r42;
        if (usesClientTelemetry() == false) goto L24;
        C0875j r43 = r42.f10368d;
        C0885u r02 = C0885u.b();
        if (r43 != null) goto L7;
        C0886v r44 = null;
    L8:
        monitor-enter(r02);
        if (r44 != null) goto L16;
        r44 = C0885u.f10440c;     // Catch: Throwable -> L14
    L11:
        r02.f10441a = r44;     // Catch: Throwable -> L14
    L12:
        monitor-exit(r02);
        return;
    L16:
        C0886v r12 = (C0886v) r02.f10441a;     // Catch: Throwable -> L14
        if (r12 == null) goto L11;
        if (r12.f10442a >= r44.f10442a) goto L12;
    L14:
        th = move-exception;
        throw th;
    L7:
        r44 = r43.f10399a;
        goto L8
    }

    public final /* synthetic */ void zzd(int r12, IInterface r22) {
        a(r12, null);
    }

    public final /* synthetic */ boolean zze(int r32, int r42, IInterface r52) {
        Object r02 = this.zzp;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv == r32) goto L10;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return false;
    L10:
        a(r42, r52);     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        return true;
    }

    public final /* synthetic */ void zzf(int r42) {
        Object r43 = this.zzp;
        monitor-enter(r43);
        int r02 = this.zzv;     // Catch: Throwable -> L12
        monitor-exit(r43);     // Catch: Throwable -> L12
        if (r02 != 3) goto L9;
        this.zzD = true;
        int r44 = 5;
    L10:
        Handler r03 = this.zzb;
        r03.sendMessage(r03.obtainMessage(r44, this.zzd.get(), 16));
        return;
    L9:
        r44 = 4;
    L12:
        th = move-exception;
        throw th;
    }

    public final /* synthetic */ boolean zzg() {
        if (this.zzD == false) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(getServiceDescriptor()) == false) goto L9;
        return false;
    L9:
        if (TextUtils.isEmpty(getLocalStartServiceAction()) == true) goto L19;
        Class.forName(getServiceDescriptor());     // Catch: ClassNotFoundException -> L14
        return true;
    L20:
        return false;
    L19:
        return false;
    }

    public final /* synthetic */ Object zzh() {
        return this.zzq;
    }

    public final /* synthetic */ void zzi(r r12) {
        this.zzr = r12;
    }

    public final /* synthetic */ ArrayList zzj() {
        return this.zzt;
    }

    public final /* synthetic */ InterfaceC0867b zzk() {
        return this.zzw;
    }

    public final /* synthetic */ InterfaceC0868c zzl() {
        return this.zzx;
    }

    public final /* synthetic */ com.google.android.gms.common.a zzm() {
        return this.zzC;
    }

    public final /* synthetic */ void zzn(com.google.android.gms.common.a r12) {
        this.zzC = r12;
    }

    public final /* synthetic */ boolean zzo() {
        return this.zzD;
    }

    public void disconnect(String r12) {
        this.zzk = r12;
        disconnect();
    }

    public void setAttributionSourceWrapper(I2.a r12) {
    }
}
