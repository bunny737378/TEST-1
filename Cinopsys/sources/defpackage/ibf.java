package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ibf {
    public static final hbf Companion = new hbf();
    public final int a;
    public final String b;
    public final lbf c;

    public /* synthetic */ ibf(int i, int i2, String str, lbf lbfVar) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, gbf.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = lbfVar;
        }
    }

    public final lbf a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ibf)) {
            return false;
        }
        ibf ibfVar = (ibf) obj;
        return this.a == ibfVar.a && e77.i(this.b, ibfVar.b) && e77.i(this.c, ibfVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        lbf lbfVar = this.c;
        return iHashCode2 + (lbfVar != null ? lbfVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("SimklListEpisode(number=", this.a, ", watchedAt=", this.b, ", ids=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
