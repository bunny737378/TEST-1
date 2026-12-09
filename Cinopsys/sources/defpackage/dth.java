package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dth {
    public final int a;
    public final int b;
    public final int c;

    public dth(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dth)) {
            return false;
        }
        dth dthVar = (dth) obj;
        return this.a == dthVar.a && this.b == dthVar.b && this.c == dthVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "Stats(shows=", ", episodes=", ", skipped="), this.c, ")");
    }

    public /* synthetic */ dth() {
        this(0, 0, 0);
    }
}
