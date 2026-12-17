package com.google.android.gms.internal.mlkit_vision_common;

import java.io.OutputStream;

/* loaded from: classes.dex */
final class zzae extends OutputStream {
    private long zza;

    public zzae() {
        this.zza = 0;
    }

    @Override // java.io.OutputStream
    public final void write(int r52) {
        this.zza++;
    }

    public final long zza() {
        return this.zza;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r52) {
        this.zza += r52.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r32, int r42, int r52) {
        if (r42 < 0) goto L12;
        int r33 = r32.length;
        if (r42 > r33) goto L12;
        if (r52 < 0) goto L12;
        int r43 = r42 + r52;
        if (r43 > r33) goto L12;
        if (r43 < 0) goto L12;
        this.zza += r52;
        return;
    L12:
        throw new IndexOutOfBoundsException();
    }
}
