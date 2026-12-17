package Z1;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import r.C1596e;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final C1596e f7602a;

    /* renamed from: b, reason: collision with root package name */
    public final C1596e f7603b;

    /* renamed from: c, reason: collision with root package name */
    public final C1596e f7604c;

    public a(C1596e r12, C1596e r22, C1596e r32) {
        this.f7602a = r12;
        this.f7603b = r22;
        this.f7604c = r32;
    }

    public abstract b a();

    public final Class b(Class r52) {
        String r02 = r52.getName();
        C1596e r12 = this.f7604c;
        Class r03 = (Class) r12.get(r02);
        if (r03 != null) goto L6;
        Class<?> r04 = Class.forName(r52.getPackage().getName() + "." + r52.getSimpleName() + "Parcelizer", false, r52.getClassLoader());
        r12.put(r52.getName(), r04);
        return r04;
    L6:
        return r03;
    }

    public final Method c(String r7) {
        C1596e r12 = this.f7602a;
        Method r22 = (Method) r12.get(r7);
        if (r22 != null) goto L6;
        System.currentTimeMillis();
        Method r23 = Class.forName(r7, true, a.class.getClassLoader()).getDeclaredMethod("read", new Class[]{a.class});
        r12.put(r7, r23);
        return r23;
    L6:
        return r22;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class r6) {
        String r02 = r6.getName();
        C1596e r12 = this.f7603b;
        Method r03 = (Method) r12.get(r02);
        if (r03 != null) goto L6;
        Class r04 = b(r6);
        System.currentTimeMillis();
        Method r05 = r04.getDeclaredMethod("write", new Class[]{r6, a.class});
        r12.put(r6.getName(), r05);
        return r05;
    L6:
        return r03;
    }

    public abstract boolean e(int r12);

    public final Parcelable f(Parcelable r12, int r22) {
        if (e(r22) == true) goto L5;
        return r12;
    L5:
        ClassLoader r23 = b.class.getClassLoader();
        return ((b) this).f7606e.readParcelable(r23);
    }

    public final c g() {
        String r02 = ((b) this).f7606e.readString();
        if (r02 != null) goto L5;
        return null;
    L5:
        b r22 = a();
        return (c) c(r02).invoke(null, new Object[]{r22});
    L8:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
    L14:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e);
    L10:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e);
    L12:
        e = move-exception;
        if ((e.getCause() instanceof RuntimeException) == false) goto L25;
        throw ((RuntimeException) e.getCause());
    L25:
        throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e);
    }

    public abstract void h(int r12);

    public final void i(c r6) {
        if (r6 != null) goto L36;
        ((b) this).f7606e.writeString(null);
        return;
    L36:
        ((b) this).f7606e.writeString(b(r6.getClass()).getName());
        b r12 = a();
        d(r6.getClass()).invoke(null, new Object[]{r6, r12});     // Catch: ClassNotFoundException -> L13 NoSuchMethodException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        int r62 = r12.f7609i;
        if (r62 < 0) goto L40;
        int r63 = r12.f7605d.get(r62);
        Parcel r02 = r12.f7606e;
        int r13 = r02.dataPosition();
        r02.setDataPosition(r63);
        r02.writeInt(r13 - r63);
        r02.setDataPosition(r13);
        return;
    L40:
        return;
    L13:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
    L19:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e);
    L15:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e);
    L17:
        e = move-exception;
        if ((e.getCause() instanceof RuntimeException) == false) goto L30;
        throw ((RuntimeException) e.getCause());
    L30:
        throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e);
    L33:
        e = move-exception;
        throw new RuntimeException(r6.getClass().getSimpleName().concat(" does not have a Parcelizer"), e);
    }
}
