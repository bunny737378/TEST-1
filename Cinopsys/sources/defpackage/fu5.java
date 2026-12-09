package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class fu5 extends hx1 implements eu5, xc7, qt5 {
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public fu5(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.y = i;
    }

    @Override // defpackage.eu5
    public final int d() {
        return this.y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    public final boolean equals(Object obj) {
        ?? r2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof fu5) {
            fu5 fu5Var = (fu5) obj;
            return this.v.equals(fu5Var.v) && this.w.equals(fu5Var.w) && e77.i(this.t, fu5Var.t) && e().equals(fu5Var.e());
        }
        if (!(obj instanceof fu5)) {
            return false;
        }
        xc7 xc7Var = this.q;
        if (xc7Var == null) {
            c();
            this.q = this;
            this = this;
        } else {
            r2 = xc7Var;
        }
        return obj.equals(r2);
    }

    public final int hashCode() {
        e();
        return this.w.hashCode() + bjb.e(e().hashCode() * 31, 31, this.v);
    }

    public final String toString() {
        xc7 xc7Var = this.q;
        if (xc7Var == null) {
            c();
            this.q = this;
            xc7Var = this;
        }
        if (xc7Var != this) {
            return xc7Var.toString();
        }
        String str = this.v;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : lra.p("function ", str, " (Kotlin reflection is not available)");
    }

    public fu5(int i, Class cls, String str, String str2, int i2) {
        this(i, gx1.q, cls, str, str2, i2);
    }
}
