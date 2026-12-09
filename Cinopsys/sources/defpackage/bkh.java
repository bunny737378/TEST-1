package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bkh {
    public static final akh Companion = new akh();
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ bkh(int i, int i2, String str, String str2, String str3) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, zjh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bkh)) {
            return false;
        }
        bkh bkhVar = (bkh) obj;
        return this.a == bkhVar.a && e77.i(this.b, bkhVar.b) && e77.i(this.c, bkhVar.c) && e77.i(this.d, bkhVar.d);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(tb2.s("TmdbNetwork(id=", this.a, ", name=", this.b, ", logoPath="), this.c, ", originCountry=", this.d, ")");
    }
}
