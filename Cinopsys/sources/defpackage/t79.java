package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t79 {
    public static final s79 Companion = new s79();
    public final z79 a;
    public final w79 b;
    public final cz8 c;

    public /* synthetic */ t79(int i, z79 z79Var, w79 w79Var, cz8 cz8Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = z79Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = w79Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = cz8Var;
        }
    }

    public final cz8 a() {
        return this.c;
    }

    public final w79 b() {
        return this.b;
    }

    public final z79 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t79)) {
            return false;
        }
        t79 t79Var = (t79) obj;
        return e77.i(this.a, t79Var.a) && e77.i(this.b, t79Var.b) && e77.i(this.c, t79Var.c);
    }

    public final int hashCode() {
        z79 z79Var = this.a;
        int iHashCode = (z79Var == null ? 0 : z79Var.hashCode()) * 31;
        w79 w79Var = this.b;
        int iHashCode2 = (iHashCode + (w79Var == null ? 0 : w79Var.hashCode())) * 31;
        cz8 cz8Var = this.c;
        return iHashCode2 + (cz8Var != null ? cz8Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistUserProfileResponse(user=" + this.a + ", stats=" + this.b + ", lists=" + this.c + ")";
    }
}
