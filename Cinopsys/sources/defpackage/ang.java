package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ang extends bng {
    public final pl3 a;

    public ang(pl3 pl3Var) {
        this.a = pl3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ang) && this.a.equals(((ang) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(customerInfo=" + this.a + ')';
    }
}
