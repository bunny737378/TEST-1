package defpackage;

import android.os.Parcelable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class m9d implements id7 {
    public static final m9d a = new m9d();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("ReplacementMode")) {
            ds.i("Blank serial names are prohibited");
            return;
        }
        lg2 lg2Var = new lg2("ReplacementMode");
        crb crbVar = ocg.b;
        lg2Var.a("type", crbVar, (12 & 8) == 0);
        lg2Var.a("name", crbVar, (12 & 8) == 0);
        b = new k9e("ReplacementMode", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        rag ragVarA;
        Object next;
        k9e k9eVar = b;
        h13 h13VarC = jv3Var.c(k9eVar);
        String strO = "";
        String strO2 = "";
        while (true) {
            int iK = h13VarC.k(k9eVar);
            if (iK == -1) {
                if (e77.i(strO, "StoreReplacementMode")) {
                    Parcelable.Creator<rag> creator = rag.CREATOR;
                    strO2.getClass();
                    Iterator it = rag.y.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!e77.i(((rag) next).q, strO2));
                    ragVarA = (rag) next;
                    if (ragVarA == null) {
                        throw new o9e("Invalid StoreReplacementMode name: ".concat(strO2));
                    }
                } else {
                    if (!e77.i(strO, "GoogleReplacementMode")) {
                        throw new o9e(bjb.p("Unknown ReplacementMode type: ", strO));
                    }
                    try {
                        ragVarA = tag.a(r46.valueOf(strO2));
                    } catch (IllegalArgumentException e) {
                        throw new o9e(bjb.p("Invalid GoogleReplacementMode name: ", strO2), e);
                    }
                }
                h13VarC.a(k9eVar);
                return ragVarA;
            }
            if (iK == 0) {
                strO = h13VarC.o(k9eVar, 0);
            } else {
                if (iK != 1) {
                    throw new o9e(bjb.C(iK, "Unexpected index: "));
                }
                strO2 = h13VarC.o(k9eVar, 1);
            }
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        rag ragVarA;
        l9d l9dVar = (l9d) obj;
        l9dVar.getClass();
        k9e k9eVar = b;
        i13 i13VarC = yp4Var.c(k9eVar);
        if (l9dVar instanceof r46) {
            ragVarA = tag.a((r46) l9dVar);
        } else {
            if (!(l9dVar instanceof rag)) {
                throw new o9e("Unknown ReplacementMode type: " + r1d.a(l9dVar.getClass()).d());
            }
            ragVarA = (rag) l9dVar;
        }
        i13VarC.w(k9eVar, 0, "GoogleReplacementMode");
        Map map = tag.a;
        ragVarA.getClass();
        i13VarC.w(k9eVar, 1, ((uag) jk8.R(ragVarA, tag.a)).d.name());
        i13VarC.a(k9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
