package D1;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public class T implements InterfaceC0145b {

    /* renamed from: a, reason: collision with root package name */
    public final File f1411a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f1412b;

    public T(File r22) {
        this.f1411a = r22;
        this.f1412b = new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [D1.T] */
    public static Object a(T r9, AbstractC1783c r10) {
        if ((r10 instanceof S) == false) goto L7;
        S r02 = (S) r10;
        int r12 = r02.f1410e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1410e = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f1408c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        ?? r22 = r02.f1410e;
        H1.h r32 = H1.h.f2773a;
        boolean r42 = true;
        if (r22 == 0) goto L24;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        Closeable r92 = (Closeable) r02.f1406a;
        K2.h.R(r102);     // Catch: Throwable -> L15
    L48:
        u4.c.b(r92, null);
        return r102;
    L15:
        Throwable th = th;
    L73:
        throw th;     // Catch: Throwable -> L54
    L54:
        th = move-exception;
        u4.c.b(r92, th);
        throw th;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        FileInputStream r93 = r02.f1407b;
        r22 = (T) r02.f1406a;
        K2.h.R(r102);     // Catch: Throwable -> L22
    L31:
        u4.c.b(r93, null);     // Catch: FileNotFoundException -> L33
        return r102;
    L22:
        Throwable th2 = th;
    L75:
        throw th2;     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        u4.c.b(r93, th2);     // Catch: FileNotFoundException -> L33
        throw th;     // Catch: FileNotFoundException -> L33
    L24:
        K2.h.R(r102);
        if (r9.f1412b.get() == true) goto L60;
        FileInputStream r103 = new FileInputStream(r9.f1411a);     // Catch: FileNotFoundException -> L61
        r02.f1406a = r9;     // Catch: Throwable -> L35
        r02.f1407b = r103;     // Catch: Throwable -> L35
        r02.f1410e = 1;     // Catch: Throwable -> L35
        H1.b r23 = r32.a(r103);     // Catch: Throwable -> L35
        if (r23 != r13) goto L30;
        return r13;
    L30:
        r93 = r103;
        r102 = r23;
    L35:
        th = move-exception;
        r22 = r9;
        r93 = r103;
        th2 = th;
    L42:
        if (r9.f1411a.exists() == false) goto L58;
        FileInputStream r104 = new FileInputStream(r9.f1411a);
        r02.f1406a = r104;     // Catch: Throwable -> L51
        r02.f1407b = null;     // Catch: Throwable -> L51
        r02.f1410e = 2;     // Catch: Throwable -> L51
        H1.b r94 = r32.a(r104);     // Catch: Throwable -> L51
        if (r94 != r13) goto L47;
        return r13;
    L47:
        r102 = r94;
        r92 = r104;
    L51:
        th = move-exception;
        th = th;
        r92 = r104;
        goto L73
    L58:
        return new H1.b(r42);
    L60:
        throw new IllegalStateException("This scope has already been closed.");
    L33:
        r9 = r22;
    L7:
        r02 = new S(r9, r10);
        goto L8
    }

    @Override // D1.InterfaceC0145b
    public final void close() {
        this.f1412b.set(true);
    }
}
