package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class v12 extends pzi {
    public final i12 b;
    public final zmh c;
    public final hg7 d;
    public final n5g e;
    public final oyc f;

    public v12(i12 i12Var, a6a a6aVar, zmh zmhVar, hg7 hg7Var) {
        Object value;
        Object value2;
        Object value3;
        this.b = i12Var;
        this.c = zmhVar;
        this.d = hg7Var;
        n5g n5gVarA = o5g.a(new q12("", dvf.t, "", false, false, false));
        this.e = n5gVarA;
        this.f = rn3.s(n5gVarA);
        do {
            value = n5gVarA.getValue();
        } while (!n5gVarA.i(value, q12.a((q12) value, this.b.a, null, null, false, false, false, 62)));
        iji ijiVar = a6aVar.g;
        a6aVar.g = null;
        if (ijiVar != null) {
            n5g n5gVar = this.e;
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, q12.a((q12) value3, null, ayc.k0(r12.c((List) ijiVar.q, (List) ijiVar.t, (List) ijiVar.u)), null, false, false, false, 61)));
            return;
        }
        i12 i12Var2 = this.b;
        Integer num = i12Var2.b;
        if (num == null || i12Var2.c == null) {
            n5g n5gVar2 = this.e;
            do {
                value2 = n5gVar2.getValue();
            } while (!n5gVar2.i(value2, q12.a((q12) value2, null, null, null, false, true, false, 47)));
        } else {
            int iIntValue = num.intValue();
            i53.A(e9e.r(this), null, null, new bm1(this, this.b.c, iIntValue, (ja3) null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e(int i, la3 la3Var, String str) {
        u12 u12Var;
        zfh zfhVar;
        if (la3Var instanceof u12) {
            u12Var = (u12) la3Var;
            int i2 = u12Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u12Var.x = i2 - Integer.MIN_VALUE;
            } else {
                u12Var = new u12(this, la3Var);
            }
        } else {
            u12Var = new u12(this, la3Var);
        }
        Object objC = u12Var.v;
        int i3 = u12Var.x;
        if (i3 == 0) {
            d26.N(objC);
            u12Var.x = 1;
            objC = this.c.c(i, u12Var, str);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        if (!((pbd) objC).a()) {
            objC = null;
        }
        pbd pbdVar = (pbd) objC;
        if (pbdVar == null || (zfhVar = (zfh) pbdVar.d) == null) {
            return null;
        }
        return r12.c(zfhVar.a, zfhVar.b, zfhVar.c);
    }

    public final void f(f12 f12Var) {
        Object value;
        q12 q12Var;
        boolean z;
        Object value2;
        boolean z2 = f12Var instanceof e12;
        n5g n5gVar = this.e;
        if (z2) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, q12.a((q12) value2, null, null, ((e12) f12Var).a, false, false, false, 59)));
        } else {
            if (!f12Var.equals(d12.a)) {
                qp3.c();
                return;
            }
            do {
                value = n5gVar.getValue();
                q12Var = (q12) value;
                z = q12Var.f;
            } while (!n5gVar.i(value, q12.a(q12Var, null, null, z ? "" : q12Var.c, false, false, !z, 27)));
        }
    }
}
