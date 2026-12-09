package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mc7 extends jc7 {
    public final List l;
    public final int m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc7(ha7 ha7Var, pb7 pb7Var, i9e i9eVar) {
        super(ha7Var, pb7Var, i9eVar, (String) null, 24);
        ha7Var.getClass();
        i9eVar.getClass();
        List listY1 = ql2.y1(pb7Var.q.keySet());
        this.l = listY1;
        this.m = listY1.size() << 1;
        this.n = -1;
    }

    @Override // defpackage.jc7, defpackage.c2
    public final wa7 G(String str) {
        str.getClass();
        return this.n % 2 == 0 ? xa7.b(str) : (wa7) jk8.R(str, this.f);
    }

    @Override // defpackage.jc7, defpackage.c2
    public final String S(i9e i9eVar, int i) {
        i9eVar.getClass();
        return (String) this.l.get(i / 2);
    }

    @Override // defpackage.c2, defpackage.h13
    public final void a(i9e i9eVar) {
        i9eVar.getClass();
    }

    @Override // defpackage.jc7, defpackage.h13
    public final int k(i9e i9eVar) {
        i9eVar.getClass();
        int i = this.n;
        if (i >= this.m - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.n = i2;
        return i2;
    }
}
