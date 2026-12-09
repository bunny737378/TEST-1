package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class jra {
    public final int a;
    public final int b;

    public /* synthetic */ jra(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        cvfVar.a(hj2Var.b(0));
    }

    public nu5 b(hj2 hj2Var) {
        return null;
    }

    public final String toString() {
        String strD = r1d.a(getClass()).d();
        return strD == null ? "" : strD;
    }

    public jra(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
