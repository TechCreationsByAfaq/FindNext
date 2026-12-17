package Z2;

import java.io.OutputStream;

/* loaded from: classes.dex */
public final class f extends OutputStream {
    public final String toString() {
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int r12) {
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r12) {
        r12.getClass();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r12, int r22, int r32) {
        r12.getClass();
        v0.c.w(r22, r32 + r22, r12.length);
    }
}
