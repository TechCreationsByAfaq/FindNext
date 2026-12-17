package v4;

import kotlin.jvm.internal.l;
import u4.AbstractC1780b;

/* renamed from: v4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1831a extends AbstractC1780b {

    /* renamed from: d, reason: collision with root package name */
    public final String f16275d;

    public C1831a(String r22, String r32) {
        l.g(r22, "layerId");
        l.g(r32, "sourceId");
        this.f16275d = r22;
        this.f15876a = r32;
    }

    @Override // u4.AbstractC1780b
    public final String b() {
        return this.f16275d;
    }

    @Override // u4.AbstractC1780b
    public final String c() {
        return "circle";
    }
}
