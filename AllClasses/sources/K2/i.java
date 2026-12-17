package K2;

import dalvik.system.PathClassLoader;

/* loaded from: classes.dex */
public final class i extends PathClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String r22, boolean r32) {
        if (r22.startsWith("java.") == true) goto L9;
        if (r22.startsWith("android.") == true) goto L9;
        return findClass(r22);
    L9:
        return super.loadClass(r22, r32);
    }
}
