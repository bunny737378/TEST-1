package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c0e {
    public static final b0e Companion = new b0e();
    public final int a;
    public final int b;

    public /* synthetic */ c0e(int i, int i2, int i3) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0e)) {
            return false;
        }
        c0e c0eVar = (c0e) obj;
        return this.a == c0eVar.a && this.b == c0eVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "SeasonStats(ratings=", ", comments=", ")");
    }
}
