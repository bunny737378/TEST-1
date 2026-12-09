package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w0g {
    public final tgd a;
    public final lud b = new lud(this, (byte) 6);

    public w0g(tgd tgdVar) {
        this.a = tgdVar;
    }

    public static String a(l2d l2dVar) {
        int iOrdinal = l2dVar.ordinal();
        if (iOrdinal == 0) {
            return "FOLLOWING";
        }
        if (iOrdinal == 1) {
            return "FOLLOWER";
        }
        qp3.c();
        return null;
    }

    public static l2d b(String str) {
        if (e77.i(str, "FOLLOWING")) {
            return l2d.q;
        }
        if (e77.i(str, "FOLLOWER")) {
            return l2d.t;
        }
        ds.i(bjb.p("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object g(w0g w0gVar, l2d l2dVar, ArrayList arrayList, la3 la3Var) {
        u0g u0gVar;
        if (la3Var instanceof u0g) {
            u0gVar = (u0g) la3Var;
            int i = u0gVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u0gVar.z = i - Integer.MIN_VALUE;
            } else {
                u0gVar = new u0g(w0gVar, la3Var);
            }
        } else {
            u0gVar = new u0g(w0gVar, la3Var);
        }
        Object obj = u0gVar.x;
        int i2 = u0gVar.z;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            u0gVar.v = w0gVar;
            u0gVar.w = arrayList;
            u0gVar.z = 1;
            Object objM0 = leg.M0(u0gVar, new ryd((byte) 7, ja3Var, w0gVar, l2dVar), w0gVar.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList = u0gVar.w;
        w0gVar = u0gVar.v;
        d26.N(obj);
        u0gVar.v = null;
        u0gVar.w = null;
        u0gVar.z = 2;
        Object objM1 = leg.M0(u0gVar, new rzd((byte) 21, ja3Var, (Object) w0gVar, (Object) arrayList), w0gVar.a, false, true);
        if (objM1 != jc3Var) {
            objM1 = woiVar;
        }
        return objM1 == jc3Var ? jc3Var : woiVar;
    }

    public final Object c(l2d l2dVar, String str, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new xh((Object) this, (Object) l2dVar, str, (ja3) null, (byte) 28), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final c83 d() {
        tse tseVar = new tse(2, null, (byte) 9);
        return jn4.D(this.a, new String[]{"social_relationships"}, tseVar);
    }

    public final c83 e() {
        v0g v0gVar = new v0g(this, null, (byte) 4);
        return jn4.D(this.a, new String[]{"social_relationships"}, v0gVar);
    }

    public final Object f(l2d l2dVar, ArrayList arrayList, ja3 ja3Var) {
        Object objL0 = leg.L0(ja3Var, new hr(this, l2dVar, arrayList, null, (byte) 14), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    public final Object h(x0g x0gVar, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new rzd((byte) 20, (ja3) null, (Object) this, (Object) x0gVar), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
