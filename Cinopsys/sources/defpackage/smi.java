package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class smi {
    public static final rmi Companion = new rmi();
    public static final zj7[] c;
    public final Map a;
    public final Map b;

    static {
        wwh wwhVar = new wwh((byte) 23);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, wwhVar), e77.H(ip7Var, new wwh((byte) 24))};
    }

    public /* synthetic */ smi(int i, Map map, Map map2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, qmi.a.e());
            throw null;
        }
        this.a = map;
        this.b = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof smi)) {
            return false;
        }
        smi smiVar = (smi) obj;
        return e77.i(this.a, smiVar.a) && e77.i(this.b, smiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "VariableConfig(variableCompatibilityMap=" + this.a + ", functionCompatibilityMap=" + this.b + ')';
    }
}
