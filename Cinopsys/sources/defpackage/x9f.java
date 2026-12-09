package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x9f {
    public final wh9 a;
    public final String b;
    public final f8f c;
    public final int d;

    public x9f(wh9 wh9Var, String str, f8f f8fVar, int i) {
        str.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = f8fVar;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9f)) {
            return false;
        }
        x9f x9fVar = (x9f) obj;
        return this.a == x9fVar.a && e77.i(this.b, x9fVar.b) && this.c.equals(x9fVar.c) && this.d == x9fVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "Favorite(type=" + this.a + ", id=" + this.b + ", item=" + this.c + ", fromEnd=" + this.d + ")";
    }
}
