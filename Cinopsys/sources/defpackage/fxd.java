package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fxd {
    public final zsg a;
    public final p57 b;
    public final l0f c;

    public fxd(zsg zsgVar, p57 p57Var, l0f l0fVar) {
        this.a = zsgVar;
        this.b = p57Var;
        this.c = l0fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fxd)) {
            return false;
        }
        fxd fxdVar = (fxd) obj;
        return this.a == fxdVar.a && this.b == fxdVar.b && this.c == fxdVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SeasonDetailPreferences(syncPreferencesManager=" + this.a + ", integrationPreferencesManager=" + this.b + ", showPreferencesManager=" + this.c + ")";
    }
}
