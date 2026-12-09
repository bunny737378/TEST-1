package defpackage;

import android.content.Context;
import android.util.Log;
import android.widget.RemoteViews;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gd0 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ gd0(et5 et5Var, v12 v12Var, List list, e4a e4aVar, hc3 hc3Var, ml7 ml7Var, List list2, e4a e4aVar2, d5g d5gVar) {
        this.q = (byte) 1;
        this.t = et5Var;
        this.u = v12Var;
        this.v = list;
        this.w = e4aVar;
        this.x = hc3Var;
        this.y = ml7Var;
        this.z = list2;
        this.A = e4aVar2;
        this.B = d5gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        o1b o1bVar;
        boolean zBooleanValue;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.y;
        Object obj7 = this.x;
        Object obj8 = this.w;
        Object obj9 = this.v;
        Object obj10 = this.u;
        Object obj11 = this.t;
        switch (b) {
            case 0:
                o1d o1dVar = (o1d) obj11;
                o1d o1dVar2 = (o1d) obj10;
                o1d o1dVar3 = (o1d) obj9;
                RemoteViews remoteViews = (RemoteViews) obj4;
                t27 t27Var = (t27) obj3;
                o1d o1dVar4 = (o1d) obj8;
                o1d o1dVar5 = (o1d) obj7;
                o1d o1dVar6 = (o1d) obj6;
                o1d o1dVar7 = (o1d) obj5;
                ux5 ux5Var = (ux5) obj2;
                if (ux5Var instanceof le) {
                    if (o1dVar.q != null) {
                        Log.w("GlanceAppWidget", "More than one clickable defined on the same GlanceModifier, only the last one will be used.");
                    }
                    o1dVar.q = ux5Var;
                    return woiVar;
                }
                if (ux5Var instanceof u8k) {
                    o1dVar2.q = ux5Var;
                    return woiVar;
                }
                if (ux5Var instanceof nb6) {
                    o1dVar3.q = ux5Var;
                    return woiVar;
                }
                if (ux5Var instanceof d21) {
                    d21 d21Var = (d21) ux5Var;
                    int i = t27Var.a;
                    if (d21Var instanceof c21) {
                        int i2 = ((c21) d21Var).a.a;
                        remoteViews.getClass();
                        remoteViews.setInt(i, "setBackgroundResource", i2);
                        return woiVar;
                    }
                    if (!(d21Var instanceof b21)) {
                        qp3.c();
                        return null;
                    }
                    int iY = rn3.Y(((b21) d21Var).a.a);
                    remoteViews.getClass();
                    remoteViews.setInt(i, "setBackgroundColor", iY);
                    return woiVar;
                }
                if (ux5Var instanceof o1b) {
                    o1b o1bVar2 = (o1b) o1dVar4.q;
                    if (o1bVar2 != null) {
                        o1b o1bVar3 = (o1b) ux5Var;
                        o1bVar = new o1b(o1bVar2.a.a(o1bVar3.a), o1bVar2.b.a(o1bVar3.b), o1bVar2.c.a(o1bVar3.c), o1bVar2.d.a(o1bVar3.d), o1bVar2.e.a(o1bVar3.e), o1bVar2.f.a(o1bVar3.f));
                    } else {
                        o1bVar = (o1b) ux5Var;
                    }
                    o1dVar4.q = o1bVar;
                    return woiVar;
                }
                if (ux5Var instanceof nb3) {
                    o1dVar5.q = ((nb3) ux5Var).a;
                    return woiVar;
                }
                if (ux5Var instanceof bn) {
                    return woiVar;
                }
                if (ux5Var instanceof wp4) {
                    o1dVar6.q = ux5Var;
                    return woiVar;
                }
                if (ux5Var instanceof y7e) {
                    o1dVar7.q = ux5Var;
                    return woiVar;
                }
                Log.w("GlanceAppWidget", "Unknown modifier '" + ux5Var + "', nothing done.");
                return woiVar;
            case 1:
                et5 et5Var = (et5) obj11;
                v12 v12Var = (v12) obj10;
                List list = (List) obj9;
                e4a e4aVar = (e4a) obj8;
                hc3 hc3Var = (hc3) obj7;
                ml7 ml7Var = (ml7) obj6;
                List list2 = (List) obj5;
                e4a e4aVar2 = (e4a) obj4;
                d5g d5gVar = (d5g) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    sr9 sr9VarX = hoe.X(pr9.q);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarX);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    String str = ((q12) e4aVar2.getValue()).a;
                    boolean z = ((q12) e4aVar2.getValue()).f;
                    String str2 = ((q12) e4aVar2.getValue()).c;
                    boolean zI = uu5Var.i(v12Var);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (zI || objT == jy1Var) {
                        objT = new qi(v12Var, (byte) 17);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zI2 = uu5Var.i(v12Var);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new j0(v12Var, (byte) 16);
                        uu5Var.t0(objT2);
                    }
                    cz1.b(str, z, str2, et5Var, et5Var2, (gt5) objT2, uu5Var, 0);
                    if (list.size() > 1) {
                        uu5Var.i0(-1664083932);
                        Integer num = (Integer) e4aVar.getValue();
                        int iIntValue2 = num != null ? num.intValue() : ((Number) d5gVar.getValue()).intValue();
                        boolean zG = uu5Var.g(e4aVar) | uu5Var.i(hc3Var) | uu5Var.g(ml7Var) | uu5Var.i(list2);
                        Object objT3 = uu5Var.T();
                        if (zG || objT3 == jy1Var) {
                            mf mfVar = new mf((Object) hc3Var, (Object) e4aVar, (Object) ml7Var, (Object) list2, (byte) 6);
                            uu5Var.t0(mfVar);
                            objT3 = mfVar;
                        }
                        cz1.J(list, iIntValue2, (gt5) objT3, uu5Var, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1663643794);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                yy1.p((nj3) obj11, (List) obj10, (tdb) obj9, (deb) obj8, (gt5) obj7, (et5) obj6, (gt5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(12582913));
                return woiVar;
            case 3:
                txi txiVar = (txi) obj9;
                o1d o1dVar8 = (o1d) obj11;
                n1d n1dVar = (n1d) obj8;
                eu0 eu0Var = (eu0) obj7;
                j1d j1dVar = (j1d) obj6;
                l76 l76Var = (l76) obj5;
                hc3 hc3Var2 = (hc3) obj4;
                e4a e4aVar3 = (e4a) obj3;
                jmb jmbVar = (jmb) obj;
                rma rmaVar = (rma) obj2;
                jmbVar.getClass();
                if (((j1d) obj10).q) {
                    jmbVar.a();
                    xuh.p(txiVar, jmbVar, 0L);
                    Boolean bool = (Boolean) o1dVar8.q;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        boolean z2 = ((gt5) e4aVar3.getValue()) != null && Math.abs(Float.intBitsToFloat((int) (rmaVar.a >> 32))) > Math.abs(Float.intBitsToFloat((int) (rmaVar.a & 4294967295L)));
                        o1dVar8.q = Boolean.valueOf(z2);
                        zBooleanValue = z2;
                    }
                    if (zBooleanValue) {
                        gt5 gt5Var = (gt5) e4aVar3.getValue();
                        if (gt5Var != null) {
                            gt5Var.j(Float.valueOf(Float.intBitsToFloat((int) (rmaVar.a >> 32))));
                        }
                    } else {
                        long jI = rma.i(n1dVar.q, rmaVar.a);
                        n1dVar.q = jI;
                        boolean z3 = rma.d(jI) > eu0Var.f * 0.25f;
                        if (z3 && !j1dVar.q) {
                            l76Var.a(23);
                        }
                        j1dVar.q = z3;
                        i53.A(hc3Var2, null, null, new jz((byte) 4, n1dVar.q, null, eu0Var), 3);
                    }
                }
                return woiVar;
            case 4:
                ((Integer) obj2).getClass();
                q7b.r((jld) obj11, (et5) obj10, (gt5) obj9, (gt5) obj8, (vt5) obj7, (gt5) obj6, (gt5) obj5, (qnc) obj4, (fj3) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 5:
                ((Integer) obj2).getClass();
                o2e.h((mui) obj11, (ne6) obj10, (v30) obj9, (wv0) obj8, (et5) obj7, (et5) obj6, (Boolean) obj5, (String) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                o2e.s((et5) obj11, (ut5) obj10, (ut5) obj9, (wt5) obj8, (gt5) obj7, (ut5) obj6, (z3e) obj5, (qnc) obj4, (fj3) obj3, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ gd0(j1d j1dVar, txi txiVar, o1d o1dVar, n1d n1dVar, eu0 eu0Var, j1d j1dVar2, l76 l76Var, hc3 hc3Var, e4a e4aVar) {
        this.q = (byte) 3;
        this.u = j1dVar;
        this.v = txiVar;
        this.t = o1dVar;
        this.w = n1dVar;
        this.x = eu0Var;
        this.y = j1dVar2;
        this.z = l76Var;
        this.A = hc3Var;
        this.B = e4aVar;
    }

    public /* synthetic */ gd0(o1d o1dVar, o1d o1dVar2, o1d o1dVar3, Context context, RemoteViews remoteViews, t27 t27Var, o1d o1dVar4, o1d o1dVar5, o1d o1dVar6, xgi xgiVar, o1d o1dVar7, o1d o1dVar8, o1d o1dVar9) {
        this.q = (byte) 0;
        this.t = o1dVar;
        this.u = o1dVar2;
        this.v = o1dVar3;
        this.A = remoteViews;
        this.B = t27Var;
        this.w = o1dVar4;
        this.x = o1dVar6;
        this.y = o1dVar8;
        this.z = o1dVar9;
    }

    public /* synthetic */ gd0(Object obj, Object obj2, Object obj3, Object obj4, qt5 qt5Var, qt5 qt5Var2, Object obj5, Object obj6, Object obj7, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = qt5Var;
        this.y = qt5Var2;
        this.z = obj5;
        this.A = obj6;
        this.B = obj7;
    }
}
