package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sch {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;

    public sch(long j, String str, String str2, String str3, String str4) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sch)) {
            return false;
        }
        sch schVar = (sch) obj;
        return e77.i(this.a, schVar.a) && e77.i(this.b, schVar.b) && e77.i(this.c, schVar.c) && this.d == schVar.d && this.e.equals(schVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.d(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TipProduct(productId=", this.a, ", name=", this.b, ", formattedPrice=");
        sbT.append(this.c);
        sbT.append(", priceMicros=");
        sbT.append(this.d);
        return bjb.t(sbT, ", emoji=", this.e, ")");
    }
}
