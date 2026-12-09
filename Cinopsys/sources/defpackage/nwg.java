package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nwg {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public nwg(String str, String str2, String str3, List list, List list2) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nwg)) {
            return false;
        }
        nwg nwgVar = (nwg) obj;
        if (e77.i(this.a, nwgVar.a) && e77.i(this.b, nwgVar.b) && e77.i(this.c, nwgVar.c) && this.d.equals(nwgVar.d)) {
            return this.e.equals(nwgVar.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.f(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String strC0 = z6e.c0(ql2.m1(this.d));
        String strB0 = z6e.b0(ql2.m1(this.e));
        StringBuilder sbT = tb2.t("\n                |ForeignKey {\n                |   referenceTable = '", this.a, "',\n                |   onDelete = '", this.b, "',\n                |   onUpdate = '");
        tb2.A(sbT, this.c, "',\n                |   columnNames = {", strC0, "\n                |   referenceColumnNames = {");
        sbT.append(strB0);
        sbT.append("\n                |}\n            ");
        return ycg.l0(ycg.n0(sbT.toString()), "    ");
    }
}
