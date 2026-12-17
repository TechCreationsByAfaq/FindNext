package x2;

import B.O;
import C3.o;
import C3.v;
import E0.AbstractC0192i;
import K.K;
import M1.DialogInterfaceOnCancelListenerC0342i;
import O5.C0375a;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import P5.t;
import S.C0464d;
import T3.C0519a;
import T3.C0521b;
import T3.F;
import T3.H;
import T3.s0;
import T3.t0;
import Y0.m;
import a.AbstractC0552a;
import a4.C0658a;
import android.content.ClipData;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.B;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import androidx.lifecycle.a0;
import androidx.profileinstaller.ProfileInstallReceiver;
import c3.C0803o;
import c4.C0806c;
import c5.p0;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.internal.mlkit_code_scanner.zzoz;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.mlkit.vision.codescanner.internal.GmsBarcodeScanningDelegateActivity;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.z0;
import e5.B0;
import e5.R0;
import e5.RunnableC1023a;
import e5.Y0;
import f.C1100a;
import f.InterfaceC1101b;
import f4.C1112a;
import f4.C1113b;
import i.C1169r;
import i.LayoutInflaterFactory2C1170s;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import k2.C1262h;
import k2.InterfaceC1257c;
import kotlin.jvm.internal.y;
import l0.C1278f;
import l2.InterfaceC1298b;
import m3.C1369d;
import m3.C1370e;
import n.C1385e;
import n.x;
import o.I0;
import o.InterfaceC1454l;
import o1.InterfaceC1489a;
import o5.C1514n;
import p5.AbstractC1545k;
import r.AbstractC1605n;
import r.C1604m;
import r1.C1649g;
import r1.C1662u;
import r1.InterfaceC1645c;
import s.AbstractC1670a;
import s5.InterfaceC1690d;
import t3.AbstractC1723k;
import t3.AbstractC1725m;
import t3.C1712A;
import t3.C1713a;
import t3.C1718f;
import t3.C1724l;
import t3.C1730r;
import t5.EnumC1740a;
import u.C1745D;
import u.InterfaceC1744C;
import u.InterfaceC1765s;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import v3.u;
import v3.w;
import v3.z;
import x0.C1927p;
import x0.C1928q;
import x0.r;
import y3.AbstractC1976o;
import y3.C1967f;
import y3.C1969h;
import y3.C1971j;
import y3.C1973l;
import z3.n;

/* loaded from: classes.dex */
public final class i implements InterfaceC0862w, B, InterfaceC1101b, InterfaceC0382h, T5.b, U1.d, B0, Y0, x, InterfaceC1298b, Continuation, I0, n.j, InterfaceC1489a, InterfaceC1645c, InterfaceC1765s {

    /* renamed from: c, reason: collision with root package name */
    public static i f16849c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16850a;

    /* renamed from: b, reason: collision with root package name */
    public Object f16851b;

    public /* synthetic */ i(int r12, boolean r22) {
        this.f16850a = r12;
    }

    public static t0 F(C0803o r6) {
        int r02 = (r6.f9859b / 1000) * 1000;
        s0 r12 = t0.T();
        z0 r22 = A0.A();
        r22.f();
        A0.v((A0) r22.f10708b, r6.f9858a);
        r22.f();
        A0.w((A0) r22.f10708b, r02);
        r12.f();
        t0.v((t0) r12.f10708b, (A0) r22.b());
        return (t0) r12.b();
    }

