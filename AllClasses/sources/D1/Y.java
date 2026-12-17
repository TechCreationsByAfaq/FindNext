package D1;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class Y implements InterfaceC0145b {

    /* renamed from: a, reason: collision with root package name */
    public final File f1431a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f1432b;

    /* renamed from: c, reason: collision with root package name */
    public final B.J f1433c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f1434d;

    /* renamed from: e, reason: collision with root package name */
    public final U5.d f1435e;

    public Y(File r22, j0 r32, B.J r42) {
        kotlin.jvm.internal.l.g(r32, "coordinator");
        this.f1431a = r22;
        this.f1432b = r32;
        this.f1433c = r42;
        this.f1434d = new AtomicBoolean(false);
        this.f1435e = new U5.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [D1.Y] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [D1.W, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [D1.Y] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [D1.r] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final Object a(r r8, AbstractC1783c r9) {
        if ((r9 instanceof W) == false) goto L7;
        W r02 = (W) r9;
        int r12 = r02.f1423f;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1423f = r12 - Integer.MIN_VALUE;
        ?? r03 = r02;
    L8:
        Object r92 = r03.f1421d;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r03.f1423f;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        r8 = r03.f1420c;
        T r14 = r03.f1419b;
        r03 = r03.f1418a;
        K2.h.R(r92);     // Catch: Throwable -> L14
        Y r04 = r03;
        boolean r82 = r8;
    L57:
        r14.close();     // Catch: Throwable -> L28
        th = null;
    L29:
        if (th != null) goto L33;
        if (r82 == false) goto L32;
        r04.f1435e.e(null);
    L32:
        return r92;
    L33:
        throw th;     // Catch: Throwable -> L34
    L28:
        th = th;
    L14:
        Throwable th = th;
    L50:
        r14.close();     // Catch: Throwable -> L40
    L42:
        throw th;     // Catch: Throwable -> L34
    L40:
        th = move-exception;
        D5.b.i(th, th);     // Catch: Throwable -> L34
        goto L42
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r92);
        if (this.f1434d.get() == true) goto L49;
        boolean r93 = this.f1435e.d();
        T r23 = new T(this.f1431a);     // Catch: Throwable -> L43
        Boolean r52 = Boolean.valueOf(r93);     // Catch: Throwable -> L36
        r03.f1418a = this;     // Catch: Throwable -> L36
        r03.f1419b = r23;     // Catch: Throwable -> L36
        r03.f1420c = r93;     // Catch: Throwable -> L36
        r03.f1423f = 1;     // Catch: Throwable -> L36
        Object r83 = r8.invoke(r23, r52, r03);     // Catch: Throwable -> L36
        if (r83 != r13) goto L25;
        return r13;
    L25:
        r04 = this;
        r14 = r23;
        r92 = r83;
        r82 = r93;
    L36:
        th = move-exception;
        r03 = this;
        r14 = r23;
        th = th;
        r8 = r93;
    L43:
        th = move-exception;
        r03 = this;
        th = th;
        r8 = r93;
    L45:
        if (r8 == 0) goto L47;
        r03.f1435e.e(null);
    L47:
        throw th;
    L49:
        throw new IllegalStateException("StorageConnection has already been disposed.");
    L34:
        th = th;
    L7:
        r03 = new W(this, r9);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    public final Object b(P r11, AbstractC1783c r12) {
        if ((r12 instanceof X) == false) goto L7;
        X r13 = (X) r12;
        int r22 = r13.f1430l;
        if ((r22 & Integer.MIN_VALUE) == 0) goto L7;
        r13.f1430l = r22 - Integer.MIN_VALUE;
    L8:
        Object r122 = r13.f1428e;
        EnumC1740a r23 = EnumC1740a.f15587a;
        ?? r32 = r13.f1430l;
        if (r32 == 0) goto L20;
        if (r32 == 1) goto L19;
        if (r32 != 2) goto L18;
        a0 r112 = r13.f1427d;
        File r24 = (File) r13.f1426c;
        U5.a r33 = (U5.a) r13.f1425b;
        Y r14 = r13.f1424a;
        K2.h.R(r122);     // Catch: Throwable -> L15
    L81:
        r112.close();     // Catch: Throwable -> L41
        th = null;
    L42:
        if (th == null) goto L44;
        throw th;     // Catch: Throwable -> L53 IOException -> L55
    L44:
        if (r24.exists() == false) goto L57;
        File r113 = r14.f1431a;     // Catch: Throwable -> L53 IOException -> L55
        if (Build.VERSION.SDK_INT < 26) goto L48;
        boolean r114 = AbstractC0144a.a(r24, r113);     // Catch: Throwable -> L53 IOException -> L55
    L49:
        if (r114 == true) goto L57;
        throw new IOException("Unable to rename " + r24 + " to " + r14.f1431a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");     // Catch: Throwable -> L53 IOException -> L55
    L48:
        r114 = r24.renameTo(r113);     // Catch: Throwable -> L53 IOException -> L55
    L57:
        ((U5.d) r33).e(null);
        return C1514n.f14137a;
    L41:
        th = th;
    L15:
        Throwable th = th;
    L85:
        r112.close();     // Catch: Throwable -> L64
    L66:
        throw th;     // Catch: Throwable -> L53 IOException -> L55
    L64:
        th = move-exception;
        D5.b.i(th, th);     // Catch: Throwable -> L53 IOException -> L55
        goto L66
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        U5.a r115 = (U5.a) r13.f1426c;
        B5.e r34 = (B5.e) r13.f1425b;
        Y r52 = r13.f1424a;
        K2.h.R(r122);
        r33 = r115;
        B5.e r116 = r34;
    L33:
        File r123 = new File(r52.f1431a.getAbsolutePath() + ".tmp");     // Catch: Throwable -> L53
        a0 r7 = new a0(r123);     // Catch: Throwable -> L53 IOException -> L67
        r13.f1424a = r52;     // Catch: Throwable -> L60
        r13.f1425b = r33;     // Catch: Throwable -> L60
        r13.f1426c = r123;     // Catch: Throwable -> L60
        r13.f1427d = r7;     // Catch: Throwable -> L60
        r13.f1430l = 2;     // Catch: Throwable -> L60
        if (r116.invoke(r7, r13) != r23) goto L38;
        return r23;
    L38:
        r24 = r123;
        r14 = r52;
        r112 = r7;
    L60:
        th = move-exception;
        th = th;
        r112 = r7;
    L67:
        e = e;
    L69:
        if (r123.exists() == false) goto L71;
        r123.delete();     // Catch: Throwable -> L53
    L71:
        throw e;     // Catch: Throwable -> L53
    L20:
        K2.h.R(r122);
        if (this.f1434d.get() == true) goto L75;
        File r124 = this.f1431a;
        File r35 = r124.getCanonicalFile().getParentFile();
        if (r35 == null) goto L29;
        r35.mkdirs();
        if (r35.isDirectory() == true) goto L29;
        throw new IOException("Unable to create parent directories of " + r124);
    L29:
        r13.f1424a = this;
        r13.f1425b = r11;
        U5.d r125 = this.f1435e;
        r13.f1426c = r125;
        r13.f1430l = 1;
        if (r125.c(r13) != r23) goto L32;
        return r23;
    L32:
        r52 = this;
        r33 = r125;
        r116 = r11;
        goto L33
    L75:
        throw new IllegalStateException("StorageConnection has already been disposed.");
    L55:
        e = e;
        r123 = r23;
    L53:
        th = move-exception;
        ((U5.d) r32).e(null);
        throw th;
    L7:
        r13 = new X(this, r12);
        goto L8
    }

    @Override // D1.InterfaceC0145b
    public final void close() {
        this.f1434d.set(true);
        this.f1433c.invoke();
    }
}
