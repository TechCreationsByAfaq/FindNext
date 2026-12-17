package j3;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import i3.F;
import java.util.ArrayList;
import v.AbstractC1812s;
import y2.InterfaceC1961b;

/* loaded from: classes.dex */
public final class z implements InterfaceC1961b {
    public static final Parcelable.Creator<z> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public e f12786a;

    /* renamed from: b, reason: collision with root package name */
    public y f12787b;

    /* renamed from: c, reason: collision with root package name */
    public F f12788c;

    static {
        CREATOR = new b(6);
    }

    public z(e r7) {
        I.g(r7);
        this.f12786a = r7;
        ArrayList r02 = r7.f12736e;
        this.f12787b = null;
        int r12 = 0;
    L4:
        if (r12 >= r02.size()) goto L10;
        if (TextUtils.isEmpty(((c) r02.get(r12)).f12731m) == true) goto L8;
        this.f12787b = new y(((c) r02.get(r12)).f12725b, ((c) r02.get(r12)).f12731m, r7.f12741o);
    L8:
        r12 = r12 + 1;
        goto L4
    L10:
        if (this.f12787b != null) goto L12;
        this.f12787b = new y(r7.f12741o);
    L12:
        this.f12788c = r7.f12742p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f12786a, r6, false);
        AbstractC1812s.l(r52, 2, this.f12787b, r6, false);
        AbstractC1812s.l(r52, 3, this.f12788c, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
