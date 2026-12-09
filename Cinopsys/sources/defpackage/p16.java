package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class p16 {
    public static final zk4 a = new zk4(new my5(1), 0);

    public static final void a(o16 o16Var, r16 r16Var, c26 c26Var) {
        o16 o16Var2;
        n16 n16Var = o16.f;
        if (e77.i(o16Var, n16Var)) {
            return;
        }
        if (o16Var instanceof wy4) {
            ((wy4) o16Var).q.j(new q16(r16Var));
            return;
        }
        if (!(o16Var instanceof bq1)) {
            if (!(o16Var instanceof qo2)) {
                qp3.c();
                return;
            }
            c26Var.getClass();
            ArrayList arrayList = ((qo2) o16Var).q;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a((o16) obj, r16Var, c26Var);
            }
            return;
        }
        c26Var.getClass();
        int iOrdinal = ((bq1) o16Var).ordinal();
        c26 c26Var2 = c26.t;
        if (iOrdinal == 0) {
            n16Var.getClass();
            o16Var2 = c26Var == c26Var2 ? n16.u : n16.t;
        } else if (iOrdinal != 1) {
            qp3.c();
            return;
        } else {
            n16Var.getClass();
            o16Var2 = c26Var == c26Var2 ? n16.x : n16.w;
        }
        a(o16Var2, r16Var, c26Var);
    }

    public static final r16 b(o16 o16Var, o16 o16Var2, c26 c26Var) {
        o16Var.getClass();
        o16Var2.getClass();
        c26Var.getClass();
        jhd jhdVar = ky5.d;
        tz5 tz5Var = tz5.i;
        long j = ky5.b;
        float f = ky5.c;
        rg1 rg1Var = xe8.y;
        hjg hjgVar = ky5.e;
        wa2 wa2Var = ky5.f;
        x3g x3gVar = ky5.a;
        jhdVar.getClass();
        tz5Var.getClass();
        hjgVar.getClass();
        wa2Var.getClass();
        x3gVar.getClass();
        r16 r16Var = new r16();
        r16Var.a = jhdVar;
        r16Var.b = tz5Var;
        r16Var.c = 0.48f;
        r16Var.d = j;
        r16Var.e = 0.15f;
        r16Var.f = 0L;
        r16Var.g = 0L;
        r16Var.h = f;
        r16Var.i = rg1Var;
        r16Var.j = 0.0f;
        r16Var.k = hjgVar;
        r16Var.l = wa2Var;
        r16Var.m = 1.0f;
        r16Var.n = 0.0f;
        r16Var.o = 0.55f;
        r16Var.p = 1.5f;
        r16Var.q = 0.15f;
        r16Var.r = 24.0f;
        r16Var.s = 3.0f;
        r16Var.t = null;
        r16Var.u = 0.7f;
        r16Var.v = x3gVar;
        o16.f.getClass();
        a(n16.v, r16Var, c26Var);
        a(o16Var, r16Var, c26Var);
        a(o16Var2, r16Var, c26Var);
        return r16Var;
    }
}
