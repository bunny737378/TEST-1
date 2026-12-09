package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uwf extends vwf {
    public final hai a;

    public uwf(hai haiVar) {
        haiVar.getClass();
        this.a = haiVar;
    }

    @Override // defpackage.vwf
    public final String a() {
        return bjb.C(this.a.c.a, "s_");
    }

    public final hai b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uwf) && e77.i(this.a, ((uwf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Show(show=" + this.a + ")";
    }
}
