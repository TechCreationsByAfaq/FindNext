package j3;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzah;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final zzah f12762a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final n f12763b = null;

    static {
        f12762a = zzah.zza("firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp");
        f12763b = new n();
    }

    public static void a(Context r22, Status r32) {
        SharedPreferences.Editor r23 = r22.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        r23.putInt("statusCode", r32.f10163a);
        r23.putString("statusMessage", r32.f10164b);
        r23.putLong("timestamp", System.currentTimeMillis());
        r23.commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(SharedPreferences r42) {
        SharedPreferences.Editor r43 = r42.edit();
        zzah r02 = f12762a;
        int r12 = r02.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        E r32 = r02.get(r22);
        r22 = r22 + 1;
        r43.remove((String) r32);
        goto L3
    L5:
        r43.commit();
    }
}
