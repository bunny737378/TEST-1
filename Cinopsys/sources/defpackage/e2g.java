package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class e2g implements Comparable {
    public static final e2g q = new e2g();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((e2g) obj).getClass();
        return 0;
    }

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof e2g);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanId{spanId=");
        char[] cArr = new char[16];
        ug1.b(cArr, 0);
        sb.append(new String(cArr));
        sb.append("}");
        return sb.toString();
    }
}
