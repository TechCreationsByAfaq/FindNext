package l5;

import c5.AbstractC0816d;
import c5.M;
import c5.N;
import c5.c0;
import java.util.Map;

/* renamed from: l5.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1333y extends N {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13258a = 0;

    public C1333y() {
    }

    @Override // c5.N
    public final String a() {
        return "round_robin";
    }

    @Override // c5.N
    public final M b(AbstractC0816d r22) {
        return new C1332x(r22);
    }

    @Override // c5.N
    public final c0 c(Map r22) {
        return new c0("no service config");
    }
}
