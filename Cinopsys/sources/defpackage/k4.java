package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k4 {
    public final String a;
    public final qt5 b;

    public k4(String str, qt5 qt5Var) {
        this.a = str;
        this.b = qt5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) obj;
        return e77.i(this.a, k4Var.a) && e77.i(this.b, k4Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        qt5 qt5Var = this.b;
        return iHashCode + (qt5Var != null ? qt5Var.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.a + ", action=" + this.b + ")";
    }
}
