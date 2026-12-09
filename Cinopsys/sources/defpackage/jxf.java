package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class jxf implements kxf {
    public final bxf a;
    public final ArrayList b;

    public jxf(bxf bxfVar, ArrayList arrayList) {
        this.a = bxfVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jxf)) {
            return false;
        }
        jxf jxfVar = (jxf) obj;
        return this.a == jxfVar.a && this.b.equals(jxfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Values(field=" + this.a + ", values=" + this.b + ")";
    }
}
