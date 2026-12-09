package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q49 {
    public static final p49 Companion = new p49();
    public final Integer a;
    public final String b;
    public final zs8 c;
    public final v49 d;

    public /* synthetic */ q49(int i, Integer num, String str, zs8 zs8Var, v49 v49Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = zs8Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = v49Var;
        }
    }

    public final zs8 a() {
        return this.c;
    }

    public final Integer b() {
        return this.a;
    }

    public final v49 c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q49)) {
            return false;
        }
        q49 q49Var = (q49) obj;
        return e77.i(this.a, q49Var.a) && e77.i(this.b, q49Var.b) && e77.i(this.c, q49Var.c) && e77.i(this.d, q49Var.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        zs8 zs8Var = this.c;
        int iHashCode3 = (iHashCode2 + (zs8Var == null ? 0 : zs8Var.hashCode())) * 31;
        v49 v49Var = this.d;
        return iHashCode3 + (v49Var != null ? v49Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistSeasonRef(number=" + this.a + ", title=" + this.b + ", ids=" + this.c + ", show=" + this.d + ")";
    }
}
