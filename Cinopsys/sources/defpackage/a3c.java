package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a3c {
    public static final a3c d = new a3c(0.0f, new ti2(0.0f, 0.0f), 0);
    public final float a;
    public final ti2 b;
    public final int c;

    public a3c(float f, ti2 ti2Var, int i) {
        this.a = f;
        this.b = ti2Var;
        this.c = i;
        if (Float.isNaN(f)) {
            ds.i("current must not be NaN");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3c)) {
            return false;
        }
        a3c a3cVar = (a3c) obj;
        return this.a == a3cVar.a && e77.i(this.b, a3cVar.b) && this.c == a3cVar.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", steps=");
        return bjb.r(sb, this.c, ")");
    }
}
