package defpackage;

import android.content.Context;
import android.os.LocaleList;
import com.cinopsys.movieshows.R;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xw2 implements u73, vb3, igc, qgg, xb3, p0j, j4g, fca, g67, lvb, sc3, did {
    public final /* synthetic */ byte q;

    public xw2(dkc dkcVar) {
        this.q = (byte) 28;
    }

    public static oy4 o(fug fugVar) {
        qmg qmgVarD;
        vkg vkgVarB;
        vkg vkgVarE;
        vkg vkgVarC;
        vkg vkgVarA;
        int size = 0;
        int iA = (fugVar == null || (vkgVarA = fugVar.a()) == null) ? 0 : vkgVarA.a() + vkgVarA.c() + vkgVarA.d() + vkgVarA.b();
        int iA2 = (fugVar == null || (vkgVarC = fugVar.c()) == null) ? 0 : vkgVarC.a() + vkgVarC.c() + vkgVarC.d() + vkgVarC.b();
        int iA3 = (fugVar == null || (vkgVarE = fugVar.e()) == null) ? 0 : vkgVarE.a() + vkgVarE.c() + vkgVarE.d() + vkgVarE.b();
        int iA4 = (fugVar == null || (vkgVarB = fugVar.b()) == null) ? 0 : vkgVarB.a() + vkgVarB.c() + vkgVarB.d() + vkgVarB.b();
        if (fugVar != null && (qmgVarD = fugVar.d()) != null) {
            List listB = qmgVarD.b();
            int size2 = listB != null ? listB.size() : 0;
            List listD = qmgVarD.d();
            int size3 = size2 + (listD != null ? listD.size() : 0);
            List listC = qmgVarD.c();
            int size4 = size3 + (listC != null ? listC.size() : 0);
            List listA = qmgVarD.a();
            size = (listA != null ? listA.size() : 0) + size4;
        }
        return new oy4(iA, iA2, iA3, iA4, size, lra.e(iA, iA2, iA3, iA4));
    }

    public static dgc p(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return dgc.u;
        }
        if (str.equals("http/1.1")) {
            return dgc.v;
        }
        if (str.equals("h2_prior_knowledge")) {
            return dgc.y;
        }
        if (str.equals("h2")) {
            return dgc.x;
        }
        if (str.equals("spdy/3.1")) {
            return dgc.w;
        }
        if (str.equals("quic")) {
            return dgc.z;
        }
        if (edg.E0(str, "h3", false)) {
            return dgc.A;
        }
        w46.k("Unexpected protocol: ".concat(str));
        return null;
    }

    public static syf r() {
        return (syf) xyf.b.get();
    }

    public static cs4 s(pbd pbdVar, rmg rmgVar, int i) {
        String strA;
        Long lI0;
        pbdVar.getClass();
        String str = pbdVar.b;
        int i2 = pbdVar.a;
        rmgVar.getClass();
        if (!pbdVar.a()) {
            if (i2 == 429) {
                String strA2 = pbdVar.c.a("Retry-After");
                return new ry4((strA2 == null || (lI0 = edg.I0(10, strA2)) == null) ? 10L : lI0.longValue());
            }
            if (i2 == 401) {
                return uy4.D;
            }
            if (500 <= i2 && i2 < 600) {
                return new sy4(i2, str);
            }
            v1 v1Var = pbdVar.e;
            if (v1Var != null && (strA = v1Var.a()) != null) {
                str = strA;
            }
            return new py4(i2, str);
        }
        fug fugVar = (fug) pbdVar.d;
        oy4 oy4VarO = o(fugVar);
        boolean zE0 = edg.E0(rmgVar.name(), "REMOVE", false);
        int iB = zE0 ? oy4VarO.b() : oy4VarO.f() + oy4VarO.c() + oy4VarO.a();
        if (!zE0 || oy4VarO.b() != 0 || oy4VarO.d() != 0) {
            if (zE0) {
                if (oy4VarO.d() > 0) {
                    return new qy4(oy4VarO.d());
                }
            } else if (oy4VarO.a() != 0 || (oy4VarO.c() <= 0 && oy4VarO.f() <= 0)) {
            }
            if (!zE0 && iB == 0 && oy4VarO.d() == 0 && i > 0) {
                return new vy4(fugVar);
            }
        }
        return ty4.D;
    }

    public static List t(List list, tdb tdbVar, deb debVar, boolean z, boolean z2, deb debVar2, boolean z3, boolean z4) {
        list.getClass();
        debVar.getClass();
        debVar2.getClass();
        ybe ybeVar = new ybe();
        if (z) {
            ybeVar.add(jsh.v);
        }
        if (z2) {
            ybeVar.add(jsh.t);
        }
        if (z4) {
            ybeVar.add(jsh.u);
        }
        ybe ybeVarF = ual.f(ybeVar);
        if (ybeVarF.q.isEmpty() && debVar.isEmpty() && (!z3 || debVar2.isEmpty())) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((qh9) obj).a;
            if (!debVar.contains(str) && !ql2.E0(ybeVarF, tdbVar.get(str)) && (!z3 || !debVar2.contains(str))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static syf u(syf syfVar) {
        if (syfVar instanceof ihi) {
            ihi ihiVar = (ihi) syfVar;
            if (ihiVar.t == bn1.z()) {
                ihiVar.r = null;
                return syfVar;
            }
        }
        if (syfVar instanceof jhi) {
            jhi jhiVar = (jhi) syfVar;
            if (jhiVar.i == bn1.z()) {
                jhiVar.h = null;
                return syfVar;
            }
        }
        syf syfVarE = xyf.e(syfVar, null, false);
        syfVarE.j();
        return syfVarE;
    }

    public static Object v(k14 k14Var, et5 et5Var) {
        syf ihiVar;
        syf syfVar = (syf) xyf.b.get();
        if (syfVar instanceof ihi) {
            ihi ihiVar2 = (ihi) syfVar;
            if (ihiVar2.t == bn1.z()) {
                gt5 gt5Var = ihiVar2.r;
                gt5 gt5Var2 = ihiVar2.s;
                try {
                    ((ihi) syfVar).r = xyf.i(k14Var, gt5Var, true);
                    ((ihi) syfVar).s = gt5Var2;
                    return et5Var.b();
                } finally {
                    ihiVar2.r = gt5Var;
                    ihiVar2.s = gt5Var2;
                }
            }
        }
        if (syfVar == null || (syfVar instanceof d4a)) {
            ihi ihiVar3 = (ihi) xyf.c.r();
            if (ihiVar3 != null) {
                ihiVar3.E((d4a) syfVar, k14Var, true, false);
                ihiVar = ihiVar3;
            } else {
                ihiVar = new ihi((d4a) syfVar, k14Var, null, true, false);
            }
        } else {
            ihiVar = syfVar.u(k14Var);
        }
        try {
            syf syfVarJ = ihiVar.j();
            try {
                Object objB = et5Var.b();
                syf.q(syfVarJ);
                ihiVar.c();
                return objB;
            } catch (Throwable th) {
                syf.q(syfVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            ihiVar.c();
            throw th2;
        }
    }

    public static void x(syf syfVar, syf syfVar2, gt5 gt5Var) {
        if (syfVar != syfVar2) {
            syfVar2.getClass();
            syf.q(syfVar);
            syfVar2.c();
        } else if (syfVar instanceof ihi) {
            ((ihi) syfVar).r = gt5Var;
        } else if (syfVar instanceof jhi) {
            ((jhi) syfVar).h = gt5Var;
        } else {
            qp3.i("Non-transparent snapshot was reused: ", syfVar);
        }
    }

    @Override // defpackage.u73
    public final long b(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
    }

    @Override // defpackage.fca
    public final boolean c(rr9 rr9Var) {
        return false;
    }

    @Override // defpackage.fca
    public final int d() {
        return 8;
    }

    @Override // defpackage.fca
    public final boolean e(rr9 rr9Var) {
        return jn4.O(v7h.F(rn3.S(rr9Var), false));
    }

    @Override // defpackage.fca
    public final void f(ci7 ci7Var, long j, jf6 jf6Var, int i, boolean z) {
        aca acaVar = ci7Var.Y;
        gca gcaVar = (gca) acaVar.e;
        x5a x5aVar = gca.p0;
        ((gca) acaVar.e).w1(gca.v0, gcaVar.n1(j, true), jf6Var, 1, z);
    }

    @Override // defpackage.kgc
    public final Object get() {
        return sah.a;
    }

    @Override // defpackage.vb3
    public final float h(long j, w04 w04Var) {
        return 0.0f;
    }

    @Override // defpackage.j4g
    public final StackTraceElement[] i(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // defpackage.fca
    public final boolean j(jf6 jf6Var, ci7 ci7Var) {
        return false;
    }

    @Override // defpackage.fca
    public final boolean k(ci7 ci7Var) {
        w7e w7eVarX = ci7Var.x();
        boolean z = false;
        if (w7eVarX != null && w7eVarX.v) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.qgg
    public final rgg m(b05 b05Var) {
        return new wr5((Context) b05Var.c, (String) b05Var.d, (xv2) b05Var.e, b05Var.a, b05Var.b);
    }

    @Override // defpackage.p0j
    public final int n() {
        return R.id.view_tree_view_model_store_owner;
    }

    public final String q() {
        qd8 qd8Var = qd8.b;
        String strD = qd8.e(LocaleList.getDefault()).d();
        strD.getClass();
        return strD;
    }

    public final String toString() {
        switch (this.q) {
            case 3:
                return "ZeroCornerSize";
            case 25:
                int iHashCode = hashCode();
                jn4.y(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return bjb.q("CreationExtras.Key@", string, "<", r1d.a(cnd.class).d(), ">");
            default:
                return super.toString();
        }
    }

    public final List w(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (dw2 dw2Var : componentRegistrar.getComponents()) {
            String str = dw2Var.a;
            if (str != null) {
                ww2 ww2Var = new ww2(str, dw2Var, (byte) 0);
                Set set = dw2Var.b;
                Set set2 = dw2Var.c;
                byte b = dw2Var.d;
                boolean z = dw2Var.e;
                dw2Var = new dw2(str, set, set2, b, z ? 1 : 0, ww2Var, dw2Var.g);
            }
            arrayList.add(dw2Var);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:0: B:22:0x0059->B:43:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0079 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x007c -> B:22:0x0059). Please report as a decompilation issue!!! */
    public final Object y(List list, jo3 jo3Var, la3 la3Var) throws Throwable {
        yn3 yn3Var;
        ArrayList arrayList;
        Iterator it;
        o1d o1dVar;
        Throwable th;
        gt5 gt5Var;
        if (la3Var instanceof yn3) {
            yn3Var = (yn3) la3Var;
            int i = yn3Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                yn3Var.A = i - Integer.MIN_VALUE;
            } else {
                yn3Var = new yn3(this, la3Var);
            }
        } else {
            yn3Var = new yn3(this, la3Var);
        }
        Object obj = yn3Var.y;
        int i2 = yn3Var.A;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            zn3 zn3Var = new zn3(list, arrayListV, (ja3) null);
            yn3Var.v = arrayListV;
            yn3Var.A = 1;
            if (jo3Var.a(zn3Var, yn3Var) != obj2) {
                arrayList = arrayListV;
            }
            return obj2;
        }
        if (i2 == 1) {
            arrayList = yn3Var.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = yn3Var.x;
            o1dVar = yn3Var.w;
            try {
                d26.N(obj);
            } catch (Throwable th2) {
                Object obj3 = o1dVar.q;
                if (obj3 == null) {
                    o1dVar.q = th2;
                } else {
                    gq4.G((Throwable) obj3, th2);
                }
            }
        }
        while (it.hasNext()) {
            gt5Var = (gt5) it.next();
            yn3Var.v = null;
            yn3Var.w = o1dVar;
            yn3Var.x = it;
            yn3Var.A = 2;
            if (gt5Var.j(yn3Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) o1dVar.q;
        if (th == null) {
            return woi.a;
        }
        throw th;
        o1d o1dVar2 = new o1d();
        it = arrayList.iterator();
        o1dVar = o1dVar2;
        while (it.hasNext()) {
            gt5Var = (gt5) it.next();
            yn3Var.v = null;
            yn3Var.w = o1dVar;
            yn3Var.x = it;
            yn3Var.A = 2;
            if (gt5Var.j(yn3Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) o1dVar.q;
        if (th == null) {
            return woi.a;
        }
        throw th;
    }

    public /* synthetic */ xw2(byte b) {
        this.q = b;
    }

    @Override // defpackage.lvb
    public final void g() {
    }

    @Override // defpackage.sc3
    public final Object l(rc3 rc3Var) throws rc3 {
        throw rc3Var;
    }

    @Override // defpackage.lvb
    public final void a(int i, Serializable serializable) {
    }
}
