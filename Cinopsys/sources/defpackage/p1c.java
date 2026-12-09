package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p1c implements z2c {
    public final th9 a;

    public p1c(th9 th9Var) {
        th9Var.getClass();
        this.a = th9Var;
    }

    public final th9 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p1c) && this.a == ((p1c) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SelectMyServicesProviders(mediaTab=" + this.a + ")";
    }
}
