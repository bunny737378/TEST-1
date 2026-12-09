package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pwg {
    public final String a;
    public final boolean b;
    public final List c;
    public final List d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public pwg(String str, boolean z, List list, List list2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                list2.add("ASC");
            }
        }
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pwg) {
            pwg pwgVar = (pwg) obj;
            String str = pwgVar.a;
            if (this.b == pwgVar.b && this.c.equals(pwgVar.c) && e77.i(this.d, pwgVar.d)) {
                String str2 = this.a;
                return edg.E0(str2, "index_", false) ? edg.E0(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return this.d.hashCode() + bjb.f((((edg.E0(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.b ? 1 : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        return ycg.l0(ycg.n0("\n                |Index {\n                |   name = '" + this.a + "',\n                |   unique = '" + this.b + "',\n                |   columns = {" + z6e.c0(this.c) + "\n                |   orders = {" + z6e.b0(this.d) + "\n                |}\n            "), "    ");
    }
}
