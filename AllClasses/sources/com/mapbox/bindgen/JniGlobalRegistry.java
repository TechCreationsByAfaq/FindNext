package com.mapbox.bindgen;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes.dex */
class JniGlobalRegistry {
    private static final int SHARD_BITS = 8;
    private static final int SHARD_COUNT = 256;
    private static final long SHARD_MASK = 255;
    private static final HashMap<Long, ObjectReferences>[] storageShards = null;

    static {
        HashMap<Long, ObjectReferences>[] r12 = new HashMap[SHARD_COUNT];
        int r22 = 0;
    L3:
        if (r22 >= SHARD_COUNT) goto L5;
        r12[r22] = new HashMap();
        r22 = r22 + 1;
        goto L3
    L5:
        storageShards = r12;
    }

    public JniGlobalRegistry() {
    }

    public static native void activate();

    public static native void deactivate();

    public static void delete(long r22, int r42) {
        HashMap<Long, ObjectReferences> r02 = storageShardFor(r22);
        monitor-enter(r02);
        ObjectReferences r12 = r02.get(Long.valueOf(r22));     // Catch: Throwable -> L8
        if (r12 != null) goto L10;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L10:
        r12.delete(r42);     // Catch: Throwable -> L8
        if (r12.getReferenceCount() != 0) goto L13;
        r02.remove(Long.valueOf(r22));     // Catch: Throwable -> L8
    L13:
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static Object get(long r12, int r32) {
        HashMap<Long, ObjectReferences> r02 = storageShardFor(r12);
        monitor-enter(r02);
        ObjectReferences r13 = r02.get(Long.valueOf(r12));     // Catch: Throwable -> L9
        if (r13 != null) goto L11;
        monitor-exit(r02);     // Catch: Throwable -> L9
        return null;
    L11:
        Object r14 = r13.get(r32);     // Catch: Throwable -> L9
        if ((r14 instanceof WeakReference) == false) goto L16;
        Object r15 = ((WeakReference) r14).get();     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r15;
    L16:
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r14;
    L9:
        th = move-exception;
        throw th;
    }

    public static int[] getShardUtilization() {
        int[] r12 = new int[SHARD_COUNT];
        int r22 = 0;
    L3:
        if (r22 >= SHARD_COUNT) goto L5;
        r12[r22] = storageShards[r22].size();
        r22 = r22 + 1;
        goto L3
    L5:
        return r12;
    }

    private static int newReference(long r22, Object r42) {
        HashMap<Long, ObjectReferences> r02 = storageShardFor(r22);
        monitor-enter(r02);
        ObjectReferences r12 = r02.get(Long.valueOf(r22));     // Catch: Throwable -> L10
        if (r12 != null) goto L12;
        ObjectReferences r13 = new ObjectReferences(r42);     // Catch: Throwable -> L10
        r02.put(Long.valueOf(r22), r13);     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        return 0;
    L12:
        int r23 = r12.addAdditional(r42);     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        return r23;
    L10:
        th = move-exception;
        throw th;
    }

    public static int newStrongReference(long r02, Object r22) {
        if (r22 != null) goto L6;
        return -1;
    L6:
        return newReference(r02, r22);
    }

    public static int newWeakReference(long r12, Object r32) {
        if (r32 != null) goto L6;
        return -1;
    L6:
        return newReference(r12, new WeakReference(r32));
    }

    private static HashMap<Long, ObjectReferences> storageShardFor(long r22) {
        int r23 = (int) ((r22 >> 8) & SHARD_MASK);
        return storageShards[r23];
    }
}
