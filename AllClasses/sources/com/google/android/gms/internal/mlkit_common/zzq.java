package com.google.android.gms.internal.mlkit_common;

import android.system.OsConstants;
import android.system.StructStat;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class zzq {
    final long zza;
    final long zzb;
    final boolean zzc;

    private zzq(long r12, long r32, boolean r52) {
        this.zza = r12;
        this.zzb = r32;
        this.zzc = r52;
    }

    public static zzq zza(final FileDescriptor r7) {
        StructStat r72 = (StructStat) zzc(new zzl(r7));
        return new zzq(r72.st_dev, r72.st_ino, OsConstants.S_ISLNK(r72.st_mode));
    }

    public static zzq zzb(final String r7) {
        StructStat r72 = (StructStat) zzc(new zzk(r7));
        return new zzq(r72.st_dev, r72.st_ino, OsConstants.S_ISLNK(r72.st_mode));
    }

    private static Object zzc(Callable r12) {
        return r12.call();
    L4:
        th = move-exception;
        throw new IOException(th);
    }

    public /* synthetic */ zzq(long r12, long r32, boolean r52, zzp r6) {
        this(r12, r32, r52);
    }
}
