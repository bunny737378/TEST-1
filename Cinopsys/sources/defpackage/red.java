package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class red implements sed {
    public final int a;
    public final int b;

    public red(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof red)) {
            return false;
        }
        red redVar = (red) obj;
        return this.a == redVar.a && this.b == redVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "DaysWatched(active=", ", elapsed=", ")");
    }
}
