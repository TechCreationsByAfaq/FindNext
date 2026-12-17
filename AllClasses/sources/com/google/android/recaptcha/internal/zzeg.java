package com.google.android.recaptcha.internal;

import K5.f;
import K5.m;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class zzeg {
    private zzeg() {
        throw null;
    }

    public static final /* synthetic */ int zza(zzeg r02, String r12) {
        return zzc("18.6.1");
    }

    public static final /* synthetic */ String zzb(zzeg r02, String r12) {
        return zzd("18.6.1");
    }

    private static final int zzc(String r32) {
        String r33 = m.g0("18.6.1", ".", "");
        int r02 = f.q0(6, r33, "-", false);
        if (r02 == (-1)) goto L7;
        r33 = r33.substring(0, r02);
        l.f(r33, "substring(...)");
    L7:
        return Integer.parseInt(r33);
    }

    private static final String zzd(String r22) {
        return "cesdb".concat(f.z0("18.6.1", "-", ""));
    }

    public /* synthetic */ zzeg(kotlin.jvm.internal.f r12) {
    }
}
