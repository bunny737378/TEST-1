package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vd7 {
    public static final vd7 e = new vd7(null, null, null, null, 63);
    public final gt5 a;
    public final gt5 b;
    public final gt5 c;
    public final gt5 d;

    public vd7(gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, int i) {
        gt5Var = (i & 1) != 0 ? null : gt5Var;
        gt5Var2 = (i & 2) != 0 ? null : gt5Var2;
        gt5Var3 = (i & 16) != 0 ? null : gt5Var3;
        gt5Var4 = (i & 32) != 0 ? null : gt5Var4;
        this.a = gt5Var;
        this.b = gt5Var2;
        this.c = gt5Var3;
        this.d = gt5Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd7)) {
            return false;
        }
        vd7 vd7Var = (vd7) obj;
        return this.a == vd7Var.a && this.b == vd7Var.b && this.c == vd7Var.c && this.d == vd7Var.d;
    }

    public final int hashCode() {
        gt5 gt5Var = this.a;
        int iHashCode = (gt5Var != null ? gt5Var.hashCode() : 0) * 31;
        gt5 gt5Var2 = this.b;
        int iHashCode2 = (iHashCode + (gt5Var2 != null ? gt5Var2.hashCode() : 0)) * 29791;
        gt5 gt5Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (gt5Var3 != null ? gt5Var3.hashCode() : 0)) * 31;
        gt5 gt5Var4 = this.d;
        return iHashCode3 + (gt5Var4 != null ? gt5Var4.hashCode() : 0);
    }
}
