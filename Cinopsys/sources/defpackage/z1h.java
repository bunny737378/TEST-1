package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z1h {
    public final pg1 a;
    public final pg1 b;

    public z1h(int i) {
        pg1 pg1Var = xe8.G;
        this.a = pg1Var;
        this.b = pg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1h)) {
            return false;
        }
        z1h z1hVar = (z1h) obj;
        return e77.i(this.a, z1hVar.a) && e77.i(this.b, z1hVar.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + fk2.b(this.a.a, 38347, 31);
    }

    public final String toString() {
        return "Cutout(isAlwaysMinimized=false, minimizedAlignment=" + this.a + ", expandedAlignment=" + this.b + ")";
    }
}
