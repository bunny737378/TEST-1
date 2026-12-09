package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m99 {
    public final la9 a;
    public final z99 b;

    public m99(la9 la9Var, z99 z99Var) {
        this.a = la9Var;
        this.b = z99Var;
    }

    public final z99 a() {
        return this.b;
    }

    public final la9 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m99)) {
            return false;
        }
        m99 m99Var = (m99) obj;
        return this.a.equals(m99Var.a) && this.b.equals(m99Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MdblistWriteBody(request=" + this.a + ", expectation=" + this.b + ")";
    }
}
