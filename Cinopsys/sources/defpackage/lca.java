package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class lca {
    public final h4a a = new h4a(0, new yba[16]);
    public final p3a b = new p3a(10);

    public boolean a(jg8 jg8Var, dh7 dh7Var, q67 q67Var, boolean z) {
        h4a h4aVar = this.a;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < i) {
            ((yba) objArr[i2]).a(jg8Var, dh7Var, q67Var, z);
            i2++;
            z2 = true;
        }
        return z2;
    }

    public void b(q67 q67Var) {
        h4a h4aVar = this.a;
        int i = h4aVar.u;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((yba) h4aVar.q[i]).d.k()) {
                h4aVar.m(i);
            }
        }
    }
}
