package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sb0 {
    public static final List c = bn1.O(new qb0("up_next", pb0.t, "cinopsys://progress/shows/watching", null, null), new qb0("search", pb0.u, "cinopsys://search", null, null), new qb0("profile", pb0.v, "cinopsys://profile", null, null));
    public final wv0 a;
    public final z6c b;

    public sb0(wv0 wv0Var, z6c z6cVar) {
        wv0Var.getClass();
        z6cVar.getClass();
        this.a = wv0Var;
        this.b = z6cVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00da  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable a(la3 la3Var) {
        rb0 rb0Var;
        Collection collection;
        wv0 wv0Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        Integer num;
        String strValueOf;
        String str;
        p1f p1fVar;
        String str2;
        if (la3Var instanceof rb0) {
            rb0Var = (rb0) la3Var;
            int i = rb0Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                rb0Var.y = i - Integer.MIN_VALUE;
            } else {
                rb0Var = new rb0(this, la3Var);
            }
        } else {
            rb0Var = new rb0(this, la3Var);
        }
        Object objV = rb0Var.w;
        int i2 = rb0Var.y;
        z6c z6cVar = this.b;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarF = z6cVar.f(false);
            rb0Var.y = 1;
            objV = bf3.v(rg5VarF, rb0Var);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objV);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            collection = rb0Var.v;
            d26.N(objV);
        }
        ArrayList arrayListF1 = ql2.f1(collection, (Iterable) objV);
        wv0Var = this.a;
        wv0Var.getClass();
        List listN1 = ql2.n1(arrayListF1, new uoa((byte) 1));
        arrayList = new ArrayList();
        for (Object obj : listN1) {
            p1fVar = (p1f) obj;
            str2 = p1fVar.n;
            if (str2 == null) {
                str2 = p1fVar.c;
            } else {
                if (xcg.X0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = p1fVar.c;
                }
            }
            if (!xcg.X0(str2)) {
                arrayList.add(obj);
            }
        }
        List<p1f> listQ1 = ql2.q1(arrayList, 2);
        arrayList2 = new ArrayList(rl2.t0(listQ1, 10));
        for (p1f p1fVar2 : listQ1) {
            String strP = bjb.p("show_", p1fVar2.a);
            String str3 = p1fVar2.a;
            num = p1fVar2.b;
            if (num != null) {
                strValueOf = String.valueOf(num.intValue());
            } else {
                strValueOf = null;
            }
            String strA = rv3.a("show", wv0Var, str3, strValueOf, null, p1fVar2.l, 112);
            str = p1fVar2.n;
            if (str == null) {
                str = p1fVar2.c;
            } else {
                if (xcg.X0(str)) {
                    str = null;
                }
                if (str == null) {
                    str = p1fVar2.c;
                }
            }
            arrayList2.add(new qb0(strP, pb0.q, strA, str, p1fVar2.o));
        }
        return ql2.f1(arrayList2, c);
        Collection collection2 = (Collection) objV;
        rg5 rg5VarF2 = z6cVar.f(true);
        rb0Var.v = collection2;
        rb0Var.y = 2;
        Object objV2 = bf3.v(rg5VarF2, rb0Var);
        if (objV2 != jc3Var) {
            collection = collection2;
            objV = objV2;
            ArrayList arrayListF2 = ql2.f1(collection, (Iterable) objV);
            wv0Var = this.a;
            wv0Var.getClass();
            List listN2 = ql2.n1(arrayListF2, new uoa((byte) 1));
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                p1fVar = (p1f) obj;
                str2 = p1fVar.n;
                if (str2 == null) {
                    str2 = p1fVar.c;
                } else {
                    if (xcg.X0(str2)) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = p1fVar.c;
                    }
                }
                if (!xcg.X0(str2)) {
                    arrayList.add(obj);
                }
            }
            List<p1f> listQ2 = ql2.q1(arrayList, 2);
            arrayList2 = new ArrayList(rl2.t0(listQ2, 10));
            while (r0.hasNext()) {
                String strP2 = bjb.p("show_", p1fVar2.a);
                String str4 = p1fVar2.a;
                num = p1fVar2.b;
                if (num != null) {
                    strValueOf = String.valueOf(num.intValue());
                } else {
                    strValueOf = null;
                }
                String strA2 = rv3.a("show", wv0Var, str4, strValueOf, null, p1fVar2.l, 112);
                str = p1fVar2.n;
                if (str == null) {
                    str = p1fVar2.c;
                } else {
                    if (xcg.X0(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = p1fVar2.c;
                    }
                }
                arrayList2.add(new qb0(strP2, pb0.q, strA2, str, p1fVar2.o));
            }
            return ql2.f1(arrayList2, c);
        }
        return jc3Var;
    }
}
