package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class rn4 extends bo4 {
    public vx5 d;
    public int e;
    public byte f;

    public rn4() {
        super(3);
        this.d = tx5.a;
        this.e = 0;
        this.f = (byte) 0;
    }

    @Override // defpackage.on4
    public final on4 a() {
        rn4 rn4Var = new rn4();
        rn4Var.d = this.d;
        rn4Var.e = this.e;
        rn4Var.f = this.f;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((on4) obj).a());
        }
        rn4Var.c.addAll(arrayList2);
        return rn4Var;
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
        return "EmittableColumn(modifier=" + this.d + ", verticalAlignment=" + ((Object) sm.b(this.e)) + ", horizontalAlignment=" + ((Object) qm.b(this.f)) + ", children=[\n" + d() + "\n])";
    }
}
