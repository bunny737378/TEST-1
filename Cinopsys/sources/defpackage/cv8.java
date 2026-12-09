package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cv8 implements id7 {
    public static final cv8 a = new cv8();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("MdblistListItemsPage")) {
            ds.i("Blank serial names are prohibited");
        } else {
            lg2 lg2Var = new lg2("MdblistListItemsPage");
            b = new k9e("MdblistListItemsPage", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
        }
    }

    public static final List f(tmb tmbVar, le0 le0Var, ja7 ja7Var) {
        if (ja7Var == null) {
            return mp4.q;
        }
        ha7 ha7VarD = tmbVar.d();
        ha7VarD.getClass();
        return (List) e9e.A(ha7VarD, ja7Var, le0Var, null);
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        List listF;
        String strE;
        String str = null;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        byte b2 = 4;
        if (tmbVar == null) {
            throw new uh2("list items: not a JSON body", b2);
        }
        wa7 wa7VarM = tmbVar.m();
        le0 le0VarJ = rn3.j(zu8.Companion.serializer());
        boolean z = wa7VarM instanceof ja7;
        if (z) {
            return new bv8(f(tmbVar, le0VarJ, (ja7) wa7VarM), null);
        }
        boolean z2 = wa7VarM instanceof pb7;
        pb7 pb7Var = z2 ? (pb7) wa7VarM : null;
        if (pb7Var == null) {
            throw new uh2(lra.p("list items: ", z ? "array" : z2 ? "object" : "primitive", " root"), b2);
        }
        Object obj = pb7Var.get("items");
        ja7 ja7Var = obj instanceof ja7 ? (ja7) obj : null;
        if (ja7Var == null) {
            Object obj2 = pb7Var.get("results");
            ja7Var = obj2 instanceof ja7 ? (ja7) obj2 : null;
        }
        Object obj3 = pb7Var.get("movies");
        ja7 ja7Var2 = obj3 instanceof ja7 ? (ja7) obj3 : null;
        if (ja7Var2 == null) {
            Object obj4 = pb7Var.get("shows");
            ja7Var2 = obj4 instanceof ja7 ? (ja7) obj4 : null;
        }
        if (ja7Var != null) {
            listF = f(tmbVar, le0VarJ, ja7Var);
        } else {
            if (ja7Var2 == null) {
                throw new uh2("list items: no recognised array in keys " + pb7Var.q.keySet(), b2);
            }
            Object obj5 = pb7Var.get("movies");
            List<zu8> listF2 = f(tmbVar, le0VarJ, obj5 instanceof ja7 ? (ja7) obj5 : null);
            ArrayList arrayList = new ArrayList(rl2.t0(listF2, 10));
            for (zu8 zu8Var : listF2) {
                String str2 = zu8Var.c;
                if (str2 == null) {
                    str2 = "movie";
                }
                arrayList.add(zu8.a(zu8Var, str2));
            }
            Object obj6 = pb7Var.get("shows");
            List<zu8> listF3 = f(tmbVar, le0VarJ, obj6 instanceof ja7 ? (ja7) obj6 : null);
            ArrayList arrayList2 = new ArrayList(rl2.t0(listF3, 10));
            for (zu8 zu8Var2 : listF3) {
                String str3 = zu8Var2.c;
                if (str3 == null) {
                    str3 = "show";
                }
                arrayList2.add(zu8.a(zu8Var2, str3));
            }
            listF = ql2.f1(arrayList, arrayList2);
        }
        Object obj7 = pb7Var.get("pagination");
        pb7 pb7Var2 = obj7 instanceof pb7 ? (pb7) obj7 : null;
        Object obj8 = pb7Var.get("next_cursor");
        zb7 zb7Var = obj8 instanceof zb7 ? (zb7) obj8 : null;
        if (zb7Var == null || (strE = xa7.e(zb7Var)) == null) {
            wa7 wa7Var = pb7Var2 != null ? (wa7) pb7Var2.get("next_cursor") : null;
            zb7 zb7Var2 = wa7Var instanceof zb7 ? (zb7) wa7Var : null;
            strE = zb7Var2 != null ? xa7.e(zb7Var2) : null;
        }
        if (strE != null && !xcg.X0(strE)) {
            str = strE;
        }
        return new bv8(listF, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bv8 bv8Var = (bv8) obj;
        bv8Var.getClass();
        yp4Var.g(rn3.j(zu8.Companion.serializer()), bv8Var.a);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
