package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ctg implements dtg {
    public final cng a;
    public final nlg b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final kqc g;

    public /* synthetic */ ctg(cng cngVar, nlg nlgVar, String str, int i, int i2, String str2, int i3) {
        this(cngVar, (i3 & 2) != 0 ? null : nlgVar, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? null : str2, (kqc) null);
    }

    public static ctg a(ctg ctgVar, kqc kqcVar) {
        cng cngVar = ctgVar.a;
        nlg nlgVar = ctgVar.b;
        String str = ctgVar.c;
        int i = ctgVar.d;
        int i2 = ctgVar.e;
        String str2 = ctgVar.f;
        ctgVar.getClass();
        cngVar.getClass();
        return new ctg(cngVar, nlgVar, str, i, i2, str2, kqcVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctg)) {
            return false;
        }
        ctg ctgVar = (ctg) obj;
        return this.a == ctgVar.a && e77.i(this.b, ctgVar.b) && e77.i(this.c, ctgVar.c) && this.d == ctgVar.d && this.e == ctgVar.e && e77.i(this.f, ctgVar.f) && e77.i(this.g, ctgVar.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        nlg nlgVar = this.b;
        int iHashCode2 = (iHashCode + (nlgVar == null ? 0 : nlgVar.hashCode())) * 31;
        String str = this.c;
        int iB = bjb.b(this.e, bjb.b(this.d, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.f;
        int iHashCode3 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        kqc kqcVar = this.g;
        return iHashCode3 + (kqcVar != null ? kqcVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Syncing(phase=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", category=");
        cg5.w(this.d, this.c, ", current=", ", total=", sb);
        fk2.u(this.e, ", itemName=", this.f, ", rateLimitInfo=", sb);
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public ctg(cng cngVar, nlg nlgVar, String str, int i, int i2, String str2, kqc kqcVar) {
        this.a = cngVar;
        this.b = nlgVar;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = str2;
        this.g = kqcVar;
    }
}
