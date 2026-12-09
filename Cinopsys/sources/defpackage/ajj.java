package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ajj {
    public final wh9 a;
    public final long b;
    public final vkj c;
    public final int d;
    public final gfj e;

    public ajj(wh9 wh9Var, long j, vkj vkjVar, int i, gfj gfjVar) {
        this.a = wh9Var;
        this.b = j;
        this.c = vkjVar;
        this.d = i;
        this.e = gfjVar;
    }

    public final long a() {
        return this.b;
    }

    public final vkj b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final gfj d() {
        return this.e;
    }

    public final wh9 e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ajj)) {
            return false;
        }
        ajj ajjVar = (ajj) obj;
        return this.a == ajjVar.a && this.b == ajjVar.b && e77.i(this.c, ajjVar.c) && this.d == ajjVar.d && this.e.equals(ajjVar.e);
    }

    public final int hashCode() {
        int iD = bjb.d(this.a.hashCode() * 31, 31, this.b);
        vkj vkjVar = this.c;
        return this.e.hashCode() + bjb.b(this.d, (iD + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "Favorite(type=" + this.a + ", id=" + this.b + ", ids=" + this.c + ", position=" + this.d + ", row=" + this.e + ")";
    }
}
