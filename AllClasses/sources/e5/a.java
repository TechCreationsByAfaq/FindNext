package E5;

import I5.j;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class a implements c {
    private Object value;

    public a(Object r12) {
        this.value = r12;
    }

    public abstract void afterChange(j r12, Object r22, Object r32);

    public boolean beforeChange(j r12, Object r22, Object r32) {
        l.g(r12, "property");
        return true;
    }

    @Override // E5.b
    public Object getValue(Object r12, j r22) {
        l.g(r22, "property");
        return this.value;
    }

    @Override // E5.c
    public void setValue(Object r22, j r32, Object r42) {
        l.g(r32, "property");
        Object r23 = this.value;
        if (beforeChange(r32, r23, r42) == true) goto L5;
        return;
    L5:
        this.value = r42;
        afterChange(r32, r23, r42);
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
