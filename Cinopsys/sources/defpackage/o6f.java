package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o6f {
    public final int a;
    public final int b;
    public final ea8 c;
    public final o9f d;

    public o6f(int i, int i2, ea8 ea8Var, o9f o9fVar) {
        this.a = i;
        this.b = i2;
        this.c = ea8Var;
        this.d = o9fVar;
    }

    public final ea8 a() {
        return this.c;
    }

    public final o9f b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o6f)) {
            return false;
        }
        o6f o6fVar = (o6f) obj;
        return this.a == o6fVar.a && this.b == o6fVar.b && this.c.equals(o6fVar.c) && this.d.equals(o6fVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.q.hashCode() + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "Quadruple(season=", ", episode=", ", airdate=");
        sbS.append(this.c);
        sbS.append(", ep=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
