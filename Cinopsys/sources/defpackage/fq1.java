package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class fq1 {
    public final cq1 a;
    public final un9 b;
    public final int c;
    public final ArrayList d;

    public fq1(cq1 cq1Var, un9 un9Var, int i, ArrayList arrayList) {
        un9Var.getClass();
        this.a = cq1Var;
        this.b = un9Var;
        this.c = i;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq1)) {
            return false;
        }
        fq1 fq1Var = (fq1) obj;
        return this.a == fq1Var.a && this.b == fq1Var.b && this.c == fq1Var.c && this.d.equals(fq1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "BulkRequest(kind=" + this.a + ", reason=" + this.b + ", count=" + this.c + ", keys=" + this.d + ")";
    }
}
