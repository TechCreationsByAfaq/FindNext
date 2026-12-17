package B3;

import A.x0;
import B.C0045n;
import D1.C0147d;
import D1.C0153j;
import D1.C0156m;
import D1.e0;
import L5.C0316u;
import L5.InterfaceC0302j0;
import T3.C0534n;
import T3.C0536p;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import c3.C0794f;
import c3.C0803o;
import c5.j0;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import com.google.android.gms.internal.p002firebaseauthapi.zzba;
import com.google.android.gms.internal.p002firebaseauthapi.zzco;
import com.google.android.gms.internal.p002firebaseauthapi.zzmy;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.protobuf.A0;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.Style;
import d4.AbstractC0984a;
import e5.J0;
import e5.R0;
import e5.Y1;
import e5.e2;
import e5.g2;
import g2.InterfaceC1128b;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import k2.InterfaceC1257c;
import l0.C1278f;
import l1.InterfaceMenuItemC1296a;
import m3.AbstractC1368c;
import m3.AbstractC1375j;
import m3.C1371f;
import m3.C1372g;
import m3.C1374i;
import m3.InterfaceC1373h;
import n5.InterfaceC1406a;
import o5.C1514n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import r.C1590H;
import s5.AbstractC1693g;
import t.AbstractC1700b;
import t.AbstractC1704f;
import t.C1702d;
import t.C1703e;
import t5.EnumC1740a;
import u.AbstractC1756i;
import u.InterfaceC1744C;
import u.InterfaceC1765s;
import u.o0;
import u.q0;
import u5.AbstractC1783c;
import x3.EnumC1936A;
import y3.AbstractC1968g;
import y3.C1963b;
import y3.C1969h;
import y3.C1972k;
import y3.C1974m;
import y3.C1975n;

