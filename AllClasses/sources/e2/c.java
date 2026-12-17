package E2;

import com.google.android.gms.common.internal.I;
import java.util.Iterator;
import y2.InterfaceC1961b;

/* loaded from: classes.dex */
public abstract class c extends b implements InterfaceC1961b {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (this != r6) goto L9;
        return true;
    L9:
        if (getClass().isInstance(r6) == true) goto L11;
        return false;
    L11:
        b r62 = (b) r6;
        Iterator<a> r22 = getFieldMappings().values().iterator();
    L13:
        if (r22.hasNext() == false) goto L24;
        a r32 = r22.next();
        if (isFieldSet(r32) == true) goto L17;
        if (r62.isFieldSet(r32) == false) goto L13;
        return false;
    L17:
        if (r62.isFieldSet(r32) == false) goto L20;
        if (I.j(getFieldValue(r32), r62.getFieldValue(r32)) == true) goto L13;
    L20:
        return false;
    L24:
        return true;
    }

    @Override // E2.b
    public Object getValueObject(String r12) {
        return null;
    }

    public int hashCode() {
        Iterator<a> r02 = getFieldMappings().values().iterator();
        int r12 = 0;
    L4:
        if (r02.hasNext() == false) goto L8;
        a r22 = r02.next();
        if (isFieldSet(r22) == false) goto L4;
        Object r23 = getFieldValue(r22);
        I.g(r23);
        r12 = (r12 * 31) + r23.hashCode();
        goto L4
    L8:
        return r12;
    }

    @Override // E2.b
    public boolean isPrimitiveFieldSet(String r12) {
        return false;
    }
}
