package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p2c implements z2c {
    public final th9 a;

    public p2c(th9 th9Var) {
        this.a = th9Var;
    }

    public final th9 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof p2c) && this.a == ((p2c) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ToggleSortDirection(mediaTab=" + this.a + ")";
    }
}
