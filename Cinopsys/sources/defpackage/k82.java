package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k82 {
    public static final j82 Companion = new j82();
    public final long a;
    public final String b;
    public final r82 c;
    public final l1i d;
    public final zwh e;
    public final hai f;

    public /* synthetic */ k82(int i, long j, String str, r82 r82Var, l1i l1iVar, zwh zwhVar, hai haiVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, i82.a.e());
            throw null;
        }
        this.a = j;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = r82Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l1iVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = zwhVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = haiVar;
        }
    }

    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k82)) {
            return false;
        }
        k82 k82Var = (k82) obj;
        return this.a == k82Var.a && e77.i(this.b, k82Var.b) && e77.i(this.c, k82Var.c) && e77.i(this.d, k82Var.d) && e77.i(this.e, k82Var.e) && e77.i(this.f, k82Var.f);
    }

    public final int hashCode() {
        int iE = bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
        r82 r82Var = this.c;
        int iHashCode = (iE + (r82Var == null ? 0 : r82Var.hashCode())) * 31;
        l1i l1iVar = this.d;
        int iHashCode2 = (iHashCode + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        zwh zwhVar = this.e;
        int iHashCode3 = (iHashCode2 + (zwhVar == null ? 0 : zwhVar.hashCode())) * 31;
        hai haiVar = this.f;
        return iHashCode3 + (haiVar != null ? haiVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "CheckInResponse(id=", ", watchedAt=", this.b);
        sbJ.append(", sharing=");
        sbJ.append(this.c);
        sbJ.append(", movie=");
        sbJ.append(this.d);
        sbJ.append(", episode=");
        sbJ.append(this.e);
        sbJ.append(", show=");
        sbJ.append(this.f);
        sbJ.append(")");
        return sbJ.toString();
    }
}
