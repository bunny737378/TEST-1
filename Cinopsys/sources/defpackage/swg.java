package defpackage;

import java.util.AbstractSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class swg {
    public final String a;
    public final Map b;
    public final AbstractSet c;
    public final AbstractSet d;

    public swg(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof swg)) {
            return false;
        }
        swg swgVar = (swg) obj;
        if (!this.a.equals(swgVar.a) || !this.b.equals(swgVar.b) || !this.c.equals(swgVar.c)) {
            return false;
        }
        AbstractSet abstractSet2 = this.d;
        if (abstractSet2 == null || (abstractSet = swgVar.d) == null) {
            return true;
        }
        return abstractSet2.equals(abstractSet);
    }

    public final int hashCode() {
        return this.c.hashCode() + bvc.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(a7e.Q0(ql2.n1(this.b.values(), new y8f((byte) 14))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(a7e.Q0(this.c));
        sb.append("\n            |    indices = {");
        AbstractSet abstractSet = this.d;
        sb.append(a7e.Q0(abstractSet != null ? ql2.n1(abstractSet, new y8f((byte) 16)) : mp4.q));
        sb.append("\n            |}\n        ");
        return ycg.n0(sb.toString());
    }
}
