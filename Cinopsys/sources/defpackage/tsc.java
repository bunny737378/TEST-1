package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tsc {
    public static final ssc Companion = new ssc();
    public final String a;
    public final int b;
    public final String c;
    public final b9i d;
    public final hai e;

    public /* synthetic */ tsc(int i, String str, int i2, String str2, b9i b9iVar, hai haiVar) {
        if (30 != (i & 30)) {
            n7b.c0(i, 30, rsc.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = i2;
        this.c = str2;
        this.d = b9iVar;
        this.e = haiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tsc)) {
            return false;
        }
        tsc tscVar = (tsc) obj;
        return e77.i(this.a, tscVar.a) && this.b == tscVar.b && e77.i(this.c, tscVar.c) && e77.i(this.d, tscVar.d) && e77.i(this.e, tscVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        return this.e.hashCode() + ((this.d.hashCode() + bjb.e(bjb.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("RatedSeasonItem(ratedAt=", this.b, this.a, ", rating=", ", type=");
        sbN.append(this.c);
        sbN.append(", season=");
        sbN.append(this.d);
        sbN.append(", show=");
        sbN.append(this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
