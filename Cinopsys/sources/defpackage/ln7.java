package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ln7 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ int u;

    public /* synthetic */ ln7(int i, cz2 cz2Var) {
        this.q = (byte) 2;
        this.u = i;
        this.t = cz2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.t;
        int i = this.u;
        switch (b) {
            case 0:
                Object obj4 = (rl7) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(obj4) ? 4 : 2;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    cz2Var.n(obj4, Integer.valueOf(i), uu5Var, Integer.valueOf(iIntValue & 14));
                } else {
                    uu5Var.b0();
                }
                break;
            case 1:
                Object obj5 = (sn7) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? uu5Var2.g(obj5) : uu5Var2.i(obj5) ? 4 : 2;
                }
                if ((iIntValue2 & 19) == 18 && uu5Var2.G()) {
                    uu5Var2.b0();
                } else {
                    cz2Var.n(obj5, Integer.valueOf(i), uu5Var2, Integer.valueOf(iIntValue2 & 14));
                }
                break;
            default:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var3.g(ao1Var) ? 4 : 2;
                }
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    int iT0 = cz1.t0(ao1Var.c(), 80.0f, 8.0f);
                    int iMax = Math.max(i, 3);
                    if (iT0 > iMax) {
                        iT0 = iMax;
                    }
                    if (iT0 < 1) {
                        iT0 = 1;
                    }
                    bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var3, 6);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    int i2 = 0;
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var);
                    u03.d.getClass();
                    uu5Var3.m0();
                    boolean z = uu5Var3.T;
                    et5 et5Var = ci7.l0;
                    if (z) {
                        uu5Var3.l(et5Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var4, uu5Var3, bo2VarA);
                    tl8.P(e00Var3, uu5Var3, scbVarM);
                    tb2.x(iHashCode, uu5Var3, e00Var2, uu5Var3);
                    tl8.P(e00Var, uu5Var3, sr9VarF0);
                    uu5Var3.i0(1951237244);
                    ArrayList arrayList = new ArrayList(i);
                    for (int i3 = 0; i3 < i; i3++) {
                        arrayList.add(Integer.valueOf(i3));
                    }
                    ArrayList arrayListD0 = ql2.D0(arrayList, iT0);
                    int size = arrayListD0.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = arrayListD0.get(i4);
                        int i5 = i4 + 1;
                        List list = (List) obj6;
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        ArrayList arrayList2 = arrayListD0;
                        int i6 = size;
                        xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var3, 6);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                        u03.d.getClass();
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(et5Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var4, uu5Var3, xhdVarA);
                        tl8.P(e00Var3, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
                        Iterator itP = b3.p(uu5Var3, sr9VarF1, e00Var, -1424875117, list);
                        while (itP.hasNext()) {
                            Object objValueOf = Integer.valueOf(((Number) itP.next()).intValue());
                            List list2 = list;
                            if (1.0f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            cz2Var.n(objValueOf, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), uu5Var3, Integer.valueOf(i2));
                            list = list2;
                        }
                        uu5Var3.r(i2);
                        uu5Var3.i0(-1424872744);
                        int size2 = iT0 - list.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7;
                            if (1.0f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            ayc.k(uu5Var3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                            i7 = i8 + 1;
                        }
                        uu5Var3.r(false);
                        uu5Var3.r(true);
                        i4 = i5;
                        i2 = 0;
                        arrayListD0 = arrayList2;
                        size = i6;
                    }
                    uu5Var3.r(i2);
                    uu5Var3.r(true);
                } else {
                    uu5Var3.b0();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ln7(cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = cz2Var;
        this.u = i;
    }
}
