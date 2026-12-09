package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class l1b {
    public static final j1b Companion = new j1b();
    public static final l1b e = new l1b();
    public final double a;
    public final double b;
    public final double c;
    public final double d;

    public /* synthetic */ l1b(int i, double d, double d2, double d3, double d4) {
        if ((i & 1) == 0) {
            this.a = 0.0d;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = 0.0d;
        } else {
            this.b = d2;
        }
        if ((i & 4) == 0) {
            this.c = 0.0d;
        } else {
            this.c = d3;
        }
        if ((i & 8) == 0) {
            this.d = 0.0d;
        } else {
            this.d = d4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1b)) {
            return false;
        }
        l1b l1bVar = (l1b) obj;
        return Double.compare(this.a, l1bVar.a) == 0 && Double.compare(this.b, l1bVar.b) == 0 && Double.compare(this.c, l1bVar.c) == 0 && Double.compare(this.d, l1bVar.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.b) + (Double.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Padding(top=" + this.a + ", bottom=" + this.b + ", leading=" + this.c + ", trailing=" + this.d + ')';
    }

    public l1b() {
        this.a = 0.0d;
        this.b = 0.0d;
        this.c = 0.0d;
        this.d = 0.0d;
    }
}
