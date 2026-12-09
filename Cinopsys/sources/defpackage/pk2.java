package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pk2 {
    public final String a;
    public final wh9 b;
    public final String c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final boolean g;

    public pk2(String str, wh9 wh9Var, String str2, String str3, Integer num, Integer num2, boolean z) {
        str.getClass();
        wh9Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = wh9Var;
        this.c = str2;
        this.d = str3;
        this.e = num;
        this.f = num2;
        this.g = z;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final Integer c() {
        return this.e;
    }

    public final Integer d() {
        return this.f;
    }

    public final wh9 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk2)) {
            return false;
        }
        pk2 pk2Var = (pk2) obj;
        return e77.i(this.a, pk2Var.a) && this.b == pk2Var.b && e77.i(this.c, pk2Var.c) && e77.i(this.d, pk2Var.d) && e77.i(this.e, pk2Var.e) && e77.i(this.f, pk2Var.f) && this.g == pk2Var.g;
    }

    public final boolean f() {
        return this.g;
    }

    public final String g() {
        return this.d;
    }

    public final int hashCode() {
        int iE = bjb.e(fk2.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        return Boolean.hashCode(this.g) + ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectedItemEntity(backendId=");
        sb.append(this.a);
        sb.append(", itemMediaType=");
        sb.append(this.b);
        sb.append(", collectedAt=");
        tb2.A(sb, this.c, ", updatedAt=", this.d, ", collectedEpisodeCount=");
        fk2.y(sb, this.e, ", collectedSeasonCount=", this.f, ", remoteConfirmed=");
        return lra.r(sb, this.g, ")");
    }

    public /* synthetic */ pk2(String str, wh9 wh9Var, String str2, String str3, Integer num, Integer num2, int i) {
        this(str, wh9Var, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) == 0);
    }
}
