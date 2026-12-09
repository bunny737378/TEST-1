package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class doe {
    public final int a;
    public final int b;
    public final int c;

    public doe(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof doe)) {
            return false;
        }
        doe doeVar = (doe) obj;
        return this.a == doeVar.a && this.b == doeVar.b && this.c == doeVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "SharedAddOutcome(added=", ", overLimit=", ", failed="), this.c, ")");
    }
}
