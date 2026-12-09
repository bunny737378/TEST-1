package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y71 {
    public final String a;
    public final String b;

    public y71(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y71)) {
            return false;
        }
        y71 y71Var = (y71) obj;
        return e77.i(this.a, y71Var.a) && e77.i(this.b, y71Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("BadgeBack(name=", this.a, ", line=", this.b, ")");
    }
}
