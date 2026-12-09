package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j2i {
    public static final i2i Companion = new i2i();
    public final String a;
    public final String b;
    public final m2i c;

    public /* synthetic */ j2i(int i, String str, String str2, m2i m2iVar) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, h2i.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = m2iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2i)) {
            return false;
        }
        j2i j2iVar = (j2i) obj;
        return e77.i(this.a, j2iVar.a) && e77.i(this.b, j2iVar.b) && e77.i(this.c, j2iVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktNetwork(name=", this.a, ", country=", this.b, ", ids=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
