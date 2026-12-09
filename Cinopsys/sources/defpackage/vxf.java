package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vxf {
    public final jqb a;
    public final Integer b;
    public final Integer c;
    public final Integer d;

    public vxf(jqb jqbVar, Integer num, Integer num2, Integer num3) {
        jqbVar.getClass();
        this.a = jqbVar;
        this.b = num;
        this.c = num2;
        this.d = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vxf)) {
            return false;
        }
        vxf vxfVar = (vxf) obj;
        return this.a == vxfVar.a && e77.i(this.b, vxfVar.b) && e77.i(this.c, vxfVar.c) && e77.i(this.d, vxfVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmartRangePreset(label=");
        sb.append(this.a);
        sb.append(", labelArg=");
        sb.append(this.b);
        sb.append(", from=");
        return fk2.o(sb, this.c, ", to=", this.d, ")");
    }
}
