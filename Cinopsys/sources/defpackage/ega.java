package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ega extends pzi {
    public final wv0 b;
    public final kfa c;
    public final ew0 d;
    public final l0f e;
    public final ef8 f = new ef8("NotesVM");
    public final n5g g;
    public final oyc h;

    public ega(wv0 wv0Var, kfa kfaVar, ew0 ew0Var, l0f l0fVar) {
        this.b = wv0Var;
        this.c = kfaVar;
        this.d = ew0Var;
        this.e = l0fVar;
        n5g n5gVarA = o5g.a(new zfa());
        this.g = n5gVarA;
        this.h = rn3.s(n5gVarA);
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new cga(this, ja3Var, (byte) 1), 3);
        i53.A(e9e.r(this), null, null, new cga(this, ja3Var, (byte) 0), 3);
    }

    public static mx6 e(zfa zfaVar) {
        String strF;
        mx6 mx6VarB = zfaVar.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : mx6VarB) {
            bea beaVar = (bea) obj;
            if (xcg.X0(zfaVar.c()) || xcg.K0(beaVar.e(), zfaVar.c(), true) || ((strF = beaVar.f()) != null && xcg.K0(strF, zfaVar.c(), true))) {
                arrayList.add(obj);
            }
        }
        return ayc.h0(arrayList);
    }

    public final Object f(bea beaVar, ojg ojgVar) {
        boolean zB = this.d.b(this.b);
        int iOrdinal = beaVar.c().ordinal();
        jc3 jc3Var = jc3.q;
        switch (iOrdinal) {
            case 0:
                Object objF = kfa.f(this.c, beaVar.a(), zB, beaVar.g(), beaVar.f(), null, null, ojgVar, 100);
                if (objF == jc3Var) {
                    return objF;
                }
                break;
            case 1:
                Object objM = kfa.m(this.c, beaVar.a(), zB, beaVar.g(), beaVar.f(), null, null, ojgVar, 100);
                if (objM == jc3Var) {
                    return objM;
                }
                break;
            case 2:
                String strA = beaVar.a();
                int iD = beaVar.d();
                List list = kfa.r;
                Object objK = this.c.k(strA, iD, zB, true, ojgVar);
                if (objK == jc3Var) {
                    return objK;
                }
                break;
            case 3:
                String strA2 = beaVar.a();
                int iD2 = beaVar.d();
                int iB = beaVar.b();
                List list2 = kfa.r;
                Object objD = this.c.d(strA2, iD2, iB, zB, true, ojgVar);
                if (objD == jc3Var) {
                    return objD;
                }
                break;
            case 4:
            case 5:
                break;
            case 6:
                Object objJ = this.c.j(ojgVar, beaVar.a(), zB);
                if (objJ == jc3Var) {
                    return objJ;
                }
                break;
            default:
                qp3.c();
                return null;
        }
        return woi.a;
    }

    public final void g(wh9 wh9Var) {
        while (true) {
            n5g n5gVar = this.g;
            Object value = n5gVar.getValue();
            wh9 wh9Var2 = wh9Var;
            if (n5gVar.i(value, zfa.a((zfa) value, null, null, wh9Var2, false, null, null, 0, null, false, 1015))) {
                return;
            } else {
                wh9Var = wh9Var2;
            }
        }
    }
}
