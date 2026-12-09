package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class az9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ osh v;
    public final /* synthetic */ Context w;
    public final /* synthetic */ boolean x;

    public /* synthetic */ az9(String str, boolean z, osh oshVar, Context context, boolean z2, byte b) {
        this.q = b;
        this.t = str;
        this.u = z;
        this.v = oshVar;
        this.w = context;
        this.x = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        yn1 yn1Var = yn1.a;
        boolean z = this.x;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    final String str = this.t;
                    boolean zG = uu5Var.g(str);
                    final boolean z2 = this.u;
                    boolean zH = zG | uu5Var.h(z2);
                    final osh oshVar = this.v;
                    boolean zG2 = zH | uu5Var.g(oshVar);
                    final Context context = this.w;
                    boolean zI = zG2 | uu5Var.i(context);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        final byte b2 = 0;
                        et5 et5Var = new et5() { // from class: wx9
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b3 = b2;
                                woi woiVar2 = woi.a;
                                Context context2 = context;
                                osh oshVar2 = oshVar;
                                boolean z3 = z2;
                                String str2 = str;
                                switch (b3) {
                                    case 0:
                                        String strA = rsh.a(str2);
                                        if (z3 && strA != null) {
                                            oshVar2.b(strA);
                                        } else {
                                            ez1.P(context2, str2);
                                        }
                                        break;
                                    default:
                                        String strA2 = rsh.a(str2);
                                        if (z3 && strA2 != null) {
                                            oshVar2.b(strA2);
                                        } else {
                                            ez1.P(context2, str2);
                                        }
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var.t0(et5Var);
                        objT = et5Var;
                    }
                    sy1.n(0, (et5) objT, uu5Var, yn1Var.a(pr9Var, xe8.C), z);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    final String str2 = this.t;
                    boolean zG3 = uu5Var2.g(str2);
                    final boolean z3 = this.u;
                    boolean zH2 = zG3 | uu5Var2.h(z3);
                    final osh oshVar2 = this.v;
                    boolean zG4 = zH2 | uu5Var2.g(oshVar2);
                    final Context context2 = this.w;
                    boolean zI2 = zG4 | uu5Var2.i(context2);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        final byte b3 = 1;
                        et5 et5Var2 = new et5() { // from class: wx9
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b4 = b3;
                                woi woiVar2 = woi.a;
                                Context context3 = context2;
                                osh oshVar3 = oshVar2;
                                boolean z4 = z3;
                                String str3 = str2;
                                switch (b4) {
                                    case 0:
                                        String strA = rsh.a(str3);
                                        if (z4 && strA != null) {
                                            oshVar3.b(strA);
                                        } else {
                                            ez1.P(context3, str3);
                                        }
                                        break;
                                    default:
                                        String strA2 = rsh.a(str3);
                                        if (z4 && strA2 != null) {
                                            oshVar3.b(strA2);
                                        } else {
                                            ez1.P(context3, str3);
                                        }
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var2.t0(et5Var2);
                        objT2 = et5Var2;
                    }
                    sy1.n(0, (et5) objT2, uu5Var2, yn1Var.a(pr9Var, xe8.C), z);
                }
                break;
        }
        return woiVar;
    }
}
