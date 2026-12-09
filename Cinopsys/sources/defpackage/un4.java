package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class un4 extends bo4 {
    public vx5 d;
    public byte e;

    public un4() {
        super(1);
        this.d = tx5.a;
        this.e = (byte) 0;
    }

    @Override // defpackage.on4
    public final on4 a() {
        un4 un4Var = new un4();
        un4Var.d = this.d;
        un4Var.e = this.e;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((on4) obj).a());
        }
        un4Var.c.addAll(arrayList2);
        return un4Var;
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
        return "EmittableLazyList(modifier=" + this.d + ", horizontalAlignment=" + ((Object) qm.b(this.e)) + ", activityOptions=null, children=[\n" + d() + "\n])";
    }
}
