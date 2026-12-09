package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class uqe {
    public static final /* synthetic */ int a = 0;

    static {
        ayc.o0(300, 0, ol4.a, 2);
    }

    public static final void a(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(1361920385);
        int i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i | (uu5Var.i(cz2Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String strA = bv3.A(R.string.m3c_bottom_sheet_drag_handle_description, uu5Var);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            hqh.c(a7e.a1(uu5Var), ul8.N(1497042086, new df2(strA, (byte) 15), uu5Var), hqh.d(0, 7, uu5Var), sr9Var, false, cz2Var, uu5Var, ((i2 << 9) & 7168) | 48 | ((i2 << 21) & 234881024), 240);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new km(sr9Var, cz2Var, i, (byte) 3);
        }
    }

    public static final xqe b(final Set set, final gt5 gt5Var, uu5 uu5Var, int i, int i2) {
        final byte b = 0;
        final byte b2 = 1;
        final boolean z = (i2 & 32) != 0;
        final w04 w04Var = (w04) uu5Var.k(x13.e);
        boolean zG = uu5Var.g(w04Var) | uu5Var.d(56.0f);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        Object obj2 = objT;
        if (zG || objT == obj) {
            Object obj3 = new et5() { // from class: pqe
                @Override // defpackage.et5
                public final Object b() {
                    float fY0;
                    byte b3 = b;
                    w04 w04Var2 = w04Var;
                    switch (b3) {
                        case 0:
                            fY0 = w04Var2.y0(56.0f);
                            break;
                        default:
                            fY0 = w04Var2.y0(125.0f);
                            break;
                    }
                    return Float.valueOf(fY0);
                }
            };
            uu5Var.t0(obj3);
            obj2 = obj3;
        }
        final et5 et5Var = (et5) obj2;
        boolean zG2 = uu5Var.g(w04Var) | uu5Var.d(125.0f);
        Object objT2 = uu5Var.T();
        Object obj4 = objT2;
        if (zG2 || objT2 == obj) {
            Object obj5 = new et5() { // from class: pqe
                @Override // defpackage.et5
                public final Object b() {
                    float fY0;
                    byte b3 = b2;
                    w04 w04Var2 = w04Var;
                    switch (b3) {
                        case 0:
                            fY0 = w04Var2.y0(56.0f);
                            break;
                        default:
                            fY0 = w04Var2.y0(125.0f);
                            break;
                    }
                    return Float.valueOf(fY0);
                }
            };
            uu5Var.t0(obj5);
            obj4 = obj5;
        }
        final et5 et5Var2 = (et5) obj4;
        Object[] objArr = {set, gt5Var, Boolean.valueOf(z)};
        pq6 pq6Var = new pq6(new g8e((byte) 6), new wl3(set, et5Var, et5Var2, gt5Var, z), (byte) 29);
        int i3 = (((uu5Var.i(set) ? 1 : 0) | (uu5Var.g(et5Var) ? 1 : 0)) | (uu5Var.g(et5Var2) ? 1 : 0) ? 1 : 0) | (uu5Var.g(gt5Var) ? 1 : 0);
        if ((((458752 & i) ^ 196608) <= 131072 || !uu5Var.h(z)) && (i & 196608) != 131072) {
            b2 = 0;
        }
        int i4 = i3 | b2;
        Object objT3 = uu5Var.T();
        if (i4 != 0 || objT3 == obj) {
            Object obj6 = new et5(set, et5Var, et5Var2, gt5Var, z) { // from class: qqe
                public final /* synthetic */ Set q;
                public final /* synthetic */ et5 t;
                public final /* synthetic */ gt5 u;
                public final /* synthetic */ boolean v;

                {
                    this.u = gt5Var;
                    this.v = z;
                }

                @Override // defpackage.et5
                public final Object b() {
                    return new xqe(this.q, this.t, yqe.q, this.u, this.v);
                }
            };
            uu5Var.t0(obj6);
            objT3 = obj6;
        }
        return (xqe) bf3.Y(objArr, pq6Var, (et5) objT3, uu5Var, 0);
    }
}
