package c5;

import B3.C0091p;
import B3.C0092q;
import B3.C0095u;
import B3.RunnableC0079d;
import D0.C0139v;
import L5.C0;
import S.P0;
import T3.C0524d;
import T3.C0525e;
import T3.C0526f;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.ViewGroup;
import b2.C0729b;
import c3.C0794f;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.internal.p002firebaseauthapi.zzac;
import com.google.android.gms.internal.p002firebaseauthapi.zzaer;
import com.google.android.gms.internal.p002firebaseauthapi.zzahs;
import com.google.android.gms.internal.p002firebaseauthapi.zzt;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.internal.GenericIdpActivity;
import com.google.firebase.auth.internal.RecaptchaActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.C0930u;
import com.neartrack.familygps.R;
import e2.C1011b;
import g1.AbstractC1126h;
import g2.InterfaceC1128b;
import h5.EnumC1144a;
import i.C1160i;
import i.LayoutInflaterFactory2C1170s;
import i5.C1211a;
import j1.C1226c;
import j5.AbstractC1235c;
import j5.C1234b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import k2.C1256b;
import k2.C1261g;
import k2.C1262h;
import k2.InterfaceC1260f;
import l0.C1278f;
import l2.InterfaceC1298b;
import m3.C1369d;
import m3.C1370e;
import o1.C1492d;
import r.C1590H;
import r1.AbstractC1641B;
import s5.InterfaceC1690d;
import t3.C1718f;
import t3.C1727o;
import t3.C1736x;
import t3.EnumC1726n;
import u.C1770x;
import x.C1889l;
import x.C1894n0;
import x.InterfaceC1862M;
import x3.C1940a;
import x3.C1941b;
import y3.C1969h;
import y3.C1971j;
import y3.C1973l;

