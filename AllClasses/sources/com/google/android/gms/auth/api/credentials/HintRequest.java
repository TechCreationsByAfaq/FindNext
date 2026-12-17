package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import i3.E;
import v.AbstractC1812s;
import y2.AbstractC1960a;

@Deprecated
/* loaded from: classes.dex */
public final class HintRequest extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<HintRequest> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10083a;

    /* renamed from: b, reason: collision with root package name */
    public final CredentialPickerConfig f10084b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10085c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10086d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f10087e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f10088f;

    /* renamed from: l, reason: collision with root package name */
    public final String f10089l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10090m;

    static {
        CREATOR = new E(15);
    }

    public HintRequest(int r12, CredentialPickerConfig r22, boolean r32, boolean r42, String[] r52, boolean r6, String r7, String r8) {
        this.f10083a = r12;
        I.g(r22);
        this.f10084b = r22;
        this.f10085c = r32;
        this.f10086d = r42;
        I.g(r52);
        this.f10087e = r52;
        if (r12 >= 2) goto L6;
        this.f10088f = true;
        this.f10089l = null;
        this.f10090m = null;
        return;
    L6:
        this.f10088f = r6;
        this.f10089l = r7;
        this.f10090m = r8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f10084b, r6, false);
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(this.f10085c ? 1 : 0);
        AbstractC1812s.r(r52, 3, 4);
        r52.writeInt(this.f10086d ? 1 : 0);
        AbstractC1812s.n(r52, 4, this.f10087e, false);
        AbstractC1812s.r(r52, 5, 4);
        r52.writeInt(this.f10088f ? 1 : 0);
        AbstractC1812s.m(r52, 6, this.f10089l, false);
        AbstractC1812s.m(r52, 7, this.f10090m, false);
        AbstractC1812s.r(r52, 1000, 4);
        r52.writeInt(this.f10083a);
        AbstractC1812s.t(r02, r52);
    }
}
