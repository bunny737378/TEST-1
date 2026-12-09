package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z24 implements m34 {
    public final int a;

    public z24(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z24) && this.a == ((z24) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ExpandActor(personId=", ")");
    }
}
