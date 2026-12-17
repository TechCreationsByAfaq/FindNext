package D1;

import e5.C1034d1;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class m0 extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1513a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1514b;

    public m0(FileOutputStream r22) {
        this.f1513a = 0;
        this.f1514b = r22;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        switch(this.f1513a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        super.close();
        return;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        switch(this.f1513a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        super.flush();
        return;
    L6:
        ((FileOutputStream) this.f1514b).flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] r22) {
        switch(this.f1513a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        super.write(r22);
        return;
    L6:
        kotlin.jvm.internal.l.g(r22, "b");
        ((FileOutputStream) this.f1514b).write(r22);
    }

    public m0(C1034d1 r22) {
        this.f1513a = 1;
        this.f1514b = r22;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r22, int r32, int r42) {
        switch(this.f1513a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((C1034d1) this.f1514b).h(r22, r32, r42);
        return;
    L6:
        kotlin.jvm.internal.l.g(r22, "bytes");
        ((FileOutputStream) this.f1514b).write(r22, r32, r42);
    }

    @Override // java.io.OutputStream
    public final void write(int r42) {
        switch(this.f1513a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        write(new byte[]{(byte) r42}, 0, 1);
        return;
    L6:
        ((FileOutputStream) this.f1514b).write(r42);
    }

    private final void b() {
    }
}
