package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* loaded from: classes.dex */
public class StandardIntegrityException extends com.google.android.gms.common.api.j {

    /* renamed from: a, reason: collision with root package name */
    private final Throwable f10519a;

    public StandardIntegrityException(int r52, Throwable r6) {
        Locale r12 = Locale.ROOT;
        super(new Status(r52, "Standard Integrity API error (" + r52 + "): " + com.google.android.play.core.integrity.model.b.a(r52) + ".", null, null));
        if (r52 == 0) goto L7;
        this.f10519a = r6;
        return;
    L7:
        throw new IllegalArgumentException("ErrorCode should not be 0.");
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        monitor-enter(this);
        Throwable r02 = this.f10519a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
