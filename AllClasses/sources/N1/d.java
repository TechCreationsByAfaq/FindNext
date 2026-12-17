package n1;

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class d {
    public static <T> T a(Bundle r02, String r12, Class<T> r22) {
        return (T) r02.getParcelable(r12, r22);
    }

    public static <T> T[] b(Bundle r02, String r12, Class<T> r22) {
        return (T[]) r02.getParcelableArray(r12, r22);
    }

    public static <T> ArrayList<T> c(Bundle r02, String r12, Class<? extends T> r22) {
        return r02.getParcelableArrayList(r12, r22);
    }

    public static <T extends Serializable> T d(Bundle r02, String r12, Class<T> r22) {
        return (T) r02.getSerializable(r12, r22);
    }

    public static <T> SparseArray<T> e(Bundle r02, String r12, Class<? extends T> r22) {
        return r02.getSparseParcelableArray(r12, r22);
    }
}
