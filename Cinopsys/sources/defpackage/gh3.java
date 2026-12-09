package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gh3 extends sy1 {
    public final qg1 k;

    public gh3(qg1 qg1Var) {
        this.k = qg1Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof gh3) && e77.i(this.k, ((gh3) obj).k);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.k.a);
    }

    @Override // defpackage.sy1
    public final int t(int i, int i2, eh7 eh7Var, lib libVar, int i3) {
        return this.k.a(i2, i);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.k + ")";
    }
}
