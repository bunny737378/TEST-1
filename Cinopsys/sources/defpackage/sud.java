package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sud {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final ArrayList f;
    public final Integer g;
    public final String h;
    public final ea8 i;
    public final Double j;

    public sud(String str, int i, String str2, String str3, String str4, ArrayList arrayList, Integer num, String str5, ea8 ea8Var, Double d) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = arrayList;
        this.g = num;
        this.h = str5;
        this.i = ea8Var;
        this.j = d;
    }

    public final List a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sud)) {
            return false;
        }
        sud sudVar = (sud) obj;
        return e77.i(this.a, sudVar.a) && this.b == sudVar.b && e77.i(this.c, sudVar.c) && e77.i(this.d, sudVar.d) && e77.i(this.e, sudVar.e) && e77.i(this.f, sudVar.f) && e77.i(this.g, sudVar.g) && e77.i(this.h, sudVar.h) && e77.i(this.i, sudVar.i) && e77.i(this.j, sudVar.j);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iG = ee6.g(this.f, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        Integer num = this.g;
        int iHashCode3 = (iG + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ea8 ea8Var = this.i;
        int iHashCode5 = (iHashCode4 + (ea8Var == null ? 0 : ea8Var.q.hashCode())) * 31;
        Double d = this.j;
        return iHashCode5 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("SeasonDetail(showBackendId=", this.b, this.a, ", seasonNumber=", ", title=");
        tb2.A(sbN, this.c, ", overview=", this.d, ", posterUrl=");
        sbN.append(this.e);
        sbN.append(", episodes=");
        sbN.append(this.f);
        sbN.append(", airedEpisodes=");
        fk2.v(this.g, ", backendId=", this.h, ", firstAired=", sbN);
        sbN.append(this.i);
        sbN.append(", rating=");
        sbN.append(this.j);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ sud(String str, int i, String str2, String str3, String str4, ArrayList arrayList, Integer num, String str5, ea8 ea8Var, int i2) {
        this(str, i, str2, str3, str4, arrayList, (i2 & 64) != 0 ? null : num, (i2 & 128) != 0 ? null : str5, ea8Var, (Double) null);
    }
}
