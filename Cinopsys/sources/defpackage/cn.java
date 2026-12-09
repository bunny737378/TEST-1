package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cn {
    public final String a;
    public final Integer b;
    public final tdb c;
    public final boolean d;
    public final byte e;
    public final et5 f;

    /* JADX WARN: Multi-variable type inference failed */
    public cn(String str, Integer num, tdb tdbVar, boolean z, int i, et5 et5Var) {
        str.getClass();
        et5Var.getClass();
        this.a = str;
        this.b = num;
        this.c = tdbVar;
        this.d = z;
        this.e = i;
        this.f = et5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn)) {
            return false;
        }
        cn cnVar = (cn) obj;
        return e77.i(this.a, cnVar.a) && this.b.equals(cnVar.b) && e77.i(this.c, cnVar.c) && this.d == cnVar.d && this.e == cnVar.e && e77.i(this.f, cnVar.f);
    }

    public final int hashCode() {
        int iHashCode = (((this.b.hashCode() + (this.a.hashCode() * 31)) * 31) + 1237) * 31;
        tdb tdbVar = this.c;
        return this.f.hashCode() + bjb.b(this.e, tb2.d((iHashCode + (tdbVar == null ? 0 : tdbVar.hashCode())) * 31, 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("AlternateEpisodeRatings(label=", this.a, ", icon=", this.b, ", monochromeIcon=false, values=");
        sbO.append(this.c);
        sbO.append(", failed=");
        sbO.append(this.d);
        sbO.append(", thinVoteFloor=");
        sbO.append((int) this.e);
        sbO.append(", onLoad=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
