package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j7d implements n7d {
    public final kcc a;
    public final int b;
    public final int c;

    public j7d(kcc kccVar, int i, int i2) {
        this.a = kccVar;
        this.b = i;
        this.c = i2;
    }

    public final int a() {
        return this.b;
    }

    public final kcc b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7d)) {
            return false;
        }
        j7d j7dVar = (j7d) obj;
        return this.a == j7dVar.a && this.b == j7dVar.b && this.c == j7dVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveItem(scope=");
        sb.append(this.a);
        sb.append(", fromIndex=");
        sb.append(this.b);
        sb.append(", toIndex=");
        return bjb.r(sb, this.c, ")");
    }
}
