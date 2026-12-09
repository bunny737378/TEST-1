package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uqc {
    public static final tqc Companion = new tqc();
    public final String a;
    public final int b;
    public final String c;
    public final l1i d;
    public final hai e;
    public final b9i f;
    public final ixh g;

    public /* synthetic */ uqc(int i, String str, int i2, String str2, l1i l1iVar, hai haiVar, b9i b9iVar, ixh ixhVar) {
        if (6 != (i & 6)) {
            n7b.c0(i, 6, sqc.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = i2;
        this.c = str2;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l1iVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = haiVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = b9iVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = ixhVar;
        }
    }

    public final ixh a() {
        return this.g;
    }

    public final l1i b() {
        return this.d;
    }

    public final String c() {
        return this.a;
    }

    public final int d() {
        return this.b;
    }

    public final b9i e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uqc)) {
            return false;
        }
        uqc uqcVar = (uqc) obj;
        return e77.i(this.a, uqcVar.a) && this.b == uqcVar.b && e77.i(this.c, uqcVar.c) && e77.i(this.d, uqcVar.d) && e77.i(this.e, uqcVar.e) && e77.i(this.f, uqcVar.f) && e77.i(this.g, uqcVar.g);
    }

    public final hai f() {
        return this.e;
    }

    public final String g() {
        return this.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iE = bjb.e(bjb.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c);
        l1i l1iVar = this.d;
        int iHashCode = (iE + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.e;
        int iHashCode2 = (iHashCode + (haiVar == null ? 0 : haiVar.hashCode())) * 31;
        b9i b9iVar = this.f;
        int iHashCode3 = (iHashCode2 + (b9iVar == null ? 0 : b9iVar.hashCode())) * 31;
        ixh ixhVar = this.g;
        return iHashCode3 + (ixhVar != null ? ixhVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("RatedAllItem(ratedAt=", this.b, this.a, ", rating=", ", type=");
        sbN.append(this.c);
        sbN.append(", movie=");
        sbN.append(this.d);
        sbN.append(", show=");
        sbN.append(this.e);
        sbN.append(", season=");
        sbN.append(this.f);
        sbN.append(", episode=");
        sbN.append(this.g);
        sbN.append(")");
        return sbN.toString();
    }
}
