package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class m88 extends pzi {
    public static final l88 d = new l88();
    public final j2g b = new j2g(0);
    public boolean c = false;

    @Override // defpackage.pzi
    public final void d() {
        j2g j2gVar = this.b;
        int i = j2gVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            k88 k88Var = (k88) j2gVar.d(i2);
            kjk kjkVar = k88Var.l;
            kjkVar.c();
            kjkVar.c = true;
            lbb lbbVar = k88Var.n;
            if (lbbVar != null) {
                k88Var.h(lbbVar);
            }
            k88 k88Var2 = kjkVar.a;
            if (k88Var2 == null) {
                ds.r("No listener register");
                return;
            }
            if (k88Var2 != k88Var) {
                ds.i("Attempting to unregister the wrong listener");
                return;
            }
            kjkVar.a = null;
            kjkVar.d = true;
            kjkVar.b = false;
            kjkVar.c = false;
            kjkVar.e = false;
        }
        int i3 = j2gVar.u;
        Object[] objArr = j2gVar.t;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        j2gVar.u = 0;
    }
}
