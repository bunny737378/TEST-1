package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yc2 implements et5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ m7a u;

    public /* synthetic */ yc2(et5 et5Var, m7a m7aVar) {
        this.t = et5Var;
        this.u = m7aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        r5g r5gVar;
        byte b = this.q;
        woi woiVar = woi.a;
        m7a m7aVar = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                kzf kzfVar = m7aVar.e;
                if (kzfVar != null && kzfVar.isEmpty()) {
                    m7aVar.e();
                } else {
                    ListIterator listIterator = kzfVar.listIterator();
                    do {
                        r5gVar = (r5g) listIterator;
                        if (!r5gVar.hasNext()) {
                            m7aVar.e();
                            break;
                        }
                    } while (!(((uc2) r5gVar.next()) instanceof l77));
                    et5Var.b();
                    List listN = bn1.N(new ond((sm1) null, 3));
                    kzfVar.clear();
                    kzfVar.addAll(listN);
                }
                break;
            default:
                et5Var.b();
                List listN2 = bn1.N(new ond((sm1) null, 3));
                kzf kzfVar2 = m7aVar.e;
                kzfVar2.clear();
                kzfVar2.addAll(listN2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ yc2(m7a m7aVar, et5 et5Var) {
        this.u = m7aVar;
        this.t = et5Var;
    }
}
