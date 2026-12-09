package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cn9 {
    public final String a;
    public final boolean b;
    public final Integer c;
    public final Integer d;

    public cn9(String str, boolean z, Integer num, Integer num2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = num;
        this.d = num2;
    }

    public final String a() {
        return this.a;
    }

    public final Integer b() {
        return this.d;
    }

    public final Integer c() {
        return this.c;
    }

    public final boolean d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn9)) {
            return false;
        }
        cn9 cn9Var = (cn9) obj;
        return e77.i(this.a, cn9Var.a) && this.b == cn9Var.b && e77.i(this.c, cn9Var.c) && e77.i(this.d, cn9Var.d);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MirrorMatch(backendId=");
        sb.append(this.a);
        sb.append(", isAnime=");
        sb.append(this.b);
        sb.append(", season=");
        return fk2.o(sb, this.c, ", episode=", this.d, ")");
    }
}
