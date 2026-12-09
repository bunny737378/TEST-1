package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uag {
    public final byte a;
    public final String b;
    public final String c;
    public final r46 d;

    /* JADX WARN: Multi-variable type inference failed */
    public uag(int i, String str, String str2, r46 r46Var) {
        r46Var.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = r46Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uag)) {
            return false;
        }
        uag uagVar = (uag) obj;
        return this.a == uagVar.a && this.b.equals(uagVar.b) && e77.i(this.c, uagVar.c) && this.d == uagVar.d;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return this.d.hashCode() + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "StoreReplacementModeMapping(playBillingClientMode=" + ((int) this.a) + ", legacyPlayBackendName=" + this.b + ", galaxyBackendName=" + this.c + ", googleReplacementMode=" + this.d + ')';
    }
}
