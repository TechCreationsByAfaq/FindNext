package K5;

import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class e implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Pattern f3509a;

    public e(String r22) {
        Pattern r23 = Pattern.compile(r22);
        kotlin.jvm.internal.l.f(r23, "compile(...)");
        this.f3509a = r23;
    }

    public final boolean a(String r22) {
        kotlin.jvm.internal.l.g(r22, "input");
        return this.f3509a.matcher(r22).matches();
    }

    public final String toString() {
        String r02 = this.f3509a.toString();
        kotlin.jvm.internal.l.f(r02, "toString(...)");
        return r02;
    }
}
