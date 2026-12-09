package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xqc {
    public static final wqc Companion = new wqc();
    public final String a;
    public final int b;
    public final String c;
    public final ixh d;
    public final hai e;

    public /* synthetic */ xqc(int i, String str, int i2, String str2, ixh ixhVar, hai haiVar) {
        if (30 != (i & 30)) {
            n7b.c0(i, 30, vqc.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = i2;
        this.c = str2;
        this.d = ixhVar;
        this.e = haiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xqc)) {
            return false;
        }
        xqc xqcVar = (xqc) obj;
        return e77.i(this.a, xqcVar.a) && this.b == xqcVar.b && e77.i(this.c, xqcVar.c) && e77.i(this.d, xqcVar.d) && e77.i(this.e, xqcVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        return this.e.hashCode() + ((this.d.hashCode() + bjb.e(bjb.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("RatedEpisodeItem(ratedAt=", this.b, this.a, ", rating=", ", type=");
        sbN.append(this.c);
        sbN.append(", episode=");
        sbN.append(this.d);
        sbN.append(", show=");
        sbN.append(this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
