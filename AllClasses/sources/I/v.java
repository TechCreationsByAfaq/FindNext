package I;

import A.x0;
import B.C0047p;
import B.J;
import B0.b0;
import B0.c0;
import B3.AbstractC0083h;
import B3.C0084i;
import B3.C0086k;
import B3.C0087l;
import B3.C0089n;
import B3.ComponentCallbacks2C0085j;
import B3.EnumC0090o;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.C0127i;
import D0.InterfaceC0134p;
import D0.N;
import D0.Y;
import D0.h0;
import D0.u0;
import D1.C0158o;
import D1.C0159p;
import M0.C0327f;
import M0.I;
import O5.C0379e;
import O5.C0388n;
import O5.C0390p;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import O5.S;
import S.C0464d;
import S.C0467e0;
import S.Q;
import S0.C0513j;
import S0.InterfaceC0512i;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.a0;
import b0.C0714b;
import b0.InterfaceC0725m;
import c3.C0794f;
import c5.C0813a;
import c5.C0814b;
import c5.j0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.AbstractC1005p;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import l4.C1304c;
import o5.C1514n;
import o5.EnumC1506f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p5.AbstractC1545k;
import r.C1591I;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.AbstractC1756i;
import u5.AbstractC1789i;
import x2.C1932d;

/* loaded from: classes.dex */
public final class v implements c0, I1.o, O0.e, InterfaceC0382h, OnCompleteListener, InterfaceC0725m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2901a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2902b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2903c;

    public /* synthetic */ v(int r12, Object r22, Object r32) {
        this.f2901a = r12;
        this.f2902b = r22;
        this.f2903c = r32;
    }

    public static v h(Context r52) {
        FileChannel r53 = new RandomAccessFile(new File(r52.getFilesDir(), "generatefid.lock"), "rw").getChannel();     // Catch: OverlappingFileLockException -> L19 Throwable -> L21 IOException -> L23
        FileLock r02 = r53.lock();     // Catch: OverlappingFileLockException -> L13 Error -> L15 Throwable -> L17
        return new v(10, r53, r02);
    L11:
        e = e;
    L25:
        Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
        if (r02 != null) goto L35;
    L28:
        if (r53 != null) goto L33;
    L30:
        return null;
    L33:
        r53.close();     // Catch: IOException -> L32
        goto L30
    L35:
        r02.release();     // Catch: IOException -> L31
    L9:
        e = e;
    L7:
        e = e;
    L17:
        e = e;
        r02 = null;
    L21:
        e = e;
        r53 = null;
        r02 = null;
        goto L25
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void t(D0.F r10) {
        N r02 = r10.f1053C;
        int r42 = 0;
        if (r02.f1148c == 5) goto L5;
    L47:
        r10.f1061K = false;
        U.d r102 = r10.w();
        int r03 = r102.f6956c;
        if (r03 <= 0) goto L52;
        Object[] r103 = r102.f6954a;
    L50:
        t((D0.F) r103[r42]);
        r42 = r42 + 1;
        if (r42 < r03) goto L50;
        return;
    L52:
        return;
    L5:
        if (r02.f1150e == true) goto L47;
        if (r02.f1149d == true) goto L47;
        if (r10.L == true) goto L47;
        if (r10.F() == false) goto L47;
        AbstractC1005p r04 = (AbstractC1005p) r10.f1052B.f1205f;
        if ((r04.f11171d & 256) == 0) goto L47;
    L16:
        if (r04 == null) goto L47;
        if ((r04.f11170c & 256) == 0) goto L45;
        AbstractC0132n r52 = r04;
        ?? r6 = 0;
    L20:
        if (r52 == 0) goto L45;
        if ((r52 instanceof InterfaceC0134p) == true) goto L23;
        if ((r52.f11170c & 256) == 0) goto L43;
        if ((r52 instanceof AbstractC0132n) == false) goto L43;
        AbstractC1005p r7 = r52.f1296t;
        int r8 = 0;
        r52 = r52;
        r6 = r6;
    L29:
        if (r7 == null) goto L41;
        if ((r7.f11170c & 256) == 0) goto L40;
        r8 = r8 + 1;
        r6 = r6;
        if (r8 != 1) goto L35;
        r52 = r7;
        goto L40
    L35:
        if (r6 != 0) goto L37;
        r6 = new U.d(new AbstractC1005p[16]);
    L37:
        if (r52 == 0) goto L39;
        r6.b(r52);
        r52 = 0;
    L39:
        r6.b(r7);
    L40:
        r7 = r7.f11173f;
        r52 = r52;
        r6 = r6;
        goto L29
    L41:
        if (r8 == 1) goto L20;
    L43:
        r52 = AbstractC0124f.f(r6);
        goto L20
    L23:
        InterfaceC0134p r53 = (InterfaceC0134p) r52;
        r53.g0(AbstractC0124f.t(r53, 256));
    L45:
        if ((r04.f11171d & 256) == 0) goto L47;
        r04 = r04.f11173f;
        goto L16
    }

    public void A(boolean r32) {
        M1.z r02 = (M1.z) this.f2903c;
        M1.p r12 = r02.f4029n.f3988x;
        M1.l r03 = r02.f4031p;
        if (r03 == null) goto L5;
        r03.n().f4026k.A(true);
    L5:
        Iterator r04 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r04.hasNext() == true) goto L8;
        return;
    L8:
        if (r04.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void B(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.B(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void C(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.C(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void D(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.D(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void E(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.E(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void F(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.F(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void G(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.G(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void H(String r13, PrintWriter r14) {
        R1.c r02 = (R1.c) this.f2902b;
        if (r02.f6269b.f15010c <= 0) goto L35;
        r14.print(r13);
        r14.println("Loaders:");
        String r12 = r13 + "    ";
        int r32 = 0;
    L5:
        C1591I r42 = r02.f6269b;
        if (r32 >= r42.f15010c) goto L39;
        R1.a r43 = (R1.a) r42.f15009b[r32];
        r14.print(r13);
        r14.print("  #");
        r14.print(r02.f6269b.f15008a[r32]);
        r14.print(": ");
        r14.println(r43.toString());
        r14.print(r12);
        r14.print("mId=");
        r14.print(0);
        r14.print(" mArgs=");
        Object r6 = null;
        r14.println(null);
        r14.print(r12);
        r14.print("mLoader=");
        r14.println(r43.f6262l);
        C1932d r7 = r43.f6262l;
        String r8 = r12 + "  ";
        r7.getClass();
        r14.print(r8);
        r14.print("mId=");
        r14.print(0);
        r14.print(" mListener=");
        r14.println(r7.f16836a);
        if (r7.f16837b == false) goto L10;
    L12:
        r14.print(r8);
        r14.print("mStarted=");
        r14.print(r7.f16837b);
        r14.print(" mContentChanged=");
        r14.print(r7.f16840e);
        r14.print(" mProcessingChange=");
        r14.println(false);
    L14:
        if (r7.f16838c == false) goto L16;
    L17:
        r14.print(r8);
        r14.print("mAbandoned=");
        r14.print(r7.f16838c);
        r14.print(" mReset=");
        r14.println(r7.f16839d);
    L19:
        if (r7.g == null) goto L22;
        r14.print(r8);
        r14.print("mTask=");
        r14.print(r7.g);
        r14.print(" waiting=");
        r7.g.getClass();
        r14.println(false);
    L22:
        if (r7.f16842h == null) goto L25;
        r14.print(r8);
        r14.print("mCancellingTask=");
        r14.print(r7.f16842h);
        r14.print(" waiting=");
        r7.f16842h.getClass();
        r14.println(false);
    L25:
        if (r43.f6264n == null) goto L27;
        r14.print(r12);
        r14.print("mCallbacks=");
        r14.println(r43.f6264n);
        R1.b r52 = r43.f6264n;
        r52.getClass();
        r14.print(r12 + "  ");
        r14.print("mDeliveredData=");
        r14.println(r52.f6266b);
    L27:
        r14.print(r12);
        r14.print("mData=");
        C1932d r53 = r43.f6262l;
        Object r72 = r43.f9313e;
        if (r72 == androidx.lifecycle.A.f9308k) goto L30;
        r6 = r72;
    L30:
        r53.getClass();
        StringBuilder r54 = new StringBuilder(64);
        K2.h.m(r6, r54);
        r54.append("}");
        r14.println(r54.toString());
        r14.print(r12);
        r14.print("mStarted=");
        if (r43.f9311c <= 0) goto L33;
        boolean r44 = true;
    L34:
        r14.println(r44);
        r32 = r32 + 1;
        goto L5
    L33:
        r44 = false;
        goto L34
    L16:
        if (r7.f16839d == false) goto L19;
    L10:
        if (r7.f16840e == true) goto L12;
    L39:
        return;
    }

    public Q3.d I(N3.g r14) {
        JSONArray r32 = r14.g;
        long r42 = r14.f4166f;
        HashSet r142 = new HashSet();
        int r6 = 0;
    L4:
        if (r6 >= r32.length()) goto L40;
        JSONObject r7 = r32.getJSONObject(r6);     // Catch: JSONException -> L8
        String r8 = r7.getString("rolloutId");     // Catch: JSONException -> L8
        JSONArray r9 = r7.getJSONArray("affectedParameterKeys");     // Catch: JSONException -> L8
        if (r9.length() <= 1) goto L10;
        Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", new Object[]{r8, r9}));     // Catch: JSONException -> L8
    L10:
        String r92 = r9.optString(0, "");     // Catch: JSONException -> L8
        N3.g r10 = ((N3.e) this.f2902b).c();     // Catch: JSONException -> L8
        String r11 = null;
        if (r10 != null) goto L46;
    L13:
        String r102 = null;
    L15:
        if (r102 != null) goto L24;
        N3.g r103 = ((N3.e) this.f2903c).c();     // Catch: JSONException -> L8
        if (r103 != null) goto L43;
    L21:
        if (r11 == null) goto L23;
        r102 = r11;
        goto L24
    L23:
        r102 = "";
        goto L24
    L43:
        r11 = r103.f4162b.getString(r92);     // Catch: JSONException -> L42
    L24:
        int r112 = Q3.e.f5864a;     // Catch: JSONException -> L8
        Q3.b r113 = new Q3.b();     // Catch: JSONException -> L8
        if (r8 == null) goto L36;
        r113.f5852a = r8;     // Catch: JSONException -> L8
        String r72 = r7.getString("variantId");     // Catch: JSONException -> L8
        if (r72 == null) goto L34;
        r113.f5853b = r72;     // Catch: JSONException -> L8
        if (r92 == null) goto L32;
        r113.f5854c = r92;     // Catch: JSONException -> L8
        r113.f5855d = r102;     // Catch: JSONException -> L8
        r113.f5856e = r42;     // Catch: JSONException -> L8
        r113.f5857f = (byte) (r113.f5857f | 1);     // Catch: JSONException -> L8
        r142.add(r113.a());     // Catch: JSONException -> L8
        r6 = r6 + 1;     // Catch: JSONException -> L8
        goto L4
    L32:
        throw new NullPointerException("Null parameterKey");     // Catch: JSONException -> L8
    L34:
        throw new NullPointerException("Null variantId");     // Catch: JSONException -> L8
    L36:
        throw new NullPointerException("Null rolloutId");     // Catch: JSONException -> L8
    L46:
        r102 = r10.f4162b.getString(r92);     // Catch: JSONException -> L41
    L8:
        e = move-exception;
        throw new M3.c("Exception parsing rollouts metadata to create RolloutsState.", e);
    L40:
        return new Q3.d(r142);
    }

    public File J() {
        if (((File) this.f2902b) != null) goto L15;
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L6:
        if (((File) this.f2902b) != null) goto L10;
        C0794f r22 = (C0794f) this.f2903c;     // Catch: Throwable -> L8
        r22.a();     // Catch: Throwable -> L8
        this.f2902b = new File(r22.f9837a.getFilesDir(), "PersistedInstallation." + ((C0794f) this.f2903c).e() + ".json");     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
    L15:
        return (File) this.f2902b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o5.e] */
    public InputMethodManager K() {
        return (InputMethodManager) this.f2903c.getValue();
    }

    public B0.F L() {
        return (B0.F) ((C0467e0) this.f2903c).getValue();
    }

    public void M(G3.b r52) {
        JSONObject r02 = new JSONObject();     // Catch: Throwable -> L8
        r02.put("Fid", r52.f2730a);     // Catch: Throwable -> L8
        r02.put("Status", AbstractC1756i.e(r52.f2731b));     // Catch: Throwable -> L8
        r02.put("AuthToken", r52.f2732c);     // Catch: Throwable -> L8
        r02.put("RefreshToken", r52.f2733d);     // Catch: Throwable -> L8
        r02.put("TokenCreationEpochInSecs", r52.f2735f);     // Catch: Throwable -> L8
        r02.put("ExpiresInSecs", r52.f2734e);     // Catch: Throwable -> L8
        r02.put("FisError", r52.g);     // Catch: Throwable -> L8
        C0794f r22 = (C0794f) this.f2903c;     // Catch: Throwable -> L8
        r22.a();     // Catch: Throwable -> L8
        File r53 = File.createTempFile("PersistedInstallation", "tmp", r22.f9837a.getFilesDir());     // Catch: Throwable -> L8
        FileOutputStream r12 = new FileOutputStream(r53);     // Catch: Throwable -> L8
        r12.write(r02.toString().getBytes("UTF-8"));     // Catch: Throwable -> L8
        r12.close();     // Catch: Throwable -> L8
        if (r53.renameTo(J()) == false) goto L6;
        return;
    L6:
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");     // Catch: Throwable -> L8
    }

    public boolean N() {
        NetworkInfo r02 = ((ConnectivityManager) ((Context) this.f2902b).getSystemService("connectivity")).getActiveNetworkInfo();
        if (r02 != null) goto L5;
    L7:
        return false;
    L5:
        if (r02.isConnected() == false) goto L7;
        return true;
    }

    public boolean O() {
        if (((u0) ((v) this.f2903c).f2902b).isEmpty() == true) goto L5;
    L7:
        boolean r02 = false;
    L9:
        return !r02;
    L5:
        if (((u0) ((v) this.f2902b).f2902b).isEmpty() == false) goto L7;
        r02 = true;
        goto L9
    }

    public void P(boolean r52) {
        ArrayList r02 = (ArrayList) this.f2903c;
        monitor-enter(r02);
        Iterator r12 = ((ArrayList) this.f2903c).iterator();     // Catch: Throwable -> L10
    L6:
        if (r12.hasNext() == false) goto L14;
        C3.l r22 = (C3.l) r12.next();     // Catch: Throwable -> L10
        if (r52 == false) goto L12;
        EnumC0090o r32 = EnumC0090o.f643b;     // Catch: Throwable -> L10
    L13:
        r22.accept(r32);     // Catch: Throwable -> L10
        goto L6
    L12:
        r32 = EnumC0090o.f642a;     // Catch: Throwable -> L10
        goto L13
    L14:
        monitor-exit(r02);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void Q() {
        I2.b.z(1, "AndroidConnectivityMonitor", "App has entered the foreground.", new Object[0]);
        if (N() == false) goto L6;
        P(true);
        return;
    }

    public G3.b R() {
        ByteArrayOutputStream r12 = new ByteArrayOutputStream();
        byte[] r32 = new byte[16384];
        FileInputStream r42 = new FileInputStream(J());     // Catch: Throwable -> L18
    L42:
        int r52 = r42.read(r32, 0, 16384);     // Catch: Throwable -> L9
        if (r52 < 0) goto L6;
        r12.write(r32, 0, r52);     // Catch: Throwable -> L9
        goto L42
    L6:
        JSONObject r22 = new JSONObject(r12.toString());     // Catch: Throwable -> L9
        r42.close();     // Catch: Throwable -> L18 Throwable -> L18
    L19:
        String r53 = r22.optString("Fid", null);
        int r13 = r22.optInt("Status", 0);
        String r7 = r22.optString("AuthToken", null);
        String r8 = r22.optString("RefreshToken", null);
        long r11 = r22.optLong("TokenCreationEpochInSecs", 0);
        long r9 = r22.optLong("ExpiresInSecs", 0);
        String r132 = r22.optString("FisError", null);
        int r23 = G3.b.f2729h;
        byte r02 = (byte) (((byte) (0 | 2)) | 1);
        int r6 = AbstractC1756i.f(5)[r13];
        if (r6 == 0) goto L39;
        byte r03 = (byte) (((byte) (r02 | 2)) | 1);
        if (r03 != 3) goto L27;
        if (r6 == 0) goto L27;
        return new G3.b(r53, r6, r7, r8, r9, r11, r132);
    L27:
        StringBuilder r14 = new StringBuilder();
        if (r6 != 0) goto L31;
        r14.append(" registrationStatus");
    L31:
        if ((r03 & 1) != 0) goto L34;
        r14.append(" expiresInSecs");
    L34:
        if ((r03 & 2) != 0) goto L37;
        r14.append(" tokenCreationEpochInSecs");
    L37:
        throw new IllegalStateException("Missing required properties:" + r14);
    L39:
        throw new NullPointerException("Null registrationStatus");
    L9:
        th = move-exception;
        r42.close();     // Catch: Throwable -> L15
    L17:
        throw th;     // Catch: Throwable -> L18 Throwable -> L18
    L15:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L18 Throwable -> L18
    L18:
        r22 = new JSONObject();
        goto L19
    }

    public void S() {
        ((FileLock) this.f2903c).release();     // Catch: IOException -> L4
        ((FileChannel) this.f2902b).close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
    }

    public boolean T(D0.F r22) {
        if (r22.E() == true) goto L5;
        D5.b.P("DepthSortedSet.remove called on an unattached node");
        throw null;
    L5:
        return ((u0) this.f2902b).remove(r22);
    }

    public void U(N4.a r42) {
        Boolean r02 = (Boolean) ((LinkedHashMap) this.f2903c).remove(r42);
        if (r02 == null) goto L14;
        boolean r03 = r02.booleanValue();
        int r43 = N4.b.f4227a[r42.ordinal()];
        Y r12 = (Y) this.f2902b;
        if (r43 != 1) goto L7;
        l4.h r44 = (l4.i) r12.f1205f;
    L8:
        r44.g = r03;
        if (r03 == false) goto L11;
        return;
    L11:
        if (r44.f13151q == false) goto L16;
        r44.f13152r = true;
        return;
    L16:
        return;
    L7:
        r44 = (C1304c) r12.f1207i;
        goto L8
    }

    public void V(N4.a r52) {
        int r02 = N4.b.f4227a[r52.ordinal()];
        Y r12 = (Y) this.f2902b;
        if (r02 != 1) goto L5;
        l4.h r03 = (l4.i) r12.f1205f;
    L6:
        Boolean r13 = Boolean.valueOf(r03.g);
        ((LinkedHashMap) this.f2903c).put(r52, r13);
        r03.g = false;
        if (r03.f13151q == false) goto L10;
        r03.f13152r = true;
        return;
    L10:
        return;
    L5:
        r03 = (C1304c) r12.f1207i;
        goto L6
    }

    public void W(C0813a r32, Object r42) {
        if (((IdentityHashMap) this.f2903c) != null) goto L5;
        this.f2903c = new IdentityHashMap(1);
    L5:
        ((IdentityHashMap) this.f2903c).put(r32, r42);
    }

    @Override // I1.o
    public Object a() {
        return (I1.z) this.f2902b;
    }

    @Override // B0.c0
    public void b(b0 r52) {
        LinkedHashMap r02 = (LinkedHashMap) this.f2903c;
        r02.clear();
        Iterator r53 = r52.f452a.iterator();
    L4:
        if (r53.hasNext() == false) goto L13;
        Object r12 = r53.next();
        ((C0047p) this.f2902b).b(r12);
        Integer r22 = (Integer) r02.get(null);
        if (r22 == null) goto L8;
        int r23 = r22.intValue();
    L10:
        if (r23 == 7) goto L11;
        r02.put(null, Integer.valueOf(r23 + 1));
        goto L4
    L11:
        r53.remove();
        goto L4
    L8:
        r23 = 0;
        goto L10
    }

    @Override // O0.e
    public int c(int r22) {
    L2:
        C0089n r02 = (C0089n) this.f2903c;
        r02.b(r22);
        r22 = ((BreakIterator) r02.f641e).preceding(r22);
        if (r22 == (-1)) goto L4;
        if (Character.isWhitespace(((CharSequence) this.f2902b).charAt(r22)) == true) goto L2;
        return r22;
    L4:
        return -1;
    }

    @Override // O0.e
    public int d(int r32) {
    L2:
        C0089n r02 = (C0089n) this.f2903c;
        r02.b(r32);
        r32 = ((BreakIterator) r02.f641e).following(r32);
        if (r32 == (-1)) goto L4;
        if (Character.isWhitespace(((CharSequence) this.f2902b).charAt(r32 - 1)) == true) goto L2;
        return r32;
    L4:
        return -1;
    }

    @Override // I1.o
    public boolean e(CharSequence r42, int r52, int r6, I1.w r7) {
        if ((r7.f2987c & 4) <= 0) goto L6;
        return true;
    L6:
        if (((I1.z) this.f2902b) == null) goto L8;
    L12:
        ((Z3.a) this.f2903c).getClass();
        I1.x r43 = new I1.x(r7);
        ((I1.z) this.f2902b).setSpan(r43, r52, r6, 33);
        return true;
    L8:
        if ((r42 instanceof Spannable) == false) goto L10;
        Spannable r44 = (Spannable) r42;
    L11:
        this.f2902b = new I1.z(r44);
        goto L12
    L10:
        r44 = new SpannableString(r42);
        goto L11
    }

    @Override // b0.InterfaceC0725m
    public Object f(C0714b r22, Object r32) {
        return ((B5.e) this.f2902b).invoke(r22, r32);
    }

    @Override // B0.c0
    public boolean g(Object r22, Object r32) {
        C0047p r02 = (C0047p) this.f2902b;
        r02.b(r22);
        r02.b(r32);
        return kotlin.jvm.internal.l.c(null, null);
    }

    @Override // O0.e
    public int i(int r42) {
    L2:
        C0089n r02 = (C0089n) this.f2903c;
        r02.b(r42);
        r42 = ((BreakIterator) r02.f641e).following(r42);
        if (r42 == (-1)) goto L10;
        CharSequence r12 = (CharSequence) this.f2902b;
        if (r42 == r12.length()) goto L10;
        if (Character.isWhitespace(r12.charAt(r42)) == true) goto L2;
        return r42;
    L10:
        return -1;
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [B5.e, u5.i] */
    @Override // O5.InterfaceC0382h
    public Object k(InterfaceC0383i r8, InterfaceC1690d r9) {
        switch(this.f2901a) {
            case 20: goto L38;
            case 21: goto L32;
            default: goto L5;
        };
    L32:
        C0379e r12 = new C0379e(new kotlin.jvm.internal.t(), r8, (AbstractC1789i) this.f2903c);
        Object r82 = ((InterfaceC0382h) this.f2902b).k(r12, r9);
        if (r82 != EnumC1740a.f15587a) goto L36;
        return r82;
    L36:
        return C1514n.f14137a;
    L5:
        if ((r9 instanceof C0390p) == false) goto L9;
        C0390p r02 = (C0390p) r9;
        int r13 = r02.f4729b;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L9;
        r02.f4729b = r13 - Integer.MIN_VALUE;
    L10:
        Object r92 = r02.f4728a;
        EnumC1740a r14 = EnumC1740a.f15587a;
        int r22 = r02.f4729b;
        if (r22 == 0) goto L20;
        if (r22 != 1) goto L19;
        K.E r83 = r02.f4731d;
        K2.h.R(r92);     // Catch: P5.a -> L16
    L30:
        return C1514n.f14137a;
    L16:
        e = e;
    L27:
        if (e.f5602a != r83) goto L31;
        L5.F.j(r02.getContext());
        goto L30
    L31:
        throw e;
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        K2.h.R(r92);
        v r93 = (v) this.f2902b;
        int r52 = 3;
        K.E r23 = new K.E(r52, (C0159p) this.f2903c, r8);
        r02.f4731d = r23;     // Catch: P5.a -> L24
        r02.f4729b = 1;     // Catch: P5.a -> L24
        if (r93.k(r23, r02) != r14) goto L30;
        return r14;
    L24:
        e = e;
        r83 = r23;
    L9:
        r02 = new C0390p(this, r9);
        goto L10
    L38:
        if ((r9 instanceof C0388n) == false) goto L42;
        C0388n r03 = (C0388n) r9;
        int r15 = r03.f4718b;
        if ((r15 & Integer.MIN_VALUE) == 0) goto L42;
        r03.f4718b = r15 - Integer.MIN_VALUE;
    L43:
        Object r94 = r03.f4717a;
        EnumC1740a r16 = EnumC1740a.f15587a;
        int r24 = r03.f4718b;
        if (r24 == 0) goto L55;
        if (r24 == 1) goto L50;
        if (r24 != 2) goto L49;
        K2.h.R(r94);
        return C1514n.f14137a;
    L49:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L50:
        P5.t r84 = r03.f4722f;
        InterfaceC0383i r25 = r03.f4721e;
        v r42 = r03.f4720d;
        K2.h.R(r94);     // Catch: Throwable -> L53
    L60:
        r84.releaseIntercepted();
        S r85 = (S) r42.f2903c;
        r03.f4720d = null;
        r03.f4721e = null;
        r03.f4722f = null;
        r03.f4718b = 2;
        r85.k(r25, r03);
        return r16;
    L53:
        Throwable th = th;
    L64:
        r84.releaseIntercepted();
        throw th;
    L55:
        K2.h.R(r94);
        P5.t r95 = new P5.t(r8, r03.getContext());
        C0158o r26 = (C0158o) this.f2902b;     // Catch: Throwable -> L62
        r03.f4720d = this;     // Catch: Throwable -> L62
        r03.f4721e = r8;     // Catch: Throwable -> L62
        r03.f4722f = r95;     // Catch: Throwable -> L62
        r03.f4718b = 1;     // Catch: Throwable -> L62
        if (r26.invoke(r95, r03) == r16) goto L77;
        r42 = this;
        r25 = r8;
        r84 = r95;
        goto L60
    L77:
        return r16;
    L62:
        th = move-exception;
        th = th;
        r84 = r95;
    L42:
        r03 = new C0388n(this, r9);
        goto L43
    }

    @Override // O0.e
    public int m(int r32) {
    L2:
        C0089n r02 = (C0089n) this.f2903c;
        r02.b(r32);
        r32 = ((BreakIterator) r02.f641e).preceding(r32);
        if (r32 == (-1)) goto L8;
        if (r32 == 0) goto L8;
        if (Character.isWhitespace(((CharSequence) this.f2902b).charAt(r32 - 1)) == true) goto L2;
        return r32;
    L8:
        return -1;
    }

    public void o(D0.F r22) {
        if (r22.E() == false) goto L6;
        ((u0) this.f2902b).add(r22);
        return;
    L6:
        D5.b.P("DepthSortedSet.add called on an unattached node");
        throw null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r32) {
        V2.e r33 = (V2.e) this.f2902b;
        TaskCompletionSource r02 = (TaskCompletionSource) this.f2903c;
        Object r12 = r33.f7111f;
        monitor-enter(r12);
        r33.f7110e.remove(r02);     // Catch: Throwable -> L7
        monitor-exit(r12);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void p(D0.F r32, boolean r42) {
        v r02 = (v) this.f2903c;
        v r12 = (v) this.f2902b;
        if (r42 == false) goto L6;
        r12.o(r32);
        r02.o(r32);
        return;
    L6:
        if (((u0) r12.f2902b).contains(r32) == true) goto L10;
        r02.o(r32);
        return;
    }

    public S0.B q(List r8) {
        I r02 = null;
        int r12 = r8.size();     // Catch: Exception -> L21
        int r22 = 0;
        InterfaceC0512i r32 = null;
    L5:
        if (r22 >= r12) goto L13;
        InterfaceC0512i r42 = (InterfaceC0512i) r8.get(r22);     // Catch: Exception -> L11
        r42.a((C0513j) this.f2903c);     // Catch: Exception -> L9
        r22 = r22 + 1;
        r32 = r42;
    L9:
        Exception e6 = e;
        r32 = r42;
    L23:
        StringBuilder r23 = new StringBuilder();
        StringBuilder r43 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
        r43.append(((C0513j) this.f2903c).f6686a.d());
        r43.append(", composition=");
        r43.append(((C0513j) this.f2903c).c());
        r43.append(", selection=");
        C0513j r52 = (C0513j) this.f2903c;
        r43.append(I.g(I2.b.p(r52.f6687b, r52.f6688c)));
        r43.append("):");
        r23.append(r43.toString());
        r23.append('\n');
        AbstractC1545k.y0(r8, r23, new x0(27, r32, this), 60);
        String r82 = r23.toString();
        kotlin.jvm.internal.l.f(r82, "StringBuilder().apply(builderAction).toString()");
        throw new RuntimeException(r82, e6);
    L11:
        e6 = e;
        goto L23
    L13:
        C0513j r83 = (C0513j) this.f2903c;
        r83.getClass();
        C0327f r13 = new C0327f(6, r83.f6686a.toString(), null);
        C0513j r84 = (C0513j) this.f2903c;
        long r24 = I2.b.p(r84.f6687b, r84.f6688c);
        I r85 = new I(r24);
        if (I.f(((S0.B) this.f2902b).f6626b) == true) goto L16;
        r02 = r85;
    L16:
        if (r02 == null) goto L18;
        long r25 = r02.f3714a;
    L19:
        S0.B r03 = new S0.B(r13, r25, ((C0513j) this.f2903c).c());
        this.f2902b = r03;
        return r03;
    L18:
        r25 = I2.b.p(I.d(r24), I.e(r24));
    L21:
        e = move-exception;
        r32 = null;
        e6 = e;
        goto L23
    }

    public C0814b r() {
        if (((IdentityHashMap) this.f2903c) == null) goto L12;
        Iterator r02 = ((C0814b) this.f2902b).f9927a.entrySet().iterator();
    L6:
        if (r02.hasNext() == false) goto L10;
        Map.Entry r12 = (Map.Entry) r02.next();
        if (((IdentityHashMap) this.f2903c).containsKey(r12.getKey()) == true) goto L6;
        ((IdentityHashMap) this.f2903c).put((C0813a) r12.getKey(), r12.getValue());
        goto L6
    L10:
        this.f2902b = new C0814b((IdentityHashMap) this.f2903c);
        this.f2903c = null;
    L12:
        return (C0814b) this.f2902b;
    }

    public boolean s(D0.F r22, boolean r32) {
        boolean r02 = ((u0) ((v) this.f2902b).f2902b).contains(r22);
        if (r32 == true) goto L13;
        if (r02 == false) goto L7;
    L10:
        return true;
    L7:
        if (((u0) ((v) this.f2903c).f2902b).contains(r22) == true) goto L10;
        return false;
    L13:
        return r02;
    }

    public String toString() {
        switch(this.f2901a) {
            case 4: goto L9;
            case 24: goto L6;
            default: goto L5;
        };
    L6:
        StringBuilder r02 = new StringBuilder(128);
        r02.append("LoaderManager{");
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        r02.append(" in ");
        K2.h.m(this.f2903c, r02);
        r02.append("}}");
        return r02.toString();
    L5:
        return super.toString();
    L9:
        return ((u0) this.f2902b).toString();
    }

    public void u(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.u(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void v(boolean r32) {
        M1.z r02 = (M1.z) this.f2903c;
        M1.p r12 = r02.f4029n.f3988x;
        M1.l r03 = r02.f4031p;
        if (r03 == null) goto L5;
        r03.n().f4026k.v(true);
    L5:
        Iterator r04 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r04.hasNext() == true) goto L8;
        return;
    L8:
        if (r04.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void w(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.w(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void x(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.x(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void y(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.y(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public void z(boolean r32) {
        M1.l r02 = ((M1.z) this.f2903c).f4031p;
        if (r02 == null) goto L5;
        r02.n().f4026k.z(true);
    L5:
        Iterator r03 = ((CopyOnWriteArrayList) this.f2902b).iterator();
        if (r03.hasNext() == true) goto L8;
        return;
    L8:
        if (r03.next() != null) goto L14;
        if (r32 == false) goto L12;
        throw null;
    L12:
        throw null;
    L14:
        throw new ClassCastException();
    }

    public /* synthetic */ v(int r12, boolean r22) {
        this.f2901a = r12;
    }

    public v(Y r22) {
        this.f2901a = 16;
        this.f2902b = r22;
        this.f2903c = new LinkedHashMap();
    }

    public v(D0.F r22, B0.F r32) {
        this.f2901a = 6;
        this.f2902b = r22;
        this.f2903c = C0464d.M(r32, Q.f6396f);
    }

    public v(int r32) {
        this.f2901a = r32;
        switch(r32) {
            case 5: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 17: goto L8;
            case 23: goto L6;
            default: goto L4;
        };
    L4:
        EnumC1506f[] r33 = EnumC1506f.f14125a;
        this.f2903c = I2.b.K(C0127i.f1279c);
        this.f2902b = new u0(new h0(1));
        return;
    L6:
        this.f2902b = new D3.f(7);
        this.f2903c = new I1.q();
        return;
    L8:
        this.f2902b = new LinkedHashMap();
        this.f2903c = new LinkedHashMap();
        return;
    L10:
        this.f2902b = new U.d(new Reference[16]);
        this.f2903c = new ReferenceQueue();
        return;
    L12:
        this.f2902b = new U.d(new D0.F[16]);
        return;
    L14:
        this.f2902b = new v(4);
        this.f2903c = new v(4);
    }

    public v(InterfaceC0703t r22, a0 r32) {
        this.f2901a = 24;
        this.f2903c = r22;
        this.f2902b = (R1.c) new x2.i(r32, R1.c.f6268d).A(R1.c.class);
    }

    public v(j0 r22, Object r32) {
        this.f2901a = 29;
        v0.c.t(r22, "status");
        this.f2902b = r22;
        this.f2903c = r32;
    }

    public v(M1.z r22) {
        this.f2901a = 15;
        this.f2902b = new CopyOnWriteArrayList();
        this.f2903c = r22;
    }

    public v(Context r6) {
        this.f2901a = 2;
        this.f2903c = new ArrayList();
        if (r6 == null) goto L5;
        boolean r12 = true;
    L6:
        D5.b.B(r12, "Context must be non-null", new Object[0]);
        this.f2902b = r6;
        ConnectivityManager r02 = (ConnectivityManager) r6.getSystemService("connectivity");
        Application r13 = (Application) r6.getApplicationContext();
        AtomicBoolean r22 = new AtomicBoolean();
        r13.registerActivityLifecycleCallbacks(new C0084i(this, r22));
        r13.registerComponentCallbacks(new ComponentCallbacks2C0085j(r22, 0));
        if (Build.VERSION.SDK_INT < 24) goto L10;
        if (r02 == null) goto L10;
        AbstractC0083h.t(r02, new C0086k(this, 0));
        return;
    L10:
        r6.registerReceiver(new C0087l(this, 0), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        return;
    L5:
        r12 = false;
        goto L6
    }

    public v(View r22) {
        this.f2901a = 0;
        this.f2902b = r22;
        EnumC1506f[] r23 = EnumC1506f.f14125a;
        this.f2903c = I2.b.K(new J(this, 20));
    }

    public v(C0794f r22) {
        this.f2901a = 12;
        this.f2903c = r22;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(InterfaceC0382h r22, B5.e r32) {
        this.f2901a = 21;
        this.f2902b = r22;
        this.f2903c = (AbstractC1789i) r32;
    }

    public v(C0047p r22) {
        this.f2901a = 1;
        this.f2902b = r22;
        this.f2903c = new LinkedHashMap();
    }

    public v(C0814b r22) {
        this.f2901a = 28;
        this.f2902b = r22;
    }

    public v(EditText r6) {
        this.f2901a = 14;
        this.f2902b = r6;
        K1.i r12 = new K1.i(r6);
        this.f2903c = r12;
        r6.addTextChangedListener(r12);
        if (K1.a.f3432b != null) goto L17;
        Object r13 = K1.a.f3431a;
        monitor-enter(r13);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (K1.a.f3432b != null) goto L13;
        K1.a r22 = new K1.a();     // Catch: Throwable -> L11
        K1.a.f3433c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, K1.a.class.getClassLoader());     // Catch: Throwable -> L19
    L10:
        K1.a.f3432b = r22;     // Catch: Throwable -> L11
    L13:
        monitor-exit(r13);     // Catch: Throwable -> L11
    L17:
        r6.setEditableFactory(K1.a.f3432b);
    }
}
