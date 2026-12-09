package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j0i {
    public static final i0i Companion = new i0i();
    public final String a;
    public final String b;
    public final rei c;

    public /* synthetic */ j0i(int i, String str, String str2, rei reiVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = reiVar;
        }
    }

    public final rei a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0i)) {
            return false;
        }
        j0i j0iVar = (j0i) obj;
        return e77.i(this.a, j0iVar.a) && e77.i(this.b, j0iVar.b) && e77.i(this.c, j0iVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        rei reiVar = this.c;
        return iHashCode2 + (reiVar != null ? reiVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktListOwner(username=", this.a, ", name=", this.b, ", ids=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
