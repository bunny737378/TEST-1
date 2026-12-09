package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u0d {
    public final long a;
    public final gt5 b;
    public final String c;
    public final String d;
    public final String e;

    public u0d(long j, gt5 gt5Var, String str, String str2, String str3) {
        gt5Var.getClass();
        str.getClass();
        this.a = j;
        this.b = gt5Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0d)) {
            return false;
        }
        u0d u0dVar = (u0d) obj;
        return this.a == u0dVar.a && e77.i(this.b, u0dVar.b) && e77.i(this.c, u0dVar.c) && this.d.equals(u0dVar.d) && e77.i(this.e, u0dVar.e);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d);
        String str = this.e;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordTile(target=");
        sb.append(this.a);
        sb.append(", format=");
        sb.append(this.b);
        tb2.A(sb, ", name=", this.c, ", spoken=", this.d);
        return bjb.t(sb, ", date=", this.e, ")");
    }
}
