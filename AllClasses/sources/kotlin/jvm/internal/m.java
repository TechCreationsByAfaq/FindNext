package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class m implements h, Serializable {
    private final int arity;

    public m(int r12) {
        this.arity = r12;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        y.f12982a.getClass();
        String r02 = z.a(this);
        l.f(r02, "renderLambdaToString(...)");
        return r02;
    }
}
