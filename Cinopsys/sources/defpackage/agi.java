package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class agi {
    public final b40 a;
    public final ana b;

    public agi(b40 b40Var, ana anaVar) {
        this.a = b40Var;
        this.b = anaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agi)) {
            return false;
        }
        agi agiVar = (agi) obj;
        return e77.i(this.a, agiVar.a) && this.b.equals(agiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.b + ")";
    }
}
