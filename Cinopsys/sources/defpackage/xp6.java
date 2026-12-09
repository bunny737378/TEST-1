package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xp6 {
    public final aki a;
    public final Object b;

    public xp6(aki akiVar, Object obj) {
        akiVar.getClass();
        obj.getClass();
        this.a = akiVar;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp6)) {
            return false;
        }
        xp6 xp6Var = (xp6) obj;
        return e77.i(this.a, xp6Var.a) && e77.i(this.b, xp6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "HttpResponseContainer(expectedType=" + this.a + ", response=" + this.b + ')';
    }
}
