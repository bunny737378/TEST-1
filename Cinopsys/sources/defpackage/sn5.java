package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class sn5 implements r63 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sn5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.r63
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                tn5 tn5Var = (tn5) obj;
                if (tn5Var == null) {
                    tn5Var = new tn5(-3);
                }
                ((oj8) this.b).E0(tn5Var);
                return;
            case 1:
                tn5 tn5Var2 = (tn5) obj;
                synchronized (un5.c) {
                    rrf rrfVar = un5.d;
                    ArrayList arrayList = (ArrayList) rrfVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    rrfVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((r63) arrayList.get(i)).accept(tn5Var2);
                    }
                    return;
                }
            case 2:
                slc slcVar = new slc(new ArrayList(), new ArrayList());
                ((tlc) this.b).a((ih1) obj, slcVar);
                return;
            default:
                ((cc) this.b).j((ih1) obj);
                return;
        }
    }
}
