package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class l5a extends csa implements Serializable {
    public static final l5a q = new l5a();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
