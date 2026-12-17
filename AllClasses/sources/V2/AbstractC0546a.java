package V2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: V2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0546a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f7098a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7099b;

    public AbstractC0546a(IBinder r12, String r22) {
        this.f7098a = r12;
        this.f7099b = r22;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7098a;
    }

    public final void b(int r42, Parcel r52) {
        this.f7098a.transact(r42, r52, null, 1);     // Catch: Throwable -> L5
        r52.recycle();
        return;
    L5:
        th = move-exception;
        r52.recycle();
        throw th;
    }
}
