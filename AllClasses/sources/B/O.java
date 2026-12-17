package B;

import B3.AbstractC0083h;
import B3.C0092q;
import E0.InterfaceC0183e1;
import G.U;
import S.AbstractC0460b;
import S.C0464d;
import S.P0;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.LocationManager;
import android.os.LocaleList;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import b0.C0723k;
import b0.InterfaceC0721i;
import b2.C0729b;
import c3.C0794f;
import c5.C0828p;
import c5.Z;
import c5.a0;
import c5.i0;
import c5.j0;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxStyleManager;
import e2.C1010a;
import e2.C1011b;
import e2.C1014e;
import e2.C1017h;
import e5.C1065o;
import e5.C1068p;
import e5.C1071q;
import e5.C1076s;
import e5.EnumC1082u;
import e5.InterfaceC1085v;
import g2.InterfaceC1128b;
import i2.C1198a;
import i2.InterfaceC1199b;
import j2.C1228b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.SSLSocket;
import k2.C1255a;
import k2.C1256b;
import k2.C1259e;
import k2.C1262h;
import k2.InterfaceC1257c;
import k2.InterfaceC1260f;
import l2.InterfaceC1298b;
import m5.AbstractC1379b;
import m5.C1380c;
import n2.AbstractC1396a;
import n5.InterfaceC1406a;
import o5.EnumC1506f;

/* loaded from: classes.dex */
public class O implements T0.c, InterfaceC0721i, b2.f, InterfaceC1128b, InterfaceC1085v, InterfaceC1298b, InterfaceC1260f {

    /* renamed from: e, reason: collision with root package name */
    public static O f316e;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f317a;

    /* renamed from: b, reason: collision with root package name */
    public Object f318b;

    /* renamed from: c, reason: collision with root package name */
    public Object f319c;

    /* renamed from: d, reason: collision with root package name */
    public Object f320d;

    public /* synthetic */ O(int r12, Object r22, Object r32) {
        this.f317a = r12;
        this.f320d = r22;
        this.f318b = r32;
    }

    public static boolean n(Editable r6, KeyEvent r7, boolean r8) {
        if (KeyEvent.metaStateHasNoModifiers(r7.getMetaState()) == true) goto L5;
        return false;
    L5:
        int r72 = Selection.getSelectionStart(r6);
        int r12 = Selection.getSelectionEnd(r6);
        if (r72 == (-1)) goto L26;
        if (r12 == (-1)) goto L26;
        if (r72 != r12) goto L26;
        I1.x[] r13 = (I1.x[]) r6.getSpans(r72, r12, I1.x.class);
        if (r13 == null) goto L26;
        if (r13.length <= 0) goto L26;
        int r22 = r13.length;
        int r32 = 0;
    L15:
        if (r32 >= r22) goto L26;
        I1.x r42 = r13[r32];
        int r52 = r6.getSpanStart(r42);
        int r43 = r6.getSpanEnd(r42);
        if (r8 == false) goto L19;
        if (r52 != r72) goto L19;
    L23:
        r6.delete(r52, r43);
        return true;
    L19:
        if (r8 == true) goto L21;
        if (r43 == r72) goto L23;
    L21:
        if (r72 <= r52) goto L25;
        if (r72 < r43) goto L23;
    L25:
        r32 = r32 + 1;
    L26:
        return false;
    }

    public static Method w(Class r22, String r32, Class[] r42) {
        if (r22 != null) goto L18;
        return null;
    L18:
        if ((r22.getModifiers() & 1) == 0) goto L8;
        Method r23 = r22.getMethod(r32, r42);     // Catch: NoSuchMethodException -> L17
        if ((r23.getModifiers() & 1) != 0) goto L15;
        return null;
    L15:
        return r23;
    L8:
        return w(r22.getSuperclass(), r32, r42);
    L22:
        return null;
    }

    public Object A(SSLSocket r42, Object... r52) {
        Method r02 = v(r42.getClass());
        if (r02 == null) goto L10;
        return r02.invoke(r42, r52);
    L6:
        e = move-exception;
        AssertionError r53 = new AssertionError("Unexpectedly could not call: " + r02);
        r53.initCause(e);
        throw r53;
    L10:
        throw new AssertionError("Method " + ((String) this.f319c) + " not supported for object " + r42);
    }

