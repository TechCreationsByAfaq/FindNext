package i3;

import c3.C0796h;

/* loaded from: classes.dex */
public abstract class t {
    private static final A2.a zza = null;

    static {
        zza = new A2.a("PhoneAuthProvider", new String[0]);
    }

    public abstract void onCodeAutoRetrievalTimeOut(String r12);

    public abstract void onCodeSent(String r12, s r22);

    public abstract void onVerificationCompleted(r r12);

    public abstract void onVerificationFailed(C0796h r12);
}
