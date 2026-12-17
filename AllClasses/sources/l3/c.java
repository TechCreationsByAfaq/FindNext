package L3;

import B.C0040i;
import B.O;
import B3.C0098x;
import D1.C0162t;
import E0.AbstractC0192i;
import G.M;
import M1.o;
import O2.C0373y;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import S0.B;
import S0.r;
import T3.A;
import T3.C0521b;
import T3.t0;
import V2.i;
import android.content.ClipData;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import c2.C0787b;
import c2.C0788c;
import c3.C0803o;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.fido.zzp;
import com.google.android.gms.internal.fido.zzs;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC0911k;
import com.neartrack.familygps.R;
import d2.j;
import d2.n;
import e2.C1011b;
import f5.f;
import g1.AbstractC1126h;
import g2.InterfaceC1128b;
import i.LayoutInflaterFactory2C1170s;
import j1.C1226c;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import k2.C1259e;
import k2.C1262h;
import l2.InterfaceC1298b;
import o.InterfaceC1435b0;
import o.y1;
import o1.InterfaceC1489a;
import o5.C1514n;
import r1.AbstractC1641B;
import r1.AbstractC1647e;
import r1.E;
import r1.InterfaceC1648f;
import r1.InterfaceC1658p;
import r1.N;
import r1.h0;
import r1.j0;
import r1.k0;
import r1.l0;
import r1.r0;
import r1.u0;
import r3.d;
import r3.e;
import s5.InterfaceC1690d;
import t3.C1712A;
import t3.C1713a;
import t3.C1718f;
import t3.C1730r;
import t5.EnumC1740a;
import u.AbstractC1756i;
import v.AbstractC1817x;
import y3.AbstractC1976o;
import y3.C1967f;
import y3.C1969h;
import y3.C1974m;

/* loaded from: classes.dex */
public class c implements InterfaceC0862w, InterfaceC0382h, i, a6.b, InterfaceC1128b, InterfaceC1658p, InterfaceC1298b, Continuation, InterfaceC1435b0, InterfaceC1489a, InterfaceC1648f {

    /* renamed from: c, reason: collision with root package name */
    public static volatile c f3526c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3527a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3528b;

    public /* synthetic */ c(N2.a r12, C0373y r22) {
        this.f3527a = 7;
        this.f3528b = r22;
    }

    @Override // V2.j
    public Object a() {
        return (Context) this.f3528b;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0862w
    public void accept(Object r22, Object r32) {
        N2.b r02 = new N2.b((TaskCompletionSource) r32);
        ((zzs) ((zzp) r22).getService()).zzc(r02, (C0373y) this.f3528b);
    }

    @Override // r1.InterfaceC1648f
    public ClipData b() {
        return AbstractC1647e.b((ContentInfo) this.f3528b);
    }

    @Override // o1.InterfaceC1489a
    public void close() {
        ContentProviderClient r02 = (ContentProviderClient) this.f3528b;
        if (r02 == null) goto L6;
        r02.release();
        return;
    }

    @Override // o1.InterfaceC1489a
    public Cursor d(Uri r9, String[] r10, String[] r11) {
        ContentProviderClient r02 = (ContentProviderClient) this.f3528b;
        if (r02 != null) goto L11;
        return null;
    L11:
        return r02.query(r9, r10, "query = ?", r11, null, null);
    L8:
        e = move-exception;
        Log.w("FontsProvider", "Unable to query the content provider", e);
        return null;
    }

    @Override // r1.InterfaceC1648f
    public int f() {
        return AbstractC1647e.a((ContentInfo) this.f3528b);
    }

    @Override // r1.InterfaceC1648f
    public ContentInfo g() {
        return (ContentInfo) this.f3528b;
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        return this.f3528b;
    }

    @Override // l2.InterfaceC1298b
    public Object h() {
        j2.i r02 = (j2.i) this.f3528b;
        SQLiteDatabase r12 = ((C1262h) r02.f12720b).b();
        r12.beginTransaction();
        List r32 = (List) C1262h.h(r12.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), C1259e.f12898c);     // Catch: Throwable -> L10
        r12.setTransactionSuccessful();     // Catch: Throwable -> L10
        r12.endTransaction();
        Iterator r13 = r32.iterator();
    L6:
        if (r13.hasNext() == false) goto L8;
        C1011b r33 = (C1011b) r13.next();
        r02.f12721c.a(r33, 1, false);
        goto L6
    L8:
        return null;
    L10:
        th = move-exception;
        r12.endTransaction();
        throw th;
    }

