package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l9h {
    public final int a;
    public final int b;

    public l9h(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l9h)) {
            return false;
        }
        l9h l9hVar = (l9h) obj;
        return this.a == l9hVar.a && this.b == l9hVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "TimeBucket(bucket=", ", count=", ")");
    }
}
