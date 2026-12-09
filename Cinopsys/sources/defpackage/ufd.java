package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ufd implements sg5 {
    public final /* synthetic */ j1d q;
    public final /* synthetic */ ex t;
    public final /* synthetic */ ArrayList u;
    public final /* synthetic */ o1d v;
    public final /* synthetic */ hc3 w;

    public ufd(j1d j1dVar, ex exVar, ArrayList arrayList, o1d o1dVar, hc3 hc3Var) {
        this.q = j1dVar;
        this.t = exVar;
        this.u = arrayList;
        this.v = o1dVar;
        this.w = hc3Var;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        s57 s57Var = (s57) obj;
        boolean z = s57Var instanceof qqb;
        ex exVar = this.t;
        if (z) {
            if (exVar.K) {
                exVar.u1((qqb) s57Var);
            } else {
                exVar.L.b(s57Var);
            }
        }
        boolean z2 = s57Var instanceof jl6;
        woi woiVar = woi.a;
        ArrayList arrayList = this.u;
        if (z2) {
            arrayList.add(s57Var);
        } else if (s57Var instanceof kl6) {
            arrayList.remove(((kl6) s57Var).a());
        } else {
            boolean z3 = s57Var instanceof mj5;
            j1d j1dVar = this.q;
            if (z3) {
                arrayList.add(s57Var);
                j1dVar.q = true;
            } else if (s57Var instanceof nj5) {
                arrayList.remove(((nj5) s57Var).a());
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        j1dVar.q = false;
                        break;
                    }
                    if (((s57) arrayList.get(i)) instanceof mj5) {
                        break;
                    }
                    i++;
                }
            } else if (s57Var instanceof sg4) {
                arrayList.add(s57Var);
            } else {
                if (!(s57Var instanceof tg4)) {
                    if (s57Var instanceof rg4) {
                        arrayList.remove(((rg4) s57Var).a());
                    }
                    return woiVar;
                }
                arrayList.remove(((tg4) s57Var).a());
            }
        }
        s57 s57Var2 = (s57) ql2.T0(arrayList);
        egd egdVarT1 = exVar.t1(false);
        o1d o1dVar = this.v;
        if (!e77.i(o1dVar.q, s57Var2)) {
            hc3 hc3Var = this.w;
            ja3 ja3Var2 = null;
            if (s57Var2 != null) {
                boolean z4 = s57Var2 instanceof jl6;
                float f = 0.0f;
                if (z4) {
                    if (egdVarT1.f instanceof zfd) {
                        f = 0.08f;
                    }
                } else if (s57Var2 instanceof mj5) {
                    if (egdVarT1.e instanceof xfd) {
                        f = 0.1f;
                    }
                } else if ((s57Var2 instanceof sg4) && (egdVarT1.g instanceof vfd)) {
                    f = 0.16f;
                }
                float f2 = f;
                tji tjiVar = rfd.a;
                if (!z4 && ((s57Var2 instanceof mj5) || (s57Var2 instanceof sg4))) {
                    tjiVar = new tji(45, 0, ol4.d);
                }
                i53.A(hc3Var, null, null, new ya1(exVar, f2, tjiVar, ja3Var2, (byte) 3), 3);
            } else {
                s57 s57Var3 = (s57) o1dVar.q;
                tji tjiVar2 = rfd.a;
                if (!(s57Var3 instanceof jl6) && !(s57Var3 instanceof mj5) && (s57Var3 instanceof sg4)) {
                    tjiVar2 = new tji(150, 0, ol4.d);
                }
                i53.A(hc3Var, null, null, new lbc((byte) 15, ja3Var2, (Object) exVar, (Object) tjiVar2), 3);
            }
            if (s57Var instanceof oj5) {
                i53.A(hc3Var, null, null, new l26(exVar, ja3Var2, (byte) 21), 3);
            }
            o1dVar.q = s57Var2;
        }
        return woiVar;
    }
}
