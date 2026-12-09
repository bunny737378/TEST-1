package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lw0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ lw0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return new hw0[((rg5[]) obj).length];
            case 1:
                return new Boolean[((rg5[]) obj).length];
            case 2:
                return new Boolean[((rg5[]) obj).length];
            case 3:
                return new Boolean[((rg5[]) obj).length];
            case 4:
                return new Boolean[((rg5[]) obj).length];
            case 5:
                return new m63[((rg5[]) obj).length];
            default:
                ArrayList arrayList = ((xu5) obj).a;
                y3a y3aVar = new y3a(arrayList.size());
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    qd7 qd7Var = (qd7) arrayList.get(i);
                    Object obj2 = qd7Var.b;
                    int i2 = qd7Var.a;
                    f2a.a(y3aVar, obj2 != null ? new fa7(Integer.valueOf(i2), qd7Var.b) : Integer.valueOf(i2), qd7Var);
                }
                return new f2a(y3aVar);
        }
    }
}
