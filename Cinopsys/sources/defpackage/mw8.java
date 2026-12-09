package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mw8 implements id7 {
    public static final mw8 a = new mw8();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("MdblistListsPage")) {
            ds.i("Blank serial names are prohibited");
        } else {
            lg2 lg2Var = new lg2("MdblistListsPage");
            b = new k9e("MdblistListsPage", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
        }
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        ja7 ja7Var;
        String str;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        byte b2 = 4;
        if (tmbVar == null) {
            throw new uh2("lists: not a JSON body", b2);
        }
        wa7 wa7VarM = tmbVar.m();
        String[] strArr = {"lists", "items", "results"};
        boolean z = wa7VarM instanceof ja7;
        if (!z) {
            if (!(wa7VarM instanceof pb7)) {
                ja7Var = null;
                break;
            }
            int i = 0;
            while (true) {
                if (i >= 3) {
                    ja7Var = null;
                    break;
                }
                Object obj = ((pb7) wa7VarM).get(strArr[i]);
                ja7 ja7Var2 = obj instanceof ja7 ? (ja7) obj : null;
                if (ja7Var2 != null) {
                    ja7Var = ja7Var2;
                    break;
                }
                i++;
            }
        } else {
            ja7Var = (ja7) wa7VarM;
        }
        if (ja7Var != null) {
            ha7 ha7VarD = tmbVar.d();
            le0 le0VarJ = rn3.j(nu8.Companion.serializer());
            ha7VarD.getClass();
            return new lw8((List) e9e.A(ha7VarD, ja7Var, le0VarJ, null));
        }
        if (z) {
            str = "array";
        } else {
            str = wa7VarM instanceof pb7 ? "object" : "primitive";
        }
        throw new uh2("lists: no recognised array in ".concat(str), b2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lw8 lw8Var = (lw8) obj;
        lw8Var.getClass();
        yp4Var.g(rn3.j(nu8.Companion.serializer()), lw8Var.a);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