    @Override // r1.InterfaceC1648f
    public int i() {
        return AbstractC1647e.c((ContentInfo) this.f3528b);
    }

    @Override // O5.InterfaceC0382h
    public Object k(InterfaceC0383i r32, InterfaceC1690d r42) {
        C0162t r02 = new C0162t(r32, 2);
        Object r33 = ((InterfaceC0382h) this.f3528b).k(r02, r42);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }

    public C0787b m(O r21) {
        C0788c r32 = (C0788c) this.f3528b;
        URL r6 = (URL) r21.f318b;
        I2.b.y(r6, "CctTransportBackend", "Making request to: %s");
        HttpURLConnection r42 = (HttpURLConnection) r6.openConnection();
        r42.setConnectTimeout(30000);
        r42.setReadTimeout(r32.g);
        r42.setDoOutput(true);
        r42.setInstanceFollowRedirects(false);
        r42.setRequestMethod("POST");
        r42.setRequestProperty("User-Agent", "datatransport/2.3.3 android/");
        r42.setRequestProperty("Content-Encoding", "gzip");
        r42.setRequestProperty("Content-Type", "application/json");
        r42.setRequestProperty("Accept-Encoding", "gzip");
        String r9 = (String) r21.f320d;
        if (r9 == null) goto L82;
        r42.setRequestProperty("X-Goog-Api-Key", r9);
    L82:
        OutputStream r12 = r42.getOutputStream();     // Catch: IOException -> L12 p3.b -> L14 UnknownHostException -> L16 ConnectException -> L18
        GZIPOutputStream r13 = new GZIPOutputStream(r12);     // Catch: Throwable -> L53
        c r33 = r32.f9823a;     // Catch: Throwable -> L55
        j r02 = (j) r21.f319c;     // Catch: Throwable -> L55
        BufferedWriter r15 = new BufferedWriter(new OutputStreamWriter(r13));     // Catch: Throwable -> L55
        d r34 = (d) r33.f3528b;     // Catch: Throwable -> L55
        e r14 = new e(r15, r34.f15401a, r34.f15402b, r34.f15403c, r34.f15404d);     // Catch: Throwable -> L55
        r14.a(r02);     // Catch: Throwable -> L55
        r14.c();     // Catch: Throwable -> L55
        r14.f15406b.flush();     // Catch: Throwable -> L55
        r13.close();     // Catch: Throwable -> L53
        if (r12 == null) goto L20;
        r12.close();     // Catch: IOException -> L12 p3.b -> L14 UnknownHostException -> L16 ConnectException -> L18
    L20:
        int r03 = r42.getResponseCode();
        Log.i("TransportRuntime.".concat("CctTransportBackend"), f.q(r03, "Status Code: "));
        Log.i("TransportRuntime.".concat("CctTransportBackend"), "Content-Type: " + r42.getHeaderField("Content-Type"));
        Log.i("TransportRuntime.".concat("CctTransportBackend"), "Content-Encoding: " + r42.getHeaderField("Content-Encoding"));
        if (r03 == 302) goto L85;
        if (r03 == 301) goto L85;
        if (r03 == 307) goto L85;
        if (r03 != 200) goto L83;
        InputStream r16 = r42.getInputStream();
    L40:
        th = move-exception;
        if (r16 != null) goto L68;
    L51:
        throw th;
    L68:
        r16.close();     // Catch: Throwable -> L65
        goto L51
    L32:
        if ("gzip".equals(r42.getHeaderField("Content-Encoding")) == false) goto L35;
        InputStream r35 = new GZIPInputStream(r16);     // Catch: Throwable -> L40
    L72:
        C0787b r62 = new C0787b(r03, null, n.a(new BufferedReader(new InputStreamReader(r35))).f11104a);     // Catch: Throwable -> L45
        if (r35 == null) goto L42;
        r35.close();     // Catch: Throwable -> L40
    L42:
        if (r16 == null) goto L84;
        r16.close();
    L84:
        return r62;
    L45:
        th = move-exception;
        if (r35 != null) goto L77;
    L48:
        throw th;     // Catch: Throwable -> L40
    L77:
        r35.close();     // Catch: Throwable -> L64
        goto L48
    L35:
        r35 = r16;
        goto L72
    L83:
        return new C0787b(r03, null, 0);
    L85:
        return new C0787b(r03, new URL(r42.getHeaderField("Location")), 0);
    L55:
        th = move-exception;
        r13.close();     // Catch: Throwable -> L66
    L57:
        throw th;     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        if (r12 != null) goto L70;
    L60:
        throw th;     // Catch: IOException -> L12 p3.b -> L14 UnknownHostException -> L16 ConnectException -> L18
    L70:
        r12.close();     // Catch: Throwable -> L67
    L18:
        e = e;
    L62:
        Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't open connection, returning with 500", e);
        return new C0787b(500, null, 0);
    L16:
        e = e;
    L12:
        e = e;
    L61:
        Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't encode request, returning with 400", e);
        return new C0787b(400, null, 0);
    L14:
        e = e;
        goto L61
    }

