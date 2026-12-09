package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j5h {
    public final long a;
    public final long b;

    public j5h(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5h)) {
            return false;
        }
        j5h j5hVar = (j5h) obj;
        return ili.a(this.a, j5hVar.a) && ili.a(this.b, j5hVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return bjb.q("SelectionColors(selectionHandleColor=", wl2.i(this.a), ", selectionBackgroundColor=", wl2.i(this.b), ")");
    }
}
