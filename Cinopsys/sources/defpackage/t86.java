package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class t86 {
    public final s76 a;
    public final j56 b;
    public final long c;
    public final long d;
    public final float[] e;

    public t86(s76 s76Var, j56 j56Var, long j, float[] fArr, long j2) {
        this.a = s76Var;
        this.b = j56Var;
        this.c = j;
        this.d = j2;
        this.e = Arrays.copyOf(fArr, fArr.length);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t86)) {
            return false;
        }
        t86 t86Var = (t86) obj;
        return this.a == t86Var.a && this.b == t86Var.b && this.c == t86Var.c && Arrays.equals(this.e, t86Var.e) && ysf.a(this.d, t86Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((Arrays.hashCode(this.e) + bjb.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c)) * 31);
    }
}
