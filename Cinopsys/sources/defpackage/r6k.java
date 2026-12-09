package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r6k {
    public static final q6k Companion = new q6k();
    public final int a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final Double e;
    public final String f;

    public /* synthetic */ r6k(int i, int i2, String str, String str2, Boolean bool, Double d, String str3) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, p6k.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = d;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r6k)) {
            return false;
        }
        r6k r6kVar = (r6k) obj;
        return this.a == r6kVar.a && e77.i(this.b, r6kVar.b) && e77.i(this.c, r6kVar.c) && e77.i(this.d, r6kVar.d) && e77.i(this.e, r6kVar.e) && e77.i(this.f, r6kVar.f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d = this.e;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("WetrakrWriteEpisode(number=", this.a, ", status=", this.b, ", trackedAt=");
        sbS.append(this.c);
        sbS.append(", trackedAtUnknown=");
        sbS.append(this.d);
        sbS.append(", rating=");
        sbS.append(this.e);
        sbS.append(", ratedAt=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }

    public r6k(int i, int i2, Double d, String str, String str2) {
        Boolean bool = Boolean.TRUE;
        String str3 = (i2 & 2) != 0 ? null : "watched";
        str = (i2 & 4) != 0 ? null : str;
        bool = (i2 & 8) != 0 ? null : bool;
        d = (i2 & 16) != 0 ? null : d;
        str2 = (i2 & 32) != 0 ? null : str2;
        this.a = i;
        this.b = str3;
        this.c = str;
        this.d = bool;
        this.e = d;
        this.f = str2;
    }
}
