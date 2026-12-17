package w4;

import I2.b;
import com.mapbox.bindgen.Value;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* renamed from: w4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1848a {

    /* renamed from: a, reason: collision with root package name */
    public final String f16367a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f16368b;

    /* renamed from: c, reason: collision with root package name */
    public final Value f16369c;

    public C1848a(String r32, Object r42) {
        this.f16367a = r32;
        this.f16368b = r42;
        l.e(r42, "null cannot be cast to non-null type kotlin.Any");     // Catch: IllegalArgumentException -> L6
        this.f16369c = b.Y(r42);
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException("Incorrect property value for " + this.f16367a + ": " + e.getMessage(), e.getCause());
    }

    public final String toString() {
        return String.format("%s: %s", Arrays.copyOf(new Object[]{this.f16367a, this.f16368b}, 2));
    }
}