    public void B(SSLSocket r22, Object... r32) {
        Method r02 = v(r22.getClass());     // Catch: InvocationTargetException -> L7
        if (r02 == null) goto L18;
        r02.invoke(r22, r32);     // Catch: IllegalAccessException -> L14 InvocationTargetException -> L7
        return;
    L19:
        return;
    L18:
        return;
    L7:
        e = move-exception;
        Throwable r23 = e.getTargetException();
        if ((r23 instanceof RuntimeException) == true) goto L11;
        AssertionError r33 = new AssertionError("Unexpected exception");
        r33.initCause(r23);
        throw r33;
    L11:
        throw ((RuntimeException) r23);
    }

    public Object C(SSLSocket r22, Object... r32) {
        return A(r22, r32);
    L4:
        e = move-exception;
        Throwable r23 = e.getTargetException();
        if ((r23 instanceof RuntimeException) == true) goto L8;
        AssertionError r33 = new AssertionError("Unexpected exception");
        r33.initCause(r23);
        throw r33;
    L8:
        throw ((RuntimeException) r23);
    }

    public boolean D() {
        if (((R0.q) this.f318b).f6260a != this.f320d) goto L10;
        O r02 = (O) this.f319c;
        if (r02 != null) goto L7;
    L9:
        return false;
    L7:
        if (r02.D() == false) goto L9;
    L10:
        return true;
    }

    public void E(M1.E r42) {
        M1.l r02 = r42.f3871c;
        String r12 = r02.f3966e;
        HashMap r22 = (HashMap) this.f319c;
        if (r22.get(r12) == null) goto L5;
        return;
    L5:
        r22.put(r02.f3966e, r42);
        if (Log.isLoggable("FragmentManager", 2) == false) goto L9;
        Log.v("FragmentManager", "Added fragment to active set " + r02);
        return;
    }

    public void F(M1.E r42) {
        M1.l r43 = r42.f3871c;
        if (r43.f3951F == false) goto L6;
        ((M1.B) this.f320d).c(r43);
    L6:
        if (((M1.E) ((HashMap) this.f319c).put(r43.f3966e, null)) != null) goto L9;
        return;
    L9:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L12;
        Log.v("FragmentManager", "Removed fragment from active set " + r43);
        return;
    }

    public void G() {
        if (((ScheduledFuture) this.f319c) == null) goto L5;
        boolean r02 = true;
    L6:
        D5.b.B(r02, "Caller should have verified scheduledFuture is non-null.", new Object[0]);
        this.f319c = null;
        D5.b.B(((C3.g) this.f320d).f927b.remove(this), "Delayed task not found.", new Object[0]);
        return;
    L5:
        r02 = false;
        goto L6
    }

    public void H() {
        E0.B r02 = ((D0.F) this.f318b).f1070n;
        if (r02 == null) goto L6;
        r02.z();
        return;
    }

