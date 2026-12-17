package org.chromium.net;

import C.y;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.nio.ByteBuffer;
import s5.AbstractC1693g;

@Deprecated
/* loaded from: classes.dex */
public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(File r32) {
        return new a6.c(new L3.c(r32, 12));
    }

    public static UploadDataProvider create(ParcelFileDescriptor r32) {
        return new a6.c(new y(r32, 10));
    }

    public static UploadDataProvider create(byte[] r02, int r12, int r22) {
        return AbstractC1693g.s(r02, r12, r22);
    }

    public static UploadDataProvider create(ByteBuffer r12) {
        return new a6.a(r12.slice());
    }

    public static UploadDataProvider create(byte[] r22) {
        return AbstractC1693g.s(r22, 0, r22.length);
    }
}
