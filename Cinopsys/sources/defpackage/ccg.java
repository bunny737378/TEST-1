package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ccg {
    public final String a;
    public final String b;
    public final String c;
    public final deb d;
    public final mx6 e;
    public final mx6 f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final List j;

    public ccg(String str, String str2, String str3, deb debVar, mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2, boolean z3, List list) {
        debVar.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = debVar;
        this.e = mx6Var;
        this.f = mx6Var2;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = list;
    }

    public static ccg a(ccg ccgVar, String str, String str2, String str3, deb debVar, mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2, boolean z3, List list, int i) {
        if ((i & 1) != 0) {
            str = ccgVar.a;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = ccgVar.b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = ccgVar.c;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            debVar = ccgVar.d;
        }
        deb debVar2 = debVar;
        mx6 mx6Var3 = (i & 16) != 0 ? ccgVar.e : mx6Var;
        mx6 mx6Var4 = (i & 32) != 0 ? ccgVar.f : mx6Var2;
        boolean z4 = (i & 64) != 0 ? ccgVar.g : z;
        boolean z5 = (i & 128) != 0 ? ccgVar.h : z2;
        boolean z6 = (i & 256) != 0 ? ccgVar.i : z3;
        List list2 = (i & 512) != 0 ? ccgVar.j : list;
        ccgVar.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        debVar2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        list2.getClass();
        return new ccg(str4, str5, str6, debVar2, mx6Var3, mx6Var4, z4, z5, z6, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccg)) {
            return false;
        }
        ccg ccgVar = (ccg) obj;
        return e77.i(this.a, ccgVar.a) && e77.i(this.b, ccgVar.b) && e77.i(this.c, ccgVar.c) && e77.i(this.d, ccgVar.d) && e77.i(this.e, ccgVar.e) && e77.i(this.f, ccgVar.f) && this.g == ccgVar.g && this.h == ccgVar.h && this.i == ccgVar.i && e77.i(this.j, ccgVar.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + tb2.d(tb2.d(tb2.d(fk2.d(this.f, fk2.d(this.e, ee6.f(this.d, bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31), 31), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("StreamingServicesState(browseCountry=", this.a, ", appCountry=", this.b, ", searchQuery=");
        sbT.append(this.c);
        sbT.append(", selectedIds=");
        sbT.append(this.d);
        sbT.append(", myServices=");
        fk2.w(sbT, this.e, ", allProviders=", this.f, ", isLoading=");
        ee6.t(sbT, this.g, ", loadFailed=", this.h, ", showCountrySheet=");
        sbT.append(this.i);
        sbT.append(", countries=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ccg() {
        deb debVar = deb.v;
        mp4 mp4Var = mp4.q;
        dvf dvfVar = dvf.t;
        this("US", "US", "", debVar, dvfVar, dvfVar, false, false, false, mp4Var);
    }
}
