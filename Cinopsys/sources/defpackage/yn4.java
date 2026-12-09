package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class yn4 extends bo4 {
    public long d;
    public wtf e;

    public yn4() {
        super(3);
        this.d = 9205357640488583168L;
        this.e = vtf.a;
    }

    @Override // defpackage.on4
    public final on4 a() {
        yn4 yn4Var = new yn4();
        yn4Var.d = this.d;
        yn4Var.e = this.e;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((on4) obj).a());
        }
        yn4Var.c.addAll(arrayList2);
        return yn4Var;
    }

    @Override // defpackage.on4
    public final vx5 b() {
        vx5 vx5VarB;
        on4 on4Var = (on4) ql2.l1(this.c);
        return (on4Var == null || (vx5VarB = on4Var.b()) == null) ? a7e.K0(tx5.a) : vx5VarB;
    }

    @Override // defpackage.on4
    public final void c(vx5 vx5Var) {
        throw new IllegalAccessError("You cannot set the modifier of an EmittableSizeBox");
    }

    public final String toString() {
        return "EmittableSizeBox(size=" + ((Object) ff4.c(this.d)) + ", sizeMode=" + this.e + ", children=[\n" + d() + "\n])";
    }
}
