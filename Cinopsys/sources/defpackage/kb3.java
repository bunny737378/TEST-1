package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kb3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lb3 t;

    public /* synthetic */ kb3(lb3 lb3Var, l8e l8eVar) {
        this.q = (byte) 3;
        this.t = lb3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        boolean z = false;
        lb3 lb3Var = this.t;
        switch (b) {
            case 0:
                f4b f4bVar = lb3Var.K.t;
                Boolean bool = Boolean.TRUE;
                f4bVar.setValue(bool);
                lb3Var.K.s.setValue(bool);
                eq7 eq7Var = lb3Var.K;
                CharSequence charSequenceC = ((yu) ((dc5) obj)).c();
                charSequenceC.getClass();
                lb3.w1(eq7Var, (String) charSequenceC, lb3Var.L);
                return bool;
            case 1:
                List list = (List) obj;
                if (lb3Var.K.e() != null) {
                    v4h v4hVarE = lb3Var.K.e();
                    v4hVarE.getClass();
                    list.add(v4hVarE.a);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                lb3.w1(lb3Var.K, ((b40) obj).t, lb3Var.L);
                return Boolean.TRUE;
            default:
                b40 b40Var = (b40) obj;
                if (lb3Var.L) {
                    m4h m4hVar = lb3Var.K.e;
                    if (m4hVar != null) {
                        List listO = bn1.O(new hd5(), new dv2(b40Var, 1));
                        eq7 eq7Var2 = lb3Var.K;
                        oj8 oj8Var = eq7Var2.d;
                        ya3 ya3Var = eq7Var2.v;
                        c4h c4hVarE0 = oj8Var.e0(listO);
                        m4hVar.a(null, c4hVarE0);
                        ya3Var.j(c4hVarE0);
                    } else {
                        c4h c4hVar = lb3Var.J;
                        String str = c4hVar.a.t;
                        long j = c4hVar.b;
                        int i = h5h.c;
                        String string = xcg.i1(str, (int) (j >> 32), (int) (j & 4294967295L), b40Var).toString();
                        int length = b40Var.t.length() + ((int) (lb3Var.J.b >> 32));
                        lb3Var.K.v.j(new c4h(4, ual.c(length, length), string));
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ kb3(lb3 lb3Var, byte b) {
        this.q = b;
        this.t = lb3Var;
    }
}
