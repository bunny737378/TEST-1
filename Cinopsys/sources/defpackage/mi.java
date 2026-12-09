package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mi {
    public final String a;
    public final String b;
    public final boolean c;

    public mi(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi)) {
            return false;
        }
        mi miVar = (mi) obj;
        return e77.i(this.a, miVar.a) && e77.i(this.b, miVar.b) && this.c == miVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return lra.r(tb2.t("AddFromSource(id=", this.a, ", name=", this.b, ", isWatchlist="), this.c, ")");
    }
}
