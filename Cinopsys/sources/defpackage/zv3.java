package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zv3 extends iw3 {
    public final sm1 a;
    public final th9 b;
    public final a1a c;
    public final i1f d;
    public final String e;
    public final Integer f;
    public final Integer g;

    public zv3(sm1 sm1Var, th9 th9Var, a1a a1aVar, i1f i1fVar, String str, Integer num, Integer num2) {
        this.a = sm1Var;
        this.b = th9Var;
        this.c = a1aVar;
        this.d = i1fVar;
        this.e = str;
        this.f = num;
        this.g = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zv3)) {
            return false;
        }
        zv3 zv3Var = (zv3) obj;
        return this.a == zv3Var.a && this.b == zv3Var.b && this.c == zv3Var.c && this.d == zv3Var.d && e77.i(this.e, zv3Var.e) && e77.i(this.f, zv3Var.f) && e77.i(this.g, zv3Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        th9 th9Var = this.b;
        int iHashCode2 = (iHashCode + (th9Var == null ? 0 : th9Var.hashCode())) * 31;
        a1a a1aVar = this.c;
        int iHashCode3 = (iHashCode2 + (a1aVar == null ? 0 : a1aVar.hashCode())) * 31;
        i1f i1fVar = this.d;
        int iHashCode4 = (iHashCode3 + (i1fVar == null ? 0 : i1fVar.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MainTab(tab=");
        sb.append(this.a);
        sb.append(", subTab=");
        sb.append(this.b);
        sb.append(", movieSubTab=");
        sb.append(this.c);
        sb.append(", showSubTab=");
        sb.append(this.d);
        sb.append(", expandShowBackendId=");
        b3.v(this.f, this.e, ", expandSeasonNumber=", ", expandEpisodeNumber=", sb);
        return fk2.n(sb, this.g, ")");
    }

    public /* synthetic */ zv3(th9 th9Var) {
        this(sm1.q, th9Var, null, null, null, null, null);
    }
}
