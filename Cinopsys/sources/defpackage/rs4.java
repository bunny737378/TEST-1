package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rs4 {
    public final kg2 a;
    public final gt5 b;
    public final gt5 c;
    public final cz2 d;

    public rs4(kg2 kg2Var, gt5 gt5Var, gt5 gt5Var2, cz2 cz2Var) {
        this.a = kg2Var;
        this.b = gt5Var;
        this.c = gt5Var2;
        this.d = cz2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rs4) {
            rs4 rs4Var = (rs4) obj;
            return this.a.equals(rs4Var.a) && e77.i(this.b, rs4Var.b) && this.c.equals(rs4Var.c) && this.d == rs4Var.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EntryClassProvider(clazz=" + this.a + ", clazzContentKey=" + this.b + ", metadata=" + this.c + ", content=" + this.d + ")";
    }
}
