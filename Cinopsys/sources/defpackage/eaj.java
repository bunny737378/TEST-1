package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eaj {
    public static final daj Companion = new daj();
    public final String a;
    public final String b;

    public /* synthetic */ eaj(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eaj)) {
            return false;
        }
        eaj eajVar = (eaj) obj;
        return e77.i(this.a, eajVar.a) && e77.i(this.b, eajVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("WetrakrAgeRating(country=", this.a, ", certification=", this.b, ")");
    }
}