    public Object I(CharSequence r17, int r18, int r19, int r20, boolean r21, I1.o r22) {
        I1.q r52 = new I1.q((I1.t) ((C0092q) this.f319c).f650d);
        int r9 = Character.codePointAt(r17, r18);
        boolean r11 = true;
        int r10 = 0;
        int r6 = r18;
    L3:
        int r8 = r6;
    L5:
        if (r6 >= r19) goto L55;
        if (r10 >= r20) goto L55;
        if (r11 == false) goto L55;
        SparseArray r13 = ((I1.t) r52.f2965f).f2978a;
        if (r13 != null) goto L11;
        I1.t r132 = null;
    L13:
        if (r52.f2961b == 2) goto L19;
        if (r132 != null) goto L17;
        r52.d();
    L16:
        char r133 = 1;
    L38:
        r52.f2962c = r9;
        if (r133 == 1) goto L51;
        if (r133 != 2) goto L41;
        int r12 = Character.charCount(r9) + r6;
        if (r12 >= r19) goto L50;
        r9 = Character.codePointAt(r17, r12);
    L50:
        r6 = r12;
        goto L5
    L41:
        if (r133 != 3) goto L5;
        if (r21 == true) goto L46;
        if (z(r17, r8, r6, ((I1.t) r52.g).f2979b) == true) goto L3;
    L46:
        r11 = r22.e(r17, r8, r6, ((I1.t) r52.g).f2979b);
        r10 = r10 + 1;
        goto L3
    L51:
        r6 = Character.charCount(Character.codePointAt(r17, r8)) + r8;
        if (r6 >= r19) goto L3;
        r9 = Character.codePointAt(r17, r6);
        goto L3
    L17:
        r52.f2961b = 2;
        r52.f2965f = r132;
        r52.f2963d = 1;
    L18:
        r133 = 2;
        goto L38
    L19:
        if (r132 == null) goto L22;
        r52.f2965f = r132;
        r52.f2963d++;
        goto L18
    L22:
        if (r9 != 65038) goto L25;
        r52.d();
        goto L16
    L25:
        if (r9 == 65039) goto L18;
        I1.t r134 = (I1.t) r52.f2965f;
        if (r134.f2979b != null) goto L30;
        r52.d();
        goto L16
    L30:
        if (r52.f2963d == 1) goto L32;
        r52.g = r134;
        r52.d();
    L34:
        r133 = 3;
        goto L38
    L32:
        if (r52.e() == false) goto L35;
        r52.g = (I1.t) r52.f2965f;
        r52.d();
        goto L34
    L35:
        r52.d();
        goto L16
    L11:
        r132 = (I1.t) r13.get(r9);
    L55:
        if (r52.f2961b != 2) goto L69;
        if (((I1.t) r52.f2965f).f2979b == null) goto L69;
        if (r52.f2963d <= 1) goto L61;
    L62:
        if (r10 >= r20) goto L69;
        if (r11 == false) goto L69;
        if (r21 == false) goto L66;
    L67:
        r22.e(r17, r8, r6, ((I1.t) r52.f2965f).f2979b);
        goto L69
    L66:
        if (z(r17, r8, r6, ((I1.t) r52.f2965f).f2979b) == true) goto L69;
    L61:
        if (r52.e() == true) goto L62;
    L69:
        return r22.a();
    }

