package com.google.android.gms.internal.auth;

import E2.c;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class zzbz extends c {
    public zzbz() {
    }

    public final byte[] toByteArray() {
        return toString().getBytes("UTF-8");
    L4:
        e = move-exception;
        Log.e("AUTH", "Error serializing object.", e);
        return null;
    }
}
