package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qx4 {
    public final String a;
    public final String b;

    public qx4(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx4)) {
            return false;
        }
        qx4 qx4Var = (qx4) obj;
        return e77.i(this.a, qx4Var.a) && e77.i(this.b, qx4Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("EpisodeTranslation(name=", this.a, ", overview=", this.b, ")");
    }
}
