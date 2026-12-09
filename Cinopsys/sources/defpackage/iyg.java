package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class iyg {
    public a85[] a;
    public boolean b;
    public short c;
    public Object d;

    public static iyg b() {
        iyg iygVar = new iyg();
        iygVar.b = true;
        iygVar.c = (short) 0;
        return iygVar;
    }

    public final iyg a() {
        ual.j("execute parameter required", ((c3d) this.d) != null);
        a85[] a85VarArr = this.a;
        boolean z = this.b;
        short s = this.c;
        iyg iygVar = new iyg();
        iygVar.d = this;
        iygVar.a = a85VarArr;
        boolean z2 = false;
        if (a85VarArr != null && z) {
            z2 = true;
        }
        iygVar.b = z2;
        iygVar.c = s;
        return iygVar;
    }
}
