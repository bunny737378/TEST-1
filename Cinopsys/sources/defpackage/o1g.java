package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o1g implements ka5 {
    public final zv6 a;
    public final String b;
    public final bo3 c;

    public o1g(zv6 zv6Var, String str, bo3 bo3Var) {
        this.a = zv6Var;
        this.b = str;
        this.c = bo3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1g)) {
            return false;
        }
        o1g o1gVar = (o1g) obj;
        return e77.i(this.a, o1gVar.a) && e77.i(this.b, o1gVar.b) && this.c == o1gVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "SourceFetchResult(source=" + this.a + ", mimeType=" + this.b + ", dataSource=" + this.c + ")";
    }
}
