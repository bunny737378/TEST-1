package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q54 extends ry1 {
    public final r54 i;

    public q54(r54 r54Var) {
        this.i = r54Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof q54) && this.i == ((q54) obj).i;
        }
        return true;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return "NotEligible(reason=" + this.i + ")";
    }
}
