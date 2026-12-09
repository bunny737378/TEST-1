package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vie {
    public static final uie Companion = new uie();
    public final bn2 a;
    public final double b;
    public final double c;
    public final double d;

    public /* synthetic */ vie(int i, bn2 bn2Var, double d, double d2, double d3) {
        if (15 != (i & 15)) {
            n7b.c0(i, 15, tie.a.e());
            throw null;
        }
        this.a = bn2Var;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vie)) {
            return false;
        }
        vie vieVar = (vie) obj;
        return e77.i(this.a, vieVar.a) && Double.compare(this.b, vieVar.b) == 0 && Double.compare(this.c, vieVar.c) == 0 && Double.compare(this.d, vieVar.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.b) + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shadow(color=" + this.a + ", radius=" + this.b + ", x=" + this.c + ", y=" + this.d + ')';
    }
}
