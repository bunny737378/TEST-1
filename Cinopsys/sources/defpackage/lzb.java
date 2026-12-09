package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lzb implements z2c {
    public final z78 a;

    public lzb(z78 z78Var) {
        this.a = z78Var;
    }

    public final z78 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof lzb) && this.a == ((lzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeListsSortOption(option=" + this.a + ")";
    }
}
