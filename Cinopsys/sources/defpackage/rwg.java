package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class rwg {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public rwg(String str, Map map, Set set, Set set2) {
        str.getClass();
        map.getClass();
        set.getClass();
        this.a = str;
        this.b = map;
        this.c = set;
        this.d = set2;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rwg)) {
            return false;
        }
        rwg rwgVar = (rwg) obj;
        if (!e77.i(this.a, rwgVar.a) || !e77.i(this.b, rwgVar.b) || !e77.i(this.c, rwgVar.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = rwgVar.d) == null) {
            return true;
        }
        return e77.i(set2, set);
    }

    public final int hashCode() {
        return this.c.hashCode() + bvc.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strS = z6e.S(ql2.n1(this.b.values(), new y8f((byte) 13)));
        String strS2 = z6e.S(this.c);
        Set set = this.d;
        String strS3 = z6e.S(set != null ? ql2.n1(set, new y8f((byte) 15)) : mp4.q);
        StringBuilder sbT = tb2.t("\n            |TableInfo {\n            |    name = '", this.a, "',\n            |    columns = {", strS, "\n            |    foreignKeys = {");
        sbT.append(strS2);
        sbT.append("\n            |    indices = {");
        sbT.append(strS3);
        sbT.append("\n            |}\n        ");
        return ycg.n0(sbT.toString());
    }
}
