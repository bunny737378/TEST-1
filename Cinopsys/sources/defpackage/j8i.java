package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j8i {
    public final x9i a;

    public j8i(x9i x9iVar) {
        x9iVar.getClass();
        this.a = x9iVar;
        new ef8("TraktSearch");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, String str2, String str3, la3 la3Var) {
        f8i f8iVar;
        if (la3Var instanceof f8i) {
            f8iVar = (f8i) la3Var;
            int i = f8iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                f8iVar.x = i - Integer.MIN_VALUE;
            } else {
                f8iVar = new f8i(this, la3Var);
            }
        } else {
            f8iVar = new f8i(this, la3Var);
        }
        f8i f8iVar2 = f8iVar;
        Object objI = f8iVar2.v;
        int i2 = f8iVar2.x;
        if (i2 == 0) {
            d26.N(objI);
            f8iVar2.x = 1;
            objI = this.a.I(str, str2, str3, "full,images", f8iVar2);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objI);
        }
        List list = (List) ((pbd) objI).d;
        return list == null ? mp4.q : list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, itd itdVar, int i, la3 la3Var) {
        g8i g8iVar;
        if (la3Var instanceof g8i) {
            g8iVar = (g8i) la3Var;
            int i2 = g8iVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g8iVar.x = i2 - Integer.MIN_VALUE;
            } else {
                g8iVar = new g8i(this, la3Var);
            }
        } else {
            g8iVar = new g8i(this, la3Var);
        }
        Object obj = g8iVar.v;
        int i3 = g8iVar.x;
        if (i3 == 0) {
            d26.N(obj);
            if (!xcg.X0(str)) {
                jc3 jc3Var = jc3.q;
                if (i == 1) {
                    g8iVar.x = 1;
                    Object objQ = bv3.q(g8iVar, new l18(this, itdVar, str, (ja3) null));
                    if (objQ != jc3Var) {
                        return objQ;
                    }
                } else {
                    String strA = itdVar.a();
                    g8iVar.x = 2;
                    Object objH = x9i.H(i, g8iVar, this.a, strA, str);
                    if (objH != jc3Var) {
                        obj = objH;
                    }
                }
                return jc3Var;
            }
            return null;
        }
        if (i3 == 1) {
            d26.N(obj);
            return obj;
        }
        if (i3 != 2) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        pbd pbdVar = (pbd) obj;
        List list = (List) pbdVar.d;
        if (list != null) {
            return new z2b(list, ayc.z(pbdVar));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(String str, itd itdVar, la3 la3Var) {
        i8i i8iVar;
        List listO;
        if (la3Var instanceof i8i) {
            i8iVar = (i8i) la3Var;
            int i = i8iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                i8iVar.x = i - Integer.MIN_VALUE;
            } else {
                i8iVar = new i8i(this, la3Var);
            }
        } else {
            i8iVar = new i8i(this, la3Var);
        }
        Object objQ = i8iVar.v;
        int i2 = i8iVar.x;
        if (i2 == 0) {
            d26.N(objQ);
            int iOrdinal = itdVar.ordinal();
            if (iOrdinal == 1) {
                listO = bn1.O("movies", "shows");
            } else if (iOrdinal == 2) {
                listO = bn1.N("movies");
            } else {
                if (iOrdinal != 3) {
                    return mp4.q;
                }
                listO = bn1.N("shows");
            }
            y53 y53Var = new y53(listO, this, str, null, (byte) 11);
            i8iVar.x = 1;
            objQ = bv3.q(i8iVar, y53Var);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objQ);
        }
        List<hei> listN1 = ql2.n1((Iterable) objQ, new y8f((byte) 26));
        ArrayList arrayList = new ArrayList(rl2.t0(listN1, 10));
        for (hei heiVar : listN1) {
            arrayList.add(new m8i(heiVar.c(), heiVar.a(), heiVar.b()));
        }
        return arrayList;
    }
}
