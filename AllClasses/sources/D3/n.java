package D3;

import L5.F;
import a.AbstractC0552a;
import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import n3.C1400d;
import n3.C1401e;
import n3.C1403g;
import n3.C1404h;
import s5.C1697k;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static final H1.e f1592b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final H1.e f1593c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final H1.e f1594d = null;

    /* renamed from: a, reason: collision with root package name */
    public final C1404h f1595a;

    static {
        f1592b = new H1.e("fire-global");
        f1593c = new H1.e("fire-count");
        f1594d = new H1.e("last-used-date");
    }

    public n(Context r32, String r42) {
        this.f1595a = new C1404h(r32, f5.f.r("FirebaseHeartBeat", r42));
    }

    public final synchronized long a(H1.b r12) {
        monitor-enter(this);
        long r02 = ((Long) AbstractC0552a.K(r12, f1593c, 0L)).longValue();     // Catch: Throwable -> L16
        String r22 = "";
        Set r32 = new HashSet();     // Catch: Throwable -> L16
        Iterator r42 = r12.a().entrySet().iterator();     // Catch: Throwable -> L16
        String r52 = null;
    L5:
        if (r42.hasNext() == false) goto L19;
        Map.Entry r6 = (Map.Entry) r42.next();     // Catch: Throwable -> L16
        if ((r6.getValue() instanceof Set) == false) goto L5;
        Set r7 = (Set) r6.getValue();     // Catch: Throwable -> L16
        Iterator r8 = r7.iterator();     // Catch: Throwable -> L16
    L10:
        if (r8.hasNext() == false) goto L5;
        String r9 = (String) r8.next();     // Catch: Throwable -> L16
        if (r52 == null) goto L18;
        if (r52.compareTo(r9) <= 0) goto L10;
    L18:
        r22 = ((H1.e) r6.getKey()).f2771a;     // Catch: Throwable -> L16
        r32 = r7;
        r52 = r9;
        goto L10
    L19:
        HashSet r43 = new HashSet(r32);     // Catch: Throwable -> L16
        r43.remove(r52);     // Catch: Throwable -> L16
        r12.e(AbstractC0552a.X(r22), r43);     // Catch: Throwable -> L16
        long r03 = r02 - 1;     // Catch: Throwable -> L16
        r12.d(f1593c, Long.valueOf(r03));     // Catch: Throwable -> L16
        monitor-exit(this);
        return r03;
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized void b() {
        monitor-enter(this);
        this.f1595a.a(new k(this, 0));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized ArrayList c() {
        monitor-enter(this);
        ArrayList r02 = new ArrayList();     // Catch: Throwable -> L11
        String r12 = d(System.currentTimeMillis());     // Catch: Throwable -> L11
        C1404h r22 = this.f1595a;     // Catch: Throwable -> L11
        r22.getClass();     // Catch: Throwable -> L11
        C1400d r32 = new C1400d(r22, null);     // Catch: Throwable -> L11
        Iterator r23 = ((Map) F.B(C1697k.f15469a, r32)).entrySet().iterator();     // Catch: Throwable -> L11
    L5:
        if (r23.hasNext() == false) goto L13;
        Map.Entry r33 = (Map.Entry) r23.next();     // Catch: Throwable -> L11
        if ((r33.getValue() instanceof Set) == false) goto L5;
        HashSet r42 = new HashSet((Set) r33.getValue());     // Catch: Throwable -> L11
        r42.remove(r12);     // Catch: Throwable -> L11
        if (r42.isEmpty() == true) goto L5;
        r02.add(new a(((H1.e) r33.getKey()).f2771a, new ArrayList(r42)));     // Catch: Throwable -> L11
        goto L5
    L13:
        l(System.currentTimeMillis());     // Catch: Throwable -> L11
        monitor-exit(this);
        return r02;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized String d(long r42) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        String r43 = i.j(i.l(i.m(i.k(new Date(r42)), i.n())), i.o());     // Catch: Throwable -> L8
        monitor-exit(this);
        return r43;
    L10:
        String r44 = new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(r42));     // Catch: Throwable -> L8
        monitor-exit(this);
        return r44;
    }

    public final synchronized H1.e e(H1.b r42, String r52) {
        monitor-enter(this);
        Iterator r43 = r42.a().entrySet().iterator();     // Catch: Throwable -> L16
    L5:
        if (r43.hasNext() == false) goto L18;
        Map.Entry r02 = (Map.Entry) r43.next();     // Catch: Throwable -> L16
        if ((r02.getValue() instanceof Set) == false) goto L5;
        Iterator r12 = ((Set) r02.getValue()).iterator();     // Catch: Throwable -> L16
    L10:
        if (r12.hasNext() == false) goto L5;
        if (r52.equals((String) r12.next()) == false) goto L10;
        H1.e r44 = AbstractC0552a.X(((H1.e) r02.getKey()).f2771a);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r44;
    L18:
        monitor-exit(this);
        return null;
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean f(long r12, long r32) {
        monitor-enter(this);
        boolean r13 = d(r12).equals(d(r32));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r13;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void g() {
        monitor-enter(this);
        String r02 = d(System.currentTimeMillis());     // Catch: Throwable -> L6
        this.f1595a.a(new m(0, this, r02));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void h(H1.b r42, String r52) {
        monitor-enter(this);
        H1.e r02 = e(r42, r52);     // Catch: Throwable -> L10
        if (r02 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        HashSet r12 = new HashSet((Collection) AbstractC0552a.K(r42, r02, new HashSet()));     // Catch: Throwable -> L10
        r12.remove(r52);     // Catch: Throwable -> L10
        if (r12.isEmpty() == false) goto L12;
        r42.c(r02);     // Catch: Throwable -> L10
    L13:
        monitor-exit(this);
        return;
    L12:
        r42.e(r02, r12);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean i(long r22) {
        monitor-enter(this);
        boolean r23 = j(f1592b, r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r23;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean j(H1.e r6, long r7) {
        monitor-enter(this);
        C1404h r02 = this.f1595a;     // Catch: Throwable -> L12
        r02.getClass();     // Catch: Throwable -> L12
        kotlin.jvm.internal.l.g(r6, "key");     // Catch: Throwable -> L12
        C1401e r12 = new C1401e(r02, r6, null);     // Catch: Throwable -> L12
        C1697k r03 = C1697k.f15469a;     // Catch: Throwable -> L12
        if (f(((Long) F.B(r03, r12)).longValue(), r7) == false) goto L8;
        monitor-exit(this);
        return false;
    L8:
        C1404h r13 = this.f1595a;     // Catch: Throwable -> L12
        Long r72 = Long.valueOf(r7);     // Catch: Throwable -> L12
        r13.getClass();     // Catch: Throwable -> L12
        H1.b r62 = (H1.b) F.B(r03, new C1403g(r13, r6, r72, null));     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void k(String r32, long r42) {
        monitor-enter(this);
        String r43 = d(r42);     // Catch: Throwable -> L6
        H1.e r52 = AbstractC0552a.X(r32);     // Catch: Throwable -> L6
        this.f1595a.a(new j(this, r43, r32, r52));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void l(final long r32) {
        monitor-enter(this);
        this.f1595a.a(new l(r32));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
