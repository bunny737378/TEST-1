package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mi3 {
    public final String a;
    public final String b;

    public mi3(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static mi3 a(mi3 mi3Var, int i) {
        String str = (i & 1) != 0 ? mi3Var.a : null;
        String str2 = (i & 2) != 0 ? mi3Var.b : null;
        mi3Var.getClass();
        return new mi3(str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi3)) {
            return false;
        }
        mi3 mi3Var = (mi3) obj;
        return e77.i(this.a, mi3Var.a) && e77.i(this.b, mi3Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("CustomImagePair(posterUrl=", this.a, ", backdropUrl=", this.b, ")");
    }
}
