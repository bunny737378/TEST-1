package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v07 implements w07 {
    public final int a;
    public final String b;
    public final Integer c;

    public v07(int i, String str, Integer num) {
        this.a = i;
        this.b = str;
        this.c = num;
    }

    @Override // defpackage.w07
    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v07)) {
            return false;
        }
        v07 v07Var = (v07) obj;
        return this.a == v07Var.a && e77.i(this.b, v07Var.b) && e77.i(this.c, v07Var.c);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        return iE + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return fk2.n(tb2.s("Text(labelRes=", this.a, ", value=", this.b, ", valueRes="), this.c, ")");
    }
}
