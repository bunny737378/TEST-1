package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class j5g {
    public static final g5g Companion = new g5g();
    public final i5g a;
    public final zb7 b;

    public /* synthetic */ j5g(int i, i5g i5gVar, zb7 zb7Var) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, f5g.a.e());
            throw null;
        }
        this.a = i5gVar;
        this.b = zb7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5g)) {
            return false;
        }
        j5g j5gVar = (j5g) obj;
        return this.a == j5gVar.a && e77.i(this.b, j5gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StateDeclaration(type=" + this.a + ", defaultValue=" + this.b + ')';
    }
}