    public Object o(t0 r12) {
        int r52 = 0;
        switch(AbstractC1976o.k(r12)) {
            case 0: goto L60;
            case 1: goto L59;
            case 2: goto L54;
            case 3: goto L51;
            case 4: goto L41;
            case 5: goto L40;
            case 6: goto L37;
            case 7: goto L24;
            case 8: goto L23;
            case 9: goto L17;
            case 10: goto L11;
            case 11: goto L6;
            default: goto L4;
        };
    L4:
        D5.b.r("Unknown value type: ".concat(r.A(r12.R())), new Object[0]);
        throw null;
    L6:
        Map r122 = r12.N().y();
        HashMap r02 = new HashMap();
        Iterator r123 = r122.entrySet().iterator();
    L8:
        if (r123.hasNext() == false) goto L10;
        Map.Entry r13 = (Map.Entry) r123.next();
        r02.put((String) r13.getKey(), o((t0) r13.getValue()));
        goto L8
    L10:
        return r02;
    L11:
        List r124 = ((t0) r12.N().y().get("value")).G().a();
        double[] r03 = new double[r124.size()];
    L13:
        if (r52 >= r124.size()) goto L16;
        r03[r52] = ((t0) r124.get(r52)).K();
        r52 = r52 + 1;
        goto L13
    L16:
        return new C1712A(r03);
    L17:
        C0521b r125 = r12.G();
        ArrayList r04 = new ArrayList(r125.A());
        Iterator r126 = r125.a().iterator();
    L19:
        if (r126.hasNext() == false) goto L21;
        r04.add(o((t0) r126.next()));
        goto L19
    L21:
        return r04;
    L24:
        C1974m r05 = C1974m.k(r12.O());
        if (r05.f17066a.size() > 3) goto L27;
    L31:
        boolean r42 = false;
    L32:
        D5.b.B(r42, "Tried to parse an invalid resource name: %s", new Object[]{r05});
        String r6 = r05.g(1);
        String r06 = r05.g(3);
        C1967f r43 = new C1967f(r6, r06);
        C1969h r127 = C1969h.c(r12.O());
        FirebaseFirestore r7 = (FirebaseFirestore) this.f3528b;
        C1967f r8 = r7.f10683c;
        if (r43.equals(r8) == true) goto L36;
        I2.b.z(2, "DocumentSnapshot", "Document %s contains a document reference within a different database (%s/%s) which is not supported. It will be treated as a reference in the current database (%s/%s) instead.", new Object[]{r127.f17072a, r6, r06, r8.f17067a, r8.f17068b});
    L36:
        return new C1718f(r127, r7);
    L27:
        if (r05.g(0).equals("projects") == false) goto L31;
        if (r05.g(2).equals("databases") == false) goto L31;
        r42 = true;
        goto L32
    L37:
        AbstractC0911k r128 = r12.I();
        A.p(r128, "Provided ByteString must not be null.");
        return new C1713a(r128);
    L41:
        int r07 = AbstractC1756i.e(f.f11989a);
        if (r07 == 1) goto L49;
        if (r07 != 2) goto L65;
        t0 r129 = AbstractC1817x.f(r12);
        if (r129 != null) goto L64;
        return null;
    L64:
        return o(r129);
    L65:
        return null;
    L49:
        A0 r1210 = AbstractC1817x.e(r12);
        return new C0803o(r1210.y(), r1210.z());
    L51:
        A0 r1211 = r12.Q();
        return new C0803o(r1211.y(), r1211.z());
    L60:
        return null;
    L23:
        return new C1730r(r12.L().y(), r12.L().z());
    L40:
        return r12.P();
    L54:
        if (AbstractC1756i.c(r12.R(), 3) == false) goto L57;
        return Long.valueOf(r12.M());
    L57:
        return Double.valueOf(r12.K());
    L59:
        return Boolean.valueOf(r12.H());
    }

