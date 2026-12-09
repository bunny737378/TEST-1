package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class by6 {
    public final h4d a;
    public final y90 b;
    public final fc0 c;

    public by6(h4d h4dVar, y90 y90Var, fc0 fc0Var) {
        h4dVar.getClass();
        y90Var.getClass();
        fc0Var.getClass();
        this.a = h4dVar;
        this.b = y90Var;
        this.c = fc0Var;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0149  */
    /* JADX WARN: Code duplicated, block: B:52:0x0151  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(fji fjiVar, la3 la3Var) {
        ay6 ay6Var;
        fji fjiVar2;
        Object objV;
        zx6 zx6Var;
        fji fjiVar3;
        String strI;
        if (la3Var instanceof ay6) {
            ay6Var = (ay6) la3Var;
            int i = ay6Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ay6Var.z = i - Integer.MIN_VALUE;
            } else {
                ay6Var = new ay6(this, la3Var);
            }
        } else {
            ay6Var = new ay6(this, la3Var);
        }
        Object obj = ay6Var.x;
        int i2 = ay6Var.z;
        if (i2 == 0) {
            d26.N(obj);
            h4d h4dVar = this.a;
            oe5 oe5Var = h4dVar.a;
            boolean zD = oe5Var.d("inapp_review_enabled");
            int iF = (int) oe5Var.f("inapp_review_min_days_since_install");
            int iF2 = (int) oe5Var.f("inapp_review_min_sessions");
            int iF3 = (int) oe5Var.f("inapp_review_min_actions");
            int iF4 = (int) oe5Var.f("inapp_review_cooldown_days");
            boolean zD2 = oe5Var.d("inapp_review_prompt_once_per_version");
            List listH = h4dVar.h(oe5Var.g("inapp_review_trigger_events"));
            fji.q.getClass();
            zx6 zx6Var2 = new zx6(zD, iF, iF2, iF3, iF4, zD2, evg.b(listH));
            fjiVar2 = fjiVar;
            ay6Var.v = fjiVar2;
            ay6Var.w = zx6Var2;
            ay6Var.z = 1;
            objV = bf3.v(this.b.b, ay6Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
            zx6Var = zx6Var2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zx6Var = ay6Var.w;
            fji fjiVar4 = ay6Var.v;
            d26.N(obj);
            objV = obj;
            fjiVar2 = fjiVar4;
        }
        rq4 rq4Var = (rq4) objV;
        boolean z = zx6Var.a;
        int i3 = zx6Var.b;
        int i4 = zx6Var.c;
        int i5 = zx6Var.d;
        int i6 = zx6Var.e;
        boolean z2 = zx6Var.f;
        ArrayList arrayList = zx6Var.g;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList.get(i7);
            i7++;
            arrayList2.add(((fji) obj2).name());
        }
        long j = rq4Var.a;
        int i8 = rq4Var.b;
        int i9 = rq4Var.c;
        long j2 = rq4Var.d;
        String str = rq4Var.e;
        String strName = fjiVar2.name();
        this.c.getClass();
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        strName.getClass();
        if (z) {
            if (arrayList2.contains(strName)) {
                if (j != 0) {
                    fjiVar3 = fjiVar2;
                    if ((jA - j) / 86400000 >= i3) {
                        if (i8 < i4) {
                            strI = bjb.i(i8, i4, "Session count ", " < required ");
                        } else if (i9 < i5) {
                            strI = bjb.i(i9, i5, "Actions count ", " < required ");
                        } else if (j2 == 0 || (jA - j2) / 86400000 >= i6) {
                            strI = (z2 && str.equals("2.2.114")) ? "Already prompted for this version" : null;
                        } else {
                            strI = "Cooldown period not elapsed";
                        }
                    }
                } else {
                    fjiVar3 = fjiVar2;
                }
                strI = "Minimum days since install not met";
            } else {
                strI = lra.p("Trigger event ", strName, " is not in allowed list");
            }
            if (strI == null) {
                vc7 vc7Var = ef8.b;
                return new udd(strI);
            }
            vc7 vc7Var2 = ef8.b;
            fjiVar3.toString();
            return tdd.a;
        }
        strI = "Review prompts are disabled via remote config";
        fjiVar3 = fjiVar2;
        if (strI == null) {
            vc7 vc7Var3 = ef8.b;
            return new udd(strI);
        }
        vc7 vc7Var4 = ef8.b;
        fjiVar3.toString();
        return tdd.a;
    }
}
