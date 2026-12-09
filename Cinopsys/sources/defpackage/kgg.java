package defpackage;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class kgg {
    public final h4d a;
    public final y90 b;
    public final bjg c;

    public kgg(h4d h4dVar, y90 y90Var, bjg bjgVar) {
        h4dVar.getClass();
        y90Var.getClass();
        bjgVar.getClass();
        this.a = h4dVar;
        this.b = y90Var;
        this.c = bjgVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:47:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0107  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:65:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(fji fjiVar, ja3 ja3Var) {
        jgg jggVar;
        fji fjiVar2;
        igg iggVar;
        rq4 rq4Var;
        fji fjiVar3;
        long j;
        long j2;
        boolean z;
        if (ja3Var instanceof jgg) {
            jggVar = (jgg) ja3Var;
            int i = jggVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                jggVar.A = i - Integer.MIN_VALUE;
            } else {
                jggVar = new jgg(this, ja3Var);
            }
        } else {
            jggVar = new jgg(this, ja3Var);
        }
        Object objV = jggVar.y;
        int i2 = jggVar.A;
        boolean z2 = true;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            h4d h4dVar = this.a;
            oe5 oe5Var = h4dVar.a;
            boolean zD = oe5Var.d("support_prompt_enabled");
            int iF = (int) oe5Var.f("support_prompt_min_days_since_install");
            int iF2 = (int) oe5Var.f("support_prompt_min_sessions");
            int iF3 = (int) oe5Var.f("support_prompt_min_actions");
            int iF4 = (int) oe5Var.f("support_prompt_cooldown_days");
            List listH = h4dVar.h(oe5Var.g("support_prompt_trigger_events"));
            fji.q.getClass();
            igg iggVar2 = new igg(zD, iF, iF2, iF3, iF4, evg.b(listH));
            jggVar.v = fjiVar;
            jggVar.w = iggVar2;
            jggVar.A = 1;
            objV = bf3.v(this.b.b, jggVar);
            if (objV != jc3Var) {
                fjiVar2 = fjiVar;
                iggVar = iggVar2;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            iggVar = jggVar.w;
            fjiVar2 = jggVar.v;
            d26.N(objV);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rq4Var = jggVar.x;
            iggVar = jggVar.w;
            fjiVar3 = jggVar.v;
            d26.N(objV);
        }
        if (((Boolean) objV).booleanValue()) {
            vc7 vc7Var = ef8.b;
            return Boolean.FALSE;
        }
        if (!iggVar.f.contains(fjiVar3)) {
            vc7 vc7Var2 = ef8.b;
            Objects.toString(fjiVar3);
            return Boolean.FALSE;
        }
        j = rq4Var.a;
        j2 = rq4Var.f;
        if (j == 0) {
            vc7 vc7Var3 = ef8.b;
            z = false;
        } else {
            gu3 gu3Var = gu3.a;
            if ((gu3.A() - rq4Var.a) / 86400000 >= iggVar.b) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                vc7 vc7Var4 = ef8.b;
            }
        }
        if (!z) {
            return Boolean.FALSE;
        }
        if (rq4Var.b < iggVar.c) {
            vc7 vc7Var5 = ef8.b;
            return Boolean.FALSE;
        }
        if (rq4Var.c < iggVar.d) {
            vc7 vc7Var6 = ef8.b;
            return Boolean.FALSE;
        }
        if (j2 != 0) {
            gu3 gu3Var2 = gu3.a;
            z2 = (gu3.A() - j2) / 86400000 >= ((long) iggVar.e);
            if (!z2) {
                vc7 vc7Var7 = ef8.b;
            }
        }
        if (!z2) {
            return Boolean.FALSE;
        }
        vc7 vc7Var8 = ef8.b;
        Objects.toString(fjiVar3);
        return Boolean.TRUE;
        rq4 rq4Var2 = (rq4) objV;
        if (!iggVar.a) {
            vc7 vc7Var9 = ef8.b;
            return Boolean.FALSE;
        }
        xrb xrbVar = this.c.b;
        jggVar.v = fjiVar2;
        jggVar.w = iggVar;
        jggVar.x = rq4Var2;
        jggVar.A = 2;
        Object objV2 = bf3.v(xrbVar, jggVar);
        if (objV2 != jc3Var) {
            objV = objV2;
            rq4Var = rq4Var2;
            fjiVar3 = fjiVar2;
            if (((Boolean) objV).booleanValue()) {
                vc7 vc7Var10 = ef8.b;
                return Boolean.FALSE;
            }
            if (!iggVar.f.contains(fjiVar3)) {
                vc7 vc7Var11 = ef8.b;
                Objects.toString(fjiVar3);
                return Boolean.FALSE;
            }
            j = rq4Var.a;
            j2 = rq4Var.f;
            if (j == 0) {
                vc7 vc7Var12 = ef8.b;
                z = false;
            } else {
                gu3 gu3Var3 = gu3.a;
                if ((gu3.A() - rq4Var.a) / 86400000 >= iggVar.b) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    vc7 vc7Var13 = ef8.b;
                }
            }
            if (!z) {
                return Boolean.FALSE;
            }
            if (rq4Var.b < iggVar.c) {
                vc7 vc7Var14 = ef8.b;
                return Boolean.FALSE;
            }
            if (rq4Var.c < iggVar.d) {
                vc7 vc7Var15 = ef8.b;
                return Boolean.FALSE;
            }
            if (j2 != 0) {
                gu3 gu3Var4 = gu3.a;
                if ((gu3.A() - j2) / 86400000 >= ((long) iggVar.e)) {
                }
                if (!z2) {
                    vc7 vc7Var16 = ef8.b;
                }
            }
            if (!z2) {
                return Boolean.FALSE;
            }
            vc7 vc7Var17 = ef8.b;
            Objects.toString(fjiVar3);
            return Boolean.TRUE;
        }
        return jc3Var;
    }
}