    public Set p() {
        HashSet r02 = (HashSet) this.f3528b;
        monitor-enter(r02);
        Set r12 = Collections.unmodifiableSet((HashSet) this.f3528b);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // a6.b
    public FileChannel q() {
        return new FileInputStream((File) this.f3528b).getChannel();
    }

    public InputStream r() {
        InputStream r02 = (InputStream) this.f3528b;
        this.f3528b = null;
        return r02;
    }

    public void s() {
        ((o) this.f3528b).f3990z.E();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task r42) {
        if (r42.isSuccessful() == true) goto L5;
        Exception r43 = r42.getException();
        I.g(r43);
        if ((r43 instanceof j3.o) == false) goto L14;
        if (Log.isLoggable("RecaptchaHandler", 4) == false) goto L12;
        Log.i("RecaptchaHandler", "Ignoring error related to fetching recaptcha config - " + r43.getMessage());
    L12:
        return Tasks.forResult("");
    L14:
        return Tasks.forException(r43);
    L5:
        return ((RecaptchaTasksClient) r42.getResult()).executeTask((RecaptchaAction) this.f3528b);
    }

    public String toString() {
        switch(this.f3527a) {
            case 14: goto L9;
            case 27: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return "ContentInfoCompat{" + ((ContentInfo) this.f3528b) + "}";
    L9:
        return (String) this.f3528b;
    }

    public void u(B r9, long r10, boolean r12, C0098x r13) {
        if (M0.I.b(K.O.a((K.O) this.f3528b, r9, r10, r12, false, r13, false)) == false) goto L5;
        M r92 = M.f2362c;
    L6:
        ((K.O) this.f3528b).n(r92);
        return;
    L5:
        r92 = M.f2361b;
        goto L6
    }

    public /* synthetic */ c(Object r12, int r22) {
        this.f3527a = r22;
        this.f3528b = r12;
    }

    @Override // r1.InterfaceC1658p
    public u0 a(View r18, u0 r19) {
        r0 r52 = r19.f15355a;
        int r6 = r52.k().f12669b;
        LayoutInflaterFactory2C1170s r8 = (LayoutInflaterFactory2C1170s) this.f3528b;
        r8.getClass();
        int r9 = r52.k().f12669b;
        ActionBarContextView r02 = r8.f12444s;
        if (r02 != null) goto L5;
    L71:
        int r32 = 0;
        boolean r03 = false;
    L72:
        View r42 = r8.f12406A;
        if (r42 == null) goto L78;
        if (r03 == true) goto L77;
        r32 = 8;
    L77:
        r42.setVisibility(r32);
    L78:
        if (r6 == r9) goto L87;
        int r04 = r52.k().f12668a;
        int r33 = r52.k().f12670c;
        int r43 = r52.k().f12671d;
        int r53 = Build.VERSION.SDK_INT;
        if (r53 < 30) goto L83;
        l0 r54 = new k0(r19);
    L86:
        r54.g(C1226c.b(r04, r9, r33, r43));
        u0 r05 = r54.b();
    L88:
        WeakHashMap r22 = N.f15274a;
        WindowInsets r23 = r05.b();
        if (r23 == null) goto L96;
        WindowInsets r34 = AbstractC1641B.b(r18, r23);
        if (r34.equals(r23) == false) goto L93;
        return r05;
    L93:
        return u0.c(r18, r34);
    L96:
        return r05;
    L83:
        if (r53 < 29) goto L85;
        r54 = new j0(r19);
        goto L86
    L85:
        r54 = new h0(r19);
        goto L86
    L87:
        r05 = r19;
        goto L88
    L5:
        if ((r02.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L71;
        ViewGroup.MarginLayoutParams r11 = (ViewGroup.MarginLayoutParams) r8.f12444s.getLayoutParams();
        if (r8.f12444s.isShown() == true) goto L9;
        r32 = 0;
        if (r11.topMargin == 0) goto L68;
        r11.topMargin = 0;
        r03 = false;
        boolean r16 = true;
    L69:
        if (r16 == false) goto L72;
        r8.f12444s.setLayoutParams(r11);
        goto L72
    L68:
        r03 = false;
        r16 = false;
        goto L69
    L9:
        if (r8.f12429a0 != null) goto L11;
        r8.f12429a0 = new Rect();
        r8.f12430b0 = new Rect();
    L11:
        Rect r12 = r8.f12429a0;
        Rect r06 = r8.f12430b0;
        r12.set(r52.k().f12668a, r52.k().f12669b, r52.k().f12670c, r52.k().f12671d);
        ViewGroup r10 = r8.f12450y;
        Method r13 = y1.f13982a;
        if (r13 != null) goto L94;
    L18:
        int r07 = r12.top;
        int r102 = r12.left;
        int r122 = r12.right;
        ViewGroup r132 = r8.f12450y;
        WeakHashMap r14 = N.f15274a;
        u0 r133 = E.a(r132);
        if (r133 != null) goto L21;
        int r142 = 0;
    L22:
        if (r133 != null) goto L24;
        int r134 = 0;
    L26:
        if (r11.topMargin == r07) goto L28;
    L33:
        r11.topMargin = r07;
        r11.leftMargin = r102;
        r11.rightMargin = r122;
        boolean r103 = true;
    L34:
        Context r123 = r8.f12434e;
        if (r07 > 0) goto L37;
    L39:
        View r08 = r8.f12406A;
        if (r08 == null) goto L48;
        ViewGroup.MarginLayoutParams r09 = (ViewGroup.MarginLayoutParams) r08.getLayoutParams();
        int r35 = r09.height;
        int r44 = r11.topMargin;
        if (r35 == r44) goto L44;
    L47:
        r09.height = r44;
        r09.leftMargin = r142;
        r09.rightMargin = r134;
        r8.f12406A.setLayoutParams(r09);
        goto L48
    L44:
        if (r09.leftMargin != r142) goto L47;
        if (r09.rightMargin != r134) goto L47;
    L48:
        View r010 = r8.f12406A;
        if (r010 == null) goto L51;
        boolean r36 = true;
    L52:
        if (r36 == false) goto L61;
        if (r010.getVisibility() == 0) goto L61;
        View r011 = r8.f12406A;
        if ((r011.getWindowSystemUiVisibility() & 8192) == 0) goto L58;
        int r45 = AbstractC1126h.getColor(r123, R.color.abc_decor_view_status_guard_light);
    L59:
        r011.setBackgroundColor(r45);
        goto L61
    L58:
        r45 = AbstractC1126h.getColor(r123, R.color.abc_decor_view_status_guard);
    L61:
        if (r8.f12411F == true) goto L64;
        if (r36 == false) goto L64;
        r9 = 0;
    L64:
        r03 = r36;
        r16 = r103;
        r32 = 0;
        goto L69
    L51:
        r36 = false;
        goto L52
    L37:
        if (r8.f12406A != null) goto L39;
        View r012 = new View(r123);
        r8.f12406A = r012;
        r012.setVisibility(8);
        FrameLayout.LayoutParams r013 = new FrameLayout.LayoutParams(-1, r11.topMargin, 51);
        r013.leftMargin = r142;
        r013.rightMargin = r134;
        r8.f12450y.addView(r8.f12406A, -1, r013);
        goto L48
    L28:
        if (r11.leftMargin != r102) goto L33;
        if (r11.rightMargin != r122) goto L33;
        r103 = false;
        goto L34
    L24:
        r134 = r133.f15355a.k().f12670c;
        goto L26
    L21:
        r142 = r133.f15355a.k().f12668a;
        goto L22
    L94:
        r13.invoke(r10, new Object[]{r12, r06});     // Catch: Exception -> L16
    L16:
        e = move-exception;
        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
        goto L18
    }

    public c(B3.E r22, RecaptchaAction r32) {
        this.f3527a = 22;
        this.f3528b = r32;
        Objects.requireNonNull(r22);
    }

    public c(int r22) {
        this.f3527a = r22;
        switch(r22) {
            case 1: goto L12;
            case 2: goto L10;
            case 10: goto L8;
            case 16: goto L7;
            default: goto L4;
        };
    L4:
        this.f3528b = new HashSet();
        return;
    L8:
        this.f3528b = new SparseArray(10);
        return;
    L10:
        this.f3528b = new AtomicInteger(0);
        return;
    L12:
        this.f3528b = new U.d(new C0040i[16]);
        return;
    }

    public c(Context r22, Uri r32) {
        this.f3527a = 26;
        this.f3528b = r22.getContentResolver().acquireUnstableContentProviderClient(r32);
    }

    public c(ContentInfo r22) {
        this.f3527a = 27;
        r22.getClass();
        this.f3528b = AbstractC0192i.f(r22);
    }

    public void t() {
    }

    @Override // o.InterfaceC1435b0
    public void c(int r12) {
    }

    @Override // o.InterfaceC1435b0
    public void e(int r12) {
    }
}
