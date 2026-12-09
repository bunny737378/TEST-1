package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bk2 {
    public final String a;
    public final wh9 b;
    public final String c;

    public bk2(String str, wh9 wh9Var, String str2) {
        str.getClass();
        wh9Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = wh9Var;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk2)) {
            return false;
        }
        bk2 bk2Var = (bk2) obj;
        return e77.i(this.a, bk2Var.a) && this.b == bk2Var.b && e77.i(this.c, bk2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fk2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectedAtRow(backendId=");
        sb.append(this.a);
        sb.append(", itemMediaType=");
        sb.append(this.b);
        sb.append(", collectedAt=");
        return tb2.q(sb, this.c, ")");
    }
}