    public static synchronized i J(Context r12) {
        monitor-enter(i.class);
        i r13 = L(r12.getApplicationContext());     // Catch: Throwable -> L7
        monitor-exit(i.class);
        return r13;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized i L(Context r22) {
        monitor-enter(i.class);
        i r12 = f16849c;     // Catch: Throwable -> L11
        if (r12 == null) goto L8;
        monitor-exit(i.class);
        return r12;
    L8:
        i r13 = new i(r22);     // Catch: Throwable -> L11
        f16849c = r13;     // Catch: Throwable -> L11
        monitor-exit(i.class);
        return r13;
    L11:
        th = move-exception;
        throw th;
    }

    public X A(Class r52) {
        kotlin.jvm.internal.e r53 = y.a(r52);
        Class r12 = r53.f12973a;
        kotlin.jvm.internal.l.g(r12, "jClass");
        String r22 = null;
        if (r12.isAnonymousClass() == false) goto L6;
    L20:
        if (r22 == null) goto L24;
        String r02 = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(r22);
        return ((O) this.f16851b).y(r53, r02);
    L24:
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    L6:
        if (r12.isLocalClass() == true) goto L20;
        boolean r03 = r12.isArray();
        HashMap r32 = kotlin.jvm.internal.e.f12971c;
        if (r03 == false) goto L17;
        Class<?> r04 = r12.getComponentType();
        if (r04.isPrimitive() == false) goto L15;
        String r05 = (String) r32.get(r04.getName());
        if (r05 == null) goto L15;
        r22 = r05.concat("Array");
    L15:
        if (r22 != null) goto L20;
        r22 = "kotlin.Array";
        goto L20
    L17:
        r22 = (String) r32.get(r12.getName());
        if (r22 != null) goto L20;
        r22 = r12.getCanonicalName();
        goto L20
    }

    public PackageInfo B(int r22, String r32) {
        return ((Context) this.f16851b).getPackageManager().getPackageInfo(r32, r22);
    }

    public C1370e C(int r7) {
        z r02 = ((v3.x) this.f16851b).b();
        v3.y r12 = (v3.y) r02.g.get(Integer.valueOf(r7));
        if (r12 != null) goto L5;
    L7:
        C1370e r13 = C1969h.f17071c;
        HashMap r22 = r02.f16267d;
        if (r22.containsKey(Integer.valueOf(r7)) == false) goto L24;
        Iterator r72 = ((List) r22.get(Integer.valueOf(r7))).iterator();
    L11:
        if (r72.hasNext() == false) goto L24;
        u r23 = (u) r72.next();
        HashMap r32 = r02.f16266c;
        if (r32.containsKey(r23) == false) goto L11;
        C1370e r24 = ((w) r32.get(r23)).f16253c.f16166e;
        if (r13.f13416a.size() < r24.f13416a.size()) goto L18;
        r24 = r13;
        r13 = r24;
    L18:
        Iterator r14 = r13.iterator();
    L19:
        C1369d r33 = (C1369d) r14;
        if (((Iterator) r33.f13415b).hasNext() == false) goto L22;
        r24 = r24.a(r33.next());
        goto L19
    L22:
        r13 = r24;
    L24:
        return r13;
    L5:
        if (r12.f16263b == false) goto L7;
        return C1969h.f17071c.a(r12.f16262a);
    }

    public t0 D(Object r12, K r13) {
        boolean r02 = true;
        boolean r14 = r12 instanceof Map;
        C1971j r22 = (C1971j) r13.f3188d;
        B.K r32 = (B.K) r13.f3187c;
        int r52 = 0;
        if (r14 == false) goto L41;
        Map r122 = (Map) r12;
        if (r122.isEmpty() == false) goto L11;
        if (r22 != null) goto L8;
    L10:
        s0 r123 = t0.T();
        r123.l(H.w());
        return (t0) r123.b();
    L8:
        if (r22.h() == true) goto L10;
        ((HashSet) r32.f295c).add(r22);
        goto L10
    L11:
        F r15 = H.B();
        Iterator r124 = r122.entrySet().iterator();
    L13:
        if (r124.hasNext() == false) goto L38;
        Map.Entry r6 = (Map.Entry) r124.next();
        if ((r6.getKey() instanceof String) == false) goto L37;
        String r7 = (String) r6.getKey();
        Object r62 = r6.getValue();
        if (r22 != null) goto L19;
        C1971j r8 = null;
    L20:
        K r9 = new K(r32, r8, false);
        if (r7.isEmpty() == true) goto L35;
        if (r9.j() == true) goto L25;
    L31:
        t0 r63 = D(r62, r9);
        if (r63 == null) goto L13;
        r15.h(r63, r7);
        goto L13
    L25:
        if (r7.startsWith("__") == false) goto L31;
        if (r7.endsWith("__") == false) goto L31;
        throw r9.g("Document fields cannot begin and end with \"__\"");
    L35:
        throw r9.g("Document fields must not be empty");
    L19:
        r8 = (C1971j) r22.a(r7);
        goto L20
    L37:
        throw r13.g(String.format("Non-String Map key (%s) is not allowed", new Object[]{r6.getValue()}));
    L38:
        s0 r125 = t0.T();
        r125.j(r15);
        return (t0) r125.b();
    L41:
        if ((r12 instanceof AbstractC1725m) == false) goto L74;
        AbstractC1725m r126 = (AbstractC1725m) r12;
        if (r13.j() == false) goto L73;
        if (r22 == null) goto L71;
        if ((r126 instanceof AbstractC1723k) == false) goto L61;
        int r127 = r32.f294b;
        if (r127 != 2) goto L51;
        ((HashSet) r32.f295c).add(r22);
    L63:
        return null;
    L51:
        if (r127 != 3) goto L59;
        if (r22.f17066a.size() > 0) goto L56;
        r02 = false;
    L56:
        D5.b.B(r02, "FieldValue.delete() at the top level should have already been handled.", new Object[0]);
        throw r13.g("FieldValue.delete() can only appear at the top level of your update data");
    L59:
        throw r13.g("FieldValue.delete() can only be used with update() and set() with SetOptions.merge()");
    L61:
        if ((r126 instanceof C1724l) == false) goto L64;
        ((ArrayList) r32.f296d).add(new z3.g(r22, n.f17158a));
        goto L63
    L64:
        SecureRandom r132 = v.f960a;
        if (r126 != null) goto L67;
        String r128 = "null";
    L68:
        D5.b.r("Unknown FieldValue type: %s", new Object[]{r128});
        throw null;
    L67:
        r128 = r126.getClass().getName();
        goto L68
    L71:
        throw r13.g(r126.a().concat("() is not currently supported inside arrays"));
    L73:
        throw r13.g(r126.a().concat("() can only be used with set() and update()"));
    L74:
        if (r22 == null) goto L77;
        ((HashSet) r32.f295c).add(r22);
    L77:
        if ((r12 instanceof List) == true) goto L79;
        if (r12 != null) goto L97;
        s0 r129 = t0.T();
        r129.f();
        t0.C((t0) r129.f10708b);
        return (t0) r129.b();
    L97:
        if ((r12 instanceof Integer) == false) goto L100;
        s0 r133 = t0.T();
        long r03 = ((Integer) r12).intValue();
        r133.f();
        t0.E((t0) r133.f10708b, r03);
        return (t0) r133.b();
    L100:
        if ((r12 instanceof Long) == false) goto L103;
        s0 r134 = t0.T();
        long r04 = ((Long) r12).longValue();
        r134.f();
        t0.E((t0) r134.f10708b, r04);
        return (t0) r134.b();
    L103:
        if ((r12 instanceof Float) == false) goto L106;
        s0 r135 = t0.T();
        r135.i(((Float) r12).doubleValue());
        return (t0) r135.b();
    L106:
        if ((r12 instanceof Double) == false) goto L109;
        s0 r136 = t0.T();
        r136.i(((Double) r12).doubleValue());
        return (t0) r136.b();
    L109:
        if ((r12 instanceof Boolean) == false) goto L112;
        s0 r137 = t0.T();
        boolean r1210 = ((Boolean) r12).booleanValue();
        r137.f();
        t0.D((t0) r137.f10708b, r1210);
        return (t0) r137.b();
    L112:
        if ((r12 instanceof String) == false) goto L115;
        s0 r138 = t0.T();
        r138.m((String) r12);
        return (t0) r138.b();
    L115:
        if ((r12 instanceof Date) == false) goto L118;
        return F(new C0803o((Date) r12));
    L118:
        if ((r12 instanceof C0803o) == false) goto L121;
        return F((C0803o) r12);
    L121:
        if ((r12 instanceof C1730r) == false) goto L124;
        C1730r r1211 = (C1730r) r12;
        s0 r139 = t0.T();
        C1112a r05 = C1113b.A();
        r05.f();
        C1113b.v((C1113b) r05.f10708b, r1211.f15577a);
        r05.f();
        C1113b.w((C1113b) r05.f10708b, r1211.f15578b);
        r139.f();
        t0.z((t0) r139.f10708b, (C1113b) r05.b());
        return (t0) r139.b();
    L124:
        if ((r12 instanceof C1713a) == false) goto L127;
        s0 r1310 = t0.T();
        AbstractC0911k r1212 = ((C1713a) r12).f15537a;
        r1310.f();
        t0.x((t0) r1310.f10708b, r1212);
        return (t0) r1310.b();
    L127:
        if ((r12 instanceof C1718f) == false) goto L137;
        C1718f r1213 = (C1718f) r12;
        C1967f r06 = (C1967f) this.f16851b;
        String r16 = r06.f17068b;
        String r23 = r06.f17067a;
        FirebaseFirestore r33 = r1213.f15548b;
        if (r33 == null) goto L135;
        C1967f r34 = r33.f10683c;
        if (r34.equals(r06) == true) goto L135;
        throw r13.g("Document reference is for database " + r34.f17067a + "/" + r34.f17068b + " but should be for database " + r23 + "/" + r16);
    L135:
        s0 r1311 = t0.T();
        String r1214 = "projects/" + r23 + "/databases/" + r16 + "/documents/" + r1213.f15547a.f17072a.c();
        r1311.f();
        t0.y((t0) r1311.f10708b, r1214);
        return (t0) r1311.b();
    L137:
        if ((r12 instanceof C1712A) == false) goto L145;
        F r17 = H.B();
        r17.h(AbstractC1976o.f17095f, "__type__");
        double[] r1215 = ((C1712A) r12).f15536a;
        ArrayList r24 = new ArrayList(r1215.length);
    L140:
        if (r52 >= r1215.length) goto L142;
        r24.add(r52, Double.valueOf(r1215[r52]));
        r52 = r52 + 1;
        goto L140
    L142:
        r17.h(D(r24, r13), "value");
        s0 r1216 = t0.T();
        r1216.j(r17);
        return (t0) r1216.b();
    L145:
        if (r12.getClass().isArray() == true) goto L149;
        SecureRandom r07 = v.f960a;
        throw r13.g("Unsupported type: ".concat(r12.getClass().getName()));
    L149:
        throw r13.g("Arrays are not supported; use a List instead");
    L79:
        if (r13.f3186b == true) goto L81;
    L85:
        C0519a r1312 = C0521b.B();
        Iterator r1217 = ((List) r12).iterator();
    L87:
        if (r1217.hasNext() == false) goto L92;
        t0 r18 = D(r1217.next(), new K(r32, null, true));
        if (r18 != null) goto L91;
        s0 r19 = t0.T();
        r19.f();
        t0.C((t0) r19.f10708b);
        r18 = (t0) r19.b();
    L91:
        r1312.f();
        C0521b.v((C0521b) r1312.f10708b, r18);
        goto L87
    L92:
        s0 r1218 = t0.T();
        r1218.h(r1312);
        return (t0) r1218.b();
    L81:
        if (r32.f294b == 5) goto L85;
        throw r13.g("Nested arrays are not supported");
    }

    public C1278f E(Map r52) {
        B.K r02 = new B.K(2);
        Map r53 = r52;
        C1973l r54 = w(r53, new K(r02, C1971j.f17076c, false));
        HashSet r12 = (HashSet) r02.f295c;
        ArrayList r03 = (ArrayList) r02.f296d;
        return new C1278f(r54, new z3.f(r12), Collections.unmodifiableList(r03));
    }

    public K G(p0 r36, E0.B r37) {
        ArrayList r22 = (ArrayList) r36.f10032b;
        C1604m r12 = new C1604m(r22.size());
        int r32 = r22.size();
        int r52 = 0;
    L3:
        if (r52 >= r32) goto L19;
        r r6 = (r) r22.get(r52);
        long r7 = r6.f16762a;
        C1604m r10 = (C1604m) this.f16851b;
        int r72 = AbstractC1670a.b(r10.f15035b, r10.f15037d, r7);
        if (r72 < 0) goto L8;
        Object r73 = r10.f15036c[r72];
        if (r73 == AbstractC1605n.f15038a) goto L8;
    L9:
        C1928q r74 = (C1928q) r73;
        if (r74 != null) goto L12;
        long r75 = r6.f16763b;
        long r24 = r75;
        long r26 = r6.f16765d;
        boolean r28 = false;
    L13:
        ArrayList r11 = r6.f16769i;
        long r112 = r6.j;
        long r113 = r6.f16770k;
        long r114 = r6.f16762a;
        r12.g(r114, new C1927p(r114, r6.f16763b, r6.f16765d, r6.f16766e, r6.f16767f, r24, r26, r28, r6.g, r11, r112, r113));
        long r115 = r6.f16762a;
        boolean r76 = r6.f16766e;
        if (r76 == false) goto L16;
        int r20 = r52;
        ArrayList r21 = r22;
        int r222 = r32;
        r10.g(r115, new C1928q(r6.f16763b, r6.f16764c, r76));
    L17:
        r52 = r20 + 1;
        r22 = r21;
        r32 = r222;
        goto L3
    L16:
        r21 = r22;
        r222 = r32;
        r20 = r52;
        r10.h(r115);
        goto L17
    L12:
        long r116 = r37.I(r74.f16760b);
        long r13 = r74.f16759a;
        r28 = r74.f16761c;
        r26 = r116;
        r24 = r13;
    L8:
        r73 = null;
        goto L9
    L19:
        return new K(r12, r36);
    }

    public int H() {
        ArrayList r02 = (ArrayList) this.f16851b;
        if (r02.size() <= 0) goto L20;
        int r22 = ((Number) r02.get(0)).intValue();
    L6:
        if (r02.isEmpty() == true) goto L19;
        if (((Number) r02.get(0)).intValue() != r22) goto L19;
        r02.set(0, AbstractC1545k.A0(r02));
        r02.remove(r02.size() - 1);
        int r32 = r02.size();
        int r42 = r02.size() >>> 1;
        int r52 = 0;
    L10:
        if (r52 >= r42) goto L6;
        int r6 = ((Number) r02.get(r52)).intValue();
        int r7 = (r52 + 1) * 2;
        int r8 = r7 - 1;
        int r9 = ((Number) r02.get(r8)).intValue();
        if (r7 >= r32) goto L17;
        int r10 = ((Number) r02.get(r7)).intValue();
        if (r10 <= r9) goto L17;
        if (r10 <= r6) goto L6;
        r02.set(r52, Integer.valueOf(r10));
        r02.set(r7, Integer.valueOf(r6));
        r52 = r7;
    L17:
        if (r9 <= r6) goto L6;
        r02.set(r52, Integer.valueOf(r9));
        r02.set(r8, Integer.valueOf(r6));
        r52 = r8;
    L19:
        return r22;
    L20:
        C0464d.x("Set is empty");
        throw null;
    }

    public void I(boolean r32) {
        R0 r02 = (R0) this.f16851b;
        r02.f11431c0.c(r02.f11413H, r32);
    }

    public synchronized void K() {
        monitor-enter(this);
        C1930b r02 = (C1930b) this.f16851b;     // Catch: Throwable -> L13
        ReentrantLock r12 = r02.f16831a;     // Catch: Throwable -> L13
        r12.lock();     // Catch: Throwable -> L13
        r02.f16832b.edit().clear().apply();     // Catch: Throwable -> L8
        r12.unlock();     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        r12.unlock();     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @Override // r1.InterfaceC1645c
    public C1649g a() {
        return new C1649g(new L3.c(AbstractC0192i.e((ContentInfo.Builder) this.f16851b)));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0862w
    public void accept(Object r32, Object r42) {
        C2.h r02 = new C2.h(1, (TaskCompletionSource) r42);
        C2.e r33 = (C2.e) ((C2.j) r32).getService();
        C2.a r43 = (C2.a) this.f16851b;
        Parcel r12 = r33.zaa();
        zac.zad(r12, r02);
        zac.zac(r12, r43);
        zac.zad(r12, null);
        r33.zac(2, r12);
    }

    @Override // n.x
    public void b(n.l r10, boolean r11) {
        n.l r02 = r10.k();
        int r12 = 0;
        if (r02 == r10) goto L5;
        boolean r32 = true;
    L6:
        if (r32 == false) goto L8;
        r10 = r02;
    L8:
        LayoutInflaterFactory2C1170s r42 = (LayoutInflaterFactory2C1170s) this.f16851b;
        C1169r[] r52 = r42.f12415J;
        if (r52 == null) goto L11;
        int r6 = r52.length;
    L12:
        if (r12 >= r6) goto L19;
        C1169r r7 = r52[r12];
        if (r7 == null) goto L18;
        if (r7.f12395h != r10) goto L18;
    L20:
        if (r7 == null) goto L30;
        if (r32 == false) goto L23;
        r42.f(r7.f12389a, r7, r02);
        r42.h(r7, true);
        return;
    L23:
        r42.h(r7, r11);
        return;
    L30:
        return;
    L18:
        r12 = r12 + 1;
        goto L12
    L19:
        r7 = null;
        goto L20
    L11:
        r6 = 0;
        goto L12
    L5:
        r32 = false;
        goto L6
    }

    @Override // U1.d
    public void c(int r42, Serializable r52) {
        switch(r42) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L3;
            case 10: goto L5;
            case 11: goto L4;
            default: goto L3;
        };
    L3:
        String r02 = "";
    L15:
        if (r42 != 6) goto L17;
    L21:
        Log.e("ProfileInstaller", r02, (Throwable) r52);
    L22:
        ((ProfileInstallReceiver) this.f16851b).setResultCode(r42);
        return;
    L17:
        if (r42 == 7) goto L21;
        if (r42 == 8) goto L21;
        Log.d("ProfileInstaller", r02);
        goto L22
    L4:
        r02 = "RESULT_DELETE_SKIP_FILE_SUCCESS";
        goto L15
    L5:
        r02 = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
        goto L15
    L6:
        r02 = "RESULT_PARSE_EXCEPTION";
        goto L15
    L7:
        r02 = "RESULT_IO_EXCEPTION";
        goto L15
    L8:
        r02 = "RESULT_BASELINE_PROFILE_NOT_FOUND";
        goto L15
    L9:
        r02 = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
        goto L15
    L10:
        r02 = "RESULT_NOT_WRITABLE";
        goto L15
    L11:
        r02 = "RESULT_UNSUPPORTED_ART_VERSION";
        goto L15
    L12:
        r02 = "RESULT_ALREADY_INSTALLED";
        goto L15
    L13:
        r02 = "RESULT_INSTALL_SUCCESS";
        goto L15
    }

    @Override // o1.InterfaceC1489a
    public void close() {
        ContentProviderClient r02 = (ContentProviderClient) this.f16851b;
        if (r02 == null) goto L6;
        r02.release();
        return;
    }

    @Override // o1.InterfaceC1489a
    public Cursor d(Uri r9, String[] r10, String[] r11) {
        ContentProviderClient r02 = (ContentProviderClient) this.f16851b;
        if (r02 != null) goto L11;
        return null;
    L11:
        return r02.query(r9, r10, "query = ?", r11, null, null);
    L8:
        e = move-exception;
        Log.w("FontsProvider", "Unable to query the content provider", e);
        return null;
    }

    @Override // r1.InterfaceC1645c
    public void e(Bundle r22) {
        AbstractC0192i.x((ContentInfo.Builder) this.f16851b, r22);
    }

    @Override // f.InterfaceC1101b
    public void f(Object r52) {
        switch(this.f16850a) {
            case 6: goto L16;
            default: goto L4;
        };
    L4:
        C1100a r53 = (C1100a) r52;
        Intent r02 = r53.f11869b;
        if (r53.f11868a != (-1)) goto L10;
        if (r02 == null) goto L10;
        if (r02.hasExtra("extra_barcode_result") == false) goto L10;
        byte[] r54 = r02.getByteArrayExtra("extra_barcode_result");
        I.g(r54);
        C0806c.c(new C0658a(new C.y((zzoz) AbstractC1816w.d(r54, zzoz.CREATOR), 11)), 0);
    L14:
        ((GmsBarcodeScanningDelegateActivity) this.f16851b).finish();
        return;
    L10:
        int r55 = 13;
        if (r02 == null) goto L13;
        r55 = r02.getIntExtra("extra_error_code", 13);
    L13:
        C0806c.c(null, r55);
        goto L14
    L16:
        C1100a r56 = (C1100a) r52;
        M1.z r03 = (M1.z) this.f16851b;
        M1.w r12 = (M1.w) r03.f4038w.pollFirst();
        if (r12 != null) goto L19;
        Log.w("FragmentManager", "No Activities were started for result for " + this);
        return;
    L19:
        O r04 = r03.f4020c;
        String r32 = r12.f4007a;
        M1.l r05 = r04.q(r32);
        if (r05 != null) goto L22;
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + r32);
        return;
    L22:
        r05.o(r12.f4008b, r56.f11868a, r56.f11869b);
    }

    @Override // o.I0
    public void g(n.l r12, n.n r22) {
        ((n.f) this.f16851b).f13489f.removeCallbacksAndMessages(r12);
    }

    @Override // u.InterfaceC1765s
    public InterfaceC1744C get(int r12) {
        return (C1745D) this.f16851b;
    }

    @Override // l2.InterfaceC1298b
    public Object h() {
        C1262h r02 = (C1262h) ((InterfaceC1257c) this.f16851b);
        long r12 = r02.f12904b.b() - r02.f12906d.f12891d;
        SQLiteDatabase r03 = r02.b();
        r03.beginTransaction();
        int r13 = r03.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(r12)});     // Catch: Throwable -> L6
        r03.setTransactionSuccessful();     // Catch: Throwable -> L6
        r03.endTransaction();
        return Integer.valueOf(r13);
    L6:
        th = move-exception;
        r03.endTransaction();
        throw th;
    }

    @Override // n.x
    public boolean i(n.l r32) {
        if (r32 != r32.k()) goto L13;
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) this.f16851b;
        if (r02.f12409D == false) goto L14;
        Window.Callback r12 = r02.f12436f.getCallback();
        if (r12 != null) goto L9;
        return true;
    L9:
        if (r02.f12417O == true) goto L16;
        r12.onMenuOpened(108, r32);
        return true;
    L16:
        return true;
    L14:
        return true;
    L13:
        return true;
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [B5.e, u5.i] */
    @Override // O5.InterfaceC0382h
    public Object k(InterfaceC0383i r7, InterfaceC1690d r8) {
        if ((r8 instanceof C0375a) == false) goto L7;
        C0375a r02 = (C0375a) r8;
        int r12 = r02.f4684d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4684d = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f4682b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4684d;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        t r72 = r02.f4681a;
        K2.h.R(r82);     // Catch: Throwable -> L14
    L26:
        r72.releaseIntercepted();
        return r32;
    L14:
        Throwable th = th;
    L31:
        r72.releaseIntercepted();
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r82);
        t r83 = new t(r7, r02.getContext());
        r02.f4681a = r83;     // Catch: Throwable -> L29
        r02.f4684d = 1;     // Catch: Throwable -> L29
        Object r73 = ((AbstractC1789i) this.f16851b).invoke(r83, r02);     // Catch: Throwable -> L29
        if (r73 == r13) goto L23;
        r73 = r32;
    L23:
        if (r73 != r13) goto L25;
        return r13;
    L25:
        r72 = r83;
    L29:
        th = move-exception;
        th = th;
        r72 = r83;
    L7:
        r02 = new C0375a(this, r8);
        goto L8
    }

    @Override // e5.B0
    public void m() {
        ((AtomicLong) this.f16851b).getAndAdd(1);
    }

    @Override // n.j
    public boolean o(n.l r12, MenuItem r22) {
        InterfaceC1454l r13 = ((ActionMenuView) this.f16851b).f8813E;
        if (r13 == null) goto L9;
        Iterator r14 = ((CopyOnWriteArrayList) ((Toolbar) ((C.y) r13).f877b).L.f877b).iterator();
        if (r14.hasNext() == true) goto L8;
        return false;
    L8:
        throw S0.r.o(r14);
    L9:
        return false;
    }

    @Override // n.j
    public void p(n.l r22) {
        C2.f r02 = ((ActionMenuView) this.f16851b).f8819z;
        if (r02 == null) goto L6;
        r02.p(r22);
        return;
    }

    @Override // U1.d
    public void q() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // o.I0
    public void r(n.l r10, n.n r11) {
        n.f r02 = (n.f) this.f16851b;
        C1385e r22 = null;
        r02.f13489f.removeCallbacksAndMessages(null);
        ArrayList r12 = r02.f13491m;
        int r32 = r12.size();
        int r42 = 0;
    L4:
        if (r42 >= r32) goto L9;
        if (r10 == ((C1385e) r12.get(r42)).f13478b) goto L10;
        r42 = r42 + 1;
    L10:
        if (r42 != (-1)) goto L12;
        return;
    L12:
        int r43 = r42 + 1;
        if (r43 >= r12.size()) goto L15;
        r22 = (C1385e) r12.get(r43);
    L15:
        r02.f13489f.postAtTime(new RunnableC1023a(this, r22, r11, r10, 4), r10, SystemClock.uptimeMillis() + 200);
        return;
    L9:
        r42 = -1;
        goto L10
    }

    @Override // r1.InterfaceC1645c
    public void s(Uri r22) {
        AbstractC0192i.w((ContentInfo.Builder) this.f16851b, r22);
    }

    @Override // androidx.lifecycle.B
    public void t(Object r42) {
        if (((InterfaceC0703t) r42) == null) goto L9;
        DialogInterfaceOnCancelListenerC0342i r43 = (DialogInterfaceOnCancelListenerC0342i) this.f16851b;
        if (r43.f3927Z == false) goto L10;
        r43.getClass();
        throw new IllegalStateException("Fragment " + r43 + " did not return a View from onCreateView() or this was called before onCreateView().");
    L10:
        return;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r42) {
        boolean r02 = r42.isSuccessful();
        AbstractC0552a r12 = (AbstractC0552a) this.f16851b;
        if (r02 == true) goto L7;
        Exception r43 = r42.getException();
        I.g(r43);
        Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + r43.getMessage() + "\n\n Failing open with a fake token.");
        return r12.Z("NO_RECAPTCHA");
    L7:
        return r12.Z((String) r42.getResult());
    }

    @Override // r1.InterfaceC1645c
    public void u(int r22) {
        AbstractC0192i.v((ContentInfo.Builder) this.f16851b, r22);
    }

    public void v(int r52) {
        ArrayList r02 = (ArrayList) this.f16851b;
        if (r02.isEmpty() == false) goto L5;
    L9:
        int r12 = r02.size();
        r02.add(Integer.valueOf(r52));
    L10:
        if (r12 <= 0) goto L14;
        int r22 = ((r12 + 1) >>> 1) - 1;
        int r32 = ((Number) r02.get(r22)).intValue();
        if (r52 <= r32) goto L14;
        r02.set(r12, Integer.valueOf(r32));
        r12 = r22;
    L14:
        r02.set(r12, Integer.valueOf(r52));
        return;
    L5:
        if (((Number) r02.get(0)).intValue() != r52) goto L7;
        return;
    L7:
        if (((Number) r02.get(r02.size() - 1)).intValue() != r52) goto L9;
    }

    public C1973l w(Map r32, K r42) {
        if (r32.getClass().isArray() == true) goto L11;
        t0 r43 = D(o.b(r32, C3.n.f940d), r42);
        if (r43.R() == 11) goto L7;
        SecureRandom r02 = v.f960a;
        throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was of type: ".concat(r32.getClass().getName()));
    L7:
        return new C1973l(r43);
    L11:
        throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was an array");
    }

    public void x(byte r22) {
        ((Parcel) this.f16851b).writeByte(r22);
    }

    public void y(float r22) {
        ((Parcel) this.f16851b).writeFloat(r22);
    }

    public void z(long r9) {
        long r02 = m.b(r9);
        byte r52 = 0;
        if (Y0.n.a(r02, 0) == false) goto L6;
    L11:
        x(r52);
        if (Y0.n.a(m.b(r9), 0) == true) goto L15;
        y(m.c(r9));
        return;
    L15:
        return;
    L6:
        if (Y0.n.a(r02, 4294967296L) == false) goto L9;
        r52 = 1;
        goto L11
    L9:
        if (Y0.n.a(r02, 8589934592L) == false) goto L11;
        r52 = 2;
        goto L11
    }

    public /* synthetic */ i(C2.i r12, C2.a r22) {
        this.f16850a = 1;
        this.f16851b = r22;
    }

    public /* synthetic */ i(Object r12, int r22) {
        this.f16850a = r22;
        this.f16851b = r12;
    }

    public i(Context r22) {
        this.f16850a = 0;
        C1930b r23 = C1930b.a(r22);
        this.f16851b = r23;
        r23.b();
        r23.c();
    }

    public i(boolean r22) {
        this.f16850a = 3;
        this.f16851b = new AtomicBoolean(r22);
    }

    public i(View r32) {
        this.f16850a = 25;
        if (Build.VERSION.SDK_INT < 30) goto L5;
        C1662u r02 = new C1662u(r32, 23);
        r02.f15353c = r32;
        this.f16851b = r02;
        return;
    L5:
        this.f16851b = new C2.f(r32, 23);
    }

    public i(a0 r32, Z r42) {
        this.f16850a = 12;
        kotlin.jvm.internal.l.g(r32, "store");
        P1.a r02 = P1.a.f5566c;
        kotlin.jvm.internal.l.g(r02, "defaultCreationExtras");
        this.f16851b = new O(r32, r42, r02);
    }

    public i(String r22) {
        this.f16850a = 11;
        r22.getClass();
        this.f16851b = r22;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(B5.e r22) {
        this.f16850a = 7;
        this.f16851b = (AbstractC1789i) r22;
    }

    public i(Context r22, Uri r32) {
        this.f16850a = 23;
        this.f16851b = r22.getContentResolver().acquireUnstableContentProviderClient(r32);
    }

    public i(ClipData r22, int r32) {
        this.f16850a = 24;
        this.f16851b = AbstractC0192i.d(r22, r32);
    }

    public i(float r32, float r42) {
        this.f16850a = 27;
        this.f16851b = new C1745D(r32, r42, 0.01f);
    }

    public i(int r22) {
        this.f16850a = r22;
        switch(r22) {
            case 14: goto L8;
            case 29: goto L6;
            default: goto L4;
        };
    L4:
        this.f16851b = new ArrayList();
        return;
    L6:
        this.f16851b = new C1604m(null);
        return;
    L8:
        this.f16851b = new AtomicLong();
    }
}
