package o;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class p1 extends C1.c {
    public static final Parcelable.Creator<p1> CREATOR = null;

    /* renamed from: c, reason: collision with root package name */
    public int f13888c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13889d;

    static {
        CREATOR = new C1.b(2);
    }

    public p1(Parcel r12, ClassLoader r22) {
        super(r12, r22);
        this.f13888c = r12.readInt();
        if (r12.readInt() == 0) goto L5;
        boolean r13 = true;
    L6:
        this.f13889d = r13;
        return;
    L5:
        r13 = false;
        goto L6
    }

    @Override // C1.c, android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        super.writeToParcel(r12, r22);
        r12.writeInt(this.f13888c);
        r12.writeInt(this.f13889d ? 1 : 0);
    }
}
