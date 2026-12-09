package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qd3 {
    public final String a;
    public final String b;
    public final boolean c;
    public final qub d;
    public final boolean e;
    public final ev6 f;
    public final String g;

    public qd3(String str, String str2, boolean z, qub qubVar, boolean z2, ev6 ev6Var, String str3) {
        qubVar.getClass();
        ev6Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = qubVar;
        this.e = z2;
        this.f = ev6Var;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd3)) {
            return false;
        }
        qd3 qd3Var = (qd3) obj;
        return e77.i(this.a, qd3Var.a) && e77.i(this.b, qd3Var.b) && this.c == qd3Var.c && this.d == qd3Var.d && this.e == qd3Var.e && e77.i(this.f, qd3Var.f) && e77.i(this.g, qd3Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.f.hashCode() + tb2.d((this.d.hashCode() + tb2.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.c)) * 31, 31, this.e)) * 31;
        String str3 = this.g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CoverEditorState(shownUrl=", this.a, ", serviceCoverName=", this.b, ", canRemove=");
        sbT.append(this.c);
        sbT.append(", rule=");
        sbT.append(this.d);
        sbT.append(", canAdjust=");
        sbT.append(this.e);
        sbT.append(", placement=");
        sbT.append(this.f);
        sbT.append(", chosenUrl=");
        return tb2.q(sbT, this.g, ")");
    }
}
