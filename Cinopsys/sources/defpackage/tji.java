package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tji implements vk4 {
    public final int a;
    public final int b;
    public final ml4 c;

    public tji(int i, int i2, ml4 ml4Var) {
        this.a = i;
        this.b = i2;
        this.c = ml4Var;
    }

    @Override // defpackage.b30
    public final dxi a(zji zjiVar) {
        return new hh1(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tji) {
            tji tjiVar = (tji) obj;
            if (tjiVar.a == this.a && tjiVar.b == this.b && e77.i(tjiVar.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // defpackage.vk4, defpackage.b30
    public final gxi a(zji zjiVar) {
        return new hh1(this.a, this.b, this.c);
    }
}