    public void J(Object r6) {
        long r02 = Thread.currentThread().getId();
        if (r02 != AbstractC0460b.f6408a) goto L5;
        this.f320d = r6;
        return;
    L5:
        Object r22 = this.f319c;
        monitor-enter(r22);
        a0.e r32 = (a0.e) ((AtomicReference) this.f318b).get();     // Catch: Throwable -> L12
        int r42 = r32.a(r02);     // Catch: Throwable -> L12
        if (r42 >= 0) goto L14;
        ((AtomicReference) this.f318b).set(r32.b(r02, r6));     // Catch: Throwable -> L12
        monitor-exit(r22);
        return;
    L14:
        r32.f7653c[r42] = r6;     // Catch: Throwable -> L12
        monitor-exit(r22);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void K() {
        C0723k r02 = (C0723k) this.f318b;
        LinkedHashMap r12 = r02.f9460c;
        String r22 = (String) this.f319c;
        List r13 = (List) r12.remove(r22);
        if (r13 == null) goto L5;
        r13.remove((kotlin.jvm.internal.m) this.f320d);
    L5:
        if (r13 != null) goto L7;
        return;
    L7:
        if (r13.isEmpty() == true) goto L11;
        r02.f9460c.put(r22, r13);
        return;
    }

    public void L() {
        ArrayList r02 = (ArrayList) this.f319c;
        if (r02.isEmpty() == true) goto L6;
        this.f320d = r02.remove(r02.size() - 1);
        return;
    L6:
        C0464d.V("empty stack");
        throw null;
    }

    @Override // e5.InterfaceC1085v
    public void a() {
        C1076s r02 = (C1076s) this.f320d;
        a0 r12 = (a0) r02.f11775a.f723c;
        r12.getClass();
        if (r12 != a0.f9922a) goto L5;
        return;
    L5:
        if (r12 == a0.f9923b) goto L22;
        AbstractC1379b.c();
        AbstractC1379b.a();     // Catch: Throwable -> L11
        AbstractC1379b.b();     // Catch: Throwable -> L11
        r02.f11777c.execute(new C1071q(this));     // Catch: Throwable -> L11
        AbstractC1379b.f13436a.getClass();
        return;
    L11:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L14
    L16:
        throw th;
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    @Override // k2.InterfaceC1260f
    public Object apply(Object r21) {
        switch(this.f317a) {
            case 28: goto L33;
            default: goto L4;
        };
    L4:
        SQLiteDatabase r52 = (SQLiteDatabase) r21;
        C0729b r6 = C1262h.f12902e;
        C1262h r62 = (C1262h) this.f318b;
        long r9 = r62.b().compileStatement("PRAGMA page_size").simpleQueryForLong() * r62.b().compileStatement("PRAGMA page_count").simpleQueryForLong();
        C1255a r63 = r62.f12906d;
        if (r9 >= r63.f12888a) goto L67;
        C1011b r7 = (C1011b) this.f319c;
        Long r8 = C1262h.c(r52, r7);
        if (r8 == null) goto L10;
        long r72 = r8.longValue();
    L14:
        C1010a r92 = (C1010a) this.f320d;
        C1014e r10 = r92.f11195c;
        byte[] r11 = r10.f11208b;
        int r12 = r11.length;
        int r64 = r63.f12892e;
        if (r12 > r64) goto L17;
        boolean r122 = true;
    L18:
        ContentValues r13 = new ContentValues();
        r13.put("context_id", Long.valueOf(r72));
        r13.put("transport_name", r92.f11193a);
        r13.put("timestamp_ms", Long.valueOf(r92.f11196d));
        r13.put("uptime_ms", Long.valueOf(r92.f11197e));
        r13.put("payload_encoding", r10.f11207a.f9534a);
        r13.put("code", r92.f11194b);
        r13.put("num_attempts", 0);
        r13.put("inline", Boolean.valueOf(r122));
        if (r122 == false) goto L21;
        byte[] r22 = r11;
    L22:
        r13.put("payload", r22);
        long r73 = r52.insert("events", null, r13);
        if (r122 == true) goto L27;
        int r102 = (int) Math.ceil(r11.length / r64);
        int r123 = 1;
    L25:
        if (r123 > r102) goto L27;
        byte[] r132 = Arrays.copyOfRange(r11, (r123 - 1) * r64, Math.min(r123 * r64, r11.length));
        ContentValues r14 = new ContentValues();
        r14.put("event_id", Long.valueOf(r73));
        r14.put("sequence_num", Integer.valueOf(r123));
        r14.put("bytes", r132);
        r52.insert("event_payloads", null, r14);
        r123 = r123 + 1;
    L27:
        Iterator r15 = Collections.unmodifiableMap(r92.f11198f).entrySet().iterator();
    L29:
        if (r15.hasNext() == false) goto L32;
        Map.Entry r42 = (Map.Entry) r15.next();
        ContentValues r65 = new ContentValues();
        r65.put("event_id", Long.valueOf(r73));
        r65.put("name", (String) r42.getKey());
        r65.put("value", (String) r42.getValue());
        r52.insert("event_metadata", null, r65);
        goto L29
    L32:
        return Long.valueOf(r73);
    L21:
        r22 = new byte[0];
        goto L22
    L17:
        r122 = false;
        goto L18
    L10:
        ContentValues r82 = new ContentValues();
        r82.put("backend_name", r7.f11199a);
        r82.put("priority", Integer.valueOf(AbstractC1396a.a(r7.f11201c)));
        r82.put("next_request_ms", 0);
        byte[] r74 = r7.f11200b;
        if (r74 == null) goto L13;
        r82.put("extras", Base64.encodeToString(r74, 0));
    L13:
        r72 = r52.insert("transport_contexts", null, r82);
        goto L14
    L67:
        return -1L;
    L33:
        Cursor r43 = (Cursor) r21;
        C0729b r53 = C1262h.f12902e;
    L35:
        if (r43.moveToNext() == false) goto L60;
        long r54 = r43.getLong(0);
        if (r43.getInt(7) == 0) goto L39;
        boolean r75 = true;
    L40:
        B3.E r83 = new B3.E();
        r83.f529f = new HashMap();
        String r103 = r43.getString(1);
        if (r103 == null) goto L59;
        r83.f524a = r103;
        r83.f527d = Long.valueOf(r43.getLong(2));
        r83.f528e = Long.valueOf(r43.getLong(3));
        if (r75 == false) goto L49;
        String r104 = r43.getString(4);
        if (r104 != null) goto L47;
        C0729b r105 = C1262h.f12902e;
    L48:
        r83.f526c = new C1014e(r105, r43.getBlob(5));
    L55:
        if (r43.isNull(6) == true) goto L57;
        r83.f525b = Integer.valueOf(r43.getInt(6));
    L57:
        ((ArrayList) this.f319c).add(new C1256b(r54, (C1011b) this.f320d, r83.e()));
        goto L35
    L47:
        r105 = new C0729b(r104);
        goto L48
    L49:
        String r106 = r43.getString(4);
        if (r106 != null) goto L52;
        C0729b r107 = C1262h.f12902e;
    L53:
        r83.f526c = new C1014e(r107, (byte[]) C1262h.h(((C1262h) this.f318b).b().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(r54)}, null, null, "sequence_num"), C1259e.f12897b));
        goto L55
    L52:
        r107 = new C0729b(r106);
        goto L53
    L59:
        throw new NullPointerException("Null transportName");
    L39:
        r75 = false;
        goto L40
    L60:
        return null;
    }

