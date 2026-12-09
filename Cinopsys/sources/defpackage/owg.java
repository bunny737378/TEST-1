package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class owg {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public owg(String str, String str2, String str3, List list, List list2) {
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
        if (!(obj instanceof owg)) {
            return false;
        }
        owg owgVar = (owg) obj;
        if (e77.i(this.a, owgVar.a) && e77.i(this.b, owgVar.b) && e77.i(this.c, owgVar.c) && this.d.equals(owgVar.d)) {
            return this.e.equals(owgVar.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.f(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(this.a);
        sb.append("',\n            |   onDelete = '");
        sb.append(this.b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(this.c);
        sb.append("',\n            |   columnNames = {");
        ycg.l0(ql2.R0(ql2.m1(this.d), ",", null, null, null, 62), "    ");
        ycg.l0("},", "    ");
        woi woiVar = woi.a;
        sb.append(woiVar);
        sb.append("\n            |   referenceColumnNames = {");
        ycg.l0(ql2.R0(ql2.m1(this.e), ",", null, null, null, 62), "    ");
        ycg.l0(" }", "    ");
        sb.append(woiVar);
        sb.append("\n            |}\n        ");
        return ycg.l0(ycg.n0(sb.toString()), "    ");
    }
}
