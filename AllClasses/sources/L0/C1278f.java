package l0;

import B0.InterfaceC0066p;
import B3.C0089n;
import B3.C0091p;
import B3.C0092q;
import B3.C0094t;
import B3.RunnableC0081f;
import T3.w0;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import c3.C0803o;
import com.neartrack.familygps.R;
import e0.AbstractC1005p;
import g1.AbstractC1126h;
import i1.AbstractC1185b;
import i1.AbstractC1196m;
import i1.InterfaceC1188e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import m3.AbstractC1368c;
import m3.C1367b;
import n0.C1387b;
import o.C1466r;
import o0.C1485b;
import o0.C1488e;
import o0.InterfaceC1487d;
import org.xmlpull.v1.XmlPullParserException;
import p0.AbstractC1518a;
import p0.C1519b;
import p5.AbstractC1544j;
import r.AbstractC1588F;
import r.AbstractC1603l;
import r.C1604m;
import r.C1606o;
import r.C1611t;
import s.AbstractC1670a;
import s5.AbstractC1693g;
import u3.C1778a;
import x0.C1917f;
import x3.EnumC1936A;
import y3.AbstractC1968g;
import y3.C1963b;
import y3.C1969h;
import y3.C1972k;
import y3.C1974m;

/* renamed from: l0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1278f implements C, w1.g {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f13044d = true;

    /* renamed from: a, reason: collision with root package name */
    public final Object f13045a;

    /* renamed from: b, reason: collision with root package name */
    public Object f13046b;

    /* renamed from: c, reason: collision with root package name */
    public Object f13047c;

    public /* synthetic */ C1278f(Object r12, Object r22) {
        this.f13045a = r12;
        this.f13046b = r22;
    }

    public static C1278f A(Context r22, AttributeSet r32, int[] r42, int r52) {
        return new C1278f(r22, r22.obtainStyledAttributes(r32, r42, r52, 0));
    }

    public AbstractC1518a B(E0.B r42) {
        C1519b r02 = (C1519b) this.f13047c;
        if (r02 != null) goto L6;
        C1519b r12 = new C1519b(r42.getContext());
        r12.setClipChildren(false);
        r12.setClipToPadding(false);
        r12.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        r42.addView(r12, -1);
        this.f13047c = r12;
        return r12;
    L6:
        return r02;
    }

    public void C(Map r8, Set r9) {
        TreeSet r02 = new TreeSet();
        Iterator r92 = r9.iterator();
    L4:
        if (r92.hasNext() == false) goto L8;
        C1969h r12 = (C1969h) r92.next();
        if (r8.containsKey(r12) == true) goto L4;
        r02.add(r12);
        goto L4
    L8:
        C1278f r93 = (C1278f) this.f13047c;
        r93.getClass();
        if (r02.comparator() != null) goto L11;
        boolean r13 = true;
    L12:
        D5.b.B(r13, "getOverlays() requires natural order", new Object[0]);
        HashMap r14 = new HashMap();
        C3.k r22 = new C3.k();
        C1974m r32 = C1974m.f17087b;
        ArrayList r42 = new ArrayList();
        Iterator r03 = r02.iterator();
    L14:
        if (r03.hasNext() == false) goto L19;
        C1969h r52 = (C1969h) r03.next();
        if (r32.equals(r52.d()) == true) goto L18;
        r93.E(r14, r22, r32, r42);
        r32 = r52.d();
        r42.clear();
    L18:
        r42.add(r52.f17072a.f());
        goto L14
    L19:
        r93.E(r14, r22, r32, r42);
        r22.a();
        r8.putAll(r14);
        return;
    L11:
        r13 = false;
        goto L12
    }

    public void D(C3.k r42, final Map r52, Cursor r6) {
        final byte[] r02 = r6.getBlob(0);
        final int r12 = r6.getInt(1);
        Runnable r22 = new x3.o(this, r02, r12, r52);
        if (r6.isFirst() == true) goto L5;
    L7:
        r42.b(r22);
        return;
    L5:
        if (r6.isLast() == false) goto L7;
        r22.run();
    }

    public void E(HashMap r8, C3.k r9, C1974m r10, ArrayList r11) {
        if (r11.isEmpty() == false) goto L5;
        return;
    L5:
        v3.C r02 = new v3.C((x3.y) this.f13045a, "SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id IN (", Arrays.asList(new Object[]{(String) this.f13047c, v.U.e(r10)}), r11, ")");
    L7:
        if (((Iterator) r02.f16159f).hasNext() == false) goto L21;
        Cursor r102 = r02.e().O();
    L24:
        if (r102.moveToNext() == false) goto L13;
        D(r9, r8, r102);     // Catch: Throwable -> L14
        goto L24
    L13:
        r102.close();
    L14:
        th = move-exception;
        if (r102 != null) goto L22;
    L20:
        throw th;
    L22:
        r102.close();     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        th.addSuppressed(th);
        goto L20
    }

    public HashMap F(Map r11) {
        int r12 = 0;
        Set r22 = r11.keySet();
        v3.C r32 = (v3.C) this.f13046b;
        r32.getClass();
        ArrayList r8 = new ArrayList();
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L6;
        r8.add(v.U.e(((C1969h) r23.next()).f17072a));
        goto L4
    L6:
        v3.C r24 = new v3.C((x3.y) r32.f16155b, "SELECT DISTINCT dm.batch_id, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path IN (", Arrays.asList(new Object[]{1000000, (String) r32.f16158e}), r8, ") AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id");
        ArrayList r42 = new ArrayList();
        HashSet r52 = new HashSet();
    L8:
        if (((Iterator) r24.f16159f).hasNext() == false) goto L11;
        r24.e().n(new x3.u(r32, r52, r42, r12));
        goto L8
    L11:
        if (r24.f16154a <= 1) goto L13;
        Collections.sort(r42, new C3.t(10));
    L13:
        HashMap r02 = new HashMap();
        TreeMap r13 = new TreeMap();
        Iterator r25 = r42.iterator();
    L15:
        if (r25.hasNext() == false) goto L30;
        z3.i r33 = (z3.i) r25.next();
        Iterator r43 = r33.b().iterator();
    L18:
        if (r43.hasNext() == false) goto L15;
        C1969h r53 = (C1969h) r43.next();
        C1972k r6 = (C1972k) r11.get(r53);
        if (r6 == null) goto L18;
        if (r02.containsKey(r53) == false) goto L25;
        z3.f r7 = (z3.f) r02.get(r53);
    L26:
        r02.put(r53, r33.a(r6, r7));
        int r62 = r33.f17146a;
        if (r13.containsKey(Integer.valueOf(r62)) == true) goto L29;
        r13.put(Integer.valueOf(r62), new HashSet());
    L29:
        ((Set) r13.get(Integer.valueOf(r62))).add(r53);
        goto L18
    L25:
        r7 = z3.f.f17139b;
        goto L26
    L30:
        HashSet r26 = new HashSet();
        Iterator r14 = r13.descendingMap().entrySet().iterator();
    L32:
        if (r14.hasNext() == false) goto L43;
        Map.Entry r34 = (Map.Entry) r14.next();
        HashMap r44 = new HashMap();
        Iterator r54 = ((Set) r34.getValue()).iterator();
    L35:
        if (r54.hasNext() == false) goto L42;
        C1969h r63 = (C1969h) r54.next();
        if (r26.contains(r63) == true) goto L35;
        z3.h r72 = z3.h.c((C1972k) r11.get(r63), (z3.f) r02.get(r63));
        if (r72 == null) goto L41;
        r44.put(r63, r72);
    L41:
        r26.add(r63);
        goto L35
    L42:
        ((C1278f) this.f13047c).I(((Integer) r34.getKey()).intValue(), r44);
        goto L32
    L43:
        return r02;
    }

    public void G() {
        ((TypedArray) this.f13046b).recycle();
    }

    public void H(int r42) {
        ((x3.y) this.f13045a).b("DELETE FROM document_overlays WHERE uid = ? AND largest_batch_id = ?", new Object[]{(String) this.f13047c, Integer.valueOf(r42)});
    }

    public void I(int r10, HashMap r11) {
        Iterator r112 = r11.entrySet().iterator();
    L4:
        if (r112.hasNext() == false) goto L10;
        Map.Entry r12 = (Map.Entry) r112.next();
        C1969h r22 = (C1969h) r12.getKey();
        z3.h r13 = (z3.h) r12.getValue();
        if (r13 == null) goto L8;
        C1974m r32 = r22.f17072a;
        String r33 = r32.g(r32.f17066a.size() - 2);
        C1974m r23 = r22.f17072a;
        ((x3.y) this.f13045a).b("INSERT OR REPLACE INTO document_overlays (uid, collection_group, collection_path, document_id, largest_batch_id, overlay_mutation) VALUES (?, ?, ?, ?, ?, ?)", new Object[]{(String) this.f13047c, r33, v.U.e((C1974m) r23.j()), r23.f(), Integer.valueOf(r10), ((B3.H) ((C2.f) this.f13046b).f898b).j(r13).d()});
        goto L4
    L8:
        Locale r113 = Locale.US;
        throw new NullPointerException("null value for key: " + r22);
    }

    public void J(r r22) {
        ((C1387b) this.f13047c).f13597a.f13595c = r22;
    }

    public void K(Y0.b r22) {
        ((C1387b) this.f13047c).f13597a.f13593a = r22;
    }

    public void L(C1485b r12) {
        this.f13046b = r12;
    }

    public void M(Y0.k r22) {
        ((C1387b) this.f13047c).f13597a.f13594b = r22;
    }

    public void N(long r22) {
        ((C1387b) this.f13047c).f13597a.f13596d = r22;
    }

    public Cursor O() {
        x3.x r02 = (x3.x) this.f13047c;
        String r12 = (String) this.f13046b;
        SQLiteDatabase r22 = (SQLiteDatabase) this.f13045a;
        if (r02 == null) goto L7;
        return r22.rawQueryWithFactory(r02, r12, null, null);
    L7:
        return r22.rawQuery(r12, null);
    }

    @Override // w1.g
    public ClipDescription a() {
        return (ClipDescription) this.f13046b;
    }

    @Override // w1.g
    public Object b() {
        return null;
    }

    @Override // w1.g
    public Uri c() {
        return (Uri) this.f13045a;
    }

    @Override // w1.g
    public Uri e() {
        return (Uri) this.f13047c;
    }

    @Override // l0.C
    public void f(C1485b r32) {
        Object r02 = this.f13046b;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r32.f14006r == true) goto L7;
        r32.f14006r = true;     // Catch: Throwable -> L9
        r32.b();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r02);
    }

    @Override // l0.C
    public C1485b g() {
        Object r02 = this.f13046b;
        monitor-enter(r02);
        E0.B r12 = (E0.B) this.f13045a;     // Catch: Throwable -> L9
        int r22 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L9
        if (r22 < 29) goto L7;
        AbstractC1277e.a(r12);     // Catch: Throwable -> L9
    L7:
        if (r22 < 29) goto L12;
        InterfaceC1487d r13 = new o0.g();     // Catch: Throwable -> L9
    L18:
        C1485b r23 = new C1485b(r13);     // Catch: Throwable -> L9
        monitor-exit(r02);
        return r23;
    L12:
        if (f13044d == true) goto L23;
        r13 = new o0.i(B((E0.B) this.f13045a));     // Catch: Throwable -> L9
        goto L18
    L23:
        r13 = new C1488e((E0.B) this.f13045a, new C1290s(), new C1387b());     // Catch: Throwable -> L15
    L16:
        f13044d = false;     // Catch: Throwable -> L9
        r13 = new o0.i(B((E0.B) this.f13045a));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    public void h(long r21, List r23, boolean r24) {
        C2.f r32 = (C2.f) this.f13046b;
        C1611t r42 = (C1611t) this.f13047c;
        int r52 = 0;
        r42.f15064e = 0;
        long[] r6 = r42.f15060a;
        char r10 = 7;
        if (r6 == AbstractC1588F.f15003a) goto L5;
        AbstractC1544j.d0(r6);
        long[] r62 = r42.f15060a;
        int r7 = r42.f15063d;
        int r11 = r7 >> 3;
        long r14 = 255 << ((r7 & 7) << 3);
        r62[r11] = (r62[r11] & (~r14)) | r14;
    L5:
        AbstractC1544j.c0(r42.f15062c, 0, r42.f15063d);
        r42.f15065f = AbstractC1588F.c(r42.f15063d) - r42.f15064e;
        int r63 = r23.size();
        boolean r72 = true;
        C2.f r112 = r32;
        int r8 = 0;
        boolean r9 = true;
    L6:
        if (r8 >= r63) goto L33;
        AbstractC1005p r13 = (AbstractC1005p) r23.get(r8);
        if (r9 == false) goto L28;
        U.d r142 = (U.d) r112.f898b;
        int r15 = r142.f6956c;
        if (r15 <= 0) goto L19;
        ?? r143 = r142.f6954a;
        int r18 = r52;
    L12:
        C1917f r19 = r143[r18];
        if (kotlin.jvm.internal.l.c(((C1917f) r19).f16726c, r13) == true) goto L20;
        int r53 = r18 + 1;
        if (r53 >= r15) goto L19;
        r18 = r53;
    L20:
        C1917f r54 = r19;
        if (r54 == null) goto L27;
        r54.f16732n = true;
        r54.f16727d.a(r21);
        Object r113 = r42.b(r21);
        Object r114 = r113;
        if (r113 != null) goto L25;
        r.x r115 = new r.x();
        r42.d(r21, r115);
        r114 = r115;
    L25:
        ((r.x) r114).a(r54);
    L26:
        r112 = r54;
        r8 = r8 + 1;
        r52 = 0;
        goto L6
    L27:
        r9 = false;
    L19:
        r19 = 0;
    L28:
        r54 = new C1917f(r13);
        r54.f16727d.a(r21);
        Object r132 = r42.b(r21);
        Object r133 = r132;
        if (r132 != null) goto L31;
        r.x r134 = new r.x();
        r42.d(r21, r134);
        r133 = r134;
    L31:
        ((r.x) r133).a(r54);
        ((U.d) r112.f898b).b(r54);
        goto L26
    L33:
        if (r24 == false) goto L60;
        long[] r12 = r42.f15061b;
        Object[] r22 = r42.f15062c;
        long[] r43 = r42.f15060a;
        int r55 = r43.length - 2;
        if (r55 < 0) goto L70;
        int r64 = 0;
    L37:
        long r82 = r43[r64];
        if (((((~r82) << r10) & r82) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L57;
        int r122 = 8;
        int r116 = 8 - ((~(r64 - r55)) >>> 31);
        int r135 = 0;
    L40:
        if (r135 >= r116) goto L54;
        if ((r82 & 255) >= 128) goto L52;
        int r16 = (r64 << 3) + r135;
        long r144 = r12[r16];
        r.x r102 = (r.x) r22[r16];
        U.d r123 = (U.d) r32.f898b;
        int r73 = r123.f6956c;
        if (r73 <= 0) goto L50;
        Object[] r124 = r123.f6954a;
        int r182 = 0;
    L46:
        ((C1917f) r124[r182]).B(r144, r102);
        long[] r162 = r12;
        boolean r02 = true;
        int r17 = r182 + 1;
        if (r17 >= r73) goto L51;
        r182 = r17;
        r12 = r162;
    L51:
        int r110 = 8;
    L53:
        r82 = r82 >> r110;
        r135 = r135 + 1;
        r72 = r02;
        r122 = r110;
        r12 = r162;
        goto L40
    L50:
        r162 = r12;
        r02 = true;
        goto L51
    L52:
        r162 = r12;
        r02 = r72;
        r110 = r122;
        goto L53
    L54:
        long[] r163 = r12;
        boolean r03 = r72;
        if (r116 != r122) goto L71;
    L58:
        if (r64 == r55) goto L72;
        r64 = r64 + 1;
        r72 = r03;
        r12 = r163;
        r10 = 7;
        goto L37
    L72:
        return;
    L71:
        return;
    L57:
        r163 = r12;
        r03 = r72;
        goto L58
    L70:
        return;
    }

    public void i(Object... r22) {
        this.f13047c = new x3.x(r22);
    }

    public HashMap j(Map r9, Map r10, Set r11) {
        HashMap r02 = new HashMap();
        HashMap r12 = new HashMap();
        Iterator r22 = r9.values().iterator();
    L4:
        if (r22.hasNext() == false) goto L14;
        C1972k r32 = (C1972k) r22.next();
        z3.d r42 = (z3.d) r10.get(r32.f17077a);
        C1969h r52 = r32.f17077a;
        if (r11.contains(r52) == false) goto L11;
        if (r42 == null) goto L10;
        if ((r42.f17138b instanceof z3.l) == false) goto L11;
    L10:
        r02.put(r52, r32);
    L11:
        if (r42 != null) goto L12;
        r12.put(r52, z3.f.f17139b);
        goto L4
    L12:
        z3.h r43 = r42.f17138b;
        r12.put(r52, r43.d());
        r43.a(r32, r43.d(), new C0803o(new Date()));
        goto L4
    L14:
        r12.putAll(F(r02));
        HashMap r102 = new HashMap();
        Iterator r92 = r9.entrySet().iterator();
    L16:
        if (r92.hasNext() == false) goto L18;
        Map.Entry r112 = (Map.Entry) r92.next();
        C1969h r03 = (C1969h) r112.getKey();
        C1972k r33 = (C1972k) r112.getValue();
        z3.f r113 = (z3.f) r12.get(r112.getKey());
        x3.m r23 = new x3.m();
        r23.f16922a = r33;
        r23.f16923b = r113;
        r102.put(r03, r23);
        goto L16
    L18:
        return r102;
    }

    public z3.d k(byte[] r32, int r42) {
        return new z3.d(r42, ((B3.H) ((C2.f) this.f13046b).f898b).c(w0.P(r32)));
    L4:
        e = move-exception;
        D5.b.r("Overlay failed to parse: %s", new Object[]{e});
        throw null;
    }

    public boolean l(K.K r10, boolean r11) {
        C2.f r02 = (C2.f) this.f13046b;
        if (r02.g((C1604m) r10.f3187c, (InterfaceC0066p) this.f13045a, r10, r11) == true) goto L5;
        return false;
    L5:
        U.d r12 = (U.d) r02.f898b;
        int r32 = r12.f6956c;
        if (r32 <= 0) goto L17;
        Object[] r52 = r12.f6954a;
        int r6 = 0;
        boolean r7 = false;
    L9:
        if (((C1917f) r52[r6]).A(r10, r11) == true) goto L13;
        if (r7 == true) goto L13;
        r7 = false;
    L14:
        r6 = r6 + 1;
        if (r6 < r32) goto L9;
    L18:
        int r112 = r12.f6956c;
        if (r112 <= 0) goto L30;
        Object[] r13 = r12.f6954a;
        int r33 = 0;
        boolean r53 = false;
    L22:
        if (((C1917f) r13[r33]).z(r10) == true) goto L26;
        if (r53 == true) goto L26;
        r53 = false;
    L27:
        r33 = r33 + 1;
        if (r33 < r112) goto L22;
    L31:
        r02.h(r10);
        if (r53 == true) goto L35;
        if (r7 == true) goto L35;
        return false;
    L35:
        return true;
    L26:
        r53 = true;
        goto L27
    L30:
        r53 = false;
    L13:
        r7 = true;
        goto L14
    L17:
        r7 = false;
        goto L18
    }

    public synchronized void m() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (((v3.o) this.f13046b) != null) goto L7;
        this.f13046b = (v3.o) ((C0091p) this.f13045a).c((C3.g) this.f13047c);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
    }

    public int n(C3.l r42) {
        Cursor r02 = O();
        int r12 = 0;
    L17:
        if (r02.moveToNext() == false) goto L9;
        r12 = r12 + 1;     // Catch: Throwable -> L7
        r42.accept(r02);     // Catch: Throwable -> L7
        goto L17
    L9:
        r02.close();
        return r12;
    L7:
        th = move-exception;
        if (r02 != null) goto L19;
    L16:
        throw th;
    L19:
        r02.close();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    public r o() {
        return ((C1387b) this.f13047c).f13597a.f13595c;
    }

    public ColorStateList p(int r42) {
        TypedArray r02 = (TypedArray) this.f13046b;
        if (r02.hasValue(r42) == false) goto L10;
        int r12 = r02.getResourceId(r42, 0);
        if (r12 == 0) goto L10;
        ColorStateList r13 = AbstractC1126h.getColorStateList((Context) this.f13045a, r12);
        if (r13 == null) goto L10;
        return r13;
    L10:
        return r02.getColorStateList(r42);
    }

    public Y0.b q() {
        return ((C1387b) this.f13047c).f13597a.f13593a;
    }

    public AbstractC1368c r(Iterable r22) {
        return y(((C0092q) this.f13045a).B(r22), new HashSet());
    }

    public AbstractC1368c s(v3.u r16, C1963b r17, Z3.a r18) {
        Object r22 = this.f13045a;
        C1974m r7 = r16.f16244e;
        if (C1969h.e(r7) == true) goto L5;
    L33:
        int r8 = r17.f17061c;
        C1278f r9 = (C1278f) this.f13047c;
        C1974m r10 = r16.f16244e;
        r9.getClass();
        HashMap r11 = new HashMap();
        C3.k r12 = new C3.k();
        C1278f r13 = ((x3.y) r9.f13045a).g("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND largest_batch_id > ?");
        r13.i(new Object[]{(String) r9.f13047c, v.U.e(r10), Integer.valueOf(r8)});
        Cursor r32 = r13.O();
    L69:
        if (r32.moveToNext() == false) goto L39;
        r9.D(r12, r11, r32);     // Catch: Throwable -> L55
        goto L69
    L39:
        r32.close();
        r12.a();
        Set r33 = r11.keySet();
        C0092q r42 = (C0092q) r22;
        r42.getClass();
        HashMap r23 = r42.C(Collections.singletonList(r16.f16244e), r17, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, EnumC1936A.f16854c, new B3.D(12, r16, r33), r18);
        Iterator r34 = r11.entrySet().iterator();
    L41:
        if (r34.hasNext() == false) goto L45;
        Map.Entry r43 = (Map.Entry) r34.next();
        if (r23.containsKey(r43.getKey()) == true) goto L41;
        r23.put((C1969h) r43.getKey(), C1972k.g((C1969h) r43.getKey()));
        goto L41
    L45:
        AbstractC1368c r35 = AbstractC1968g.f17069a;
        Iterator r24 = r23.entrySet().iterator();
    L47:
        if (r24.hasNext() == false) goto L54;
        Map.Entry r44 = (Map.Entry) r24.next();
        z3.d r52 = (z3.d) r11.get(r44.getKey());
        if (r52 == null) goto L52;
        r52.f17138b.a((C1972k) r44.getValue(), z3.f.f17139b, new C0803o(new Date()));
    L52:
        if (r16.d((C1972k) r44.getValue()) == false) goto L47;
        r35 = r35.k((C1969h) r44.getKey(), (C1972k) r44.getValue());
        goto L47
    L54:
        return r35;
    L55:
        th = move-exception;
        if (r32 == null) goto L85;
        r32.close();     // Catch: Throwable -> L60
        throw th;
    L60:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L85:
        throw th;
    L5:
        if (r16.f16243d.isEmpty() == false) goto L33;
        C1367b r02 = AbstractC1968g.f17069a;
        C1969h r82 = new C1969h(r7);
        C1278f r72 = (C1278f) this.f13047c;
        r72.getClass();
        C1974m r92 = r82.f17072a;
        String r102 = v.U.e((C1974m) r92.j());
        String r93 = r92.f();
        C1278f r112 = ((x3.y) r72.f13045a).g("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id = ?");
        r112.i(new Object[]{(String) r72.f13047c, r102, r93});
        Cursor r36 = r112.O();
    L25:
        th = move-exception;
        if (r36 == null) goto L83;
        r36.close();     // Catch: Throwable -> L30
        throw th;
    L30:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L83:
        throw th;
    L8:
        if (r36.moveToFirst() == false) goto L12;
        z3.d r45 = r72.k(r36.getBlob(0), r36.getInt(1));     // Catch: Throwable -> L25
        r36.close();
    L13:
        if (r45 != null) goto L15;
    L18:
        C1972k r25 = ((C0092q) r22).z(r82);
    L19:
        if (r45 == null) goto L22;
        r45.f17138b.a(r25, z3.f.f17139b, new C0803o(new Date()));
    L22:
        if (r25.d() == true) goto L24;
        return r02;
    L24:
        return r02.k(r25.f17077a, r25);
    L15:
        if ((r45.f17138b instanceof z3.l) == true) goto L18;
        r25 = C1972k.g(r82);
        goto L19
    L12:
        r36.close();
        r45 = null;
        goto L13
    }

    public Drawable t(int r32) {
        TypedArray r02 = (TypedArray) this.f13046b;
        if (r02.hasValue(r32) == false) goto L9;
        int r12 = r02.getResourceId(r32, 0);
        if (r12 == 0) goto L9;
        return AbstractC1693g.C((Context) this.f13045a, r12);
    L9:
        return r02.getDrawable(r32);
    }

    public Drawable u(int r52) {
        if (((TypedArray) this.f13046b).hasValue(r52) == false) goto L14;
        int r53 = ((TypedArray) this.f13046b).getResourceId(r52, 0);
        if (r53 == 0) goto L18;
        C1466r r02 = C1466r.a();
        Context r12 = (Context) this.f13045a;
        monitor-enter(r02);
        Drawable r54 = r02.f13898a.g(r12, r53, true);     // Catch: Throwable -> L11
        monitor-exit(r02);
        return r54;
    L11:
        th = move-exception;
        throw th;
    L18:
        return null;
    L14:
        return null;
    }

    public Typeface v(int r18, int r19, C0089n r20) {
        int r8 = 17;
        int r9 = ((TypedArray) this.f13046b).getResourceId(r18, 0);
        if (r9 != 0) goto L6;
        return null;
    L6:
        if (((TypedValue) this.f13047c) != null) goto L8;
        this.f13047c = new TypedValue();
    L8:
        TypedValue r22 = (TypedValue) this.f13047c;
        ThreadLocal r32 = AbstractC1196m.f12518a;
        Context r33 = (Context) this.f13045a;
        if (r33.isRestricted() == true) goto L49;
        Resources r10 = r33.getResources();
        r10.getValue(r9, r22, true);
        CharSequence r42 = r22.string;
        if (r42 == null) goto L42;
        String r14 = r42.toString();
        if (r14.startsWith("res/") == true) goto L16;
        r20.a(-3);
        return null;
    L16:
        int r43 = r22.assetCookie;
        C1606o r7 = j1.g.f12676b;
        Typeface r44 = (Typeface) r7.get(j1.g.b(r10, r9, r14, r43, r19));
        if (r44 == null) goto L43;
        new Handler(Looper.getMainLooper()).post(new RunnableC0081f(r8, r20, r44));
        return r44;
    L43:
    L24:
        e = move-exception;
        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(r14), e);
    L39:
        r20.a(-3);
        return null;
    L26:
        e = move-exception;
        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(r14), e);
        goto L39
    L20:
        if (r14.toLowerCase().endsWith(".xml") == false) goto L29;
        InterfaceC1188e r45 = AbstractC1185b.h(r10.getXml(r9), r10);     // Catch: IOException -> L24 XmlPullParserException -> L26
        if (r45 != null) goto L47;
        Log.e("ResourcesCompat", "Failed to find font-family tag");     // Catch: IOException -> L24 XmlPullParserException -> L26
        r20.a(-3);     // Catch: IOException -> L24 XmlPullParserException -> L26
        return null;
    L47:
        return j1.g.a(r33, r45, r10, r9, r14, r22.assetCookie, r19, r20, true);
    L29:
        int r6 = r22.assetCookie;     // Catch: IOException -> L24 XmlPullParserException -> L26
        Typeface r23 = j1.g.f12675a.o(r33, r10, r9, r14, r19);     // Catch: IOException -> L24 XmlPullParserException -> L26
        if (r23 == null) goto L32;
        r7.put(j1.g.b(r10, r9, r14, r6, r19), r23);     // Catch: IOException -> L24 XmlPullParserException -> L26
    L32:
        if (r23 == null) goto L34;
        new Handler(Looper.getMainLooper()).post(new RunnableC0081f(r8, r20, r23));     // Catch: IOException -> L24 XmlPullParserException -> L26
    L48:
        return r23;
    L34:
        r20.a(-3);     // Catch: IOException -> L24 XmlPullParserException -> L26
        goto L48
    L42:
        throw new Resources.NotFoundException("Resource \"" + r10.getResourceName(r9) + "\" (" + Integer.toHexString(r9) + ") is not a Font: " + r22);
    L49:
        return null;
    }

    public C1485b w() {
        return (C1485b) this.f13046b;
    }

    public Y0.k x() {
        return ((C1387b) this.f13047c).f13597a.f13594b;
    }

    public AbstractC1368c y(Map r32, HashSet r42) {
        HashMap r02 = new HashMap();
        C(r02, r32.keySet());
        AbstractC1368c r12 = AbstractC1968g.f17069a;
        Iterator r33 = j(r32, r02, r42).entrySet().iterator();
    L4:
        if (r33.hasNext() == false) goto L6;
        Map.Entry r43 = (Map.Entry) r33.next();
        r12 = r12.k((C1969h) r43.getKey(), ((x3.m) r43.getValue()).f16922a);
        goto L4
    L6:
        return r12;
    }

    public long z() {
        return ((C1387b) this.f13047c).f13597a.f13596d;
    }

    public /* synthetic */ C1278f(Object r12, Object r22, Object r32) {
        this.f13045a = r12;
        this.f13046b = r22;
        this.f13047c = r32;
    }

    public C1278f(InterfaceC0066p r22) {
        this.f13045a = r22;
        this.f13046b = new C2.f(27);
        C1611t r23 = new C1611t();
        r23.f15060a = AbstractC1588F.f15003a;
        r23.f15061b = AbstractC1603l.f15033a;
        r23.f15062c = AbstractC1670a.f15422c;
        r23.c(AbstractC1588F.f(10));
        this.f13047c = r23;
    }

    public C1278f(x3.y r12, C2.f r22, u3.e r32) {
        this.f13045a = r12;
        this.f13046b = r22;
        String r13 = r32.f15874a;
        if (r13 != null) goto L6;
        r13 = "";
    L6:
        this.f13047c = r13;
    }

    public C1278f(E0.B r12) {
        this.f13045a = r12;
        this.f13046b = new Object();
    }

    public C1278f(C0092q r12, v3.C r22, C1278f r32, x3.r r42) {
        this.f13045a = r12;
        this.f13046b = r22;
        this.f13047c = r32;
    }

    public C1278f(C0091p r12) {
        this.f13045a = r12;
        this.f13047c = new C3.g();
    }

    @Override // w1.g
    public void d() {
    }

    public C1278f(C1387b r22) {
        this.f13047c = r22;
        this.f13045a = new C.y(this, 18);
    }

    public C1278f(Context r12, C3.g r22, B3.H r32, u3.e r42, u3.d r52, C1778a r6, C0094t r7) {
        this.f13045a = r12;
        this.f13046b = r22;
        this.f13047c = r32;
    }
}
