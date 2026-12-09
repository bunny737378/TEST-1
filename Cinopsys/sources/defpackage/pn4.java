package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class pn4 extends bo4 {
    public vx5 d;
    public tm e;

    public pn4() {
        super(3);
        this.d = tx5.a;
        this.e = tm.c;
    }

    @Override // defpackage.on4
    public final on4 a() {
        pn4 pn4Var = new pn4();
        pn4Var.d = this.d;
        pn4Var.e = this.e;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((on4) obj).a());
        }
        pn4Var.c.addAll(arrayList2);
        return pn4Var;
    }

    @Override // defpackage.on4
    public final vx5 b() {
        return this.d;
    }

    @Override // defpackage.on4
    public final void c(vx5 vx5Var) {
        this.d = vx5Var;
    }

    public final String toString() {
        return "EmittableBox(modifier=" + this.d + ", contentAlignment=" + this.e + "children=[\n" + d() + "\n])";
    }
}
