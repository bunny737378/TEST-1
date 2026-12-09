package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f0e {
    public final String a;
    public final String b;

    public f0e(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0e)) {
            return false;
        }
        f0e f0eVar = (f0e) obj;
        return e77.i(this.a, f0eVar.a) && e77.i(this.b, f0eVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("SeasonTranslation(name=", this.a, ", overview=", this.b, ")");
    }
}
