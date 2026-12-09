package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class otd implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xtd t;

    public /* synthetic */ otd(xtd xtdVar, byte b) {
        this.q = b;
        this.t = xtdVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        itd itdVar;
        byte b = this.q;
        woi woiVar = woi.a;
        xtd xtdVar = this.t;
        switch (b) {
            case 0:
                List list = (List) obj;
                n5g n5gVar = xtdVar.k;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, jtd.a((jtd) value, null, null, null, null, null, false, false, null, null, null, ayc.k0(list), null, null, null, null, false, null, false, null, 523263)));
                return woiVar;
            default:
                wv0 wv0Var = (wv0) obj;
                gw0 gw0Var = xtdVar.e;
                n5g n5gVar2 = xtdVar.k;
                itd itdVar2 = ((jtd) n5gVar2.getValue()).j;
                itd itdVar3 = itd.y;
                itd itdVar4 = itd.u;
                if (itdVar2 == itdVar3) {
                    Set set = gw0.b;
                    if (!gw0Var.b(wv0Var, ty1.E0, null)) {
                        itdVar = itdVar4;
                    } else if (itdVar2 == itd.z) {
                        Set set2 = gw0.b;
                        if (gw0Var.b(wv0Var, ty1.F0, null)) {
                            if (itdVar2 == itd.A) {
                                Set set3 = gw0.b;
                                if (!gw0Var.b(wv0Var, ty1.G0, null)) {
                                    itdVar = itdVar4;
                                }
                            }
                            itdVar = itdVar2;
                        } else {
                            itdVar = itdVar4;
                        }
                    } else {
                        if (itdVar2 == itd.A) {
                            Set set4 = gw0.b;
                            if (!gw0Var.b(wv0Var, ty1.G0, null)) {
                                itdVar = itdVar4;
                            }
                        }
                        itdVar = itdVar2;
                    }
                } else if (itdVar2 == itd.z) {
                    Set set5 = gw0.b;
                    if (gw0Var.b(wv0Var, ty1.F0, null)) {
                        if (itdVar2 == itd.A) {
                            Set set6 = gw0.b;
                            if (!gw0Var.b(wv0Var, ty1.G0, null)) {
                                itdVar = itdVar4;
                            }
                        }
                        itdVar = itdVar2;
                    } else {
                        itdVar = itdVar4;
                    }
                } else {
                    if (itdVar2 == itd.A) {
                        Set set7 = gw0.b;
                        if (!gw0Var.b(wv0Var, ty1.G0, null)) {
                            itdVar = itdVar4;
                        }
                    }
                    itdVar = itdVar2;
                }
                while (true) {
                    Object value2 = n5gVar2.getValue();
                    n5g n5gVar3 = n5gVar2;
                    dvf dvfVar = dvf.t;
                    wv0 wv0Var2 = wv0Var;
                    woi woiVar2 = woiVar;
                    if (n5gVar3.i(value2, jtd.a((jtd) value2, null, dvfVar, dvfVar, dvfVar, null, false, false, null, null, itdVar, null, dvfVar, wv0Var2, null, null, false, dvfVar, false, null, 320753))) {
                        lei leiVar = xtdVar.j;
                        leiVar.f = mp4.q;
                        leiVar.e = 0L;
                        leiVar.g.clear();
                        i53.A(e9e.r(xtdVar), null, null, new ntd(xtdVar, null, (byte) 2), 3);
                        String string = xcg.y1(((jtd) n5gVar3.getValue()).a).toString();
                        if (string.length() >= 2 || ((jtd) n5gVar3.getValue()).s != null) {
                            p4g p4gVar = xtdVar.m;
                            if (p4gVar != null) {
                                p4gVar.l(null);
                            }
                            xtdVar.m = i53.A(e9e.r(xtdVar), null, null, new mtd(xtdVar, string, null, (byte) 2), 3);
                        }
                        return woiVar2;
                    }
                    woiVar = woiVar2;
                    n5gVar2 = n5gVar3;
                    wv0Var = wv0Var2;
                }
                break;
        }
    }
}
