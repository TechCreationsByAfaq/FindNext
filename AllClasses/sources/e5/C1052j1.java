package e5;

import c5.AbstractC0834w;
import c5.EnumC0823k;

/* renamed from: e5.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1052j1 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0834w f11709a;

    /* renamed from: b, reason: collision with root package name */
    public EnumC0823k f11710b;

    /* renamed from: c, reason: collision with root package name */
    public final C1043g1 f11711c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11712d;

    public C1052j1(AbstractC0834w r32, C1043g1 r42) {
        EnumC0823k r02 = EnumC0823k.f10001d;
        this.f11712d = false;
        this.f11709a = r32;
        this.f11710b = r02;
        this.f11711c = r42;
    }

    public static void a(C1052j1 r12, EnumC0823k r22) {
        r12.f11710b = r22;
        if (r22 != EnumC0823k.f9999b) goto L5;
    L10:
        r12.f11712d = true;
        return;
    L5:
        if (r22 == EnumC0823k.f10000c) goto L10;
        if (r22 != EnumC0823k.f10001d) goto L12;
        r12.f11712d = false;
        return;
    }
}
