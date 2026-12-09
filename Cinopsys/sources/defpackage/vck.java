package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class vck {
    public static /* synthetic */ int a(Object obj) {
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Double) {
            return 4;
        }
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(obj.getClass())));
    }

    public static /* synthetic */ void b(List list) {
        if (list == null) {
            return;
        }
        w46.o();
    }

    public static /* synthetic */ void c(sok sokVar) {
        if (sokVar == null) {
            return;
        }
        w46.o();
    }

    public static /* synthetic */ void d(l1l l1lVar) {
        if (l1lVar == null) {
            return;
        }
        w46.o();
    }

    public static /* synthetic */ boolean e(Object obj, gyg gygVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wck.b;
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, gygVar, null)) {
            if (atomicReferenceFieldUpdater.get(obj) != gygVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean f(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean g(AtomicReferenceArray atomicReferenceArray, int i, hdl hdlVar) {
        while (!atomicReferenceArray.compareAndSet(i, null, hdlVar)) {
            if (atomicReferenceArray.get(i) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean h(AtomicReferenceArray atomicReferenceArray, fdl fdlVar) {
        while (!atomicReferenceArray.compareAndSet(2, null, fdlVar)) {
            if (atomicReferenceArray.get(2) != null) {
                return false;
            }
        }
        return true;
    }
}
