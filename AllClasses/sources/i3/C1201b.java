package i3;

import android.net.Uri;
import com.google.android.gms.internal.p002firebaseauthapi.zzal;
import java.util.HashMap;
import java.util.Set;

/* renamed from: i3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1201b {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f12578c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f12579a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12580b;

    static {
        HashMap r02 = new HashMap();
        r02.put("recoverEmail", 2);
        r02.put("resetPassword", 0);
        r02.put("signIn", 4);
        r02.put("verifyEmail", 1);
        r02.put("verifyBeforeChangeEmail", 5);
        r02.put("revertSecondFactorAddition", 6);
        zzal.zza(r02);
    }

    public C1201b(String r42) {
        String r02 = a(r42, "apiKey");
        String r12 = a(r42, "oobCode");
        String r22 = a(r42, "mode");
        if (r02 == null) goto L9;
        if (r12 == null) goto L9;
        if (r22 == null) goto L9;
        com.google.android.gms.common.internal.I.e(r02);
        com.google.android.gms.common.internal.I.e(r12);
        this.f12579a = r12;
        com.google.android.gms.common.internal.I.e(r22);
        a(r42, "continueUrl");
        a(r42, "lang");
        this.f12580b = a(r42, "tenantId");
        return;
    L9:
        throw new IllegalArgumentException("apiKey, oobCode and mode are required in a valid action code URL");
    }

    public static String a(String r32, String r42) {
        Uri r33 = Uri.parse(r32);
        Set<String> r12 = r33.getQueryParameterNames();     // Catch: Throwable -> L13
        if (r12.contains(r42) == false) goto L8;
        return r33.getQueryParameter(r42);
    L8:
        if (r12.contains("link") == false) goto L11;
        String r34 = r33.getQueryParameter("link");     // Catch: Throwable -> L13
        com.google.android.gms.common.internal.I.e(r34);     // Catch: Throwable -> L13
        return Uri.parse(r34).getQueryParameter(r42);
    L11:
        return null;
    L15:
        return null;
    }
}
