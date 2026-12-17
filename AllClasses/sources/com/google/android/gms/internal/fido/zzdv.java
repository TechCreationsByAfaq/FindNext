package com.google.android.gms.internal.fido;

import S0.r;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

/* loaded from: classes.dex */
final class zzdv {
    private final Deque zza;

    private zzdv(boolean r22) {
        this.zza = new ArrayDeque(16);
    }

    public static zzdv zza() {
        return new zzdv(false);
    }

    private final long zzh() {
        if (this.zza.isEmpty() == false) goto L7;
        return 0;
    L7:
        return ((Long) this.zza.peek()).longValue();
    }

    private final void zzi(long r22) {
        this.zza.pop();
        this.zza.push(Long.valueOf(r22));
    }

    public final void zzb() {
        if (this.zza.isEmpty() == false) goto L6;
        return;
    L6:
        throw new IOException("data item not completed, stackSize: " + this.zza.size() + " scope: " + zzh());
    }

    public final void zzc() {
        long r02 = zzh();
        if (r02 >= 0) goto L11;
        if (r02 == (-5)) goto L9;
        this.zza.pop();
        return;
    L9:
        throw new IOException("expected a value for dangling key in indefinite-length map");
    L11:
        throw new IOException(r.p("expected indefinite length scope but found ", r02));
    }

    public final void zzd() {
        long r02 = zzh();
        if (r02 == (-1)) goto L9;
        if (r02 == (-2)) goto L7;
        return;
    L7:
        r02 = -2;
    L9:
        throw new IOException(r.p("expected non-string scope but found ", r02));
    }

    public final void zze(long r52) {
        long r02 = zzh();
        if (r02 != r52) goto L5;
        return;
    L5:
        if (r02 == (-1)) goto L11;
        if (r02 != (-2)) goto L13;
        r02 = -2;
        goto L11
    L13:
        return;
    L11:
        throw new IOException("expected non-string scope or scope " + r52 + " but found " + r02);
    }

    public final void zzf() {
        long r02 = zzh();
        if (r02 != 1) goto L6;
        this.zza.pop();
        return;
    L6:
        if (r02 <= 1) goto L10;
        zzi(r02 - 1);
        return;
    L10:
        if (r02 != (-4)) goto L14;
        zzi(-5);
        return;
    L14:
        if (r02 != (-5)) goto L17;
        zzi(-4);
        return;
    }

    public final void zzg(long r22) {
        this.zza.push(Long.valueOf(r22));
    }
}
