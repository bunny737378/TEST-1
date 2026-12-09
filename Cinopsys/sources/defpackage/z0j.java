package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z0j {
    public final int a;
    public final boolean b;

    public z0j(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0j)) {
            return false;
        }
        z0j z0jVar = (z0j) obj;
        return this.a == z0jVar.a && this.b == z0jVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "WalkOutcome(count=" + this.a + ", complete=" + this.b + ")";
    }
}
