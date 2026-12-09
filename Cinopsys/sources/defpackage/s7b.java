package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class s7b implements w2d {
    public final Set q;
    public final h4a t = new h4a(0, new x2d[16]);

    public s7b(Set set) {
        this.q = set;
    }

    public final h4a b() {
        return this.t;
    }

    @Override // defpackage.w2d
    public final void e() {
        h4a h4aVar = this.t;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            w2d w2dVarA = ((x2d) objArr[i2]).a();
            this.q.remove(w2dVarA);
            w2dVarA.e();
        }
    }

    @Override // defpackage.w2d
    public final void a() {
    }

    @Override // defpackage.w2d
    public final void d() {
    }
}
