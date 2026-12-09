package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mui {
    public static final lui Companion = new lui();
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final l1i e;
    public final ixh f;
    public final hai g;
    public final String h;

    public /* synthetic */ mui(int i, long j, String str, String str2, String str3, l1i l1iVar, ixh ixhVar, hai haiVar) {
        if (13 != (i & 13)) {
            n7b.c0(i, 13, kui.a.e());
            throw null;
        }
        this.a = j;
        this.b = (i & 2) == 0 ? "1970-01-01T00:00:00.000Z" : str;
        this.c = str2;
        this.d = str3;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l1iVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = ixhVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = haiVar;
        }
        this.h = String.valueOf(j);
    }

    public final String a() {
        bzh bzhVar;
        if (g()) {
            return b();
        }
        ixh ixhVar = this.f;
        String strD = (ixhVar == null || (bzhVar = ixhVar.h) == null) ? null : bzhVar.d();
        return strD == null ? d() : strD;
    }

    public final String b() {
        bzh bzhVar;
        l1i l1iVar = this.e;
        if (l1iVar == null || (bzhVar = l1iVar.u) == null) {
            return null;
        }
        return bzhVar.a();
    }

    public final String c() {
        bzh bzhVar;
        if (g()) {
            l1i l1iVar = this.e;
            if (l1iVar == null || (bzhVar = l1iVar.u) == null) {
                return null;
            }
        } else {
            hai haiVar = this.g;
            if (haiVar == null || (bzhVar = haiVar.u) == null) {
                return null;
            }
        }
        return bzhVar.b();
    }

    public final String d() {
        bzh bzhVar;
        hai haiVar = this.g;
        if (haiVar == null || (bzhVar = haiVar.u) == null) {
            return null;
        }
        return bzhVar.a();
    }

    public final Integer e() {
        yyh yyhVar;
        if (g()) {
            l1i l1iVar = this.e;
            if (l1iVar == null || (yyhVar = l1iVar.c) == null) {
                return null;
            }
        } else {
            hai haiVar = this.g;
            if (haiVar == null || (yyhVar = haiVar.c) == null) {
                return null;
            }
        }
        return Integer.valueOf(yyhVar.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mui)) {
            return false;
        }
        mui muiVar = (mui) obj;
        return this.a == muiVar.a && e77.i(this.b, muiVar.b) && e77.i(this.c, muiVar.c) && e77.i(this.d, muiVar.d) && e77.i(this.e, muiVar.e) && e77.i(this.f, muiVar.f) && e77.i(this.g, muiVar.g) && e77.i(this.h, muiVar.h);
    }

    public final boolean f() {
        return e77.i(this.d, "episode");
    }

    public final boolean g() {
        return e77.i(this.d, "movie");
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        l1i l1iVar = this.e;
        int iHashCode = (iE + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        ixh ixhVar = this.f;
        int iHashCode2 = (iHashCode + (ixhVar == null ? 0 : ixhVar.hashCode())) * 31;
        hai haiVar = this.g;
        return this.h.hashCode() + ((iHashCode2 + (haiVar != null ? haiVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "UserHistoryItem(id=", ", watchedAt=", this.b);
        tb2.A(sbJ, ", action=", this.c, ", type=", this.d);
        sbJ.append(", movie=");
        sbJ.append(this.e);
        sbJ.append(", episode=");
        sbJ.append(this.f);
        sbJ.append(", show=");
        sbJ.append(this.g);
        sbJ.append(", backendHistoryId=");
        sbJ.append(this.h);
        sbJ.append(")");
        return sbJ.toString();
    }

    public mui(long j, String str, String str2, String str3, l1i l1iVar, ixh ixhVar, hai haiVar, String str4, int i) {
        l1iVar = (i & 16) != 0 ? null : l1iVar;
        ixhVar = (i & 32) != 0 ? null : ixhVar;
        haiVar = (i & 64) != 0 ? null : haiVar;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = l1iVar;
        this.f = ixhVar;
        this.g = haiVar;
        this.h = str4;
    }
}
