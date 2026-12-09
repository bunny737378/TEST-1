package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j38 {
    public final String a;
    public final String b;
    public final ArrayList c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;

    public j38(String str, String str2, ArrayList arrayList, boolean z, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = z;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j38)) {
            return false;
        }
        j38 j38Var = (j38) obj;
        return e77.i(this.a, j38Var.a) && e77.i(this.b, j38Var.b) && this.c.equals(j38Var.c) && this.d == j38Var.d && e77.i(this.e, j38Var.e) && e77.i(this.f, j38Var.f) && e77.i(this.g, j38Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iD = tb2.d(ee6.g(this.c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.d);
        String str3 = this.e;
        int iHashCode2 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ListDynamicInfo(sourceKind=", this.a, ", sourceHost=", this.b, ", filters=");
        sbT.append(this.c);
        sbT.append(", collector=");
        sbT.append(this.d);
        sbT.append(", lastRefreshAt=");
        tb2.A(sbT, this.e, ", nextRefreshAt=", this.f, ", refreshProblem=");
        return tb2.q(sbT, this.g, ")");
    }
}
