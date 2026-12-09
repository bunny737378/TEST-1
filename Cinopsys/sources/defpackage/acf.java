package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class acf {
    public static final zbf Companion = new zbf();
    public final Long a;
    public final zb7 b;
    public final zb7 c;

    public /* synthetic */ acf(int i, Long l, zb7 zb7Var, zb7 zb7Var2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = zb7Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = zb7Var2;
        }
    }

    public final Long a() {
        return this.a;
    }

    public final zb7 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof acf)) {
            return false;
        }
        acf acfVar = (acf) obj;
        return e77.i(this.a, acfVar.a) && e77.i(this.b, acfVar.b) && e77.i(this.c, acfVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        zb7 zb7Var = this.b;
        int iHashCode2 = (iHashCode + (zb7Var == null ? 0 : zb7Var.hashCode())) * 31;
        zb7 zb7Var2 = this.c;
        return iHashCode2 + (zb7Var2 != null ? zb7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "SimklListItemRefIds(simkl=" + this.a + ", tmdb=" + this.b + ", imdb=" + this.c + ")";
    }
}
