package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class id0 {
    public final wv0 a;
    public final String b;
    public final String c;

    public id0(wv0 wv0Var, String str, String str2) {
        wv0Var.getClass();
        this.a = wv0Var;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id0)) {
            return false;
        }
        id0 id0Var = (id0) obj;
        return this.a == id0Var.a && e77.i(this.b, id0Var.b) && e77.i(this.c, id0Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApplyRow(backend=");
        sb.append(this.a);
        sb.append(", now=");
        sb.append(this.b);
        sb.append(", after=");
        return tb2.q(sb, this.c, ")");
    }
}
