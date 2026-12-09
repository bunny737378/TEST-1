package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wy6 implements fgk, sa3 {
    public Integer a;
    public Integer b;

    public wy6(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }

    @Override // defpackage.fgk
    public final Integer A() {
        return this.b;
    }

    @Override // defpackage.sa3
    public final Object a() {
        return new wy6(this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wy6)) {
            return false;
        }
        wy6 wy6Var = (wy6) obj;
        return e77.i(this.a, wy6Var.a) && e77.i(this.b, wy6Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // defpackage.fgk
    public final void i(Integer num) {
        this.b = num;
    }

    @Override // defpackage.fgk
    public final Integer n() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Object obj = this.a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append('-');
        Integer num = this.b;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }

    @Override // defpackage.fgk
    public final void x(Integer num) {
        this.a = num;
    }
}
