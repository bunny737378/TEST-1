package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bvj {
    public final String a;
    public final int b;
    public final int c;

    public bvj(int i, int i2, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bvj)) {
            return false;
        }
        bvj bvjVar = (bvj) obj;
        return this.a.equals(bvjVar.a) && this.b == bvjVar.b && this.c == bvjVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("StoredScore(key=", this.b, this.a, ", whole=", ", count="), this.c, ")");
    }
}
