package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uy0 {
    public final p8f a;
    public final ehj b;
    public final hp8 c;
    public final cn3 d;

    public uy0(p8f p8fVar, ehj ehjVar, hp8 hp8Var, cn3 cn3Var) {
        p8fVar.getClass();
        ehjVar.getClass();
        hp8Var.getClass();
        cn3Var.getClass();
        this.a = p8fVar;
        this.b = ehjVar;
        this.c = hp8Var;
        this.d = cn3Var;
    }

    public static xy0 a(int i, int i2, long j, boolean z) {
        gu3 gu3Var = gu3.a;
        Integer numValueOf = (j > gu3.A() / 1000 || z) ? Integer.valueOf(i2 - zsk.u(i, 0, i2)) : null;
        return new xy0(i2, numValueOf, numValueOf != null ? Long.valueOf(j) : null, z);
    }
}
