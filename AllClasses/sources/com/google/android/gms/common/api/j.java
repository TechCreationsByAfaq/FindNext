package com.google.android.gms.common.api;

/* loaded from: classes.dex */
public class j extends Exception {

    @Deprecated
    protected final Status mStatus;

    public j(Status r6) {
        int r02 = r6.f10163a;
        String r12 = r6.f10164b;
        if (r12 != null) goto L6;
        r12 = "";
    L6:
        int r22 = String.valueOf(r02).length();
        StringBuilder r42 = new StringBuilder((r22 + 2) + String.valueOf(r12).length());
        r42.append(r02);
        r42.append(": ");
        r42.append(r12);
        super(r42.toString());
        this.mStatus = r6;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.f10163a;
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.f10164b;
    }
}
