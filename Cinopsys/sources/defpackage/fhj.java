package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fhj implements ihj {
    public final int a;

    public fhj(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fhj) && this.a == ((fhj) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "Applied(skipped=", ")");
    }
}
