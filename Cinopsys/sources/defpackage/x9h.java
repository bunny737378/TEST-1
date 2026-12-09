package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x9h implements y9h {
    public final int a;

    public x9h(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x9h) && this.a == ((x9h) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "Yearly(year=", ")");
    }
}
