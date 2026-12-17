package V2;

import android.content.pm.Signature;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final z f7118a = null;

    static {
        f7118a = new z("PhoneskyVerificationUtils");
    }

    public static boolean a(Signature[] r6) {
        if (r6 == null) goto L24;
        int r12 = r6.length;
        if (r12 == 0) goto L24;
        int r22 = 0;
    L7:
        if (r22 >= r12) goto L23;
        byte[] r32 = r6[r22].toByteArray();
        MessageDigest r42 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L11
        r42.update(r32);
        String r33 = Base64.encodeToString(r42.digest(), 11);
    L13:
        if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(r33) == true) goto L21;
        String r43 = Build.TAGS;
        if (r43.contains("dev-keys") == true) goto L19;
        if (r43.contains("test-keys") == true) goto L19;
    L20:
        r22 = r22 + 1;
    L19:
        if ("GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(r33) == false) goto L20;
        return true;
    L21:
        return true;
    L11:
        r33 = "";
        goto L13
    L23:
        return false;
    L24:
        Object[] r62 = new Object[0];
        z r13 = f7118a;
        r13.getClass();
        if (Log.isLoggable("PlayCore", 5) == false) goto L27;
        Log.w("PlayCore", z.c(r13.f7127a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", r62));
    L27:
        return false;
    }
}
