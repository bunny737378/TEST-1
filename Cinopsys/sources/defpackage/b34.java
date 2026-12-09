package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b34 implements m34 {
    public final int a;

    public b34(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b34) && this.a == ((b34) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ExpandDirector(personId=", ")");
    }
}
