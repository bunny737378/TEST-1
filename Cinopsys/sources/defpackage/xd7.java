package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xd7 {
    public static final xd7 e = new xd7(0, 0, 0, 127);
    public final int a;
    public final Boolean b;
    public final int c;
    public final int d;

    public xd7(int i, int i2, int i3, int i4) {
        Boolean bool = Boolean.FALSE;
        i = (i4 & 1) != 0 ? -1 : i;
        bool = (i4 & 2) != 0 ? null : bool;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? -1 : i3;
        this.a = i;
        this.b = bool;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        int i = this.d;
        qw6 qw6Var = new qw6(i);
        if (i == -1) {
            qw6Var = null;
        }
        if (qw6Var != null) {
            return qw6Var.a;
        }
        return 1;
    }

    public final ww6 b(boolean z) {
        int i = this.a;
        wd7 wd7Var = new wd7(i);
        if (i == -1) {
            wd7Var = null;
        }
        int i2 = wd7Var != null ? wd7Var.a : 0;
        Boolean bool = this.b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i3 = this.c;
        yd7 yd7Var = i3 != 0 ? new yd7(i3) : null;
        return new ww6(z, i2, zBooleanValue, yd7Var != null ? yd7Var.a : 1, a(), pd8.u);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xd7)) {
            return false;
        }
        xd7 xd7Var = (xd7) obj;
        return this.a == xd7Var.a && e77.i(this.b, xd7Var.b) && this.c == xd7Var.c && this.d == xd7Var.d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.b;
        return bjb.b(this.d, bjb.b(this.c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 29791);
    }

    public final String toString() {
        String strA = wd7.a(this.a);
        String strA2 = yd7.a(this.c);
        String strA3 = qw6.a(this.d);
        StringBuilder sb = new StringBuilder("KeyboardOptions(capitalization=");
        sb.append(strA);
        sb.append(", autoCorrectEnabled=");
        sb.append(this.b);
        sb.append(", keyboardType=");
        return cg5.r(sb, strA2, ", imeAction=", strA3, ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)");
    }
}
