package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pdi implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ pdi(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Boolean boolB;
        x3g x3gVar;
        x3g x3gVar2;
        byte b = this.q;
        boolean z = false;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(nfa.Companion.serializer(), (nfa) obj2));
                return woiVar;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d("me", "id", false);
                kadVar2.h = edg.v0(kadVar2.a.c(mg3.Companion.serializer(), (mg3) obj2));
                return woiVar;
            case 2:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.h = edg.v0(kadVar3.a.c(ig3.Companion.serializer(), (ig3) obj2));
                return woiVar;
            case 3:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.h = edg.v0(kadVar4.a.c(h82.Companion.serializer(), (h82) obj2));
                return woiVar;
            case 4:
                bii biiVar = (bii) obj2;
                dc5 dc5Var = (dc5) obj;
                if (biiVar.N && biiVar.e0 != poh.u && (boolB = ((yu) dc5Var).b()) != null) {
                    if (biiVar.e0 != (boolB.booleanValue() ? poh.q : poh.t)) {
                        biiVar.O.b();
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float f = ((zm1) obj2).b;
                xcdVar.o(f);
                xcdVar.p(f);
                return woiVar;
            case 6:
                String str = (String) obj;
                str.getClass();
                ((fui) obj2).f(str);
                return woiVar;
            case 7:
                vwi vwiVar = (vwi) obj2;
                vwiVar.e = true;
                vwiVar.j.b();
                return woiVar;
            case 8:
                pxi pxiVar = (pxi) obj2;
                lgi lgiVar = (lgi) obj;
                kr4 kr4Var = kr4.q;
                kr4 kr4Var2 = kr4.t;
                if (lgiVar.c(kr4Var, kr4Var2)) {
                    nxi nxiVar = pxiVar.H.a.e;
                    return (nxiVar == null || (x3gVar2 = nxiVar.c) == null) ? qr4.f : x3gVar2;
                }
                if (!lgiVar.c(kr4Var2, kr4.u)) {
                    return qr4.f;
                }
                nxi nxiVar2 = pxiVar.I.a.e;
                return (nxiVar2 == null || (x3gVar = nxiVar2.c) == null) ? qr4.f : x3gVar;
            default:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.h = edg.v0(kadVar5.a.c(tdj.Companion.serializer(), (tdj) obj2));
                return woiVar;
        }
    }
}
