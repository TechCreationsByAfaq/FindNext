package m3;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import y3.C1969h;

/* renamed from: m3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1368c implements Iterable {
    public abstract boolean a(Object r12);

    public abstract Object c(C1969h r12);

    public abstract Comparator d();

    public abstract Object e();

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof AbstractC1368c) == true) goto L8;
        return false;
    L8:
        AbstractC1368c r62 = (AbstractC1368c) r6;
        if (d().equals(r62.d()) == true) goto L12;
        return false;
    L12:
        if (size() == r62.size()) goto L14;
        return false;
    L14:
        Iterator r12 = iterator();
        Iterator r63 = r62.iterator();
    L16:
        if (r12.hasNext() == false) goto L20;
        if (((Map.Entry) r12.next()).equals(r63.next()) == true) goto L16;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = d().hashCode();
        Iterator r12 = iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        r02 = (r02 * 31) + ((Map.Entry) r12.next()).hashCode();
        goto L4
    L6:
        return r02;
    }

    public abstract Object i();

    public abstract boolean isEmpty();

    public abstract AbstractC1368c k(Object r12, Object r22);

    public abstract Iterator l(Object r12);

    public abstract AbstractC1368c m(Object r12);

    public abstract int size();

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(getClass().getSimpleName());
        r02.append("{");
        Iterator r12 = iterator();
        boolean r22 = true;
    L4:
        if (r12.hasNext() == false) goto L10;
        Map.Entry r32 = (Map.Entry) r12.next();
        if (r22 == false) goto L8;
        r22 = false;
    L9:
        r02.append("(");
        r02.append(r32.getKey());
        r02.append("=>");
        r02.append(r32.getValue());
        r02.append(")");
        goto L4
    L8:
        r02.append(", ");
        goto L9
    L10:
        r02.append("};");
        return r02.toString();
    }
}
