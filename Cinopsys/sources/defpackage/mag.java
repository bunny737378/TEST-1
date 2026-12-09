package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mag {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;

    public mag(long j, String str, String str2, String str3, String str4) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.e;
    }

    public final long e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mag)) {
            return false;
        }
        mag magVar = (mag) obj;
        return e77.i(this.a, magVar.a) && this.b.equals(magVar.b) && e77.i(this.c, magVar.c) && this.d == magVar.d && this.e.equals(magVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.d(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("StoreItem(id=", this.a, ", name=", this.b, ", displayPrice=");
        sbT.append(this.c);
        sbT.append(", priceMicros=");
        sbT.append(this.d);
        return bjb.t(sbT, ", period=", this.e, ")");
    }
}
