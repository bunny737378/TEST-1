package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aki {
    public final kg2 a;
    public final boolean b;
    public final eki c;

    public aki(kg2 kg2Var, boolean z, eki ekiVar) {
        this.a = kg2Var;
        this.b = z;
        this.c = ekiVar;
        if (z || ekiVar == null || (ekiVar.c & 1) == 0) {
            return;
        }
        vbd.r(ekiVar, " must have isNullable set to true", "TypeInfo for nullable kotlinType ");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aki)) {
            return false;
        }
        aki akiVar = (aki) obj;
        eki ekiVar = akiVar.c;
        if (this.b != akiVar.b) {
            return false;
        }
        eki ekiVar2 = this.c;
        return (ekiVar2 == null && ekiVar == null) ? this.a.equals(akiVar.a) : e77.i(ekiVar2, ekiVar);
    }

    public final int hashCode() {
        eki ekiVar = this.c;
        return Boolean.hashCode(this.b) + ((ekiVar != null ? ekiVar.hashCode() : this.a.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.c;
        if (obj == null) {
            obj = this.a;
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
