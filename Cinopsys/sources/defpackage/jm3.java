package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jm3 {
    public final plc a;
    public final boolean b;

    public jm3(plc plcVar, boolean z) {
        this.a = plcVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jm3) {
            jm3 jm3Var = (jm3) obj;
            if (jm3Var.a.equals(this.a) && jm3Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
