package com.mapbox.bindgen;

import O3.a;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Cleaner {
    private CleanerImpl impl;

    public static class CleanerImpl implements Runnable {
        private ReferenceQueue<Object> referenceQueue;
        private Set<Finalizer> references;

        public CleanerImpl() {
            this.referenceQueue = new ReferenceQueue();
            this.references = Collections.newSetFromMap(new ConcurrentHashMap());
        }

        public void register(Object r32, Runnable r42) {
            Finalizer r02 = new Finalizer(r32, this.referenceQueue, r42);
            this.references.add(r02);
        }

        @Override // java.lang.Runnable
        public void run() {
        L3:
            if (this.references.isEmpty() == true) goto L8;
            Reference<? extends Object> r02 = this.referenceQueue.remove(60000);     // Catch: InterruptedException -> L9
            if (r02 == null) goto L3;
            Finalizer r03 = (Finalizer) r02;     // Catch: InterruptedException -> L9
            r03.finalizeResources();     // Catch: InterruptedException -> L9
            r03.clear();     // Catch: InterruptedException -> L9
            this.references.remove(r03);     // Catch: InterruptedException -> L9
            goto L3
        }

        public void start() {
            Thread r02 = new Thread(this);
            r02.setDaemon(true);
            r02.setPriority(8);
            r02.start();
        }
    }

    public static class Finalizer extends PhantomReference<Object> {
        Runnable cleanable;

        public Finalizer(Object r12, ReferenceQueue<? super Object> r22, Runnable r32) {
            super(r12, r22);
            this.cleanable = r32;
        }

        public void finalizeResources() {
            this.cleanable.run();
        }
    }

    private Cleaner() {
        this.impl = new CleanerImpl();
    }

    public static /* synthetic */ void a() {
        lambda$create$0();
    }

    public static Cleaner create() {
        Cleaner r02 = new Cleaner();
        r02.impl.register(r02, new a(1));
        r02.impl.start();
        return r02;
    }

    private static /* synthetic */ void lambda$create$0() {
    }

    public void register(Object r22, Runnable r32) {
        Objects.requireNonNull(r22, "obj");
        Objects.requireNonNull(r32, "action");
        this.impl.register(r22, r32);
    }
}
