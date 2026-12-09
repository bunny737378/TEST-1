package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kf7 implements Comparable {
    public static final kf7 t = new kf7();
    public final int q = 132117;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        kf7 kf7Var = (kf7) obj;
        kf7Var.getClass();
        return this.q - kf7Var.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        kf7 kf7Var = obj instanceof kf7 ? (kf7) obj : null;
        return kf7Var != null && this.q == kf7Var.q;
    }

    public final int hashCode() {
        return this.q;
    }

    public final String toString() {
        return "2.4.21";
    }
}
