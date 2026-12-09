package defpackage;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class mz9 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ mz9(ArrayList arrayList, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = arrayList;
        this.u = gt5Var;
        this.v = gt5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x016b A[PHI: r4
      0x016b: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v5 java.lang.String), (r4v9 java.lang.String) binds: [B:62:0x0133, B:66:0x013c, B:69:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        ArrayList arrayList = this.t;
        gt5 gt5Var = this.u;
        jy1 jy1Var = a13.a;
        gt5 gt5Var2 = this.v;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    lf9 lf9Var = (lf9) arrayList.get(iIntValue);
                    uu5Var.i0(-405388238);
                    qh9 qh9Var = lf9Var.a;
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.i(lf9Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new lz9(gt5Var, lf9Var, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.i(lf9Var);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new lz9(gt5Var2, lf9Var, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var2 = (et5) objT2;
                    String str2 = lf9Var.b;
                    String string = null;
                    if (str2 == null) {
                        str = string;
                    } else {
                        if (xcg.X0(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str = string;
                        } else if (str2.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String strValueOf = String.valueOf(str2.charAt(0));
                            strValueOf.getClass();
                            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            sb.append((Object) upperCase);
                            sb.append(str2.substring(1));
                            string = sb.toString();
                            str = string;
                        } else {
                            str = str2;
                        }
                    }
                    xg7.O(qh9Var, et5Var, et5Var2, str, lf9Var.a.b == wh9.t, uu5Var, 0, 0);
                    uu5Var.r(false);
                }
                break;
            default:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(rl7Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    lf9 lf9Var2 = (lf9) arrayList.get(iIntValue3);
                    uu5Var2.i0(-45741398);
                    boolean zG3 = uu5Var2.g(gt5Var) | uu5Var2.i(lf9Var2);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new lz9(gt5Var, lf9Var2, (byte) 2);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    boolean zG4 = uu5Var2.g(gt5Var2) | uu5Var2.i(lf9Var2);
                    Object objT4 = uu5Var2.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new lz9(gt5Var2, lf9Var2, (byte) 3);
                        uu5Var2.t0(objT4);
                    }
                    c6e.j(lf9Var2, et5Var3, (et5) objT4, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
