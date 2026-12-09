package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class aoe {
    public static final z1d a = new z1d("/t/p/w\\d+/");
    public static final Set b = ze0.f1(new String[]{"ended", "canceled", "cancelled"});

    public static final ea8 a(String str) {
        gu3 gu3Var = gu3.a;
        o37 o37VarE = gu3.E(str);
        if (o37VarE != null) {
            return gu3.t(o37VarE.e());
        }
        return null;
    }

    public static final List b(Double d, Integer num, Integer num2, Double d2, Double d3, Double d4, Double d5) {
        one oneVar;
        one oneVar2;
        one oneVar3;
        one oneVar4;
        one oneVar5;
        one oneVar6;
        one oneVar7 = null;
        if (d != null) {
            oneVar = new one(mz1.t, p7b.P(d.doubleValue()));
        } else {
            oneVar = null;
        }
        if (num != null) {
            oneVar2 = new one(mz1.u, bjb.j(num.intValue(), "%"));
        } else {
            oneVar2 = null;
        }
        if (num2 != null) {
            oneVar3 = new one(mz1.v, String.valueOf(num2.intValue()));
        } else {
            oneVar3 = null;
        }
        if (d2 != null) {
            oneVar4 = new one(mz1.w, p7b.P(d2.doubleValue()));
        } else {
            oneVar4 = null;
        }
        if (d3 != null) {
            oneVar5 = new one(mz1.x, p7b.P(d3.doubleValue()));
        } else {
            oneVar5 = null;
        }
        if (d4 != null) {
            oneVar6 = new one(mz1.y, p7b.P(d4.doubleValue()));
        } else {
            oneVar6 = null;
        }
        if (d5 != null) {
            oneVar7 = new one(mz1.z, p7b.P(d5.doubleValue()));
        }
        return ze0.M0(new one[]{oneVar, oneVar2, oneVar3, oneVar4, oneVar5, oneVar6, oneVar7});
    }
}
