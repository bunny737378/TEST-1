package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mf9 {
    public final mx6 a;
    public final mx6 b;
    public final int c;

    public mf9(mx6 mx6Var, mx6 mx6Var2, int i) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = mx6Var;
        this.b = mx6Var2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf9)) {
            return false;
        }
        mf9 mf9Var = (mf9) obj;
        return e77.i(this.a, mf9Var.a) && e77.i(this.b, mf9Var.b) && this.c == mf9Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fk2.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSentiments(good=");
        sb.append(this.a);
        sb.append(", bad=");
        sb.append(this.b);
        sb.append(", commentCount=");
        return bjb.r(sb, this.c, ")");
    }
}
