package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b7j {
    public static final a7j Companion = new a7j();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final l1i e;
    public final zwh f;
    public final hai g;

    public /* synthetic */ b7j(int i, String str, String str2, String str3, String str4, l1i l1iVar, zwh zwhVar, hai haiVar) {
        if (15 != (i & 15)) {
            n7b.c0(i, 15, z6j.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l1iVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = zwhVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = haiVar;
        }
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        String str;
        if (j()) {
            l1i l1iVar = this.e;
            return (l1iVar == null || (str = l1iVar.a) == null) ? "Unknown" : str;
        }
        if (!i()) {
            return "Unknown";
        }
        zwh zwhVar = this.f;
        String strX = zwhVar != null ? lt4.x(zwhVar.a, zwhVar.b) : null;
        hai haiVar = this.g;
        String strR0 = ql2.R0(ze0.M0(new String[]{haiVar != null ? haiVar.a : null, strX, zwhVar != null ? zwhVar.d : null}), " · ", null, null, null, 62);
        return !xcg.X0(strR0) ? strR0 : "Unknown";
    }

    public final zwh c() {
        return this.f;
    }

    public final String d() {
        return this.a;
    }

    public final l1i e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b7j)) {
            return false;
        }
        b7j b7jVar = (b7j) obj;
        return e77.i(this.a, b7jVar.a) && e77.i(this.b, b7jVar.b) && e77.i(this.c, b7jVar.c) && e77.i(this.d, b7jVar.d) && e77.i(this.e, b7jVar.e) && e77.i(this.f, b7jVar.f) && e77.i(this.g, b7jVar.g);
    }

    public final hai f() {
        return this.g;
    }

    public final String g() {
        return this.b;
    }

    public final Integer h() {
        zwh zwhVar;
        yyh yyhVar;
        yyh yyhVar2;
        if (j()) {
            l1i l1iVar = this.e;
            if (l1iVar == null || (yyhVar2 = l1iVar.c) == null) {
                return null;
            }
            return Integer.valueOf(yyhVar2.a);
        }
        if (!i() || (zwhVar = this.f) == null || (yyhVar = zwhVar.f) == null) {
            return null;
        }
        return Integer.valueOf(yyhVar.a);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        l1i l1iVar = this.e;
        int iHashCode = (iE + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        zwh zwhVar = this.f;
        int iHashCode2 = (iHashCode + (zwhVar == null ? 0 : zwhVar.hashCode())) * 31;
        hai haiVar = this.g;
        return iHashCode2 + (haiVar != null ? haiVar.hashCode() : 0);
    }

    public final boolean i() {
        return e77.i(this.d, "episode");
    }

    public final boolean j() {
        return e77.i(this.d, "movie");
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WatchingResponse(expiresAt=", this.a, ", startedAt=", this.b, ", action=");
        tb2.A(sbT, this.c, ", type=", this.d, ", movie=");
        sbT.append(this.e);
        sbT.append(", episode=");
        sbT.append(this.f);
        sbT.append(", show=");
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }
}
