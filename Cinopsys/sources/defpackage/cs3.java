package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cs3 implements ut5 {
    public final /* synthetic */ ck5 A;
    public final /* synthetic */ et5 B;
    public final /* synthetic */ et5 C;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ er3 w;
    public final /* synthetic */ vv1 x;
    public final /* synthetic */ u47 y;
    public final /* synthetic */ cr3 z;

    public /* synthetic */ cs3(vv1 vv1Var, long j, u47 u47Var, sr9 sr9Var, cr3 cr3Var, et5 et5Var, et5 et5Var2, ck5 ck5Var, gt5 gt5Var, er3 er3Var) {
        this.x = vv1Var;
        this.u = j;
        this.y = u47Var;
        this.t = sr9Var;
        this.z = cr3Var;
        this.B = et5Var;
        this.C = et5Var2;
        this.A = ck5Var;
        this.v = gt5Var;
        this.w = er3Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    final vv1 vv1Var = this.x;
                    final int i = vv1Var.g(vv1Var.h()).a;
                    final int i2 = vv1Var.f(this.u).a;
                    final u47 u47Var = this.y;
                    ml7 ml7VarA = pl7.a(Math.max(0, (i2 - u47Var.q) - 3), 2, uu5Var);
                    v56 v56Var = new v56(3);
                    final cr3 cr3Var = this.z;
                    sr9 sr9VarW = v76.w(this.t, cr3Var.a, qt.e);
                    akd akdVar = jn4.f;
                    ee0 ee0Var = new ee0(16.0f, true, new ds());
                    boolean zI = uu5Var.i(u47Var) | uu5Var.i(vv1Var);
                    final et5 et5Var = this.B;
                    boolean zG = zI | uu5Var.g(et5Var);
                    final et5 et5Var2 = this.C;
                    boolean zG2 = zG | uu5Var.g(et5Var2) | uu5Var.e(i2);
                    final ck5 ck5Var = this.A;
                    boolean zG3 = zG2 | uu5Var.g(ck5Var) | uu5Var.e(i);
                    final gt5 gt5Var = this.v;
                    boolean zG4 = zG3 | uu5Var.g(gt5Var);
                    final er3 er3Var = this.w;
                    boolean zG5 = zG4 | uu5Var.g(er3Var) | uu5Var.g(cr3Var);
                    Object objT = uu5Var.T();
                    if (zG5 || objT == a13.a) {
                        gt5 gt5Var2 = new gt5() { // from class: fs3
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // defpackage.gt5
                            public final Object j(Object obj3) {
                                int size;
                                nk7 nk7Var = (nk7) obj3;
                                final u47 u47Var2 = u47Var;
                                u47Var2.getClass();
                                if (!(u47Var2 instanceof Collection)) {
                                    Iterator it = u47Var2.iterator();
                                    int i3 = 0;
                                    do {
                                        t47 t47Var = (t47) it;
                                        if (t47Var.u) {
                                            t47Var.next();
                                            i3++;
                                        } else {
                                            size = i3;
                                        }
                                    } while (i3 >= 0);
                                    bn1.a0();
                                    throw null;
                                }
                                size = ((Collection) u47Var2).size();
                                final vv1 vv1Var2 = vv1Var;
                                final et5 et5Var3 = et5Var;
                                final et5 et5Var4 = et5Var2;
                                final int i4 = i2;
                                final ck5 ck5Var2 = ck5Var;
                                final int i5 = i;
                                final gt5 gt5Var3 = gt5Var;
                                final er3 er3Var2 = er3Var;
                                final cr3 cr3Var2 = cr3Var;
                                nk7.u0(nk7Var, size, null, new cz2(-1895584772, true, new wt5() { // from class: is3
                                    @Override // defpackage.wt5
                                    public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                        int iIntValue2 = ((Integer) obj5).intValue();
                                        uu5 uu5Var2 = (uu5) obj6;
                                        int iIntValue3 = ((Integer) obj7).intValue();
                                        if ((iIntValue3 & 48) == 0) {
                                            iIntValue3 |= uu5Var2.e(iIntValue2) ? 32 : 16;
                                        }
                                        if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                            int i6 = iIntValue2 + u47Var2.q;
                                            String strA = sv1.a(i6, vv1Var2.a, 7);
                                            sr9 sr9VarD = pr9.q;
                                            sr9 sr9VarM = ttf.m(sr9VarD, 72.0f, 36.0f);
                                            et5 et5Var5 = et5Var3;
                                            boolean zG6 = uu5Var2.g(et5Var5);
                                            et5 et5Var6 = et5Var4;
                                            boolean zG7 = zG6 | uu5Var2.g(et5Var6);
                                            Object objT2 = uu5Var2.T();
                                            jy1 jy1Var = a13.a;
                                            if (zG7 || objT2 == jy1Var) {
                                                objT2 = new g6(et5Var5, et5Var6, (byte) 20);
                                                uu5Var2.t0(objT2);
                                            }
                                            sr9 sr9VarJ = ihk.j(sr9VarM, (gt5) objT2);
                                            int i7 = i4;
                                            if (i6 == i7) {
                                                sr9VarD = d77.d(sr9VarD, ck5Var2);
                                            }
                                            sr9 sr9VarK = sr9VarJ.K(sr9VarD);
                                            boolean z = i6 == i7;
                                            boolean z2 = i6 == i5;
                                            gt5 gt5Var4 = gt5Var3;
                                            boolean zG8 = uu5Var2.g(gt5Var4) | uu5Var2.e(i6);
                                            Object objT3 = uu5Var2.T();
                                            if (zG8 || objT3 == jy1Var) {
                                                objT3 = new pf(gt5Var4, i6, (byte) 3);
                                                uu5Var2.t0(objT3);
                                            }
                                            er3Var2.getClass();
                                            us3.m(strA, sr9VarK, z, z2, (et5) objT3, String.format(bv3.A(R.string.m3c_date_picker_navigate_to_year_description, uu5Var2), Arrays.copyOf(new Object[]{strA}, 1)), cr3Var2, uu5Var2, 0);
                                        } else {
                                            uu5Var2.b0();
                                        }
                                        return woi.a;
                                    }
                                }), 14);
                                return woi.a;
                            }
                        };
                        uu5Var.t0(gt5Var2);
                        objT = gt5Var2;
                    }
                    jn4.m(v56Var, sr9VarW, ml7VarA, null, ee0Var, akdVar, null, false, null, (gt5) objT, uu5Var, 1572864);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                us3.n(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ cs3(sr9 sr9Var, long j, gt5 gt5Var, er3 er3Var, vv1 vv1Var, u47 u47Var, cr3 cr3Var, ck5 ck5Var, et5 et5Var, et5 et5Var2, int i) {
        this.t = sr9Var;
        this.u = j;
        this.v = gt5Var;
        this.w = er3Var;
        this.x = vv1Var;
        this.y = u47Var;
        this.z = cr3Var;
        this.A = ck5Var;
        this.B = et5Var;
        this.C = et5Var2;
    }
}
