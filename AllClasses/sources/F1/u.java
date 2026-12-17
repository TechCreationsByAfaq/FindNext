package f1;

import A.AbstractC0028w;
import android.app.Notification;
import android.os.Parcel;
import b.C0710a;
import b.InterfaceC0712c;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f11928a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11929b;

    /* renamed from: c, reason: collision with root package name */
    public final Notification f11930c;

    public u(String r12, int r22, Notification r32) {
        this.f11928a = r12;
        this.f11929b = r22;
        this.f11930c = r32;
    }

    public final void a(InterfaceC0712c r6) {
        String r02 = this.f11928a;
        int r12 = this.f11929b;
        C0710a r62 = (C0710a) r6;
        r62.getClass();
        Parcel r22 = Parcel.obtain();
        r22.writeInterfaceToken(InterfaceC0712c.g);     // Catch: Throwable -> L8
        r22.writeString(r02);     // Catch: Throwable -> L8
        r22.writeInt(r12);     // Catch: Throwable -> L8
        r22.writeString(null);     // Catch: Throwable -> L8
        Notification r13 = this.f11930c;
        r22.writeInt(1);     // Catch: Throwable -> L8
        r13.writeToParcel(r22, 0);     // Catch: Throwable -> L8
        r62.f9427a.transact(1, r22, null, 1);     // Catch: Throwable -> L8
        r22.recycle();
        return;
    L8:
        th = move-exception;
        r22.recycle();
        throw th;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("NotifyTask[packageName:");
        r02.append(this.f11928a);
        r02.append(", id:");
        return AbstractC0028w.p(r02, this.f11929b, ", tag:null]");
    }
}
