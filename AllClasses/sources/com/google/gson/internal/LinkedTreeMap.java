package com.google.gson.internal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = null;
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.EntrySet entrySet;
    final Node<K, V> header;
    private LinkedTreeMap<K, V>.KeySet keySet;
    int modCount;
    Node<K, V> root;
    int size;

    public class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ LinkedTreeMap this$0;

        public EntrySet(LinkedTreeMap r12) {
            this.this$0 = r12;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r22) {
            if ((r22 instanceof Map.Entry) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.this$0.findByEntry((Map.Entry) r22) == null) goto L7;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r32) {
            if ((r32 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Node<K, V> r33 = this.this$0.findByEntry((Map.Entry) r32);
            if (r33 != null) goto L8;
            return false;
        L8:
            this.this$0.removeInternal(r33, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size;
        }
    }

    public final class KeySet extends AbstractSet<K> {
        final /* synthetic */ LinkedTreeMap this$0;

        public KeySet(LinkedTreeMap r12) {
            this.this$0 = r12;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r22) {
            return this.this$0.containsKey(r22);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r22) {
            if (this.this$0.removeInternalByKey(r22) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size;
        }
    }

    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        int expectedModCount;
        Node<K, V> lastReturned;
        Node<K, V> next;
        final /* synthetic */ LinkedTreeMap this$0;

        public LinkedTreeMapIterator(LinkedTreeMap r22) {
            this.this$0 = r22;
            this.next = r22.header.next;
            this.lastReturned = null;
            this.expectedModCount = r22.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.next == this.this$0.header) goto L5;
            return true;
        L5:
            return false;
        }

        public final Node<K, V> nextNode() {
            Node<K, V> r02 = this.next;
            LinkedTreeMap r12 = this.this$0;
            if (r02 == r12.header) goto L11;
            if (r12.modCount != this.expectedModCount) goto L9;
            this.next = r02.next;
            this.lastReturned = r02;
            return r02;
        L9:
            throw new ConcurrentModificationException();
        L11:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node<K, V> r02 = this.lastReturned;
            if (r02 == null) goto L7;
            this.this$0.removeInternal(r02, true);
            this.lastReturned = null;
            this.expectedModCount = this.this$0.modCount;
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    public static final class Node<K, V> implements Map.Entry<K, V> {
        final boolean allowNullValue;
        int height;
        final K key;
        Node<K, V> left;
        Node<K, V> next;
        Node<K, V> parent;
        Node<K, V> prev;
        Node<K, V> right;
        V value;

        public Node(boolean r22) {
            this.key = null;
            this.allowNullValue = r22;
            this.prev = this;
            this.next = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r42) {
            if ((r42 instanceof Map.Entry) == false) goto L20;
            Map.Entry r43 = (Map.Entry) r42;
            K r02 = this.key;
            if (r02 != null) goto L10;
            if (r43.getKey() != null) goto L21;
        L11:
            V r03 = this.value;
            if (r03 != null) goto L17;
            if (r43.getValue() != null) goto L23;
        L18:
            return true;
        L23:
            return false;
        L17:
            if (r03.equals(r43.getValue()) == true) goto L18;
            return false;
        L21:
            return false;
        L10:
            if (r02.equals(r43.getKey()) == true) goto L11;
            return false;
        L20:
            return false;
        }

        public Node<K, V> first() {
            Node<K, V> r02 = this.left;
            Node<K, V> r12 = this;
        L3:
            if (r02 == null) goto L5;
            r12 = r02;
            r02 = r02.left;
            goto L3
        L5:
            return r12;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K r02 = this.key;
            int r12 = 0;
            if (r02 != null) goto L5;
            int r03 = 0;
        L6:
            V r22 = this.value;
            if (r22 == null) goto L11;
            r12 = r22.hashCode();
        L11:
            return r03 ^ r12;
        L5:
            r03 = r02.hashCode();
            goto L6
        }

        public Node<K, V> last() {
            Node<K, V> r02 = this.right;
            Node<K, V> r12 = this;
        L3:
            if (r02 == null) goto L5;
            r12 = r02;
            r02 = r02.right;
            goto L3
        L5:
            return r12;
        }

        @Override // java.util.Map.Entry
        public V setValue(V r22) {
            if (r22 == null) goto L4;
        L8:
            V r02 = this.value;
            this.value = r22;
            return r02;
        L4:
            if (this.allowNullValue == true) goto L8;
            throw new NullPointerException("value == null");
        }

        public String toString() {
            return this.key + "=" + this.value;
        }

        public Node(boolean r12, Node<K, V> r22, K r32, Node<K, V> r42, Node<K, V> r52) {
            this.parent = r22;
            this.key = r32;
            this.allowNullValue = r12;
            this.height = 1;
            this.next = r42;
            this.prev = r52;
            r52.next = this;
            r42.prev = this;
        }
    }

    static {
        NATURAL_ORDER = new AnonymousClass1();
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }

    private static boolean equal(Object r02, Object r12) {
        return Objects.equals(r02, r12);
    }

    private void readObject(ObjectInputStream r22) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(Node<K, V> r8, boolean r9) {
    L2:
        if (r8 == null) goto L52;
        Node<K, V> r02 = r8.left;
        Node<K, V> r12 = r8.right;
        int r22 = 0;
        if (r02 == null) goto L6;
        int r32 = r02.height;
    L7:
        if (r12 == null) goto L9;
        int r42 = r12.height;
    L10:
        int r52 = r32 - r42;
        if (r52 != (-2)) goto L28;
        Node<K, V> r03 = r12.left;
        Node<K, V> r33 = r12.right;
        if (r33 == null) goto L15;
        int r34 = r33.height;
    L16:
        if (r03 == null) goto L18;
        r22 = r03.height;
    L18:
        int r23 = r22 - r34;
        if (r23 == (-1)) goto L24;
        if (r23 != 0) goto L23;
        if (r9 == false) goto L24;
    L23:
        rotateRight(r12);
        rotateLeft(r8);
    L25:
        if (r9 == false) goto L51;
        return;
    L51:
        r8 = r8.parent;
    L24:
        rotateLeft(r8);
        goto L25
    L15:
        r34 = 0;
        goto L16
    L28:
        if (r52 != 2) goto L44;
        Node<K, V> r13 = r02.left;
        Node<K, V> r35 = r02.right;
        if (r35 == null) goto L32;
        int r36 = r35.height;
    L33:
        if (r13 == null) goto L35;
        r22 = r13.height;
    L35:
        int r24 = r22 - r36;
        if (r24 == 1) goto L41;
        if (r24 != 0) goto L40;
        if (r9 == false) goto L41;
    L40:
        rotateLeft(r02);
        rotateRight(r8);
    L42:
        if (r9 == false) goto L51;
        return;
    L41:
        rotateRight(r8);
        goto L42
    L32:
        r36 = 0;
        goto L33
    L44:
        if (r52 != 0) goto L48;
        r8.height = r32 + 1;
        if (r9 == false) goto L51;
        return;
    L48:
        r8.height = Math.max(r32, r42) + 1;
        if (r9 == true) goto L51;
        return;
    L9:
        r42 = 0;
        goto L10
    L6:
        r32 = 0;
        goto L7
    }

    private void replaceInParent(Node<K, V> r32, Node<K, V> r42) {
        Node<K, V> r02 = r32.parent;
        r32.parent = null;
        if (r42 == null) goto L5;
        r42.parent = r02;
    L5:
        if (r02 != null) goto L7;
        this.root = r42;
        return;
    L7:
        if (r02.left != r32) goto L9;
        r02.left = r42;
        return;
    L9:
        r02.right = r42;
    }

    private void rotateLeft(Node<K, V> r6) {
        Node<K, V> r02 = r6.left;
        Node<K, V> r12 = r6.right;
        Node<K, V> r22 = r12.left;
        Node<K, V> r32 = r12.right;
        r6.right = r22;
        if (r22 == null) goto L5;
        r22.parent = r6;
    L5:
        replaceInParent(r6, r12);
        r12.left = r6;
        r6.parent = r12;
        int r42 = 0;
        if (r02 == null) goto L8;
        int r03 = r02.height;
    L9:
        if (r22 == null) goto L11;
        int r23 = r22.height;
    L12:
        int r04 = Math.max(r03, r23) + 1;
        r6.height = r04;
        if (r32 == null) goto L15;
        r42 = r32.height;
    L15:
        r12.height = Math.max(r04, r42) + 1;
        return;
    L11:
        r23 = 0;
        goto L12
    L8:
        r03 = 0;
        goto L9
    }

    private void rotateRight(Node<K, V> r6) {
        Node<K, V> r02 = r6.left;
        Node<K, V> r12 = r6.right;
        Node<K, V> r22 = r02.left;
        Node<K, V> r32 = r02.right;
        r6.left = r32;
        if (r32 == null) goto L5;
        r32.parent = r6;
    L5:
        replaceInParent(r6, r02);
        r02.right = r6;
        r6.parent = r02;
        int r42 = 0;
        if (r12 == null) goto L8;
        int r13 = r12.height;
    L9:
        if (r32 == null) goto L11;
        int r33 = r32.height;
    L12:
        int r14 = Math.max(r13, r33) + 1;
        r6.height = r14;
        if (r22 == null) goto L15;
        r42 = r22.height;
    L15:
        r02.height = Math.max(r14, r42) + 1;
        return;
    L11:
        r33 = 0;
        goto L12
    L8:
        r13 = 0;
        goto L9
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        Node<K, V> r02 = this.header;
        r02.prev = r02;
        r02.next = r02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r12) {
        if (findByObject(r12) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.EntrySet r02 = this.entrySet;
        if (r02 != null) goto L6;
        LinkedTreeMap<K, V>.EntrySet r03 = new EntrySet(this);
        this.entrySet = r03;
        return r03;
    L6:
        return r02;
    }

    public Node<K, V> find(K r12, boolean r13) {
        Comparator<? super K> r02 = this.comparator;
        Node<K, V> r14 = this.root;
        if (r14 != null) goto L5;
        int r42 = 0;
    L20:
        if (r13 == true) goto L22;
        return null;
    L22:
        Node<K, V> r9 = this.header;
        if (r14 == null) goto L25;
        Node<K, V> r03 = new Node(this.allowNullValues, r14, r12, r9, r9.prev);
        if (r42 >= 0) goto L35;
        r14.left = r03;
    L36:
        rebalance(r14, true);
    L37:
        this.size++;
        this.modCount++;
        return r03;
    L35:
        r14.right = r03;
        goto L36
    L25:
        if (r02 == NATURAL_ORDER) goto L27;
    L31:
        r03 = new Node(this.allowNullValues, r14, r12, r9, r9.prev);
        this.root = r03;
        goto L37
    L27:
        if ((r12 instanceof Comparable) == true) goto L31;
        throw new ClassCastException(r12.getClass().getName().concat(" is not Comparable"));
    L5:
        if (r02 != NATURAL_ORDER) goto L7;
        Comparable r32 = (Comparable) r12;
    L8:
        if (r32 == null) goto L10;
        r42 = r32.compareTo(r14.key);
    L11:
        if (r42 == 0) goto L12;
        if (r42 >= 0) goto L15;
        Node<K, V> r52 = r14.left;
    L16:
        if (r52 == null) goto L20;
        r14 = r52;
        goto L8
    L15:
        r52 = r14.right;
        goto L16
    L12:
        return r14;
    L10:
        r42 = r02.compare(r12, r14.key);
        goto L11
    L7:
        r32 = null;
        goto L8
    }

    public Node<K, V> findByEntry(Map.Entry<?, ?> r32) {
        Node<K, V> r02 = findByObject(r32.getKey());
        if (r02 != null) goto L5;
    L7:
        return null;
    L5:
        if (equal(r02.value, r32.getValue()) == false) goto L7;
        return r02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Node<K, V> findByObject(Object r32) {
        if (r32 != 0) goto L8;
        return null;
    L8:
        return find(r32, false);
    L11:
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object r12) {
        Node<K, V> r13 = findByObject(r12);
        if (r13 != null) goto L7;
        return null;
    L7:
        return r13.value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.KeySet r02 = this.keySet;
        if (r02 != null) goto L6;
        LinkedTreeMap<K, V>.KeySet r03 = new KeySet(this);
        this.keySet = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K r22, V r32) {
        if (r22 == null) goto L12;
        if (r32 == null) goto L5;
    L9:
        Node<K, V> r23 = find(r22, true);
        V r02 = r23.value;
        r23.value = r32;
        return r02;
    L5:
        if (this.allowNullValues == true) goto L9;
        throw new NullPointerException("value == null");
    L12:
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object r12) {
        Node<K, V> r13 = removeInternalByKey(r12);
        if (r13 != null) goto L7;
        return null;
    L7:
        return r13.value;
    }

    public void removeInternal(Node<K, V> r6, boolean r7) {
        if (r7 == false) goto L4;
        Node<K, V> r72 = r6.prev;
        r72.next = r6.next;
        r6.next.prev = r72;
    L4:
        Node<K, V> r73 = r6.left;
        Node<K, V> r02 = r6.right;
        Node<K, V> r12 = r6.parent;
        int r22 = 0;
        if (r73 == null) goto L20;
        if (r02 == null) goto L20;
        if (r73.height <= r02.height) goto L10;
        Node<K, V> r74 = r73.last();
    L11:
        removeInternal(r74, false);
        Node<K, V> r03 = r6.left;
        if (r03 == null) goto L14;
        int r13 = r03.height;
        r74.left = r03;
        r03.parent = r74;
        r6.left = null;
    L15:
        Node<K, V> r04 = r6.right;
        if (r04 == null) goto L18;
        r22 = r04.height;
        r74.right = r04;
        r04.parent = r74;
        r6.right = null;
    L18:
        r74.height = Math.max(r13, r22) + 1;
        replaceInParent(r6, r74);
        return;
    L14:
        r13 = 0;
        goto L15
    L10:
        r74 = r02.first();
    L20:
        if (r73 == null) goto L22;
        replaceInParent(r6, r73);
        r6.left = null;
    L25:
        rebalance(r12, false);
        this.size--;
        this.modCount++;
        return;
    L22:
        if (r02 == null) goto L24;
        replaceInParent(r6, r02);
        r6.right = null;
        goto L25
    L24:
        replaceInParent(r6, null);
        goto L25
    }

    public Node<K, V> removeInternalByKey(Object r22) {
        Node<K, V> r23 = findByObject(r22);
        if (r23 == null) goto L5;
        removeInternal(r23, true);
    L5:
        return r23;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean r22) {
        this(NATURAL_ORDER, r22);
    }

    public LinkedTreeMap(Comparator<? super K> r22, boolean r32) {
        this.size = 0;
        this.modCount = 0;
        if (r22 != null) goto L6;
        r22 = NATURAL_ORDER;
    L6:
        this.comparator = r22;
        this.allowNullValues = r32;
        this.header = new Node(r32);
    }
}
