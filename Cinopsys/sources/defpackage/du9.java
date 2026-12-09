package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class du9 {
    public final String a;
    public final Integer b;

    public du9(Integer num, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
    }

    public final String a() {
        return this.a;
    }

    public final Integer b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof du9)) {
            return false;
        }
        du9 du9Var = (du9) obj;
        return e77.i(this.a, du9Var.a) && e77.i(this.b, du9Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "MovieIdMapping(backendId=" + this.a + ", tmdbId=" + this.b + ")";
    }
}
