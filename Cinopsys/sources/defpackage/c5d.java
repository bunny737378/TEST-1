package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c5d extends bo4 {
    public vx5 d;

    public c5d() {
        super(2);
        this.d = tx5.a;
    }

    @Override // defpackage.on4
    public final on4 a() {
        c5d c5dVar = new c5d();
        c5dVar.d = this.d;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((on4) obj).a());
        }
        c5dVar.c.addAll(arrayList2);
        return c5dVar;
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
        return "RemoteViewsRoot(modifier=" + this.d + ", children=[\n" + d() + "\n])";
    }
}
