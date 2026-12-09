package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wqh implements Comparable {
    public static final wqh q = new wqh();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((wqh) obj).getClass();
        return 0;
    }

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof wqh);
    }

    public final int hashCode() {
        return 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraceId{traceId=");
        char[] cArr = new char[32];
        ug1.b(cArr, 0);
        ug1.b(cArr, 16);
        return tb2.q(sb, new String(cArr), "}");
    }
}
