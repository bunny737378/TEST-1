package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ztf {
    public final sj7 a;
    public final sj7 b;

    public ztf(sj7 sj7Var, sj7 sj7Var2) {
        this.a = sj7Var;
        this.b = sj7Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ztf)) {
            return false;
        }
        ztf ztfVar = (ztf) obj;
        return this.a == ztfVar.a && this.b == ztfVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SizeSelector(width=" + this.a + ", height=" + this.b + ')';
    }
}
