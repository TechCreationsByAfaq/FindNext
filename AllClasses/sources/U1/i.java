package U1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f7021a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7022b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7023c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7024d;

    public i(int r12, int r22, long r32, long r52) {
        this.f7021a = r12;
        this.f7022b = r22;
        this.f7023c = r32;
        this.f7024d = r52;
    }

    public static i a(File r9) {
        DataInputStream r02 = new DataInputStream(new FileInputStream(r9));
        i r92 = new i(r02.readInt(), r02.readInt(), r02.readLong(), r02.readLong());     // Catch: Throwable -> L6
        r02.close();
        return r92;
    L6:
        th = move-exception;
        r02.close();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    public final void b(File r42) {
        r42.delete();
        DataOutputStream r02 = new DataOutputStream(new FileOutputStream(r42));
        r02.writeInt(this.f7021a);     // Catch: Throwable -> L6
        r02.writeInt(this.f7022b);     // Catch: Throwable -> L6
        r02.writeLong(this.f7023c);     // Catch: Throwable -> L6
        r02.writeLong(this.f7024d);     // Catch: Throwable -> L6
        r02.close();
        return;
    L6:
        th = move-exception;
        r02.close();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L21:
        return false;
    L8:
        if ((r7 instanceof i) == false) goto L21;
        i r72 = (i) r7;
        if (this.f7022b != r72.f7022b) goto L20;
        if (this.f7023c != r72.f7023c) goto L20;
        if (this.f7021a != r72.f7021a) goto L20;
        if (this.f7024d != r72.f7024d) goto L20;
        return true;
    L20:
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.f7022b), Long.valueOf(this.f7023c), Integer.valueOf(this.f7021a), Long.valueOf(this.f7024d)});
    }
}
