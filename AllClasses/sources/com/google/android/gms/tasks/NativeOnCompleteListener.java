package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public class NativeOnCompleteListener implements OnCompleteListener<Object> {
    private final long zza;

    public NativeOnCompleteListener(long r12) {
        this.zza = r12;
    }

    public static void createAndAddCallback(Task<Object> r12, long r22) {
        r12.addOnCompleteListener(new NativeOnCompleteListener(r22));
    }

    public native void nativeOnComplete(long r12, Object r32, boolean r42, boolean r52, String r6);

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task<Object> r10) {
        if (r10.isSuccessful() == false) goto L6;
        Object r52 = r10.getResult();
        String r8 = null;
    L11:
        nativeOnComplete(this.zza, r52, r10.isSuccessful(), r10.isCanceled(), r8);
        return;
    L6:
        if (r10.isCanceled() == true) goto L10;
        Exception r02 = r10.getException();
        if (r02 == null) goto L10;
        r8 = r02.getMessage();
        r52 = null;
    L10:
        r52 = null;
        r8 = null;
        goto L11
    }
}
