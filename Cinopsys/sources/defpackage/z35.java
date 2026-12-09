package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z35 {
    public static final y35 Companion = new y35();
    public final int a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final l1i f;
    public final hai g;

    public /* synthetic */ z35(int i, int i2, long j, String str, String str2, String str3, l1i l1iVar, hai haiVar) {
        if (23 != (i & 23)) {
            n7b.c0(i, 23, x35.a.e());
            throw null;
        }
        this.a = i2;
        this.b = j;
        this.c = str;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        this.e = str3;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l1iVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = haiVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z35)) {
            return false;
        }
        z35 z35Var = (z35) obj;
        return this.a == z35Var.a && this.b == z35Var.b && e77.i(this.c, z35Var.c) && e77.i(this.d, z35Var.d) && e77.i(this.e, z35Var.e) && e77.i(this.f, z35Var.f) && e77.i(this.g, z35Var.g);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iE2 = bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        l1i l1iVar = this.f;
        int iHashCode = (iE2 + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.g;
        return iHashCode + (haiVar != null ? haiVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FavouriteItem(rank=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        tb2.A(sb, ", listedAt=", this.c, ", notes=", this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", movie=");
        sb.append(this.f);
        sb.append(", show=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
