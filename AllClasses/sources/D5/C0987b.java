package d5;

import android.content.Context;
import android.util.Log;
import c5.AbstractC0816d;
import c5.AbstractC0832u;
import c5.P;
import c5.Q;
import f5.h;
import f5.i;

/* renamed from: d5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0987b extends AbstractC0832u {

    /* renamed from: d, reason: collision with root package name */
    public final h f11131d;

    /* renamed from: e, reason: collision with root package name */
    public Context f11132e;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    static {
        ((Q) i.class.asSubclass(Q.class).getConstructor(new Class[0]).newInstance(new Object[0])).getClass();
        return;
    L8:
        e = move-exception;
        Log.w("AndroidChannelBuilder", "Failed to construct OkHttpChannelProvider", e);
        return;
    L10:
        e = move-exception;
        Log.w("AndroidChannelBuilder", "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider", e);
    }

    public C0987b(h r12) {
        this.f11131d = r12;
    }

    @Override // c5.AbstractC0831t, c5.AbstractC0816d
    public final P g() {
        return new C0986a(this.f11131d.g(), this.f11132e);
    }

    @Override // c5.AbstractC0831t
    public final AbstractC0816d u() {
        return this.f11131d;
    }
}
