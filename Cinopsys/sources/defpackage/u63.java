package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u63 {
    public final vj7 a;
    public final int b;
    public final qm c;
    public final sm d;

    public /* synthetic */ u63(vj7 vj7Var, int i, qm qmVar, sm smVar, int i2) {
        this(vj7Var, i, (i2 & 4) != 0 ? null : qmVar, (i2 & 8) != 0 ? null : smVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u63)) {
            return false;
        }
        u63 u63Var = (u63) obj;
        return this.a == u63Var.a && this.b == u63Var.b && e77.i(this.c, u63Var.c) && e77.i(this.d, u63Var.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        qm qmVar = this.c;
        int iHashCode = (iB + (qmVar == null ? 0 : Integer.hashCode(qmVar.a))) * 31;
        sm smVar = this.d;
        return iHashCode + (smVar != null ? Integer.hashCode(smVar.a) : 0);
    }

    public final String toString() {
        return "ContainerSelector(type=" + this.a + ", numChildren=" + this.b + ", horizontalAlignment=" + this.c + ", verticalAlignment=" + this.d + ')';
    }

    public u63(vj7 vj7Var, int i, qm qmVar, sm smVar) {
        this.a = vj7Var;
        this.b = i;
        this.c = qmVar;
        this.d = smVar;
    }
}
