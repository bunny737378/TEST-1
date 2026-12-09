package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nbg extends pzi {
    public final jwb b;
    public final wv0 c;
    public cbg d;
    public final n5g e;
    public final oyc f;

    public nbg(ibg ibgVar, ock ockVar, jwb jwbVar, wv0 wv0Var) {
        this.b = jwbVar;
        this.c = wv0Var;
        n5g n5gVarA = o5g.a(null);
        this.e = n5gVarA;
        this.f = rn3.W(new c83(new my0(new c83(ibgVar.a(), ockVar.a(), new p18(), (byte) 1), this, (byte) 26), n5gVarA, new b9((byte) 11), (byte) 1), e9e.r(this), new a5g(5000L), new jbg());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(int i, la3 la3Var) {
        kbg kbgVar;
        String strName;
        cbg cbgVar;
        String str;
        Integer num;
        String str2;
        cbg cbgVar2;
        Integer num2;
        int iB;
        if (la3Var instanceof kbg) {
            kbgVar = (kbg) la3Var;
            int i2 = kbgVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kbgVar.B = i2 - Integer.MIN_VALUE;
            } else {
                kbgVar = new kbg(this, la3Var);
            }
        } else {
            kbgVar = new kbg(this, la3Var);
        }
        Object obj = kbgVar.z;
        int i3 = kbgVar.B;
        jwb jwbVar = this.b;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            strName = this.c.name();
            cbgVar = this.d;
            if (cbgVar != null) {
                k3b k3bVarA = cbgVar.a(i);
                cbgVar2 = (cbg) k3bVarA.q;
                num2 = (Integer) k3bVarA.t;
                this.d = cbgVar2;
                if (!e77.i(cbgVar2, cbgVar)) {
                    iB = cbgVar2.b();
                    kbgVar.w = null;
                    kbgVar.x = null;
                    kbgVar.y = num2;
                    kbgVar.v = i;
                    kbgVar.B = 3;
                    if (jwbVar.h(i, iB, kbgVar, strName) == jc3Var) {
                    }
                }
                return num2;
            }
            kbgVar.w = strName;
            kbgVar.v = i;
            kbgVar.B = 1;
            Object objK = jwbVar.k(strName, kbgVar);
            if (objK != jc3Var) {
                str = strName;
                obj = objK;
            }
            return jc3Var;
        }
        if (i3 == 1) {
            i = kbgVar.v;
            str = kbgVar.w;
            d26.N(obj);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Integer num3 = kbgVar.y;
                d26.N(obj);
                return num3;
            }
            i = kbgVar.v;
            num = kbgVar.x;
            str2 = kbgVar.w;
            d26.N(obj);
        }
        cbg cbgVar3 = new cbg(((Number) obj).intValue(), num);
        strName = str2;
        cbgVar = cbgVar3;
        k3b k3bVarA2 = cbgVar.a(i);
        cbgVar2 = (cbg) k3bVarA2.q;
        num2 = (Integer) k3bVarA2.t;
        this.d = cbgVar2;
        if (!e77.i(cbgVar2, cbgVar)) {
            iB = cbgVar2.b();
            kbgVar.w = null;
            kbgVar.x = null;
            kbgVar.y = num2;
            kbgVar.v = i;
            kbgVar.B = 3;
            if (jwbVar.h(i, iB, kbgVar, strName) == jc3Var) {
                return jc3Var;
            }
        }
        return num2;
        Integer num4 = (Integer) obj;
        kbgVar.w = str;
        kbgVar.x = num4;
        kbgVar.v = i;
        kbgVar.B = 2;
        Object objJ = jwbVar.j(str, kbgVar);
        if (objJ != jc3Var) {
            String str3 = str;
            num = num4;
            obj = objJ;
            str2 = str3;
            cbg cbgVar4 = new cbg(((Number) obj).intValue(), num);
            strName = str2;
            cbgVar = cbgVar4;
            k3b k3bVarA3 = cbgVar.a(i);
            cbgVar2 = (cbg) k3bVarA3.q;
            num2 = (Integer) k3bVarA3.t;
            this.d = cbgVar2;
            if (!e77.i(cbgVar2, cbgVar)) {
                iB = cbgVar2.b();
                kbgVar.w = null;
                kbgVar.x = null;
                kbgVar.y = num2;
                kbgVar.v = i;
                kbgVar.B = 3;
                if (jwbVar.h(i, iB, kbgVar, strName) == jc3Var) {
                }
            }
            return num2;
        }
        return jc3Var;
    }
}