    @Override // e5.InterfaceC1085v
    public void b(Z r32) {
        C1076s r02 = (C1076s) this.f320d;
        AbstractC1379b.c();
        C1380c r12 = r02.f11776b;     // Catch: Throwable -> L6
        AbstractC1379b.a();     // Catch: Throwable -> L6
        AbstractC1379b.b();     // Catch: Throwable -> L6
        r02.f11777c.execute(new C1065o(this, r32));     // Catch: Throwable -> L6
        AbstractC1379b.f13436a.getClass();
        return;
    L6:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    @Override // e5.InterfaceC1085v
    public void c(L3.c r32) {
        C1076s r02 = (C1076s) this.f320d;
        AbstractC1379b.c();
        C1380c r12 = r02.f11776b;     // Catch: Throwable -> L6
        AbstractC1379b.a();     // Catch: Throwable -> L6
        AbstractC1379b.b();     // Catch: Throwable -> L6
        r02.f11777c.execute(new C1065o(this, r32));     // Catch: Throwable -> L6
        AbstractC1379b.f13436a.getClass();
        return;
    L6:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    @Override // T0.c
    public T0.b d() {
        LocaleList r02 = AbstractC0083h.f();
        D3.f r12 = (D3.f) this.f320d;
        monitor-enter(r12);
        T0.b r22 = (T0.b) this.f319c;     // Catch: Throwable -> L13
        if (r22 != null) goto L7;
    L10:
        int r23 = AbstractC0083h.b(r02);     // Catch: Throwable -> L13
        ArrayList r32 = new ArrayList(r23);     // Catch: Throwable -> L13
        int r42 = 0;
    L11:
        if (r42 >= r23) goto L15;
        r32.add(new T0.a(AbstractC0083h.m(r02, r42)));     // Catch: Throwable -> L13
        r42 = r42 + 1;     // Catch: Throwable -> L13
        goto L11
    L15:
        T0.b r24 = new T0.b(r32);     // Catch: Throwable -> L13
        this.f318b = r02;     // Catch: Throwable -> L13
        this.f319c = r24;     // Catch: Throwable -> L13
        monitor-exit(r12);
        return r24;
    L7:
        if (r02 != ((LocaleList) this.f318b)) goto L10;
        monitor-exit(r12);
        return r22;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // e5.InterfaceC1085v
    public void e(j0 r12, EnumC1082u r22, Z r32) {
        AbstractC1379b.c();
        C1380c r23 = ((C1076s) this.f320d).f11776b;     // Catch: Throwable -> L6
        AbstractC1379b.a();     // Catch: Throwable -> L6
        m(r12, r32);     // Catch: Throwable -> L6
        AbstractC1379b.f13436a.getClass();
        return;
    L6:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    public void f(M1.l r42) {
        if (((ArrayList) this.f318b).contains(r42) == true) goto L14;
        ArrayList r02 = (ArrayList) this.f318b;
        monitor-enter(r02);
        ((ArrayList) this.f318b).add(r42);     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        r42.f3972p = true;
        return;
    L10:
        th = move-exception;
        throw th;
    L14:
        throw new IllegalStateException("Fragment already added: " + r42);
    }

    public void g(Q4.s r52) {
        kotlin.jvm.internal.l.g(r52, "layer");
        String r12 = (String) this.f319c;
        if (r12 == null) goto L5;
        r52.a((MapboxStyleManager) this.f318b, new LayerPosition(r12, null, null));
        return;
    L5:
        String r13 = (String) this.f320d;
        if (r13 == null) goto L8;
        r52.a((MapboxStyleManager) this.f318b, new LayerPosition(null, r13, null));
        return;
    L8:
        r52.a((MapboxStyleManager) this.f318b, null);
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        switch(this.f317a) {
            case 11: goto L8;
            case 20: goto L7;
            default: goto L5;
        };
    L8:
        long r02 = Thread.currentThread().getId();
        if (r02 == AbstractC0460b.f6408a) goto L16;
        a0.e r22 = (a0.e) ((AtomicReference) this.f318b).get();
        int r03 = r22.a(r02);
        if (r03 >= 0) goto L17;
        return null;
    L17:
        return r22.f7653c[r03];
    L16:
        return this.f320d;
    L5:
        return new j2.d((Context) ((L3.c) this.f318b).f3528b, (InterfaceC1257c) ((InterfaceC1406a) this.f319c).get(), (C1228b) ((W3.a) this.f320d).get());
    L7:
        return new e2.i(new C1380c(), new Z3.a(13), (InterfaceC1199b) ((B3.G) this.f318b).get(), (j2.h) ((B3.E) this.f319c).get(), (j2.i) ((C0092q) this.f320d).get());
    }

    @Override // l2.InterfaceC1298b
    public Object h() {
        C1198a r02 = (C1198a) this.f318b;
        C1262h r12 = (C1262h) r02.f12534d;
        r12.getClass();
        C1011b r22 = (C1011b) this.f319c;
        C1010a r32 = (C1010a) this.f320d;
        Log.d("TransportRuntime.".concat("SQLiteEventStore"), "Storing event with priority=" + r22.f11201c + ", name=" + r32.f11193a + " for destination " + r22.f11199a);
        ((Long) r12.d(new O(r12, r22, r32, 29))).getClass();
        r02.f12531a.a(r22, 1, false);
        return null;
    }

    public synchronized void i() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (((LinkedHashSet) this.f318b).isEmpty() == true) goto L6;
        ((N3.n) this.f319c).e(0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    @Override // T0.c
    public Locale j(String r42) {
        Locale r02 = Locale.forLanguageTag(r42);
        if (kotlin.jvm.internal.l.c(r02.toLanguageTag(), "und") == false) goto L5;
        Log.e("Locale", "The language tag " + r42 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
    L5:
        return r02;
    }

    public void k() {
        ((C3.g) this.f320d).d();
        ScheduledFuture r02 = (ScheduledFuture) this.f319c;
        if (r02 == null) goto L6;
        r02.cancel(false);
        G();
        return;
    }

    public void l() {
        ((ArrayList) this.f319c).clear();
        this.f320d = (D0.F) this.f318b;
        ((D0.F) this.f318b).N();
    }

    public void m(j0 r52, Z r6) {
        C1076s r02 = (C1076s) this.f320d;
        C0828p r12 = r02.f11782i.f9935a;
        r02.f11780f.getClass();
        if (r12 != null) goto L6;
        r12 = null;
    L6:
        if (r52.f9995a != i0.f9963d) goto L11;
        if (r12 == null) goto L11;
        if (r12.a() == false) goto L11;
        P0 r53 = new P0(1);
        r02.j.h(r53);
        r52 = j0.f9987h.a("ClientCall was cancelled at or after deadline. " + r53);
        r6 = new Z();
    L11:
        AbstractC1379b.b();
        r02.f11777c.execute(new C1068p(this, r52, r6));
    }

    public void o(Object r32) {
        ((ArrayList) this.f319c).add(this.f320d);
        this.f320d = r32;
    }

    public M1.l p(String r22) {
        M1.E r23 = (M1.E) ((HashMap) this.f319c).get(r22);
        if (r23 != null) goto L5;
        return null;
    L5:
        return r23.f3871c;
    }

    public M1.l q(String r42) {
        Iterator r02 = ((HashMap) this.f319c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L13;
        M1.E r12 = (M1.E) r02.next();
        if (r12 == null) goto L4;
        M1.l r13 = r12.f3871c;
        if (r42.equals(r13.f3966e) == true) goto L11;
        r13 = r13.f3981y.f4020c.q(r42);
    L11:
        if (r13 == null) goto L4;
        return r13;
    L13:
        return null;
    }

    public ArrayList r() {
        ArrayList r02 = new ArrayList();
        Iterator r12 = ((HashMap) this.f319c).values().iterator();
    L4:
        if (r12.hasNext() == false) goto L8;
        M1.E r22 = (M1.E) r12.next();
        if (r22 == null) goto L4;
        r02.add(r22);
        goto L4
    L8:
        return r02;
    }

    public Object s() {
        return this.f320d;
    }

    public List t() {
        if (((ArrayList) this.f318b).isEmpty() == true) goto L5;
        ArrayList r02 = (ArrayList) this.f318b;
        monitor-enter(r02);
        ArrayList r12 = new ArrayList((ArrayList) this.f318b);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        return r12;
    L11:
        th = move-exception;
        throw th;
    L5:
        return Collections.emptyList();
    }

    public U u() {
        U r02 = (U) this.f319c;
        if (r02 == null) goto L5;
        return r02;
    L5:
        kotlin.jvm.internal.l.l("keyboardActions");
        throw null;
    }

    public Method v(Class r32) {
        Method r33 = w(r32, (String) this.f319c, (Class[]) this.f320d);
        if (r33 == null) goto L10;
        Class r02 = (Class) this.f318b;
        if (r02 != null) goto L7;
        return r33;
    L7:
        if (r02.isAssignableFrom(r33.getReturnType()) == true) goto L12;
        return null;
    L12:
        return r33;
    L10:
        return r33;
    }

    public C1017h x(C0729b r52, b2.e r6) {
        Set r02 = (Set) this.f318b;
        if (r02.contains(r52) == false) goto L7;
        return new C1017h((C1011b) this.f319c, r52, r6, (e2.i) this.f320d);
    L7:
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{r52, r02}));
    }

    public X y(kotlin.jvm.internal.e r6, String r7) {
        kotlin.jvm.internal.l.g(r7, "key");
        androidx.lifecycle.a0 r02 = (androidx.lifecycle.a0) this.f318b;
        r02.getClass();
        LinkedHashMap r03 = r02.f9383a;
        X r12 = (X) r03.get(r7);
        Class r32 = r6.f12973a;
        kotlin.jvm.internal.l.g(r32, "jClass");
        Map r22 = kotlin.jvm.internal.e.f12970b;
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer r23 = (Integer) r22.get(r32);
        if (r23 == null) goto L6;
        boolean r24 = kotlin.jvm.internal.A.e(r23.intValue(), r12);
    L9:
        androidx.lifecycle.Z r33 = (androidx.lifecycle.Z) this.f319c;
        if (r24 == true) goto L12;
        P1.c r13 = new P1.c((P1.b) this.f320d);
        Q1.b r25 = Q1.b.f5749a;
        ((LinkedHashMap) r13.f5568b).put(r25, r7);
        X r62 = r33.f(r6, r13);     // Catch: AbstractMethodError -> L21
    L24:
        kotlin.jvm.internal.l.g(r62, "viewModel");
        X r72 = (X) r03.put(r7, r62);
        if (r72 == null) goto L27;
        r72.a();
    L27:
        return r62;
    L21:
        r62 = r33.i(T3.A.y(r6), r13);     // Catch: AbstractMethodError -> L23
    L23:
        r62 = r33.a(T3.A.y(r6));
        goto L24
    L12:
        if ((r33 instanceof V) == false) goto L16;
        V r34 = (V) r33;
        kotlin.jvm.internal.l.d(r12);
        C0705v r63 = r34.f9375d;
        if (r63 == null) goto L16;
        V1.d r73 = r34.f9376e;
        kotlin.jvm.internal.l.d(r73);
        androidx.lifecycle.Q.a(r12, r73, r63);
    L16:
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        return r12;
    L6:
        if (r32.isPrimitive() == false) goto L8;
        r32 = T3.A.z(kotlin.jvm.internal.y.a(r32));
    L8:
        r24 = r32.isInstance(r12);
        goto L9
    }

    public boolean z(CharSequence r8, int r9, int r10, I1.w r11) {
        if ((r11.f2987c & 3) != 0) goto L19;
        I1.d r12 = (I1.d) this.f320d;
        J1.a r42 = r11.c();
        int r52 = r42.a(8);
        if (r52 == 0) goto L7;
        ((ByteBuffer) r42.f3110d).getShort(r52 + r42.f3107a);
    L7:
        r12.getClass();
        ThreadLocal r43 = I1.d.f2935b;
        if (r43.get() != null) goto L10;
        r43.set(new StringBuilder());
    L10:
        StringBuilder r44 = (StringBuilder) r43.get();
        r44.setLength(0);
    L11:
        if (r9 >= r10) goto L13;
        r44.append(r8.charAt(r9));
        r9 = r9 + 1;
        goto L11
    L13:
        TextPaint r82 = r12.f2936a;
        String r92 = r44.toString();
        int r102 = j1.e.f12672a;
        boolean r83 = j1.d.a(r82, r92);
        int r93 = r11.f2987c & 4;
        if (r83 == false) goto L16;
        int r84 = r93 | 2;
    L17:
        r11.f2987c = r84;
        goto L19
    L16:
        r84 = r93 | 1;
    L19:
        if ((r11.f2987c & 3) != 2) goto L22;
        return true;
    L22:
        return false;
    }

    public /* synthetic */ O(int r12, boolean r22) {
        this.f317a = r12;
    }

    public /* synthetic */ O(Object r12, Object r22, Object r32, int r42) {
        this.f317a = r42;
        this.f318b = r12;
        this.f319c = r22;
        this.f320d = r32;
    }

    public O(int r22) {
        this.f317a = r22;
        switch(r22) {
            case 11: goto L10;
            case 12: goto L4;
            case 13: goto L8;
            case 14: goto L4;
            case 15: goto L6;
            default: goto L4;
        };
    L4:
        this.f318b = new ArrayList();
        this.f319c = new HashMap();
        return;
    L6:
        this.f318b = new WeakHashMap();
        this.f319c = new WeakHashMap();
        this.f320d = new WeakHashMap();
        return;
    L8:
        this.f320d = new D3.f(7);
        return;
    L10:
        this.f318b = new AtomicReference(a0.f.f7654a);
        this.f319c = new Object();
    }

    public O(androidx.lifecycle.a0 r22, androidx.lifecycle.Z r32, P1.b r42) {
        this.f317a = 8;
        kotlin.jvm.internal.l.g(r22, "store");
        kotlin.jvm.internal.l.g(r42, "extras");
        this.f318b = r22;
        this.f319c = r32;
        this.f320d = r42;
    }

    public O(InterfaceC0183e1 r22) {
        this.f317a = 3;
        this.f318b = r22;
    }

    public O(C0794f r12, F3.e r13, N3.k r14, N3.e r15, Context r16, N3.p r17, ScheduledExecutorService r18) {
        this.f317a = 6;
        LinkedHashSet r8 = new LinkedHashSet();
        this.f318b = r8;
        this.f319c = new N3.n(r12, r13, r14, r15, r16, r8, r17, r18);
        this.f320d = r18;
    }

    public O(View r32) {
        this.f317a = 12;
        this.f318b = r32;
        EnumC1506f[] r02 = EnumC1506f.f14125a;
        this.f319c = I2.b.K(new J(this, 29));
        this.f320d = new x2.i(r32);
    }

    public O(Context r32, LocationManager r42) {
        this.f317a = 25;
        this.f320d = new X2.f(2);
        this.f318b = r32;
        this.f319c = r42;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public O(C0723k r22, String r32, B5.a r42) {
        this.f317a = 17;
        this.f318b = r22;
        this.f319c = r32;
        this.f320d = (kotlin.jvm.internal.m) r42;
    }

    public O(C0092q r8, Z3.a r9, I1.d r10, Set r11) {
        this.f317a = 4;
        this.f318b = r9;
        this.f319c = r8;
        this.f320d = r10;
        if (r11.isEmpty() == true) goto L9;
        Iterator r82 = r11.iterator();
    L7:
        if (r82.hasNext() == false) goto L11;
        int[] r92 = (int[]) r82.next();
        String r12 = new String(r92, 0, r92.length);
        I1.o r6 = new C2.f(r12, 2);
        I(r12, 0, r12.length(), 1, true, r6);
        goto L7
    L11:
        return;
    }

    public O(R0.q r22, O r32) {
        this.f317a = 14;
        this.f318b = r22;
        this.f319c = r32;
        this.f320d = r22.f6260a;
    }

    public O(D0.F r22) {
        this.f317a = 2;
        this.f318b = r22;
        this.f319c = new ArrayList();
        this.f320d = r22;
    }
}
