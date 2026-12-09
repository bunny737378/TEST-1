package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class xn4 extends bo4 {
    public vx5 d;
    public byte e;
    public int f;

    public xn4() {
        super(3);
        this.d = tx5.a;
        this.e = (byte) 0;
        this.f = 0;
    }

    @Override // defpackage.on4
    public final on4 a() {
        xn4 xn4Var = new xn4();
        xn4Var.d = this.d;
        xn4Var.e = this.e;
        xn4Var.f = this.f;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((on4) obj).a());
        }
        xn4Var.c.addAll(arrayList2);
        return xn4Var;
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
        return "EmittableRow(modifier=" + this.d + ", horizontalAlignment=" + ((Object) qm.b(this.e)) + ", verticalAlignment=" + ((Object) sm.b(this.f)) + ", children=[\n" + d() + "\n])";
    }
}
