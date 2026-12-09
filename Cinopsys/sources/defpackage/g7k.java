package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g7k {
    public final w6j a;

    public g7k(w6j w6jVar) {
        w6jVar.getClass();
        this.a = w6jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(int i, int i2, la3 la3Var, String str) {
        e7k e7kVar;
        if (la3Var instanceof e7k) {
            e7kVar = (e7k) la3Var;
            int i3 = e7kVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                e7kVar.x = i3 - Integer.MIN_VALUE;
            } else {
                e7kVar = new e7k(this, la3Var);
            }
        } else {
            e7kVar = new e7k(this, la3Var);
        }
        Object obj = e7kVar.v;
        int i4 = e7kVar.x;
        if (i4 == 0) {
            d26.N(obj);
            gu3 gu3Var = gu3.a;
            String strB = gu3.B();
            e7kVar.x = 1;
            Object objA = w6j.a(this.a, str, i, i2, strB, null, null, null, null, null, null, null, null, null, null, null, null, null, k9.u, e7kVar, 1048560);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(String str, la3 la3Var) {
        f7k f7kVar;
        if (la3Var instanceof f7k) {
            f7kVar = (f7k) la3Var;
            int i = f7kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                f7kVar.x = i - Integer.MIN_VALUE;
            } else {
                f7kVar = new f7k(this, la3Var);
            }
        } else {
            f7kVar = new f7k(this, la3Var);
        }
        f7k f7kVar2 = f7kVar;
        Object obj = f7kVar2.v;
        int i2 = f7kVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            gu3 gu3Var = gu3.a;
            String strB = gu3.B();
            f7kVar2.x = 1;
            Object objB = w6j.b(this.a, str, strB, "", null, null, null, null, null, null, null, f7kVar2, 4080);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
