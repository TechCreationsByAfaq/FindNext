package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import i3.E;
import java.util.ArrayList;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public class SaveAccountLinkingTokenRequest extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f10101a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10102b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10103c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f10104d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10105e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10106f;

    static {
        CREATOR = new E(27);
    }

    public SaveAccountLinkingTokenRequest(PendingIntent r12, String r22, String r32, ArrayList r42, String r52, int r6) {
        this.f10101a = r12;
        this.f10102b = r22;
        this.f10103c = r32;
        this.f10104d = r42;
        this.f10105e = r52;
        this.f10106f = r6;
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof SaveAccountLinkingTokenRequest) == true) goto L5;
        return false;
    L5:
        SaveAccountLinkingTokenRequest r53 = (SaveAccountLinkingTokenRequest) r52;
        ArrayList r02 = this.f10104d;
        if (r02.size() == r53.f10104d.size()) goto L8;
    L22:
        return false;
    L8:
        if (r02.containsAll(r53.f10104d) == false) goto L22;
        if (I.j(this.f10101a, r53.f10101a) == false) goto L22;
        if (I.j(this.f10102b, r53.f10102b) == false) goto L22;
        if (I.j(this.f10103c, r53.f10103c) == false) goto L22;
        if (I.j(this.f10105e, r53.f10105e) == false) goto L22;
        if (this.f10106f != r53.f10106f) goto L22;
        return true;
    }

    public final int hashCode() {
        String r02 = this.f10102b;
        String r12 = this.f10103c;
        return Arrays.hashCode(new Object[]{this.f10101a, r02, r12, this.f10104d, this.f10105e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f10101a, r6, false);
        AbstractC1812s.m(r52, 2, this.f10102b, false);
        AbstractC1812s.m(r52, 3, this.f10103c, false);
        AbstractC1812s.o(r52, 4, this.f10104d);
        AbstractC1812s.m(r52, 5, this.f10105e, false);
        AbstractC1812s.r(r52, 6, 4);
        r52.writeInt(this.f10106f);
        AbstractC1812s.t(r02, r52);
    }
}
