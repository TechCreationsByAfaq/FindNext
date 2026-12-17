package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String r12, Throwable r22) {
        super(r12, r22);
    }

    public static IllegalStateException of(Task<?> r32) {
        if (r32.isComplete() == false) goto L5;
        Exception r02 = r32.getException();
        if (r02 == null) goto L10;
        String r33 = "failure";
    L17:
        return new DuplicateTaskCompletionException("Complete with: ".concat(r33), r02);
    L10:
        if (r32.isSuccessful() == false) goto L13;
        r33 = "result ".concat(String.valueOf(r32.getResult()));
        goto L17
    L13:
        if (r32.isCanceled() == false) goto L15;
        r33 = "cancellation";
        goto L17
    L15:
        r33 = "unknown issue";
        goto L17
    L5:
        return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
    }
}
