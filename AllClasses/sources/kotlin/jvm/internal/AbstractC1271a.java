package kotlin.jvm.internal;

import A.AbstractC0028w;
import java.io.Serializable;

/* renamed from: kotlin.jvm.internal.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1271a implements h, Serializable {
    private final int arity;
    private final int flags;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    public AbstractC1271a(int r12, Class r22, Object r32, String r42, String r52) {
        this.receiver = r32;
        this.owner = r22;
        this.name = r42;
        this.signature = r52;
        this.isTopLevel = false;
        this.arity = r12;
        this.flags = 4;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof AbstractC1271a) == true) goto L8;
        return false;
    L8:
        AbstractC1271a r53 = (AbstractC1271a) r52;
        if (this.isTopLevel != r53.isTopLevel) goto L24;
        if (this.arity != r53.arity) goto L24;
        if (this.flags != r53.flags) goto L24;
        if (l.c(this.receiver, r53.receiver) == false) goto L24;
        if (l.c(this.owner, r53.owner) == false) goto L24;
        if (this.name.equals(r53.name) == false) goto L24;
        if (this.signature.equals(r53.signature) == false) goto L24;
        return true;
    L24:
        return false;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    public I5.d getOwner() {
        Class r02 = this.owner;
        if (r02 != null) goto L6;
        return null;
    L6:
        if (this.isTopLevel == false) goto L9;
        y.f12982a.getClass();
        return new p(r02);
    L9:
        return y.a(r02);
    }

    public int hashCode() {
        Object r02 = this.receiver;
        int r12 = 0;
        if (r02 == null) goto L5;
        int r03 = r02.hashCode();
    L6:
        int r04 = r03 * 31;
        Class r32 = this.owner;
        if (r32 == null) goto L9;
        r12 = r32.hashCode();
    L9:
        int r05 = AbstractC0028w.m(AbstractC0028w.m((r04 + r12) * 31, 31, this.name), 31, this.signature);
        if (this.isTopLevel == false) goto L12;
        int r13 = 1231;
    L14:
        return ((((r05 + r13) * 31) + this.arity) * 31) + this.flags;
    L12:
        r13 = 1237;
        goto L14
    L5:
        r03 = 0;
        goto L6
    }

    public String toString() {
        y.f12982a.getClass();
        return z.a(this);
    }
}
