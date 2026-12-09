package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jvf {
    public final jqb a;
    public final Double b;

    public jvf(jqb jqbVar, Double d) {
        this.a = jqbVar;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jvf)) {
            return false;
        }
        jvf jvfVar = (jvf) obj;
        return this.a == jvfVar.a && e77.i(this.b, jvfVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        return (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
    }

    public final String toString() {
        return "SmartDoubleRangePreset(label=" + this.a + ", from=" + this.b + ", to=null)";
    }
}
