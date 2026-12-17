package y4;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.m;

/* renamed from: y4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1979c extends m implements B5.a {

    /* renamed from: b, reason: collision with root package name */
    public static final C1979c f17113b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1979c f17114c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17115a;

    static {
        f17113b = new C1979c(0, 0);
        f17114c = new C1979c(0, 1);
    }

    public /* synthetic */ C1979c(int r12, int r22) {
        this.f17115a = r22;
        super(r12);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f17115a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return new Handler(d.f17116i.getLooper());
    L7:
        return new Handler(Looper.getMainLooper());
    }
}
