package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x8k implements pk9 {
    public final qg1 a;

    public x8k(qg1 qg1Var) {
        this.a = qg1Var;
    }

    @Override // defpackage.pk9
    public final int a(w47 w47Var, long j, int i) {
        return this.a.a(i, (int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof x8k) && this.a.equals(((x8k) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.a.a);
    }

    public final String toString() {
        return "Vertical(alignment=" + this.a + ")";
    }
}
