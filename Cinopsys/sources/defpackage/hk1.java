package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hk1 {
    public final y76 a;

    public hk1(y76 y76Var) {
        this.a = y76Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hk1) && this.a.equals(((hk1) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "BlurConfiguration(style=" + this.a + ", performanceMode=null)";
    }
}
