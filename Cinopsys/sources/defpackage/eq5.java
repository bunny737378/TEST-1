package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class eq5 implements oa5 {
    public static final List b = bn1.O(0, 0, 0, 0, 0, 0, 0, 0, 0);
    public final u0 a;

    static {
        bn1.O(2, 1, 0, 2, 1, 0, 2, 1, 0);
    }

    public eq5() {
        b.getClass();
        zv5 zv5Var = t9h.d;
        zv5Var.getClass();
        this.a = zv5Var;
    }

    @Override // defpackage.oa5
    public final c23 a() {
        return new c23();
    }

    @Override // defpackage.oa5
    public final v4b b() {
        u0 u0Var = this.a;
        return new v4b(bn1.N(new lka(bn1.N(new r53(u0Var.a(), u0Var.c())))), mp4.q);
    }

    @Override // defpackage.oa5
    public final u0 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return obj instanceof eq5;
    }

    public final int hashCode() {
        return 40;
    }
}
