package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class pub {
    public final eo3 a;

    public pub(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        b(null);
        eo3Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    public static dub c(t3a t3aVar, wv0 wv0Var) {
        Object next;
        Object next2;
        qub qubVar;
        String strName;
        String strName2;
        ws4 ws4VarA = eub.a();
        g2 g2VarE = tb2.e(ws4VarA, ws4VarA);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
            strName2 = ((eub) next).name();
            ArrayList arrayList = vc8.j;
        } while (!e77.i(strName2, t3aVar.c(new qpb(ul8.T(wv0Var, "profile_backdrop_mode")))));
        eub eubVar = (eub) next;
        eub eubVar2 = eub.q;
        if (eubVar == null) {
            eubVar = eubVar2;
        }
        ArrayList arrayList2 = vc8.j;
        String str = (String) tb2.j(t3aVar, ul8.T(wv0Var, "profile_backdrop_url"));
        if (str == null || xcg.X0(str)) {
            str = null;
        }
        ws4 ws4VarA2 = qub.a();
        g2 g2VarE2 = tb2.e(ws4VarA2, ws4VarA2);
        do {
            if (!g2VarE2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = g2VarE2.next();
            strName = ((qub) next2).name();
            ArrayList arrayList3 = vc8.j;
        } while (!e77.i(strName, t3aVar.c(new qpb(ul8.T(wv0Var, "profile_backdrop_rule")))));
        qub qubVar2 = (qub) next2;
        if (qubVar2 == null) {
            qubVar = qub.q;
        } else {
            qubVar = eubVar == eubVar2 ? qubVar2 : null;
            if (qubVar == null) {
                qubVar = qub.q;
            }
        }
        return ((eubVar == eub.t || eubVar == eub.v) && str == null) ? new dub() : new dub(eubVar, str, qubVar);
    }

    public static qpb d(wv0 wv0Var) {
        ArrayList arrayList = vc8.j;
        return new qpb(ul8.T(wv0Var, "profile_backdrop_placement"));
    }

    public static /* synthetic */ Object f(pub pubVar, Collection collection, eub eubVar, String str, qub qubVar, ja3 ja3Var, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        String str2 = str;
        boolean z = (i & 8) == 0;
        if ((i & 16) != 0) {
            qubVar = qub.q;
        }
        return pubVar.e(collection, eubVar, str2, z, qubVar, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(la3 la3Var) {
        hub hubVar;
        if (la3Var instanceof hub) {
            hubVar = (hub) la3Var;
            int i = hubVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hubVar.x = i - Integer.MIN_VALUE;
            } else {
                hubVar = new hub(this, la3Var);
            }
        } else {
            hubVar = new hub(this, la3Var);
        }
        Object objV = hubVar.v;
        int i2 = hubVar.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            hubVar.x = 1;
            objV = bf3.v(rg5VarB, hubVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        t3a t3aVar = (t3a) objV;
        ArrayList arrayList = vc8.j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            dub dubVarC = c(t3aVar, (wv0) obj);
            if (dubVarC.a() != eub.v) {
                dubVarC = null;
            }
            String strB = dubVarC != null ? dubVarC.b() : null;
            if (strB != null) {
                linkedHashSet.add(strB);
            }
        }
        return linkedHashSet;
    }

    public final rg5 b(wv0 wv0Var) {
        return leg.a0(new kub(this.a.b(), this, wv0Var, (byte) 0));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object e(Collection collection, eub eubVar, String str, boolean z, qub qubVar, ja3 ja3Var) {
        nub nubVar;
        if (ja3Var instanceof nub) {
            nubVar = (nub) ja3Var;
            int i = nubVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nubVar.x = i - Integer.MIN_VALUE;
            } else {
                nubVar = new nub(this, ja3Var);
            }
        } else {
            nubVar = new nub(this, ja3Var);
        }
        nub nubVar2 = nubVar;
        Object obj = nubVar2.v;
        int i2 = nubVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            y53 y53Var = new y53(collection, z, this, eubVar, str, qubVar, (ja3) null);
            nubVar2.x = 1;
            Object objE = jn4.E(this.a, y53Var, nubVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(wv0 wv0Var, ev6 ev6Var, la3 la3Var) {
        oub oubVar;
        if (la3Var instanceof oub) {
            oubVar = (oub) la3Var;
            int i = oubVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                oubVar.x = i - Integer.MIN_VALUE;
            } else {
                oubVar = new oub(this, la3Var);
            }
        } else {
            oubVar = new oub(this, la3Var);
        }
        Object obj = oubVar.v;
        int i2 = oubVar.x;
        if (i2 == 0) {
            d26.N(obj);
            xh xhVar = new xh((Object) ev6Var, (Object) this, (Object) wv0Var, (ja3) null, (byte) 23);
            oubVar.x = 1;
            Object objE = jn4.E(this.a, xhVar, oubVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
