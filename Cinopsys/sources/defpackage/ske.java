package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ske {
    public final String a;
    public final String b;
    public final String c;

    public ske(String str, String str2, String str3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ske)) {
            return false;
        }
        ske skeVar = (ske) obj;
        return e77.i(this.a, skeVar.a) && e77.i(this.b, skeVar.b) && this.c.equals(skeVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return tb2.q(tb2.t("TopTitle(name=", this.a, ", posterUrl=", this.b, ", detail="), this.c, ")");
    }
}