/* renamed from: B3.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0092q implements Q4.t, InterfaceC1128b, Continuation, o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f647a;

    /* renamed from: b, reason: collision with root package name */
    public Object f648b;

    /* renamed from: c, reason: collision with root package name */
    public Object f649c;

    /* renamed from: d, reason: collision with root package name */
    public Object f650d;

    /* renamed from: e, reason: collision with root package name */
    public Object f651e;

    public /* synthetic */ C0092q(int r12) {
        this.f647a = r12;
    }

    public static m3.l w(List r8, Map r9, Comparator r10) {
        C0092q r02 = new C0092q(r9, r8);
        Collections.sort(r8, r10);
        m3.k r92 = new m3.k(r8.size());
        int r12 = r92.f13424b - 1;
        int r82 = r8.size();
    L3:
        if (r12 < 0) goto L12;
        if ((r92.f13423a & (1 << r12)) != 0) goto L7;
        boolean r32 = true;
    L8:
        int r42 = (int) Math.pow(2.0d, r12);
        r12 = r12 - 1;
        r82 = r82 - r42;
        if (r32 == true) goto L10;
        r02.x(2, r42, r82);
        r82 = r82 - r42;
        r02.x(1, r42, r82);
        goto L3
    L10:
        r02.x(2, r42, r82);
        goto L3
    L7:
        r32 = false;
        goto L8
    L12:
        InterfaceC1373h r93 = (AbstractC1375j) r02.f650d;
        if (r93 != null) goto L16;
        r93 = C1372g.f13418a;
    L16:
        return new m3.l(r93, r10);
    }

    public m.e A(m.a r6) {
        ArrayList r02 = (ArrayList) this.f649c;
        int r12 = r02.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L10;
        m.e r32 = (m.e) r02.get(r22);
        if (r32 == null) goto L9;
        if (r32.f13272b != r6) goto L9;
        return r32;
    L9:
        r22 = r22 + 1;
        goto L3
    L10:
        m.e r13 = new m.e((Context) this.f650d, r6);
        r02.add(r13);
        return r13;
    }

    public HashMap B(Iterable r52) {
        HashMap r02 = new HashMap();
        ArrayList r12 = new ArrayList();
        Iterator r53 = r52.iterator();
    L4:
        if (r53.hasNext() == false) goto L6;
        C1969h r22 = (C1969h) r53.next();
        r12.add(v.U.e(r22.f17072a));
        r02.put(r22, C1972k.g(r22));
        goto L4
    L6:
        x3.y r23 = (x3.y) this.f649c;
        v3.C r54 = new v3.C();
        r54.f16154a = 0;
        r54.f16155b = r23;
        r54.f16156c = "SELECT contents, read_time_seconds, read_time_nanos, document_type, path FROM remote_documents WHERE path IN (";
        r54.f16158e = Collections.emptyList();
        r54.f16157d = ") ORDER BY path";
        r54.f16159f = r12.iterator();
        C3.k r13 = new C3.k();
    L8:
        if (((Iterator) r54.f16159f).hasNext() == false) goto L22;
        Cursor r24 = r54.e().O();
    L31:
        if (r24.moveToNext() == false) goto L14;
        I(r13, r02, r24, null);     // Catch: Throwable -> L15
        goto L31
    L14:
        r24.close();
    L15:
        th = move-exception;
        if (r24 != null) goto L33;
    L21:
        throw th;
    L33:
        r24.close();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        th.addSuppressed(th);
        goto L21
    L22:
        r13.a();
        ((C.y) this.f651e).e((x3.y) this.f649c);
        monitor-enter(r02);
        monitor-exit(r02);     // Catch: Throwable -> L26
        return r02;
    L26:
        th = move-exception;
        throw th;
    }

    public HashMap C(List r17, C1963b r18, int r19, EnumC1936A r20, D r21, Z3.a r22) {
        C0803o r32 = r18.f17059a.f17089a;
        C1969h r02 = r18.f17060b;
        StringBuilder r42 = new StringBuilder("SELECT contents, read_time_seconds, read_time_nanos, document_type, path FROM remote_documents WHERE path >= ? AND path < ? AND path_length = ? ");
        if (r20 != null) goto L5;
        String r52 = "";
    L6:
        StringBuilder r43 = C3.v.g(S0.r.u(r42, r52, "AND (read_time_seconds > ? OR ( read_time_seconds = ? AND read_time_nanos > ?) OR ( read_time_seconds = ? AND read_time_nanos = ? and path > ?)) "), r17.size(), " UNION ");
        r43.append("ORDER BY read_time_seconds, read_time_nanos, path LIMIT ?");
        boolean r53 = true;
        if (r20 == null) goto L9;
        int r7 = 1;
    L10:
        Object[] r72 = new Object[(r17.size() * (r7 + 9)) + 1];
        Iterator r8 = r17.iterator();
        int r9 = 0;
    L12:
        if (r8.hasNext() == false) goto L21;
        C1974m r10 = (C1974m) r8.next();
        String r11 = v.U.e(r10);
        int r12 = r9 + 1;
        r72[r9] = r11;
        int r13 = r9 + 2;
        StringBuilder r14 = new StringBuilder(r11);
        int r112 = r14.length() - (r53 ? 1 : 0);
        char r15 = r14.charAt(r112);
        if (r15 != r53) goto L16;
    L15:
        Iterator r172 = r8;
        StringBuilder r222 = r43;
        D5.b.B(r53, "successor may only operate on paths generated by encode", new Object[0]);
        r14.setCharAt(r112, (char) (r15 + 1));
        r72[r12] = r14.toString();
        int r44 = r9 + 3;
        r72[r13] = Integer.valueOf(r10.f17066a.size() + 1);
        if (r20 == null) goto L20;
        r72[r44] = Integer.valueOf(r20.f16858a);
        r44 = r9 + 4;
    L20:
        r72[r44] = Long.valueOf(r32.f9858a);
        r72[r44 + 1] = Long.valueOf(r32.f9858a);
        r72[r44 + 2] = Integer.valueOf(r32.f9859b);
        r72[r44 + 3] = Long.valueOf(r32.f9858a);
        r72[r44 + 4] = Integer.valueOf(r32.f9859b);
        r9 = r44 + 6;
        r72[r44 + 5] = v.U.e(r02.f17072a);
        r43 = r222;
        r53 = true;
        r8 = r172;
        goto L12
    L16:
        r53 = false;
        goto L15
    L21:
        r72[r9] = Integer.valueOf(r19);
        C3.k r03 = new C3.k();
        HashMap r23 = new HashMap();
        C1278f r33 = ((x3.y) this.f649c).g(r43.toString());
        r33.i(r72);
        Cursor r34 = r33.O();
    L46:
        if (r34.moveToNext() == false) goto L27;
        I(r03, r23, r34, r21);     // Catch: Throwable -> L34
        goto L46
    L27:
        r34.close();
        r03.a();
        ((C.y) this.f651e).e((x3.y) this.f649c);
        monitor-enter(r23);
        monitor-exit(r23);     // Catch: Throwable -> L31
        return r23;
    L31:
        th = move-exception;
        throw th;
    L34:
        th = move-exception;
        if (r34 == null) goto L52;
        r34.close();     // Catch: Throwable -> L39
        throw th;
    L39:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L52:
        throw th;
    L9:
        r7 = 0;
        goto L10
    L5:
        r52 = " AND (document_type IS NULL OR document_type = ?) ";
        goto L6
    }

    public u.r D(u.r r18, u.r r19) {
        if (((u.r) this.f651e) != null) goto L5;
        this.f651e = r18.c();
    L5:
        u.r r12 = (u.r) this.f651e;
        if (r12 == null) goto L19;
        int r13 = r12.b();
        int r42 = 0;
    L8:
        if (r42 >= r13) goto L14;
        u.r r52 = (u.r) this.f651e;
        if (r52 == null) goto L12;
        float r7 = r18.a(r42);
        float r9 = r19.a(r42);
        C1703e r10 = (C1703e) ((C2.f) this.f649c).f898b;
        double r11 = r10.b(r9);
        double r132 = AbstractC1704f.f15481a;
        float r22 = r10.f15479a * r10.f15480b;
        int r102 = r13;
        r52.e(r42, (Math.signum(r9) * ((float) (Math.exp((r132 / (r132 - 1.0d)) * r11) * r22))) + r7);
        r42 = r42 + 1;
        r13 = r102;
        goto L8
    L12:
        kotlin.jvm.internal.l.l("targetVector");
        throw null;
    L14:
        u.r r23 = (u.r) this.f651e;
        if (r23 == null) goto L17;
        return r23;
    L17:
        kotlin.jvm.internal.l.l("targetVector");
        throw null;
    L19:
        kotlin.jvm.internal.l.l("targetVector");
        throw null;
    }

    public u.r E(long r16, u.r r18, u.r r19) {
        if (((u.r) this.f650d) != null) goto L5;
        this.f650d = r18.c();
    L5:
        u.r r12 = (u.r) this.f650d;
        if (r12 == null) goto L23;
        int r13 = r12.b();
        int r42 = 0;
    L8:
        if (r42 >= r13) goto L18;
        u.r r52 = (u.r) this.f650d;
        if (r52 == null) goto L16;
        r18.getClass();
        long r9 = r16 / 1000000;
        C1702d r7 = ((C1703e) ((C2.f) this.f649c).f898b).a(r19.a(r42));
        long r11 = r7.f15478c;
        if (r11 <= 0) goto L14;
        float r8 = r9 / r11;
    L15:
        r52.e(r42, (((Math.signum(r7.f15476a) * AbstractC1700b.a(r8).f15473b) * r7.f15477b) / r11) * 1000.0f);
        r42 = r42 + 1;
        goto L8
    L14:
        r8 = 1.0f;
        goto L15
    L16:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    L18:
        u.r r14 = (u.r) this.f650d;
        if (r14 == null) goto L21;
        return r14;
    L21:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    L23:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    }

    public boolean F(m.a r32, MenuItem r42) {
        m.e r33 = A(r32);
        n.s r02 = new n.s((Context) this.f650d, (InterfaceMenuItemC1296a) r42);
        return ((ActionMode.Callback) this.f648b).onActionItemClicked(r33, r02);
    }

    public boolean G(m.a r42, n.l r52) {
        m.e r43 = A(r42);
        C1590H r02 = (C1590H) this.f651e;
        Menu r12 = (Menu) r02.get(r52);
        if (r12 != null) goto L6;
        r12 = new n.B((Context) this.f650d, r52);
        r02.put(r52, r12);
    L6:
        return ((ActionMode.Callback) this.f648b).onCreateActionMode(r43, r12);
    }

    public void H(j0 r32) {
        Object r02 = this.f649c;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (((j0) this.f650d) == null) goto L10;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L10:
        this.f650d = r32;     // Catch: Throwable -> L8
        boolean r12 = ((HashSet) this.f648b).isEmpty();     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        if (r12 == false) goto L18;
        ((R0) this.f651e).f11413H.f(r32);
        return;
    }

    public void I(C3.k r11, final HashMap r12, Cursor r13, final D r14) {
        final byte[] r32 = r13.getBlob(0);
        final int r42 = r13.getInt(1);
        final int r52 = r13.getInt(2);
        final boolean r6 = r13.isNull(3);
        final String r7 = r13.getString(4);
        Runnable r02 = new x3.z(this, r32, r42, r52, r6, r7, r14, r12);
        if (r13.isFirst() == true) goto L5;
    L7:
        r11.b(r02);
        return;
    L5:
        if (r13.isLast() == false) goto L7;
        r02.run();
    }

    public void J(ArrayList r8) {
        if (r8.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r02 = new ArrayList();
        AbstractC1368c r12 = AbstractC1968g.f17069a;
        Iterator r82 = r8.iterator();
    L7:
        if (r82.hasNext() == false) goto L9;
        C1969h r22 = (C1969h) r82.next();
        r02.add(v.U.e(r22.f17072a));
        r12 = r12.k(r22, C1972k.h(r22, C1975n.f17088b));
        goto L7
    L9:
        List r83 = Collections.emptyList();
        Iterator r03 = r02.iterator();
    L11:
        if (r03.hasNext() == false) goto L19;
        ArrayList r23 = new ArrayList(r83);
        int r32 = 0;
    L14:
        if (r03.hasNext() == false) goto L18;
        if (r32 >= (900 - r83.size())) goto L18;
        r23.add(r03.next());
        r32 = r32 + 1;
    L18:
        Object[] r24 = r23.toArray();
        ((x3.y) this.f649c).b("DELETE FROM remote_documents WHERE path IN (" + C3.v.g("?", r24.length, ", ") + ")", r24);
        goto L11
    L19:
        ((x3.r) this.f650d).h(r12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [U5.a] */
    public Object K(AbstractC1783c r8) {
        if ((r8 instanceof e0) == false) goto L7;
        e0 r02 = (e0) r8;
        int r12 = r02.f1456e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1456e = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f1454c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1456e;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L20;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        U5.a r14 = r02.f1453b;
        C0092q r03 = r02.f1452a;
        K2.h.R(r82);     // Catch: Throwable -> L15
    L35:
        ((C0316u) r03.f650d).J(r32);     // Catch: Throwable -> L15
        ((U5.d) r14).e(null);
        return r32;
    L15:
        Throwable th = th;
    L41:
        ((U5.d) r14).e(null);
        throw th;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        ?? r23 = r02.f1453b;
        C0092q r52 = r02.f1452a;
        K2.h.R(r82);
        U5.d r83 = r23;
    L45:
    L39:
        th = move-exception;
        r14 = r83;
        th = th;
        goto L41
    L28:
        if (((C0316u) r52.f650d).H() == false) goto L31;
        r83.e(null);
        return r32;
    L31:
        r02.f1452a = r52;     // Catch: Throwable -> L39
        r02.f1453b = r83;     // Catch: Throwable -> L39
        r02.f1456e = 2;     // Catch: Throwable -> L39
        if (r52.y(r02) != r13) goto L34;
        return r13;
    L34:
        r14 = r83;
        r03 = r52;
        goto L35
    L20:
        K2.h.R(r82);
        if (((C0316u) this.f650d).H() == false) goto L23;
        return r32;
    L23:
        r02.f1452a = this;
        r83 = (U5.d) this.f649c;
        r02.f1453b = r83;
        r02.f1456e = 1;
        if (r83.c(r02) != r13) goto L26;
        return r13;
    L26:
        r52 = this;
    L7:
        r02 = new e0(this, r8);
        goto L8
    }

    public j3.e L(JSONObject r15) {
        String r42 = r15.getString("cachedTokenState");     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        String r52 = r15.getString("applicationName");     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        boolean r6 = r15.getBoolean("anonymous");     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        String r7 = "2";
        String r8 = r15.getString("version");     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        if (r8 == null) goto L6;
        r7 = r8;
    L6:
        JSONArray r82 = r15.getJSONArray("userInfos");     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        int r9 = r82.length();     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        if (r9 != 0) goto L9;
        return null;
    L9:
        ArrayList r10 = new ArrayList(r9);     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        int r11 = 0;
        int r12 = 0;
    L10:
        if (r12 >= r9) goto L20;
        r10.add(j3.c.b(r82.getString(r12)));     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        r12 = r12 + 1;     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        goto L10
    L20:
        j3.e r83 = new j3.e(C0794f.d(r52), r10);     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        if (TextUtils.isEmpty(r42) == true) goto L23;
        zzahv r43 = zzahv.zzb(r42);     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        com.google.android.gms.common.internal.I.g(r43);     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        r83.f12732a = r43;     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
    L23:
        if (r6 == true) goto L25;
        r83.f12739m = Boolean.FALSE;     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
    L25:
        r83.f12738l = r7;     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        if (r15.has("userMetadata") == false) goto L31;
        j3.f r22 = j3.f.a(r15.getJSONObject("userMetadata"));     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        if (r22 == null) goto L31;
        r83.f12740n = r22;     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
    L31:
        if (r15.has("userMultiFactorInfo") == false) goto L47;
        JSONArray r13 = r15.getJSONArray("userMultiFactorInfo");     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        if (r13 == null) goto L47;
        ArrayList r23 = new ArrayList();     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        int r44 = 0;
    L36:
        if (r44 >= r13.length()) goto L45;
        JSONObject r62 = new JSONObject(r13.getString(r44));     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        String r53 = r62.optString("factorIdKey");     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        if ("phone".equals(r53) == false) goto L41;
        Parcelable r54 = i3.v.f(r62);     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
    L44:
        r23.add(r54);     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        r44 = r44 + 1;     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        goto L36
    L41:
        if (Objects.equals(r53, "totp") == false) goto L43;
        r54 = i3.y.f(r62);     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        goto L44
    L43:
        r54 = null;
        goto L44
    L45:
        r83.g(r23);     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
    L47:
        if (r15.has("passkeyInfo") == false) goto L55;
        JSONArray r152 = r15.getJSONArray("passkeyInfo");     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        if (r152 == null) goto L55;
        ArrayList r02 = new ArrayList();     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
    L52:
        if (r11 >= r152.length()) goto L54;
        r02.add(i3.D.d(new JSONObject(r152.getString(r11))));     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        r11 = r11 + 1;     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
        goto L52
    L54:
        r83.f12744r = r02;     // Catch: zzaao -> L12 IllegalArgumentException -> L14 ArrayIndexOutOfBoundsException -> L16 JSONException -> L18
    L55:
        return r83;
    L12:
        e = e;
    L56:
        Log.wtf(((A2.a) this.f651e).f256a, e);
        return null;
    L16:
        e = e;
    L14:
        e = e;
    L18:
        e = e;
        goto L56
    }

    public String M(String r6) {
        String r62 = ((SharedPreferences) this.f650d).getString(r6, null);
        if (r62 != null) goto L5;
        return null;
    L5:
        if (r62.startsWith("ENCRYPTED:") == false) goto L21;
        j3.p r02 = j3.p.a((Context) this.f649c, (String) this.f648b);
        String r63 = r62.substring(10);
        r02.getClass();
        com.google.android.gms.common.internal.I.g(r63);
        zzmy r22 = r02.f12766b;
        if (r22 != null) goto L25;
        Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to decrypt data");
        return null;
    L25:
        monitor-enter(r22);     // Catch: IllegalArgumentException -> L16 Throwable -> L18
        String r32 = new String(((zzba) r02.f12766b.zza().zza(zzco.zza(), zzba.class)).zza(Base64.decode(r63, 2), null), StandardCharsets.UTF_8);     // Catch: Throwable -> L13
        monitor-exit(r22);     // Catch: Throwable -> L13
        return r32;
    L13:
        th = move-exception;
        throw th;     // Catch: IllegalArgumentException -> L16 Throwable -> L18
    L18:
        e = move-exception;
        Log.e("FirebearStorageCryptoHelper", "Exception encountered while decrypting bytes:\n" + e.getMessage());
        return null;
    L21:
        return r62;
    }

    public void N(String r6, String r7) {
        j3.p r02 = j3.p.a((Context) this.f649c, (String) this.f648b);
        r02.getClass();
        com.google.android.gms.common.internal.I.g(r7);
        zzmy r12 = r02.f12766b;
        String r22 = null;
        if (r12 != null) goto L19;
        Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to encrypt data");
    L14:
        if (r22 == null) goto L21;
        ((SharedPreferences) this.f650d).edit().putString(r6, "ENCRYPTED:".concat(r22)).apply();
        return;
    L21:
        return;
    L19:
        monitor-enter(r12);     // Catch: GeneralSecurityException -> L12
        String r72 = Base64.encodeToString(((zzba) r02.f12766b.zza().zza(zzco.zza(), zzba.class)).zzb(r7.getBytes(StandardCharsets.UTF_8), null), 2);     // Catch: Throwable -> L9
        monitor-exit(r12);     // Catch: Throwable -> L9
        r22 = r72;
        goto L14
    L9:
        th = move-exception;
        throw th;     // Catch: GeneralSecurityException -> L12
    L12:
        e = move-exception;
        Log.e("FirebearStorageCryptoHelper", "Exception encountered while encrypting bytes:\n" + e.getMessage());
        goto L14
    }

    @Override // Q4.t
    public void a() {
        Q4.s r02 = (Q4.s) this.f650d;
        r02.getClass();
        r02.d("visibility", new Value("visible"));
    }

    @Override // u.o0
    public /* synthetic */ boolean b() {
        return false;
    }

    @Override // Q4.t
    public void c(int r32, int r42) {
        float[] r33 = D5.b.k(r32);
        float[] r43 = D5.b.k(r42);
        ArrayList r34 = D5.b.j(r33);
        ArrayList r44 = D5.b.j(r43);
        Q4.s r02 = (Q4.s) this.f650d;
        r02.getClass();
        r02.d("accuracy-radius-color", new Value(r34));
        r02.d("accuracy-radius-border-color", new Value(r44));
    }

    @Override // Q4.t
    public void d(Value r32) {
        Q4.s r02 = (Q4.s) this.f650d;
        r02.getClass();
        r02.d("shadow-image-size", r32);
        r02.d("bearing-image-size", r32);
        r02.d("top-image-size", r32);
    }

    @Override // Q4.t
    public boolean e() {
        MapboxStyleManager r02 = (MapboxStyleManager) this.f651e;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.styleLayerExists("mapbox-location-indicator-layer");
    }

    @Override // Q4.t
    public void f(B.O r22) {
        r22.g((Q4.s) this.f650d);
    }

    @Override // u.o0
    public u.r g(long r16, u.r r18, u.r r19, u.r r20) {
        if (((u.r) this.f648b) != null) goto L5;
        this.f648b = r18.c();
    L5:
        u.r r12 = (u.r) this.f648b;
        if (r12 == null) goto L19;
        int r13 = r12.b();
        int r42 = 0;
    L8:
        if (r42 >= r13) goto L14;
        u.r r52 = (u.r) this.f648b;
        if (r52 == null) goto L12;
        r52.e(r42, ((InterfaceC1765s) this.f649c).get(r42).b(r16, r18.a(r42), r19.a(r42), r20.a(r42)));
        r42 = r42 + 1;
        goto L8
    L12:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    L14:
        u.r r14 = (u.r) this.f648b;
        if (r14 == null) goto L17;
        return r14;
    L17:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    L19:
        kotlin.jvm.internal.l.l("valueVector");
        throw null;
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        return new j2.i((Executor) ((InterfaceC1406a) this.f649c).get(), (InterfaceC1257c) ((InterfaceC1406a) this.f648b).get(), (j2.d) ((B.O) this.f650d).get(), (l2.c) ((InterfaceC1406a) this.f651e).get());
    }

    @Override // Q4.t
    public void i(Style r22) {
        this.f651e = r22;
        Q4.s r02 = (Q4.s) this.f650d;
        r02.getClass();
        r02.f5934c = r22;
    }

    @Override // Q4.t
    public void j(int r32, float r42, Float r52) {
        float[] r33 = D5.b.k(r32);
        r33[3] = r52.floatValue();
        Q4.s r02 = (Q4.s) this.f650d;
        r02.getClass();
        r02.d("emphasis-circle-radius", new Value(r42));
        r02.d("emphasis-circle-color", new Value(D5.b.j(r33)));
    }

    @Override // Q4.t
    public void k(double r32) {
        Q4.s r02 = (Q4.s) this.f650d;
        r02.getClass();
        r02.d("bearing", new Value(r32));
    }

    @Override // Q4.t
    public void l(float r42) {
        double r02 = r42;
        Q4.s r43 = (Q4.s) this.f650d;
        r43.getClass();
        r43.d("accuracy-radius", new Value(r02));
    }

    @Override // u.o0
    public long m(u.r r8, u.r r9, u.r r10) {
        Iterator r02 = AbstractC0984a.X(0, r8.b()).iterator();
        long r12 = 0;
    L4:
        if (((H5.f) r02).f2836c == false) goto L6;
        int r32 = ((H5.f) r02).b();
        r12 = Math.max(r12, ((InterfaceC1765s) this.f649c).get(r32).d(r8.a(r32), r9.a(r32), r10.a(r32)));
        goto L4
    L6:
        return r12;
    }

    @Override // Q4.t
    public void n(MapboxMap r6) {
        kotlin.jvm.internal.l.g(r6, "style");
        this.f651e = r6;
        C4.e r02 = (C4.e) this.f649c;
        u(r6, "mapbox-location-top-icon", r02.f961a);
        u(r6, "mapbox-location-bearing-icon", r02.f962b);
        u(r6, "mapbox-location-shadow-icon", r02.f963c);
        Q4.s r62 = (Q4.s) this.f650d;
        r62.getClass();
        r62.d("top-image", new Value("mapbox-location-top-icon"));
        r62.d("bearing-image", new Value("mapbox-location-bearing-icon"));
        r62.d("shadow-image", new Value("mapbox-location-shadow-icon"));
        r62.d("location-indicator-opacity", new Value(r02.f965e));
    }

    @Override // u.o0
    public u.r p(long r16, u.r r18, u.r r19, u.r r20) {
        if (((u.r) this.f650d) != null) goto L5;
        this.f650d = r20.c();
    L5:
        u.r r12 = (u.r) this.f650d;
        if (r12 == null) goto L19;
        int r13 = r12.b();
        int r42 = 0;
    L8:
        if (r42 >= r13) goto L14;
        u.r r52 = (u.r) this.f650d;
        if (r52 == null) goto L12;
        r52.e(r42, ((InterfaceC1765s) this.f649c).get(r42).c(r16, r18.a(r42), r19.a(r42), r20.a(r42)));
        r42 = r42 + 1;
        goto L8
    L12:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    L14:
        u.r r14 = (u.r) this.f650d;
        if (r14 == null) goto L17;
        return r14;
    L17:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    L19:
        kotlin.jvm.internal.l.l("velocityVector");
        throw null;
    }

    @Override // Q4.t
    public void q(Point r6) {
        kotlin.jvm.internal.l.g(r6, "latLng");
        List r62 = AbstractC1546l.e0(new Double[]{Double.valueOf(r6.latitude()), Double.valueOf(r6.longitude()), Double.valueOf(0.0d)});
        Q4.s r02 = (Q4.s) this.f650d;
        r02.getClass();
        ArrayList r12 = new ArrayList(AbstractC1547m.i0(r62));
        Iterator r63 = r62.iterator();
    L4:
        if (r63.hasNext() == false) goto L6;
        r12.add(new Value(((Number) r63.next()).doubleValue()));
        goto L4
    L6:
        r02.d("location", new Value(r12));
    }

    @Override // u.o0
    public u.r r(u.r r10, u.r r11, u.r r12) {
        if (((u.r) this.f651e) != null) goto L5;
        this.f651e = r12.c();
    L5:
        u.r r02 = (u.r) this.f651e;
        if (r02 == null) goto L19;
        int r03 = r02.b();
        int r32 = 0;
    L8:
        if (r32 >= r03) goto L14;
        u.r r42 = (u.r) this.f651e;
        if (r42 == null) goto L12;
        r42.e(r32, ((InterfaceC1765s) this.f649c).get(r32).e(r10.a(r32), r11.a(r32), r12.a(r32)));
        r32 = r32 + 1;
        goto L8
    L12:
        kotlin.jvm.internal.l.l("endVelocityVector");
        throw null;
    L14:
        u.r r102 = (u.r) this.f651e;
        if (r102 == null) goto L17;
        return r102;
    L17:
        kotlin.jvm.internal.l.l("endVelocityVector");
        throw null;
    L19:
        kotlin.jvm.internal.l.l("endVelocityVector");
        throw null;
    }

    @Override // Q4.t
    public void s() {
        Q4.s r02 = (Q4.s) this.f650d;
        r02.getClass();
        r02.d("visibility", new Value("none"));
    }

    public void t(C1972k r11, C1975n r12) {
        D5.b.B(!r12.equals(C1975n.f17088b), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        C2.f r42 = (C2.f) this.f648b;
        r42.getClass();
        A3.a r52 = A3.b.E();
        boolean r6 = r11.e();
        H r43 = (H) r42.f898b;
        C1969h r7 = r11.f17077a;
        if (r6 == false) goto L6;
        A3.c r62 = A3.d.A();
        String r44 = r43.i(r7);
        r62.f();
        A3.d.v((A3.d) r62.f10708b, r44);
        A0 r45 = H.m(r11.f17079c.f17089a);
        r62.f();
        A3.d.w((A3.d) r62.f10708b, r45);
        A3.d r46 = (A3.d) r62.b();
        r52.f();
        A3.b.w((A3.b) r52.f10708b, r46);
    L11:
        boolean r47 = AbstractC1756i.c(r11.f17082f, 2);
        r52.f();
        A3.b.v((A3.b) r52.f10708b, r47);
        A3.b r48 = (A3.b) r52.b();
        String r53 = v.U.e(r7.f17072a);
        Integer r63 = Integer.valueOf(r7.f17072a.f17066a.size());
        C0803o r122 = r12.f17089a;
        ((x3.y) this.f649c).b("INSERT OR REPLACE INTO remote_documents (path, path_length, read_time_seconds, read_time_nanos, document_type, contents) VALUES (?, ?, ?, ?, ?, ?)", new Object[]{r53, r63, Long.valueOf(r122.f9858a), Integer.valueOf(r122.f9859b), Integer.valueOf(EnumC1936A.a(r11).f16858a), r48.d()});
        ((x3.r) this.f650d).a(r7.d());
        return;
    L6:
        if (r11.d() == false) goto L9;
        C0534n r64 = C0536p.C();
        String r49 = r43.i(r7);
        r64.f();
        C0536p.v((C0536p) r64.f10708b, r49);
        Map r410 = r11.f17081e.b().N().y();
        r64.f();
        C0536p.w((C0536p) r64.f10708b).putAll(r410);
        A0 r411 = H.m(r11.f17079c.f17089a);
        r64.f();
        C0536p.x((C0536p) r64.f10708b, r411);
        C0536p r412 = (C0536p) r64.b();
        r52.f();
        A3.b.x((A3.b) r52.f10708b, r412);
        goto L11
    L9:
        if (AbstractC1756i.c(r11.f17078b, 4) == false) goto L13;
        A3.h r65 = A3.i.A();
        String r413 = r43.i(r7);
        r65.f();
        A3.i.v((A3.i) r65.f10708b, r413);
        A0 r414 = H.m(r11.f17079c.f17089a);
        r65.f();
        A3.i.w((A3.i) r65.f10708b, r414);
        A3.i r415 = (A3.i) r65.b();
        r52.f();
        A3.b.y((A3.b) r52.f10708b, r415);
        goto L11
    L13:
        D5.b.r("Cannot encode invalid document %s", new Object[]{r11});
        throw null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r9) {
        switch(this.f647a) {
            case 10: goto L13;
            default: goto L5;
        };
    L13:
        RecaptchaAction r42 = (RecaptchaAction) this.f649c;
        FirebaseAuth r02 = (FirebaseAuth) this.f648b;
        String r22 = (String) this.f650d;
        x2.i r7 = (x2.i) this.f651e;
        if (r9.isSuccessful() == true) goto L38;
        Exception r92 = r9.getException();
        com.google.android.gms.common.internal.I.g(r92);
        if (zzaen.zzd(r92) == true) goto L19;
        Log.e("RecaptchaCallWrapper", "Initial task failed for action " + String.valueOf(r42) + "with exception - " + r92.getMessage());
        return Tasks.forException(r92);
    L19:
        if (Log.isLoggable("RecaptchaCallWrapper", 4) == false) goto L22;
        Log.i("RecaptchaCallWrapper", "Falling back to recaptcha enterprise flow for action ".concat(String.valueOf(r42)));
    L22:
        if (r02.i() != null) goto L31;
        C0794f r12 = r02.f10652a;
        j3.v r32 = new j3.v();
        E r93 = new E();
        r93.f524a = new Object();
        r93.f525b = new HashMap();
        r93.f527d = r12;
        r93.f528e = r02;
        r93.f529f = r32;
        monitor-enter(r02);
        r02.j = r93;     // Catch: Throwable -> L28
        monitor-exit(r02);
    L28:
        th = move-exception;
        throw th;
    L31:
        E r33 = r02.i();
        Task r94 = r33.p(r22, Boolean.FALSE, r42);
        return r94.continueWithTask(r7).continueWithTask(new C0092q(r22, r33, r42, r7, 11));
    L38:
        return Tasks.forResult(r9.getResult());
    L5:
        if (r9.isSuccessful() == true) goto L36;
        Exception r03 = r9.getException();
        com.google.android.gms.common.internal.I.g(r03);
        if (zzaen.zzc(r03) == false) goto L37;
        boolean r04 = Log.isLoggable("RecaptchaCallWrapper", 4);
        String r13 = (String) this.f649c;
        if (r04 == false) goto L12;
        Log.i("RecaptchaCallWrapper", "Invalid token - Refreshing Recaptcha Enterprise config and fetching new token for tenant " + r13);
    L12:
        return ((E) this.f648b).p(r13, Boolean.TRUE, (RecaptchaAction) this.f650d).continueWithTask((x2.i) this.f651e);
    L37:
        return r9;
    L36:
        return r9;
    }

    public void u(MapboxMap r8, String r9, ImageHolder r10) {
        if (r10 == null) goto L7;
        Bitmap r02 = r10.getBitmap();
        if (r02 == null) goto L7;
        r8.addImage(r9, r02);
        return;
    L7:
        Context r03 = (Context) ((WeakReference) this.f648b).get();
        if (r03 == null) goto L26;
        if (r10 == null) goto L25;
        Integer r102 = r10.getDrawableId();
        if (r102 == null) goto L25;
        Drawable r103 = AbstractC1693g.C(r03, r102.intValue());
        Expected<String, None> r04 = null;
        if (r103 != null) goto L16;
    L14:
        Bitmap r104 = null;
    L22:
        if (r104 == null) goto L24;
        r04 = r8.addImage(r9, r104);
    L24:
        if (r04 == null) goto L25;
        return;
    L16:
        if ((r103 instanceof BitmapDrawable) == false) goto L18;
        r104 = ((BitmapDrawable) r103).getBitmap();
        goto L22
    L18:
        Drawable.ConstantState r105 = r103.getConstantState();
        if (r105 == null) goto L14;
        Drawable r106 = r105.newDrawable().mutate();
        kotlin.jvm.internal.l.f(r106, "constantState.newDrawable().mutate()");
        Bitmap r22 = Bitmap.createBitmap(r106.getIntrinsicWidth(), r106.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.l.f(r22, "createBitmap(\n        dr….Config.ARGB_8888\n      )");
        Canvas r32 = new Canvas(r22);
        r106.setBounds(0, 0, r32.getWidth(), r32.getHeight());
        r106.draw(r32);
        r104 = r22;
    L25:
        MapboxLogger.logE("LocationPuck2D", "No image holder data for " + r9 + '!');
        return;
    L26:
        MapboxLogger.logE("LocationPuck2D", "Could not set 2D puck image as drawable for " + r9 + " because there is no Android Context!");
    }

    public InterfaceC1373h v(int r52, int r6) {
        if (r6 == 0) goto L4;
        Map r02 = (Map) this.f649c;
        List r22 = (List) this.f648b;
        if (r6 != 1) goto L9;
        Object r53 = r22.get(r52);
        return new C1371f(r53, r02.get(r53), null, null);
    L9:
        int r62 = r6 / 2;
        int r12 = r52 + r62;
        InterfaceC1373h r54 = v(r52, r62);
        InterfaceC1373h r63 = v(r12 + 1, r62);
        Object r13 = r22.get(r12);
        return new C1371f(r13, r02.get(r13), r54, r63);
    L4:
        return C1372g.f13418a;
    }

    public void x(int r42, int r52, int r6) {
        InterfaceC1373h r53 = v(r6 + 1, r52 - 1);
        Object r62 = ((List) this.f648b).get(r6);
        Map r02 = (Map) this.f649c;
        if (r42 != 1) goto L5;
        AbstractC1375j r43 = new C1374i(r62, r02.get(r62), null, r53);
    L7:
        if (((AbstractC1375j) this.f650d) != null) goto L9;
        this.f650d = r43;
        this.f651e = r43;
        return;
    L9:
        ((AbstractC1375j) this.f651e).q(r43);
        this.f651e = r43;
        return;
    L5:
        r43 = new C1371f(r62, r02.get(r62), null, r53);
        goto L7
    }

    public Object y(AbstractC1783c r7) {
        if ((r7 instanceof C0153j) == false) goto L7;
        C0153j r02 = (C0153j) r7;
        int r12 = r02.f1486d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1486d = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f1484b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1486d;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        C0092q r03 = r02.f1483a;
        K2.h.R(r72);
    L25:
        C0147d r73 = (C0147d) r72;
    L31:
        ((D1.Q) r03.f651e).f1402h.w(r73);
        return C1514n.f14137a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r03 = r02.f1483a;
        K2.h.R(r72);
    L30:
        r73 = (C0147d) r72;
        goto L31
    L16:
        K2.h.R(r72);
        List r74 = (List) this.f648b;
        D1.Q r23 = (D1.Q) this.f651e;
        if (r74 != null) goto L19;
    L26:
        r02.f1483a = this;
        r02.f1486d = 1;
        r72 = D1.Q.g(r23, false, r02);
        if (r72 != r13) goto L29;
        return r13;
    L29:
        r03 = this;
        goto L30
    L19:
        if (r74.isEmpty() == true) goto L26;
        D1.j0 r75 = r23.h();
        C0156m r42 = new C0156m(r23, this, null);
        r02.f1483a = this;
        r02.f1486d = 2;
        r72 = r75.b(r42, r02);
        if (r72 != r13) goto L24;
        return r13;
    L24:
        r03 = this;
    L7:
        r02 = new C0153j(this, r7);
        goto L8
    }

    public C1972k z(C1969h r22) {
        return (C1972k) B(Collections.singletonList(r22)).get(r22);
    }

    public /* synthetic */ C0092q(Object r12, int r22) {
        this.f647a = r22;
        this.f649c = r12;
    }

    public /* synthetic */ C0092q(Object r12, Object r22, Object r32, Object r42, int r52) {
        this.f647a = r52;
        this.f649c = r12;
        this.f648b = r22;
        this.f650d = r32;
        this.f651e = r42;
    }

    public C0092q(L5.D r32, C0045n r42, D1.N r52) {
        this.f647a = 2;
        this.f649c = r32;
        this.f648b = r52;
        this.f650d = I2.b.b(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, 6, null);
        this.f651e = new L3.c(2);
        InterfaceC0302j0 r33 = (InterfaceC0302j0) r32.d().get(L5.A.f3530b);
        if (r33 == null) goto L6;
        r33.invokeOnCompletion(new x0(3, r42, this));
        return;
    }

    public C0092q() {
        this.f647a = 7;
        e2 r02 = e2.f11660b;
        this.f648b = Y1.n();
        this.f650d = Y1.n();
        this.f651e = Y1.n();
        this.f649c = r02;
    }

    public C0092q(r r22, ArrayList r32, List r42, TaskCompletionSource r52) {
        this.f647a = 0;
        this.f651e = r22;
        this.f649c = r32;
        this.f648b = r42;
        this.f650d = r52;
    }

    public C0092q(C4.e r6, WeakReference r7) {
        this.f647a = 4;
        Q4.s r02 = new Q4.s("mapbox-location-indicator-layer");
        r02.f5933b.put("id", new Value("mapbox-location-indicator-layer"));
        r02.f5933b.put("type", new Value("location-indicator"));
        r02.f5933b.put("location-transition", Q4.s.b());
        r02.f5933b.put("bearing-transition", Q4.s.b());
        r02.f5933b.put("perspective-compensation", new Value(0.9d));
        r02.f5933b.put("image-pitch-displacement", new Value(4.0d));
        kotlin.jvm.internal.l.g(r6, "puckOptions");
        kotlin.jvm.internal.l.g(r7, "weakContext");
        this.f649c = r6;
        this.f648b = r7;
        this.f650d = r02;
    }

    public C0092q(x3.y r32, C2.f r42) {
        this.f647a = 17;
        this.f651e = new C.y(26);
        this.f649c = r32;
        this.f648b = r42;
    }

    public C0092q(Typeface r6, J1.b r7) {
        this.f647a = 3;
        this.f651e = r6;
        this.f649c = r7;
        this.f650d = new I1.t(1024);
        int r02 = r7.a(6);
        if (r02 == 0) goto L5;
        int r03 = r02 + r7.f3107a;
        int r04 = ((ByteBuffer) r7.f3110d).getInt(((ByteBuffer) r7.f3110d).getInt(r03) + r03);
    L6:
        this.f648b = new char[r04 * 2];
        int r62 = r7.a(6);
        if (r62 == 0) goto L9;
        int r63 = r62 + r7.f3107a;
        int r64 = ((ByteBuffer) r7.f3110d).getInt(((ByteBuffer) r7.f3110d).getInt(r63) + r63);
    L10:
        int r72 = 0;
    L11:
        if (r72 >= r64) goto L21;
        I1.w r05 = new I1.w(this, r72);
        J1.a r22 = r05.c();
        int r32 = r22.a(4);
        if (r32 == 0) goto L15;
        int r23 = ((ByteBuffer) r22.f3110d).getInt(r32 + r22.f3107a);
    L16:
        Character.toChars(r23, (char[]) this.f648b, r72 * 2);
        if (r05.b() <= 0) goto L19;
        boolean r24 = true;
    L20:
        T3.A.o("invalid metadata codepoint length", r24);
        ((I1.t) this.f650d).a(r05, 0, r05.b() - 1);
        r72 = r72 + 1;
        goto L11
    L19:
        r24 = false;
        goto L20
    L15:
        r23 = 0;
        goto L16
    L21:
        return;
    L9:
        r64 = 0;
        goto L10
    L5:
        r04 = 0;
        goto L6
    }

    public C0092q(g2 r32, J0 r42) {
        this.f647a = 6;
        this.f651e = r32;
        this.f649c = r42;
        c5.O r02 = (c5.O) r32.f11680b;
        String r33 = (String) r32.f11681c;
        c5.N r03 = r02.c(r33);
        this.f650d = r03;
        if (r03 == null) goto L7;
        this.f648b = r03.b(r42);
        return;
    L7:
        throw new IllegalStateException(f5.f.s("Could not find policy '", r33, "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files."));
    }

    public C0092q(Context r22, ActionMode.Callback r32) {
        this.f647a = 13;
        this.f650d = r22;
        this.f648b = r32;
        this.f649c = new ArrayList();
        this.f651e = new C1590H(0);
    }

    public C0092q(Map r22, List r32) {
        this.f647a = 14;
        this.f648b = r32;
        this.f649c = r22;
    }

    public C0092q(D1.Q r22, List r32) {
        this.f647a = 1;
        this.f651e = r22;
        this.f649c = new U5.d();
        this.f650d = L5.F.a();
        this.f648b = AbstractC1545k.J0(r32);
    }

    public C0092q(InterfaceC1744C r22) {
        this.f647a = 15;
        this(new q0(r22), 15);
    }

    public C0092q(R0 r22) {
        this.f647a = 8;
        this.f651e = r22;
        this.f649c = new Object();
        this.f648b = new HashSet();
    }
}
