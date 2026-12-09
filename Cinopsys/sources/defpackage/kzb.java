package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kzb implements z2c {
    public final v58 a;

    public kzb(v58 v58Var) {
        this.a = v58Var;
    }

    public final v58 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof kzb) && this.a == ((kzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeListSubTabFromPager(subTab=" + this.a + ")";
    }
}
