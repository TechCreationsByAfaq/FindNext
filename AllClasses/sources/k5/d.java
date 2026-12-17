package K5;

import d4.AbstractC0984a;
import java.util.regex.Matcher;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Matcher f3507a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3508b;

    public d(Matcher r22, String r32) {
        kotlin.jvm.internal.l.g(r32, "input");
        this.f3507a = r22;
        this.f3508b = r32;
    }

    public final H5.g a() {
        Matcher r02 = this.f3507a;
        return AbstractC0984a.X(r02.start(), r02.end());
    }
}
