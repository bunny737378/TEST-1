package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qsc {
    public static final psc Companion = new psc();
    public final String a;
    public final int b;
    public final String c;
    public final l1i d;

    public /* synthetic */ qsc(int i, int i2, l1i l1iVar, String str, String str2) {
        if (14 != (i & 14)) {
            n7b.c0(i, 14, osc.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = i2;
        this.c = str2;
        this.d = l1iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qsc)) {
            return false;
        }
        qsc qscVar = (qsc) obj;
        return e77.i(this.a, qscVar.a) && this.b == qscVar.b && e77.i(this.c, qscVar.c) && e77.i(this.d, qscVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        return this.d.hashCode() + bjb.e(bjb.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("RatedMovieItem(ratedAt=", this.b, this.a, ", rating=", ", type=");
        sbN.append(this.c);
        sbN.append(", movie=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
