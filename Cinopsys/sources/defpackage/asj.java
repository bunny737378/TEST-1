package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class asj {
    public final Double a;
    public final String b;

    public asj(Double d, String str) {
        this.a = d;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final Double b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof asj)) {
            return false;
        }
        asj asjVar = (asj) obj;
        return e77.i(this.a, asjVar.a) && e77.i(this.b, asjVar.b);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "TitleExtras(rating=" + this.a + ", certification=" + this.b + ")";
    }
}
