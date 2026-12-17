package c4;

import Y3.j;
import a4.C0658a;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import b4.C0734a;
import com.google.android.gms.common.api.r;
import com.google.android.gms.internal.mlkit_code_scanner.zziv;
import com.google.android.gms.internal.mlkit_code_scanner.zzka;
import com.google.android.gms.internal.mlkit_code_scanner.zzkb;
import com.google.android.gms.internal.mlkit_code_scanner.zzkc;
import com.google.android.gms.internal.mlkit_code_scanner.zznq;
import com.google.android.gms.internal.mlkit_code_scanner.zzny;
import com.google.android.gms.internal.mlkit_code_scanner.zzoa;
import com.google.android.gms.internal.mlkit_code_scanner.zzob;
import com.google.android.gms.internal.mlkit_code_scanner.zzoj;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: c4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0806c implements r {

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicReference f9864e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Object f9865f = null;
    public static boolean g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f9866a;

    /* renamed from: b, reason: collision with root package name */
    public final C0734a f9867b;

    /* renamed from: c, reason: collision with root package name */
    public final zzny f9868c;

    /* renamed from: d, reason: collision with root package name */
    public final zzoa f9869d;

    static {
        f9864e = new AtomicReference();
        f9865f = new Object();
    }

    public C0806c(Context r32, C0734a r42) {
        zzoa r02 = zzoa.zza(r32);
        this.f9868c = zzoj.zzb("play-services-code-scanner");
        this.f9866a = r32;
        this.f9867b = r42;
        this.f9869d = r02;
    }

    public static void c(C0658a r22, int r32) {
        Pair r02 = (Pair) f9864e.getAndSet(null);
        if (r02 == null) goto L13;
        if (r22 == null) goto L8;
        ((TaskCompletionSource) r02.first).setResult(r22);
        return;
    L8:
        if (r32 != 201) goto L11;
        ((CancellationTokenSource) r02.second).cancel();
        return;
    L11:
        ((TaskCompletionSource) r02.first).setException(new U3.a("Failed to scan code.", r32));
        return;
    L13:
        Log.e("GmsBarcodeScannerImpl", "Scanning task source doesn't exist when setting back result.");
    }

    @Override // com.google.android.gms.common.api.r
    public final com.google.android.gms.common.c[] a() {
        return new com.google.android.gms.common.c[]{j.f7508b};
    }

    public final void b(int r10, long r11, long r13) {
        long r02 = SystemClock.elapsedRealtime();
        long r7 = System.currentTimeMillis();
        zzkc r22 = new zzkc();
        zziv r32 = new zziv();
        C0734a r42 = this.f9867b;
        r32.zzd(Integer.valueOf(r42.f9545a));
        r42.getClass();
        r32.zza(Boolean.FALSE);
        r32.zzb(Long.valueOf(r02 - r11));
        if (r10 != 0) goto L5;
        zzka r112 = zzka.zza;
    L16:
        r32.zzc(r112);
        r22.zzc(r32.zze());
        zznq r113 = zzob.zze(r22);
        zzkb r12 = zzkb.zzcr;
        this.f9868c.zzc(r113, r12);
        this.f9869d.zzc(24323, r10, r13, r7);
        return;
    L5:
        if (r10 == 207) goto L14;
        switch(r10) {
            case 200: goto L13;
            case 201: goto L12;
            case 202: goto L11;
            case 203: goto L10;
            case 204: goto L9;
            case 205: goto L8;
            default: goto L7;
        };
    L7:
        r112 = zzka.zzX;
        goto L16
    L8:
        r112 = zzka.zzS;
        goto L16
    L9:
        r112 = zzka.zzR;
        goto L16
    L10:
        r112 = zzka.zzQ;
        goto L16
    L11:
        r112 = zzka.zzP;
        goto L16
    L12:
        r112 = zzka.zzO;
        goto L16
    L13:
        r112 = zzka.zzN;
        goto L16
    L14:
        r112 = zzka.zzU;
        goto L16
    }
}
