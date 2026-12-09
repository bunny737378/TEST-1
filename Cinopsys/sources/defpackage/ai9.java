package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ai9 {
    public final String a;
    public final myi b;
    public final String c;
    public final o37 d;
    public final Integer e;
    public final String f;
    public final boolean g;

    public ai9(String str, myi myiVar, String str2, o37 o37Var, Integer num, String str3, boolean z) {
        str.getClass();
        this.a = str;
        this.b = myiVar;
        this.c = str2;
        this.d = o37Var;
        this.e = num;
        this.f = str3;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ai9)) {
            return false;
        }
        ai9 ai9Var = (ai9) obj;
        return e77.i(this.a, ai9Var.a) && this.b == ai9Var.b && e77.i(this.c, ai9Var.c) && e77.i(this.d, ai9Var.d) && e77.i(this.e, ai9Var.e) && e77.i(this.f, ai9Var.f) && this.g == ai9Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        o37 o37Var = this.d;
        int iHashCode3 = (iHashCode2 + (o37Var == null ? 0 : o37Var.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f;
        return Boolean.hashCode(this.g) + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaVideo(url=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", publishedAt=");
        sb.append(this.d);
        sb.append(", resolution=");
        fk2.v(this.e, ", language=", this.f, ", official=", sb);
        return lra.r(sb, this.g, ")");
    }

    public /* synthetic */ ai9(String str, myi myiVar, String str2, int i) {
        this(str, myiVar, (i & 4) != 0 ? null : str2, null, null, null, true);
    }
}
