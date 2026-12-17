package a2;

import d.C0966h;
import o5.C1514n;

/* renamed from: a2.m1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0604m1 extends kotlin.jvm.internal.j implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0966h f8431a;

    public C0604m1(C0966h r7) {
        this.f8431a = r7;
        super(0, kotlin.jvm.internal.k.class, "requestLocation", "UserLocationMap_osbwsH8$requestLocation(Landroidx/activity/compose/ManagedActivityResultLauncher;)V", 0);
    }

    @Override // B5.a
    public final Object invoke() {
        C0966h r12 = this.f8431a;
        r12.a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        return C1514n.f14137a;
    }
}
