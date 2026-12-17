package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zbp extends AbstractC1960a {
    public static final Parcelable.Creator<zbp> CREATOR = null;
    private final Credential zba;

    static {
        CREATOR = new zbq();
    }

    public zbp(Credential r12) {
        this.zba = r12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.zba, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
