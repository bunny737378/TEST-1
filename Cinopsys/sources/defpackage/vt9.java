package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vt9 {
    public final String a;
    public final String b;

    public vt9(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt9)) {
            return false;
        }
        vt9 vt9Var = (vt9) obj;
        return e77.i(this.a, vt9Var.a) && e77.i(this.b, vt9Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("MovieArtwork(backdropUrl=", this.a, ", posterUrl=", this.b, ")");
    }
}
