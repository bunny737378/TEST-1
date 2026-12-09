package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qn9 {
    public final boolean a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final String e;
    public final boolean f;
    public final Integer g;
    public final String h;

    public qn9(boolean z, String str, Integer num, Integer num2, String str2, boolean z2, Integer num3, String str3) {
        str.getClass();
        str2.getClass();
        this.a = z;
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = str2;
        this.f = z2;
        this.g = num3;
        this.h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn9)) {
            return false;
        }
        qn9 qn9Var = (qn9) obj;
        return this.a == qn9Var.a && e77.i(this.b, qn9Var.b) && e77.i(this.c, qn9Var.c) && e77.i(this.d, qn9Var.d) && e77.i(this.e, qn9Var.e) && this.f == qn9Var.f && e77.i(this.g, qn9Var.g) && e77.i(this.h, qn9Var.h);
    }

    public final int hashCode() {
        int iE = bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iD = tb2.d(bjb.e((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.e), 31, this.f);
        Integer num3 = this.g;
        int iHashCode2 = (iD + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.h;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MirrorPlayRow(isMovie=");
        sb.append(this.a);
        sb.append(", titleId=");
        sb.append(this.b);
        sb.append(", seasonNumber=");
        fk2.y(sb, this.c, ", episodeNumber=", this.d, ", minute=");
        bvc.x(this.e, ", confirmed=", ", tmdbId=", sb, this.f);
        sb.append(this.g);
        sb.append(", playId=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
