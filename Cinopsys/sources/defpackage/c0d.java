package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class c0d {
    public final String a;
    public final String b;
    public final int c;

    public c0d(String str, String str2, int i) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0d)) {
            return false;
        }
        c0d c0dVar = (c0d) obj;
        return e77.i(this.a, c0dVar.a) && e77.i(this.b, c0dVar.b) && this.c == c0dVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return bjb.r(tb2.t("RecentTitle(art=", this.a, ", chip=", this.b, ", minutes="), this.c, ")");
    }
}
