package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fjk implements c3d, mtk, koa, vfg {
    public Object q;
    public Object t;

    public fjk(byte b) {
        switch (b) {
            case 8:
                this.q = new TreeMap();
                this.t = new TreeMap();
                break;
            default:
                this.q = new HashMap();
                this.t = new qsk((byte) 6);
                qsk qskVar = new qsk((byte) 0);
                otk otkVar = otk.x;
                ArrayList arrayList = qskVar.a;
                arrayList.add(otkVar);
                arrayList.add(otk.y);
                arrayList.add(otk.z);
                arrayList.add(otk.A);
                arrayList.add(otk.B);
                arrayList.add(otk.C);
                arrayList.add(otk.D);
                b(qskVar);
                qsk qskVar2 = new qsk((byte) 1);
                otk otkVar2 = otk.O;
                ArrayList arrayList2 = qskVar2.a;
                arrayList2.add(otkVar2);
                arrayList2.add(otk.b0);
                arrayList2.add(otk.c0);
                arrayList2.add(otk.d0);
                arrayList2.add(otk.e0);
                arrayList2.add(otk.g0);
                arrayList2.add(otk.h0);
                arrayList2.add(otk.m0);
                b(qskVar2);
                qsk qskVar3 = new qsk((byte) 2);
                otk otkVar3 = otk.v;
                ArrayList arrayList3 = qskVar3.a;
                arrayList3.add(otkVar3);
                arrayList3.add(otk.E);
                arrayList3.add(otk.F);
                arrayList3.add(otk.G);
                arrayList3.add(otk.L);
                arrayList3.add(otk.I);
                arrayList3.add(otk.M);
                arrayList3.add(otk.Q);
                arrayList3.add(otk.f0);
                arrayList3.add(otk.r0);
                arrayList3.add(otk.u0);
                arrayList3.add(otk.x0);
                arrayList3.add(otk.y0);
                b(qskVar3);
                qsk qskVar4 = new qsk((byte) 3);
                otk otkVar4 = otk.u;
                ArrayList arrayList4 = qskVar4.a;
                arrayList4.add(otkVar4);
                arrayList4.add(otk.l0);
                arrayList4.add(otk.o0);
                b(qskVar4);
                qsk qskVar5 = new qsk((byte) 4);
                otk otkVar5 = otk.R;
                ArrayList arrayList5 = qskVar5.a;
                arrayList5.add(otkVar5);
                arrayList5.add(otk.S);
                arrayList5.add(otk.T);
                arrayList5.add(otk.U);
                arrayList5.add(otk.V);
                arrayList5.add(otk.W);
                arrayList5.add(otk.X);
                arrayList5.add(otk.C0);
                b(qskVar5);
                qsk qskVar6 = new qsk((byte) 5);
                otk otkVar6 = otk.t;
                ArrayList arrayList6 = qskVar6.a;
                arrayList6.add(otkVar6);
                arrayList6.add(otk.N);
                arrayList6.add(otk.i0);
                arrayList6.add(otk.j0);
                arrayList6.add(otk.k0);
                arrayList6.add(otk.p0);
                arrayList6.add(otk.q0);
                arrayList6.add(otk.s0);
                arrayList6.add(otk.t0);
                arrayList6.add(otk.w0);
                b(qskVar6);
                qsk qskVar7 = new qsk((byte) 7);
                otk otkVar7 = otk.w;
                ArrayList arrayList7 = qskVar7.a;
                arrayList7.add(otkVar7);
                arrayList7.add(otk.H);
                arrayList7.add(otk.J);
                arrayList7.add(otk.K);
                arrayList7.add(otk.P);
                arrayList7.add(otk.Y);
                arrayList7.add(otk.Z);
                arrayList7.add(otk.a0);
                arrayList7.add(otk.n0);
                arrayList7.add(otk.v0);
                arrayList7.add(otk.z0);
                arrayList7.add(otk.A0);
                arrayList7.add(otk.B0);
                b(qskVar7);
                break;
        }
    }

    @Override // defpackage.mtk
    public final gi a(dsk dskVar) {
        gi giVarH = ((gi) this.q).h();
        giVarH.k((String) this.t, dskVar);
        return giVarH;
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        xjk xjkVar = new xjk((gjk) this.q, (jyg) obj2);
        tjk tjkVar = (tjk) ((rjk) obj).u();
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) this.t;
        aw2 aw2Var = new aw2(-1, -1, 0, true);
        Parcelable.Creator<j60> creator = j60.CREATOR;
        j60 j60Var = new j60(aw2Var, false);
        j60Var.u = false;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(tjkVar.h);
        int i = ljk.a;
        parcelObtain.writeStrongBinder(xjkVar);
        ljk.b(parcelObtain, authorizationRequest);
        ljk.b(parcelObtain, j60Var);
        tjkVar.a(parcelObtain, 1);
    }

    public final void b(qsk qskVar) {
        ArrayList arrayList = qskVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((HashMap) this.q).put(Integer.valueOf(((otk) obj).q).toString(), qskVar);
        }
    }

    public final dsk c(gi giVar, dsk dskVar) {
        u1l.k(giVar);
        if (!(dskVar instanceof gsk)) {
            return dskVar;
        }
        gsk gskVar = (gsk) dskVar;
        ArrayList arrayList = gskVar.t;
        String str = gskVar.q;
        HashMap map = (HashMap) this.q;
        return (map.containsKey(str) ? (qsk) map.get(str) : (qsk) this.t).a(str, giVar, arrayList);
    }

    public final void d(gi giVar, w1 w1Var) {
        h8l h8lVar = new h8l(w1Var);
        TreeMap treeMap = (TreeMap) this.q;
        for (Integer num : treeMap.keySet()) {
            jkk jkkVarA = ((jkk) w1Var.u).clone();
            dsk dskVarA = ((csk) treeMap.get(num)).a(giVar, Collections.singletonList(h8lVar));
            int iG = dskVarA instanceof cpk ? u1l.g(((cpk) dskVarA).q.doubleValue()) : -1;
            if (iG == 2 || iG == -1) {
                w1Var.u = jkkVarA;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.t;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            dsk dskVarA2 = ((csk) treeMap2.get((Integer) it.next())).a(giVar, Collections.singletonList(h8lVar));
            if (dskVarA2 instanceof cpk) {
                u1l.g(((cpk) dskVarA2).q.doubleValue());
            }
        }
    }

    @Override // defpackage.koa
    public final void e(nfl nflVar) {
        yel yelVar = (yel) this.q;
        jyg jygVar = (jyg) this.t;
        synchronized (yelVar.f) {
            yelVar.e.remove(jygVar);
        }
    }

    @Override // defpackage.vfg
    public final /* synthetic */ Object get() {
        return ((hd1) ((qzk) this.q).t).a(((onk) this.t).p());
    }

    public /* synthetic */ fjk(Object obj, Object obj2, boolean z) {
        this.q = obj2;
        this.t = obj;
    }

    public /* synthetic */ fjk(Object obj, Object obj2) {
        this.q = obj;
        this.t = obj2;
    }
}
