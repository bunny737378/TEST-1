package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e10 {
    public final kg2 a;
    public final Object b;

    public e10(fsf fsfVar) {
        kg2 kg2VarA = r1d.a(fsfVar.getClass());
        Object obj = fsfVar.a;
        this.a = kg2VarA;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e10)) {
            return false;
        }
        e10 e10Var = (e10) obj;
        return this.a.equals(e10Var.a) && e77.i(this.b, e10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimatedSceneKey(clazz=" + this.a + ", key=" + this.b + ")";
    }
}
