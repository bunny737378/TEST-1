package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mba implements nba {
    public final int a;

    public mba(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mba) && this.a == ((mba) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "Top(levels=", ")");
    }
}
