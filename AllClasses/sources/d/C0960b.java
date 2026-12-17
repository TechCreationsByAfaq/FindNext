package d;

import java.util.UUID;
import kotlin.jvm.internal.m;

/* renamed from: d.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0960b extends m implements B5.a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0960b f11012b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0960b f11013c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0960b f11014d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11015a;

    static {
        f11012b = new C0960b(0, 0);
        f11013c = new C0960b(0, 1);
        f11014d = new C0960b(0, 2);
    }

    public /* synthetic */ C0960b(int r12, int r22) {
        this.f11015a = r22;
        super(r12);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f11015a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        return null;
    L6:
        return null;
    L9:
        return UUID.randomUUID().toString();
    }
}
