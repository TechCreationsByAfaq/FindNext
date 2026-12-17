package o2;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import i3.E;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: o2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1496b extends AbstractC1960a {
    public static final Parcelable.Creator<C1496b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f14109a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14110b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14111c;

    /* renamed from: d, reason: collision with root package name */
    public final Account f14112d;

    static {
        CREATOR = new E(5);
    }

    public C1496b(int r12, int r22, String r32, Account r42) {
        this.f14109a = r12;
        this.f14110b = r22;
        this.f14111c = r32;
        if (r42 == null) goto L5;
    L8:
        this.f14112d = r42;
        return;
    L5:
        if (TextUtils.isEmpty(r32) == true) goto L8;
        this.f14112d = new Account(r32, "com.google");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f14109a);
        AbstractC1812s.r(r6, 2, 4);
        r6.writeInt(this.f14110b);
        AbstractC1812s.m(r6, 3, this.f14111c, false);
        AbstractC1812s.l(r6, 4, this.f14112d, r7, false);
        AbstractC1812s.t(r02, r6);
    }
}
