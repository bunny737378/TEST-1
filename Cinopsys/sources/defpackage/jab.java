package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jab implements xy4 {
    public static final iab Companion = new iab();
    public static final ga7 c = ha7.d;
    public final y9b a;
    public final String b;

    public /* synthetic */ jab(int i, y9b y9bVar, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, hab.a.e());
            throw null;
        }
        this.a = y9bVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jab)) {
            return false;
        }
        jab jabVar = (jab) obj;
        return e77.i(this.a, jabVar.a) && e77.i(this.b, jabVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.xy4
    public final String toString() {
        ga7 ga7Var = c;
        ga7Var.getClass();
        return ga7Var.c(Companion.serializer(), this);
    }
}
