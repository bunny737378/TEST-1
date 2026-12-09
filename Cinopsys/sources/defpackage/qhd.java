package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qhd {
    public final vj7 a;
    public final boolean b;
    public final boolean c;

    public qhd(vj7 vj7Var, boolean z, boolean z2) {
        this.a = vj7Var;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qhd)) {
            return false;
        }
        qhd qhdVar = (qhd) obj;
        return this.a == qhdVar.a && this.b == qhdVar.b && this.c == qhdVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RowColumnChildSelector(type=");
        sb.append(this.a);
        sb.append(", expandWidth=");
        sb.append(this.b);
        sb.append(", expandHeight=");
        return bvc.l(sb, this.c, ')');
    }
}
