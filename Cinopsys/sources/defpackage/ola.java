package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ola {
    public final ila a;
    public final Map b;
    public final mla c;
    public final nla d;

    public ola(ila ilaVar, Map map, mla mlaVar, nla nlaVar) {
        this.a = ilaVar;
        this.b = map;
        this.c = mlaVar;
        this.d = nlaVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ola) && new qla(this).equals(new qla((ola) obj));
    }

    public final int hashCode() {
        return new qla(this).hashCode();
    }

    public final String toString() {
        return "<Offerings\n current: " + this.a + "\nall:  " + this.b + ",\nplacements: " + this.c + ",\ntargeting: " + this.d + "\n>";
    }
}
