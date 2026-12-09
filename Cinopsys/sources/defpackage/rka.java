package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class rka {
    public static final Object[] a = new Object[0];
    public static final p3a b = new p3a(0);

    public static final void a(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            p7b.p0("Index " + i + " is out of bounds. The list has " + size + " elements.");
            throw null;
        }
    }

    public static final void b(int i, int i2, List list) {
        int size = list.size();
        if (i > i2) {
            p7b.n0("Indices are out of order. fromIndex (" + i + ") is greater than toIndex (" + i2 + ").");
            throw null;
        }
        if (i < 0) {
            p7b.p0("fromIndex (" + i + ") is less than 0.");
            throw null;
        }
        if (i2 <= size) {
            return;
        }
        p7b.p0("toIndex (" + i2 + ") is more than than the list size (" + size + ")");
        throw null;
    }
}
