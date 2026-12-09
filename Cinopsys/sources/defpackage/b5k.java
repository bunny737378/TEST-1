package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b5k implements e5k {
    public final int a;

    public b5k(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b5k) && this.a == ((b5k) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "Done(rows=", ")");
    }
}
