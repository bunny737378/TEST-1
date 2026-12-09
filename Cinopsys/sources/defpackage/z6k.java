package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z6k {
    public static final y6k Companion = new y6k();
    public final wa7 a;
    public final wa7 b;
    public final wa7 c;

    public /* synthetic */ z6k(int i, wa7 wa7Var, wa7 wa7Var2, wa7 wa7Var3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = wa7Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = wa7Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = wa7Var3;
        }
    }

    public final Integer a() {
        wa7 wa7Var = this.c;
        pb7 pb7Var = wa7Var instanceof pb7 ? (pb7) wa7Var : null;
        wa7 wa7Var2 = pb7Var != null ? (wa7) pb7Var.get("total") : null;
        zb7 zb7Var = wa7Var2 instanceof zb7 ? (zb7) wa7Var2 : null;
        if (zb7Var != null) {
            return xa7.f(zb7Var);
        }
        return null;
    }

    public final List b() {
        return rqh.J(this.b);
    }

    public final List c() {
        return rqh.J(this.a);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    public final ArrayList d() {
        w6k w6kVar;
        String strE;
        Long lC;
        String strE2;
        wa7 wa7Var = this.c;
        pb7 pb7Var = wa7Var instanceof pb7 ? (pb7) wa7Var : null;
        wa7 wa7Var2 = pb7Var != null ? (wa7) pb7Var.get("plays") : null;
        Iterable<wa7> iterable = wa7Var2 instanceof ja7 ? (ja7) wa7Var2 : null;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (wa7 wa7Var3 : iterable) {
            pb7 pb7Var2 = wa7Var3 instanceof pb7 ? (pb7) wa7Var3 : null;
            if (pb7Var2 != null) {
                Object obj = pb7Var2.get("type");
                zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
                if (zb7Var == null || (strE = xa7.e(zb7Var)) == null || (lC = rqh.C(pb7Var2)) == null) {
                    w6kVar = null;
                } else {
                    long jLongValue = lC.longValue();
                    Object obj2 = pb7Var2.get("play_id");
                    zb7 zb7Var2 = obj2 instanceof zb7 ? (zb7) obj2 : null;
                    if (zb7Var2 == null || (strE2 = xa7.e(zb7Var2)) == null) {
                        w6kVar = null;
                    } else {
                        String str = !xcg.X0(strE2) ? strE2 : null;
                        if (str != null) {
                            Object obj3 = pb7Var2.get("watched_at");
                            zb7 zb7Var3 = obj3 instanceof zb7 ? (zb7) obj3 : null;
                            w6kVar = new w6k(jLongValue, strE, str, zb7Var3 != null ? xa7.e(zb7Var3) : null);
                        } else {
                            w6kVar = null;
                        }
                    }
                }
            } else {
                w6kVar = null;
            }
            if (w6kVar != null) {
                arrayList.add(w6kVar);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z6k)) {
            return false;
        }
        z6k z6kVar = (z6k) obj;
        return e77.i(this.a, z6kVar.a) && e77.i(this.b, z6kVar.b) && e77.i(this.c, z6kVar.c);
    }

    public final int hashCode() {
        wa7 wa7Var = this.a;
        int iHashCode = (wa7Var == null ? 0 : wa7Var.hashCode()) * 31;
        wa7 wa7Var2 = this.b;
        int iHashCode2 = (iHashCode + (wa7Var2 == null ? 0 : wa7Var2.hashCode())) * 31;
        wa7 wa7Var3 = this.c;
        return iHashCode2 + (wa7Var3 != null ? wa7Var3.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrWriteResponse(notFound=" + this.a + ", errored=" + this.b + ", added=" + this.c + ")";
    }
}
