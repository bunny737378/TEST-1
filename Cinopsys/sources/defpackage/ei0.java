package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ei0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ di0 t;

    public /* synthetic */ ei0(di0 di0Var, byte b) {
        this.q = b;
        this.t = di0Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        di0 di0Var;
        byte b = this.q;
        byte b2 = 1;
        di0 di0Var2 = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                di0Var2.b.b = (di0) obj;
                break;
            case 1:
                phd phdVar = (phd) obj;
                phdVar.getClass();
                di0 di0Var3 = (di0) d9e.R(c2i.r(di0Var2, tw.O));
                if (di0Var3 != null && (di0Var = (di0) d9e.R(c2i.r(di0Var3, tw.P))) != null) {
                    ed5 ed5Var = new ed5(c2i.r(di0Var, tw.Q));
                    while (ed5Var.hasNext()) {
                        phdVar.a(new cz2(-1584786501, true, new ne1((di0) ed5Var.next(), b2)));
                    }
                }
                break;
            default:
                iwg iwgVar = (iwg) obj;
                iwgVar.getClass();
                di0 di0Var4 = (di0) d9e.R(c2i.r(di0Var2, tw.R));
                if (di0Var4 != null) {
                    ed5 ed5Var2 = new ed5(c2i.r(di0Var4, tw.S));
                    while (ed5Var2.hasNext()) {
                        di0 di0Var5 = (di0) ed5Var2.next();
                        ArrayList arrayList = iwgVar.a;
                        phd phdVar2 = new phd();
                        ed5 ed5Var3 = new ed5(c2i.r(di0Var5, tw.T));
                        while (ed5Var3.hasNext()) {
                            phdVar2.a(new cz2(-314008657, true, new ne1((di0) ed5Var3.next(), (byte) 2)));
                        }
                        arrayList.add(phdVar2);
                    }
                }
                break;
        }
        return woiVar;
    }
}
