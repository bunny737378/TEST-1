package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bmd extends cmd {
    public final hai a;

    public bmd(hai haiVar) {
        haiVar.getClass();
        this.a = haiVar;
    }

    @Override // defpackage.cmd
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
        return (obj instanceof bmd) && e77.i(this.a, ((bmd) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Show(show=" + this.a + ")";
    }
}
