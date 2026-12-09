package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ wt7 v;
    public final /* synthetic */ i1g w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ et5 y;

    public /* synthetic */ g3c(boolean z, boolean z2, wt7 wt7Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = z;
        this.u = z2;
        this.v = wt7Var;
        this.w = i1gVar;
        this.x = gt5Var;
        this.y = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        i1g i1gVar;
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = wt7.v.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        boolean z2 = this.t;
                        if (!zHasNext) {
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                int i2 = i + 1;
                                wt7 wt7Var = (wt7) arrayList.get(i);
                                String strD0 = ual.d0(aab.W(wt7Var, this.u, z2), uu5Var);
                                if (wt7Var == this.v) {
                                    i1gVar = this.w;
                                    z = true;
                                } else {
                                    i1gVar = i1g.t;
                                    z = false;
                                }
                                gt5 gt5Var = this.x;
                                boolean zG = uu5Var.g(gt5Var) | uu5Var.e(wt7Var.ordinal());
                                Object objT = uu5Var.T();
                                if (zG || objT == a13.a) {
                                    objT = new ly9((Object) gt5Var, (Object) wt7Var, (byte) 24);
                                    uu5Var.t0(objT);
                                }
                                p7b.C(strD0, z, i1gVar, (et5) objT, this.y, null, false, null, uu5Var, 0);
                                i = i2;
                                z2 = z2;
                            }
                            break;
                        } else {
                            Object next = it.next();
                            wt7 wt7Var2 = (wt7) next;
                            if (!z2 || wt7Var2 != wt7.t) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    qf2.d(0, 30, null, uu5Var2, null, ual.d0(R.string.sort_by, uu5Var2), null, false);
                    p7e.a(null, ul8.N(2075579645, new g3c(this.t, this.u, this.v, this.w, this.x, this.y, (byte) 0), uu5Var2), uu5Var2, 48, 1);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
