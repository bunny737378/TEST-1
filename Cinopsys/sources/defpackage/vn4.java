package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class vn4 extends bo4 {
    public tm d;
    public vx5 e;
    public long f;

    public vn4() {
        super(3);
        this.d = tm.d;
        this.e = a7e.L0(new nb6(o74.a));
    }

    @Override // defpackage.on4
    public final on4 a() {
        vn4 vn4Var = new vn4();
        vn4Var.f = this.f;
        vn4Var.d = this.d;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((on4) obj).a());
        }
        vn4Var.c.addAll(arrayList2);
        return vn4Var;
    }

    @Override // defpackage.on4
    public final vx5 b() {
        return this.e;
    }

    @Override // defpackage.on4
    public final void c(vx5 vx5Var) {
        this.e = vx5Var;
    }

    public final String toString() {
        return "EmittableLazyListItem(modifier=" + this.e + ", alignment=" + this.d + ", children=[\n" + d() + "\n])";
    }
}
