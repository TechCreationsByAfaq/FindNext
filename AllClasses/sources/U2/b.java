package U2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class b extends AbstractC1960a implements v {
    public static final Parcelable.Creator<b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f7035a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7036b;

    /* renamed from: c, reason: collision with root package name */
    public final Intent f7037c;

    static {
        CREATOR = new S4.c(1);
    }

    public b(int r12, int r22, Intent r32) {
        this.f7035a = r12;
        this.f7036b = r22;
        this.f7037c = r32;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        if (this.f7036b != 0) goto L7;
        return Status.f10158e;
    L7:
        return Status.f10162n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f7035a);
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(this.f7036b);
        AbstractC1812s.l(r52, 3, this.f7037c, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