/* loaded from: classes.dex */
public final class p0 implements InterfaceC1128b, InterfaceC1298b, OnCompleteListener, Continuation, InterfaceC1260f, InterfaceC1862M, x3.G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10031a;

    /* renamed from: b, reason: collision with root package name */
    public Object f10032b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10033c;

    public /* synthetic */ p0(int r12, Object r22, Object r32) {
        this.f10031a = r12;
        this.f10032b = r22;
        this.f10033c = r32;
    }

    public static String w(Y5.g r52) {
        long r02 = r52.f7555b;
        if (r02 > 64) goto L7;
        return r52.B().d();
    L7:
        return r52.C((int) Math.min(r02, 64)).d() + "...";
    }

    @Override // x.InterfaceC1862M
    public Object a(C1894n0 r32, float r42, InterfaceC1690d r52) {
        C1889l r02 = new C1889l(r42, this, r32, null);
        return L5.F.G((x.W) this.f10033c, r02, r52);
    }

    @Override // k2.InterfaceC1260f
    public Object apply(Object r13) {
        SQLiteDatabase r132 = (SQLiteDatabase) r13;
        C0729b r02 = C1262h.f12902e;
        C1262h r9 = (C1262h) this.f10032b;
        r9.getClass();
        ArrayList r10 = new ArrayList();
        C1011b r11 = (C1011b) this.f10033c;
        Long r03 = C1262h.c(r132, r11);
        if (r03 == null) goto L6;
        C1262h.h(r132.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{r03.toString()}, null, null, null, String.valueOf(r9.f12906d.f12889b)), new B.O(r9, r10, r11, 28));
    L6:
        HashMap r8 = new HashMap();
        StringBuilder r04 = new StringBuilder("event_id IN (");
        int r12 = 0;
    L8:
        if (r12 >= r10.size()) goto L13;
        r04.append(((C1256b) r10.get(r12)).f12893a);
        if (r12 >= (r10.size() - 1)) goto L12;
        r04.append(',');
    L12:
        r12 = r12 + 1;
        goto L8
    L13:
        r04.append(')');
        C1262h.h(r132.query("event_metadata", new String[]{"event_id", "name", "value"}, r04.toString(), null, null, null, null), new X3.d(r8));
        ListIterator r133 = r10.listIterator();
    L15:
        if (r133.hasNext() == false) goto L24;
        C1256b r05 = (C1256b) r133.next();
        if (r8.containsKey(Long.valueOf(r05.f12893a)) == false) goto L15;
        B3.E r14 = r05.f12895c.c();
        long r22 = r05.f12893a;
        Iterator r42 = ((Set) r8.get(Long.valueOf(r22))).iterator();
    L21:
        if (r42.hasNext() == false) goto L23;
        C1261g r52 = (C1261g) r42.next();
        r14.b(r52.f12900a, r52.f12901b);
        goto L21
    L23:
        r133.set(new C1256b(r22, r05.f12894b, r14.e()));
        goto L15
    L24:
        return r10;
    }

    public void b(Object r42, String r52) {
        int r02 = r52.length();
        String r43 = String.valueOf(r42);
        int r03 = r02 + 1;
        StringBuilder r22 = new StringBuilder(r03 + r43.length());
        r22.append(r52);
        r22.append("=");
        r22.append(r43);
        String r44 = r22.toString();
        ((ArrayList) this.f10032b).add(r44);
    }

    public void c() {
        ((o0) this.f10032b).f10022b = true;
        ((ScheduledFuture) this.f10033c).cancel(false);
    }

    public boolean d(C1969h r42) {
        C1940a r02 = new C1940a(r42, 0);
        C1369d r03 = ((C1370e) this.f10032b).c(r02);
        if (((Iterator) r03.f13415b).hasNext() == true) goto L6;
        return false;
    L6:
        return ((C1940a) r03.next()).f16883a.equals(r42);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    public ArrayList e() {
        ArrayList r02 = new ArrayList();
        L3.c r12 = (L3.c) this.f10033c;
        Context r22 = (Context) this.f10032b;
        Class r13 = (Class) r12.f3528b;
        Bundle r42 = null;
        PackageManager r52 = r22.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L11
        if (r52 != null) goto L6;
        Log.w("ComponentDiscovery", "Context has no PackageManager.");     // Catch: PackageManager.NameNotFoundException -> L11
    L27:
    L12:
        if (r42 != null) goto L14;
        Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
        ?? r14 = Collections.emptyList();
    L22:
        Iterator r15 = r14.iterator();
    L24:
        if (r15.hasNext() == false) goto L26;
        r02.add(new F3.b((String) r15.next(), 1));
        goto L24
    L26:
        return r02;
    L14:
        r14 = new ArrayList();
        Iterator<String> r23 = r42.keySet().iterator();
    L16:
        if (r23.hasNext() == false) goto L22;
        String r32 = r23.next();
        if ("com.google.firebase.components.ComponentRegistrar".equals(r42.get(r32)) == false) goto L16;
        if (r32.startsWith("com.google.firebase.components:") == false) goto L16;
        r14.add(r32.substring(31));
        goto L16
    L6:
        ServiceInfo r24 = r52.getServiceInfo(new ComponentName(r22, r13), 128);     // Catch: PackageManager.NameNotFoundException -> L11
        if (r24 != null) goto L9;
        Log.w("ComponentDiscovery", r13 + " has no service info.");     // Catch: PackageManager.NameNotFoundException -> L11
        goto L27
    L9:
        r42 = r24.metaData;     // Catch: PackageManager.NameNotFoundException -> L11
    L11:
        Log.w("ComponentDiscovery", "Application info not found.");
        goto L12
    }

    public CctBackendFactory f(String r15) {
        if (((Map) this.f10033c) != null) goto L33;
        Context r22 = (Context) this.f10032b;
        PackageManager r6 = r22.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L14
        if (r6 != null) goto L9;
        Log.w("BackendRegistry", "Context has no PackageManager.");     // Catch: PackageManager.NameNotFoundException -> L14
    L8:
        Bundle r23 = null;
    L15:
        if (r23 != null) goto L17;
        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
        Map r24 = Collections.emptyMap();
    L32:
        this.f10033c = r24;
        goto L33
    L17:
        HashMap r62 = new HashMap();
        Iterator<String> r7 = r23.keySet().iterator();
    L19:
        if (r7.hasNext() == false) goto L31;
        String r8 = r7.next();
        Object r9 = r23.get(r8);
        if ((r9 instanceof String) == false) goto L19;
        if (r8.startsWith("backend:") == false) goto L19;
        String[] r92 = ((String) r9).split(",", -1);
        int r10 = r92.length;
        int r11 = 0;
    L25:
        if (r11 >= r10) goto L19;
        String r12 = r92[r11].trim();
        if (r12.isEmpty() == true) goto L30;
        r62.put(r12, r8.substring(8));
    L30:
        r11 = r11 + 1;
        goto L25
    L31:
        r24 = r62;
        goto L32
    L9:
        ServiceInfo r25 = r6.getServiceInfo(new ComponentName(r22, TransportBackendDiscovery.class), 128);     // Catch: PackageManager.NameNotFoundException -> L14
        if (r25 != null) goto L12;
        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");     // Catch: PackageManager.NameNotFoundException -> L14
        goto L8
    L12:
        r23 = r25.metaData;     // Catch: PackageManager.NameNotFoundException -> L14
    L14:
        Log.w("BackendRegistry", "Application info not found.");
    L33:
        String r152 = (String) ((Map) this.f10033c).get(r15);
        if (r152 != null) goto L55;
        return null;
    L55:
        return (CctBackendFactory) Class.forName(r152).asSubclass(CctBackendFactory.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    L46:
        e = move-exception;
        Log.w("BackendRegistry", "Class " + r152 + " is not found.", e);
    L53:
        return null;
    L44:
        e = move-exception;
        Log.w("BackendRegistry", "Could not instantiate " + r152 + ".", e);
    L42:
        e = move-exception;
        Log.w("BackendRegistry", "Could not instantiate " + r152 + ".", e);
    L40:
        e = move-exception;
        Log.w("BackendRegistry", "Could not instantiate ".concat(r152), e);
    L38:
        e = move-exception;
        Log.w("BackendRegistry", "Could not instantiate ".concat(r152), e);
        goto L53
    }

    public Task g(C1718f r19) {
        int r02 = 0;
        int r22 = 1;
        v3.B r32 = (v3.B) this.f10032b;
        List r42 = Collections.singletonList(r19.f15547a);
        D5.b.B(!r32.f16152d, "A transaction object cannot be used after its update callback has been invoked.", new Object[0]);
        if (r32.f16151c.size() == 0) goto L5;
        Task r03 = Tasks.forException(new C1727o("Firestore transactions require all reads to be executed before all writes.", EnumC1726n.f15559e));
    L24:
        return r03.continueWith(C3.p.f946b, new C0091p(this, 21));
    L5:
        B3.r r52 = r32.f16149a;
        r52.getClass();
        C0524d r6 = C0525e.y();
        String r7 = r52.f653a.f544c;
        r6.f();
        C0525e.v((C0525e) r6.f10708b, r7);
        Iterator r72 = r42.iterator();
    L7:
        if (r72.hasNext() == false) goto L9;
        String r8 = r52.f653a.i((C1969h) r72.next());
        r6.f();
        C0525e.w((C0525e) r6.f10708b, r8);
        goto L7
    L9:
        ArrayList r73 = new ArrayList();
        TaskCompletionSource r82 = new TaskCompletionSource();
        B3.A r9 = r52.f655c;
        C.G r10 = T3.A.f6873a;
        if (r10 == null) goto L12;
    L22:
        C0525e r62 = (C0525e) r6.b();
        C0092q r11 = new C0092q(r52, r73, r42, r82);
        B3.E r43 = r9.f513d;
        ((Task) r43.f524a).continueWithTask(((C3.g) r43.f525b).f926a, new B3.D(r02, r43, r10)).addOnCompleteListener(r9.f510a.f926a, new C0095u(r9, r11, r62, r22));
        r03 = r82.getTask().continueWithTask(C3.p.f946b, new C0091p(r32, 24));
        goto L24
    L12:
        monitor-enter(T3.A.class);
        r10 = T3.A.f6873a;     // Catch: Throwable -> L16
        if (r10 != null) goto L18;
        a0 r13 = a0.f9923b;     // Catch: Throwable -> L16
        String r14 = C.G.b("google.firestore.v1.Firestore", "BatchGetDocuments");     // Catch: Throwable -> L16
        C0525e r102 = C0525e.x();     // Catch: Throwable -> L16
        C0930u r12 = AbstractC1235c.f12807a;     // Catch: Throwable -> L16
        r10 = new C.G(r13, r14, new C1234b(r102), new C1234b(C0526f.v()), true);     // Catch: Throwable -> L16
        T3.A.f6873a = r10;     // Catch: Throwable -> L16
    L18:
        monitor-exit(T3.A.class);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        return new f2.f((Context) ((L3.c) this.f10032b).f3528b, (f2.d) ((f2.e) this.f10033c).get());
    }

    @Override // l2.InterfaceC1298b
    public Object h() {
        C1262h r02 = (C1262h) ((j2.h) this.f10032b).f12715c;
        r02.getClass();
        int r32 = 15;
        return (Iterable) r02.d(new p0(r32, r02, (C1011b) this.f10033c));
    }

    public String i(String r42) {
        String r12 = (String) this.f10033c;
        Resources r22 = (Resources) this.f10032b;
        int r43 = r22.getIdentifier(r42, "string", r12);
        if (r43 != 0) goto L7;
        return null;
    L7:
        return r22.getString(r43);
    }

    public void j(String r11, String r12) {
        int r22 = 0;
        P0 r42 = (P0) this.f10033c;
        r42.getClass();
        if (r11.isEmpty() == true) goto L33;
        int r52 = r11.length();
        int r6 = 0;
    L6:
        if (r6 >= r52) goto L13;
        char r9 = r11.charAt(r6);
        if (r9 <= 31) goto L12;
        if (r9 >= 127) goto L12;
        r6 = r6 + 1;
    L12:
        throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(r9), Integer.valueOf(r6), r11}));
    L13:
        if (r12 == null) goto L31;
        int r53 = r12.length();
        int r62 = 0;
    L15:
        if (r62 >= r53) goto L22;
        char r92 = r12.charAt(r62);
        if (r92 <= 31) goto L21;
        if (r92 >= 127) goto L21;
        r62 = r62 + 1;
    L21:
        throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", new Object[]{Integer.valueOf(r92), Integer.valueOf(r62), r12}));
    L22:
        ArrayList r02 = r42.f6391b;
        if (r22 >= r02.size()) goto L28;
        if (r11.equalsIgnoreCase((String) r02.get(r22)) == false) goto L27;
        r02.remove(r22);
        r02.remove(r22);
        r22 = r22 - 2;
    L27:
        r22 = r22 + 2;
        goto L22
    L28:
        r02.add(r11);
        r02.add(r12.trim());
        return;
    L31:
        throw new IllegalArgumentException("value == null");
    L33:
        throw new IllegalArgumentException("name is empty");
    }

    public boolean k() {
        return ((Logger) this.f10032b).isLoggable((Level) this.f10033c);
    }

    public void l(int r22, int r32, Y5.g r42, int r52, boolean r6) {
        if (k() == false) goto L6;
        ((Logger) this.f10032b).log((Level) this.f10033c, f5.f.B(r22) + " DATA: streamId=" + r32 + " endStream=" + r6 + " length=" + r52 + " bytes=" + w(r42));
        return;
    }

    public void m(int r22, int r32, EnumC1144a r42, Y5.j r52) {
        if (k() == false) goto L6;
        StringBuilder r02 = new StringBuilder();
        r02.append(f5.f.B(r22));
        r02.append(" GO_AWAY: lastStreamId=");
        r02.append(r32);
        r02.append(" errorCode=");
        r02.append(r42);
        r02.append(" length=");
        r02.append(r52.c());
        r02.append(" bytes=");
        Y5.g r23 = new Y5.g();
        r23.E(r52);
        r02.append(w(r23));
        String r24 = r02.toString();
        ((Logger) this.f10032b).log((Level) this.f10033c, r24);
        return;
    }

    public void n(int r22, long r32) {
        if (k() == false) goto L6;
        ((Logger) this.f10032b).log((Level) this.f10033c, f5.f.B(r22) + " PING: ack=false bytes=" + r32);
        return;
    }

    public void o(int r22, int r32, EnumC1144a r42) {
        if (k() == false) goto L6;
        ((Logger) this.f10032b).log((Level) this.f10033c, f5.f.B(r22) + " RST_STREAM: streamId=" + r32 + " errorCode=" + r42);
        return;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r17) {
        switch(this.f10031a) {
            case 12: goto L17;
            default: goto L4;
        };
    L4:
        j3.t r13 = RecaptchaActivity.f10675F;
        Intent r132 = new Intent("android.intent.action.VIEW");
        RecaptchaActivity r14 = (RecaptchaActivity) this.f10032b;
        ResolveInfo r133 = r14.getPackageManager().resolveActivity(r132, 0);
        String r15 = (String) this.f10033c;
        if (r133 == null) goto L15;
        List<ResolveInfo> r12 = r14.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
        if (r12 != null) goto L9;
    L14:
        Intent r16 = new Intent("android.intent.action.VIEW", (Uri) r17.getResult());
        r16.putExtra("com.android.browser.application_id", r15);
        r16.addFlags(1073741824);
        r16.addFlags(268435456);
        r14.startActivity(r16);
        return;
    L9:
        if (r12.isEmpty() == true) goto L14;
        Intent r18 = new Intent("android.intent.action.VIEW");
        if (r18.hasExtra("android.support.customtabs.extra.SESSION") == true) goto L13;
        Bundle r22 = new Bundle();
        r22.putBinder("android.support.customtabs.extra.SESSION", null);
        r18.putExtras(r22);
    L13:
        r18.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        r18.putExtras(new Bundle());
        r18.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        r18.addFlags(1073741824);
        r18.addFlags(268435456);
        r18.setData((Uri) r17.getResult());
        AbstractC1126h.startActivity(r14, r18, null);
        return;
    L15:
        Log.e("RecaptchaActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
        zzaer.zzb(r14, r15);
        return;
    L17:
        int r134 = GenericIdpActivity.f10672F;
        Intent r135 = new Intent("android.intent.action.VIEW");
        GenericIdpActivity r142 = (GenericIdpActivity) this.f10032b;
        ResolveInfo r136 = r142.getPackageManager().resolveActivity(r135, 0);
        String r152 = (String) this.f10033c;
        if (r136 == null) goto L28;
        List<ResolveInfo> r19 = r142.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
        if (r19 != null) goto L22;
    L27:
        Intent r110 = new Intent("android.intent.action.VIEW", (Uri) r17.getResult());
        r110.putExtra("com.android.browser.application_id", r152);
        Log.i("GenericIdpActivity", "Opening IDP Sign In link in a browser window.");
        r110.addFlags(1073741824);
        r110.addFlags(268435456);
        r142.startActivity(r110);
        return;
    L22:
        if (r19.isEmpty() == true) goto L27;
        Intent r111 = new Intent("android.intent.action.VIEW");
        if (r111.hasExtra("android.support.customtabs.extra.SESSION") == true) goto L26;
        Bundle r23 = new Bundle();
        r23.putBinder("android.support.customtabs.extra.SESSION", null);
        r111.putExtras(r23);
    L26:
        r111.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        r111.putExtras(new Bundle());
        r111.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        Log.i("GenericIdpActivity", "Opening IDP Sign In link in a custom chrome tab.");
        r111.setData((Uri) r17.getResult());
        AbstractC1126h.startActivity(r142, r111, null);
        return;
    L28:
        Log.e("GenericIdpActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
        zzaer.zzb(r142, r152);
    }

    public void p(int r8, C0139v r9) {
        if (k() == false) goto L15;
        StringBuilder r02 = new StringBuilder();
        r02.append(f5.f.B(r8));
        r02.append(" SETTINGS: ack=false settings=");
        EnumMap r82 = new EnumMap(f5.o.class);
        f5.o[] r12 = f5.o.values();
        int r22 = r12.length;
        int r32 = 0;
    L5:
        if (r32 >= r22) goto L10;
        f5.o r42 = r12[r32];
        if (r9.a(r42.f12084a) == false) goto L9;
        r82.put(r42, Integer.valueOf(r9.f1320a[r42.f12084a]));
    L9:
        r32 = r32 + 1;
        goto L5
    L10:
        r02.append(r82.toString());
        String r83 = r02.toString();
        ((Logger) this.f10032b).log((Level) this.f10033c, r83);
        return;
    }

    public void q(int r22, long r32, int r52) {
        if (k() == false) goto L6;
        ((Logger) this.f10032b).log((Level) this.f10033c, f5.f.B(r22) + " WINDOW_UPDATE: streamId=" + r52 + " windowSizeIncrement=" + r32);
        return;
    }

    public void r(m.a r42) {
        C0092q r02 = (C0092q) this.f10032b;
        m.e r43 = r02.A(r42);
        ((ActionMode.Callback) r02.f648b).onDestroyActionMode(r43);
        LayoutInflaterFactory2C1170s r44 = (LayoutInflaterFactory2C1170s) this.f10033c;
        if (r44.f12445t == null) goto L6;
        r44.f12436f.getDecorView().removeCallbacks(r44.f12446u);
    L6:
        if (r44.f12444s == null) goto L11;
        r1.V r03 = r44.f12447v;
        if (r03 == null) goto L10;
        r03.b();
    L10:
        r1.V r04 = r1.N.a(r44.f12444s);
        r04.a(0.0f);
        r44.f12447v = r04;
        r04.d(new C1160i(this, 2));
    L11:
        r44.f12443r = null;
        ViewGroup r05 = r44.f12450y;
        WeakHashMap r12 = r1.N.f15274a;
        AbstractC1641B.c(r05);
        r44.y();
    }

    public boolean s(m.a r52, n.l r6) {
        ViewGroup r02 = ((LayoutInflaterFactory2C1170s) this.f10033c).f12450y;
        WeakHashMap r12 = r1.N.f15274a;
        AbstractC1641B.c(r02);
        C0092q r03 = (C0092q) this.f10032b;
        m.e r53 = r03.A(r52);
        C1590H r13 = (C1590H) r03.f651e;
        Menu r22 = (Menu) r13.get(r6);
        if (r22 != null) goto L6;
        r22 = new n.B((Context) r03.f650d, r6);
        r13.put(r6, r22);
    L6:
        return ((ActionMode.Callback) r03.f648b).onPrepareActionMode(r53, r22);
    }

    @Override // x3.G
    public void start() {
        long r02 = C1941b.f16885f;
        C3.f r22 = C3.f.f924o;
        RunnableC0079d r32 = new RunnableC0079d(this, 29);
        ((C3.g) this.f10032b).a(r22, r02, r32);
    }

    public void t(C1492d r52) {
        int r02 = r52.f14092b;
        Handler r12 = (Handler) this.f10033c;
        C2.f r22 = (C2.f) this.f10032b;
        if (r02 != 0) goto L5;
        int r32 = 14;
        r12.post(new C0(r32, r22, r52.f14091a));
        return;
    L5:
        r12.post(new I1.m(r22, r02));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r6) {
        if (r6.isSuccessful() == true) goto L6;
        Exception r62 = r6.getException();
        com.google.android.gms.common.internal.I.g(r62);
        String r63 = r62.getMessage();
        com.google.android.gms.common.internal.I.g(r63);
        return Tasks.forException(new j3.o(r63));
    L6:
        zzahs r64 = (zzahs) r6.getResult();
        String r02 = r64.zza();
        if (zzac.zzc(r02) == true) goto L9;
        List<String> r12 = zzt.zza('/').zza(r02);
        if (r12.size() == 4) goto L13;
        String r13 = null;
    L15:
        if (TextUtils.isEmpty(r13) == false) goto L19;
        return Tasks.forException(new Exception(f5.f.r("Invalid siteKey format ", r02)));
    L19:
        if (Log.isLoggable("RecaptchaHandler", 4) == false) goto L21;
        Log.i("RecaptchaHandler", "Successfully obtained site key for tenant " + ((String) this.f10032b));
    L21:
        B3.E r03 = (B3.E) this.f10033c;
        j3.v r22 = (j3.v) r03.f529f;
        C0794f r04 = (C0794f) r03.f527d;
        r04.a();
        Application r05 = (Application) r04.f9837a;
        r22.getClass();
        Task<RecaptchaTasksClient> r06 = Recaptcha.fetchTaskClient(r05, r13);
        B3.E r14 = (B3.E) this.f10033c;
        String r23 = (String) this.f10032b;
        Object r32 = r14.f524a;
        monitor-enter(r32);
        r14.f526c = r64;     // Catch: Throwable -> L26
        ((HashMap) r14.f525b).put(r23, r06);     // Catch: Throwable -> L26
        monitor-exit(r32);     // Catch: Throwable -> L26
        return r06;
    L26:
        th = move-exception;
        throw th;
    L13:
        r13 = r12.get(3);
        goto L15
    L9:
        return Tasks.forException(new j3.o(f5.f.r("No Recaptcha Enterprise siteKey configured for tenant/project ", (String) this.f10032b)));
    }

    public String toString() {
        switch(this.f10031a) {
            case 1: goto L10;
            case 10: goto L9;
            case 21: goto L7;
            default: goto L5;
        };
    L10:
        StringBuilder r02 = new StringBuilder(100);
        r02.append(this.f10033c.getClass().getSimpleName());
        r02.append('{');
        ArrayList r12 = (ArrayList) this.f10032b;
        int r22 = r12.size();
        int r32 = 0;
    L11:
        if (r32 >= r22) goto L16;
        r02.append((String) r12.get(r32));
        if (r32 >= (r22 - 1)) goto L15;
        r02.append(", ");
    L15:
        r32 = r32 + 1;
        goto L11
    L16:
        r02.append('}');
        return r02.toString();
    L5:
        return super.toString();
    L7:
        return "Bounds{lower=" + ((C1226c) this.f10032b) + " upper=" + ((C1226c) this.f10033c) + "}";
    L9:
        return "Request{url=" + ((C1211a) this.f10032b) + '}';
    }

    public C1370e u(int r52) {
        C1940a r12 = new C1940a(C1969h.b(), r52);
        C1369d r02 = ((C1370e) this.f10033c).c(r12);
        C1370e r13 = C1969h.f17071c;
    L4:
        if (((Iterator) r02.f13415b).hasNext() == false) goto L8;
        C1940a r22 = (C1940a) r02.next();
        if (r22.f16884b != r52) goto L8;
        r13 = r13.a(r22.f16883a);
        this.f10032b = ((C1370e) this.f10032b).d(r22);
        this.f10033c = ((C1370e) this.f10033c).d(r22);
    L8:
        return r13;
    }

    public void v(C1718f r11, Map r12) {
        FirebaseFirestore r02 = (FirebaseFirestore) this.f10033c;
        r02.d(r11);
        C1736x r22 = C1736x.f15583b;
        T3.A.p(r22, "Provided options must not be null.");
        x2.i r03 = r02.g;
        if (r22.f15584a == false) goto L5;
        C1278f r122 = r03.E(r12);
    L6:
        C1969h r112 = r11.f15547a;
        v3.B r04 = (v3.B) this.f10032b;
        z3.m r8 = r04.a(r112);
        C1973l r6 = (C1973l) r122.f13045a;
        z3.f r7 = (z3.f) r122.f13046b;
        if (r7 == null) goto L9;
        Object r23 = new z3.l(r112, r6, r7, r8, (List) r122.f13047c);
    L10:
        List r123 = Collections.singletonList(r23);
        D5.b.B(!r04.f16152d, "A transaction object cannot be used after its update callback has been invoked.", new Object[0]);
        r04.f16151c.addAll(r123);
        r04.f16153e.add(r112);
        return;
    L9:
        r23 = new z3.o(r112, r6, r8, (List) r122.f13047c);
        goto L10
    L5:
        B.K r24 = new B.K(1);
        Object r42 = null;
        r122 = new C1278f(r03.w(r12, new K.K(r24, C1971j.f17076c, false)), r42, Collections.unmodifiableList((ArrayList) r24.f296d));
        goto L6
    }

    public /* synthetic */ p0(int r12, Object r22, Object r32, boolean r42) {
        this.f10031a = r12;
        this.f10033c = r22;
        this.f10032b = r32;
    }

    public /* synthetic */ p0(int r12, boolean r22) {
        this.f10031a = r12;
    }

    public p0(Context r12, int r22) {
        this.f10031a = r22;
        switch(r22) {
            case 5: goto L6;
            default: goto L4;
        };
    L4:
        com.google.android.gms.common.internal.I.g(r12);
        Resources r13 = r12.getResources();
        this.f10032b = r13;
        this.f10033c = r13.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        return;
    L6:
        this.f10033c = null;
        this.f10032b = r12;
    }

    public /* synthetic */ p0(Object r22) {
        this.f10031a = 1;
        this.f10033c = r22;
        this.f10032b = new ArrayList();
    }

    public p0(GoogleApiAvailability r22) {
        this.f10031a = 3;
        this.f10032b = new SparseIntArray();
        com.google.android.gms.common.internal.I.g(r22);
        this.f10033c = r22;
    }

    public p0(B3.E r22, String r32) {
        this.f10031a = 14;
        this.f10032b = r32;
        Objects.requireNonNull(r22);
        this.f10033c = r22;
    }

    public p0(p0 r22) {
        this.f10031a = 10;
        this.f10032b = (C1211a) r22.f10032b;
        P0 r23 = (P0) r22.f10033c;
        r23.getClass();
        this.f10033c = new C2.f(r23);
    }

    public p0(Level r32) {
        this.f10031a = 7;
        Logger r02 = Logger.getLogger(f5.n.class.getName());
        v0.c.t(r32, "level");
        this.f10033c = r32;
        v0.c.t(r02, "logger");
        this.f10032b = r02;
    }

    public p0(v3.B r22, FirebaseFirestore r32) {
        this.f10031a = 22;
        r22.getClass();
        this.f10032b = r22;
        r32.getClass();
        this.f10033c = r32;
    }

    public p0(o0 r22, ScheduledFuture r32) {
        this.f10031a = 0;
        this.f10032b = r22;
        v0.c.t(r32, "future");
        this.f10033c = r32;
    }

    public p0(int r32) {
        this.f10031a = r32;
        switch(r32) {
            case 28: goto L6;
            default: goto L4;
        };
    L4:
        this.f10032b = new AtomicLong();
        this.f10033c = new AtomicLong();
        return;
    L6:
        this.f10032b = new C1370e(Collections.emptyList(), C1940a.f16881c);
        this.f10033c = new C1370e(Collections.emptyList(), C1940a.f16882d);
    }

    public p0(C1770x r22) {
        this.f10031a = 24;
        x.W r02 = androidx.compose.foundation.gestures.a.f8963b;
        this.f10032b = r22;
        this.f10033c = r02;
    }
}
