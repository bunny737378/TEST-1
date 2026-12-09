package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ni {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ni(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni)) {
            return false;
        }
        ni niVar = (ni) obj;
        return this.a == niVar.a && this.b == niVar.b && this.c == niVar.c && this.d == niVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return cg5.p(cg5.s(this.a, this.b, "AddItemsOutcome(added=", ", alreadyThere=", ", overLimit="), this.c, ", failed=", this.d, ")");
    }
}
