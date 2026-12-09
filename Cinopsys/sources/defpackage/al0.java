package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class al0 {
    public final String a;
    public final aki b;

    public al0(String str, aki akiVar) {
        this.a = str;
        this.b = akiVar;
        if (xcg.X0(str)) {
            ds.i("Name can't be blank");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof al0)) {
            return false;
        }
        al0 al0Var = (al0) obj;
        return this.a.equals(al0Var.a) && this.b.equals(al0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AttributeKey: ".concat(this.a);
    }
}
