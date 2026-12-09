package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class axd {
    public final ew0 a;
    public final gw0 b;
    public final rpf c;

    public axd(ew0 ew0Var, gw0 gw0Var, rpf rpfVar) {
        this.a = ew0Var;
        this.b = gw0Var;
        this.c = rpfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof axd)) {
            return false;
        }
        axd axdVar = (axd) obj;
        return this.a == axdVar.a && this.b == axdVar.b && this.c == axdVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SeasonDetailBackendDeps(binder=" + this.a + ", backendCapabilities=" + this.b + ", simklTokenManager=" + this.c + ")";
    }
}
