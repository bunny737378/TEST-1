package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oij {
    public static final nij Companion = new nij();
    public final Integer a;
    public final Integer b;
    public final String c;

    public /* synthetic */ oij(int i, Integer num, Integer num2, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oij)) {
            return false;
        }
        oij oijVar = (oij) obj;
        return e77.i(this.a, oijVar.a) && e77.i(this.b, oijVar.b) && e77.i(this.c, oijVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(bvc.m("WetrakrEpisodeBrief(seasonNumber=", this.a, ", number=", this.b, ", airDate="), this.c, ")");
    }
}
