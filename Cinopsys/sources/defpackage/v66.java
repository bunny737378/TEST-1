package defpackage;

import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class v66 {
    public final int a;
    public final u66 b;
    public final r66 c;
    public final Date d;
    public final o2f e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final cvg i;
    public final Integer j;
    public final String k;

    /* JADX WARN: Code duplicated, block: B:12:0x004d  */
    public v66(int i, u66 u66Var, r66 r66Var, Date date, o2f o2fVar, boolean z, boolean z2) {
        String str;
        Integer numValueOf;
        u66Var.getClass();
        r66Var.getClass();
        this.a = i;
        this.b = u66Var;
        this.c = r66Var;
        this.d = date;
        this.e = o2fVar;
        this.f = z;
        this.g = z2;
        String str2 = null;
        if (u66Var instanceof t66) {
            str = ((t66) u66Var).a;
        } else {
            if (!(u66Var instanceof s66)) {
                qp3.c();
                throw null;
            }
            str = "";
        }
        this.h = str;
        this.i = new cvg(new bf0(this, (byte) 17));
        if (!ul8.I(this)) {
            int iOptInt = a().optInt("code");
            numValueOf = iOptInt <= 0 ? null : Integer.valueOf(iOptInt);
        }
        this.j = numValueOf;
        if (!ul8.I(this)) {
            String strOptString = a().optString("message");
            strOptString.getClass();
            if (!xcg.X0(strOptString)) {
                str2 = strOptString;
            }
        }
        this.k = str2;
    }

    public final JSONObject a() {
        return (JSONObject) this.i.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v66)) {
            return false;
        }
        v66 v66Var = (v66) obj;
        return this.a == v66Var.a && e77.i(this.b, v66Var.b) && this.c == v66Var.c && e77.i(this.d, v66Var.d) && e77.i(this.e, v66Var.e) && this.f == v66Var.f && this.g == v66Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31;
        Date date = this.d;
        return Boolean.hashCode(this.g) + tb2.d((this.e.hashCode() + ((iHashCode + (date == null ? 0 : date.hashCode())) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HTTPResult(responseCode=");
        sb.append(this.a);
        sb.append(", payload=");
        sb.append(this.b);
        sb.append(", origin=");
        sb.append(this.c);
        sb.append(", requestDate=");
        sb.append(this.d);
        sb.append(", verificationResult=");
        sb.append(this.e);
        sb.append(", isLoadShedderResponse=");
        sb.append(this.f);
        sb.append(", isFallbackURL=");
        return bvc.l(sb, this.g, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v66(int i, String str, r66 r66Var, Date date, o2f o2fVar, boolean z, boolean z2) {
        this(i, new t66(str), r66Var, date, o2fVar, z, z2);
        r66Var.getClass();
    }
}
