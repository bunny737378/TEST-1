package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nl {
    public final int a;

    public nl(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nl) && this.a == ((nl) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "AiredHoursAgo(hours=", ")");
    }
}
