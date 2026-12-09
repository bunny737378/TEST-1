package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class maa {
    public final int a;
    public final long b;
    public final long c;
    public final v9a d;
    public final x1g e;
    public final obd f;

    public maa(int i, long j, long j2, v9a v9aVar, x1g x1gVar, obd obdVar) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = v9aVar;
        this.e = x1gVar;
        this.f = obdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof maa)) {
            return false;
        }
        maa maaVar = (maa) obj;
        return this.a == maaVar.a && this.b == maaVar.b && this.c == maaVar.c && e77.i(this.d, maaVar.d) && e77.i(this.e, maaVar.e) && e77.i(this.f, maaVar.f);
    }

    public final int hashCode() {
        int iF = bvc.f(bjb.d(bjb.d(this.a * 31, 31, this.b), 31, this.c), 31, this.d.a);
        x1g x1gVar = this.e;
        int iHashCode = (iF + (x1gVar == null ? 0 : x1gVar.hashCode())) * 31;
        obd obdVar = this.f;
        return iHashCode + (obdVar != null ? obdVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkResponse(code=");
        sb.append(this.a);
        sb.append(", requestMillis=");
        sb.append(this.b);
        bjb.B(sb, ", responseMillis=", this.c, ", headers=");
        sb.append(this.d);
        sb.append(", body=");
        sb.append(this.e);
        sb.append(", delegate=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
