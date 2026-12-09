package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class od3 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final ArrayList e;

    public od3(String str, String str2, String str3, boolean z, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od3)) {
            return false;
        }
        od3 od3Var = (od3) obj;
        return e77.i(this.a, od3Var.a) && e77.i(this.b, od3Var.b) && this.c.equals(od3Var.c) && this.d == od3Var.d && this.e.equals(od3Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + tb2.d(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CountryReleases(countryCode=", this.a, ", countryName=", this.b, ", flag=");
        bvc.x(this.c, ", isUserCountry=", ", releases=", sbT, this.d);
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
