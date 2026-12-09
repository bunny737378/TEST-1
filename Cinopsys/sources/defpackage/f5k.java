package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f5k {
    public final Integer a;
    public final int b;

    public f5k(int i, Integer num) {
        this.a = num;
        this.b = i;
    }

    public final int a() {
        Integer num = this.a;
        return num != null ? num.intValue() : this.b;
    }

    public final boolean b() {
        Integer num = this.a;
        if (num == null || num == null) {
            return false;
        }
        return this.b == num.intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5k)) {
            return false;
        }
        f5k f5kVar = (f5k) obj;
        return e77.i(this.a, f5kVar.a) && this.b == f5kVar.b;
    }

    public final int hashCode() {
        Integer num = this.a;
        return Integer.hashCode(this.b) + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "WetrakrWalked(itemCount=" + this.a + ", rows=" + this.b + ")";
    }
}
