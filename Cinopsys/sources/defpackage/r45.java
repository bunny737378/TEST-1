package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r45 implements t45 {
    public final w35 a;

    public r45(w35 w35Var) {
        w35Var.getClass();
        this.a = w35Var;
    }

    public final w35 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r45) && e77.i(this.a, ((r45) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Other(item=" + this.a + ")";
    }
}
