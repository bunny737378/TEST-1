package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w9h implements y9h {
    public final int a;
    public final int b;

    public w9h(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w9h)) {
            return false;
        }
        w9h w9hVar = (w9h) obj;
        return this.a == w9hVar.a && this.b == w9hVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "Monthly(year=", ", month=", ")");
    }
}
