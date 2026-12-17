package o1;

import B3.G;
import android.content.Context;
import java.util.concurrent.Callable;

/* renamed from: o1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC1491c implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14086a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14087b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f14088c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G f14089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14090e;

    public /* synthetic */ CallableC1491c(String r12, Context r22, G r32, int r42, int r52) {
        this.f14086a = r52;
        this.f14087b = r12;
        this.f14088c = r22;
        this.f14089d = r32;
        this.f14090e = r42;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch(this.f14086a) {
            case 0: goto L9;
            default: goto L10;
        };
    L10:
        return AbstractC1493e.a(this.f14087b, this.f14088c, this.f14089d, this.f14090e);
    L7:
        return new C1492d(-3);
    L9:
        return AbstractC1493e.a(this.f14087b, this.f14088c, this.f14089d, this.f14090e);
    }
}
