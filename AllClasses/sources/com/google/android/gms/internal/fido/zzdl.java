package com.google.android.gms.internal.fido;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzdl extends IOException {
    public zzdl(String r12) {
        super(r12);
    }

    public zzdl(String r12, Throwable r22) {
        super("Error in decoding CborValue from bytes", r22);
    }
}
