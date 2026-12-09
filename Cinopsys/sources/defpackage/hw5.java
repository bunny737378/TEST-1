package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hw5 {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final float e;

    public hw5(Integer num, String str, String str2, String str3, float f) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw5)) {
            return false;
        }
        hw5 hw5Var = (hw5) obj;
        return this.a.equals(hw5Var.a) && this.b.equals(hw5Var.b) && this.c.equals(hw5Var.c) && this.d.equals(hw5Var.d) && Float.compare(this.e, hw5Var.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GenreLine(key=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", value=");
        tb2.A(sb, this.c, ", spoken=", this.d, ", share=");
        return bvc.k(sb, this.e, ")");
    }
}
