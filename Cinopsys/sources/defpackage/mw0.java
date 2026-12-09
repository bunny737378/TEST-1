package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mw0 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw0(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        sg5 sg5Var = (sg5) obj;
        Object[] objArr = (Object[]) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                mw0 mw0Var = new mw0(b2, ja3Var, (byte) 0);
                mw0Var.y = sg5Var;
                mw0Var.z = objArr;
                return mw0Var.x(woiVar);
            case 1:
                mw0 mw0Var2 = new mw0(b2, ja3Var, (byte) 1);
                mw0Var2.y = sg5Var;
                mw0Var2.z = objArr;
                return mw0Var2.x(woiVar);
            case 2:
                mw0 mw0Var3 = new mw0(b2, ja3Var, (byte) 2);
                mw0Var3.y = sg5Var;
                mw0Var3.z = objArr;
                return mw0Var3.x(woiVar);
            case 3:
                mw0 mw0Var4 = new mw0(b2, ja3Var, b2);
                mw0Var4.y = sg5Var;
                mw0Var4.z = objArr;
                return mw0Var4.x(woiVar);
            case 4:
                mw0 mw0Var5 = new mw0(b2, ja3Var, (byte) 4);
                mw0Var5.y = sg5Var;
                mw0Var5.z = objArr;
                return mw0Var5.x(woiVar);
            default:
                mw0 mw0Var6 = new mw0(b2, ja3Var, (byte) 5);
                mw0Var6.y = sg5Var;
                mw0Var6.z = objArr;
                return mw0Var6.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Boolean boolValueOf;
        m63 m63Var;
        byte b = this.w;
        boolean z = false;
        int i = 0;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        m63 m63Var2 = null;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object[] objArr = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                v2 v2VarK0 = ayc.k0(ze0.e1((hw0[]) objArr));
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var.m(v2VarK0, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
                Object[] objArr2 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Boolean[] boolArr = (Boolean[]) objArr2;
                sb1 sb1Var = new sb1(boolArr[0].booleanValue(), boolArr[1].booleanValue(), boolArr[2].booleanValue(), boolArr[3].booleanValue(), boolArr[4].booleanValue(), boolArr[5].booleanValue(), boolArr[6].booleanValue(), boolArr[7].booleanValue());
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var2.m(sb1Var, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var3 = this.y;
                Object[] objArr3 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Boolean[] boolArr2 = (Boolean[]) objArr3;
                vj6 vj6Var = new vj6(boolArr2[0].booleanValue(), boolArr2[1].booleanValue(), boolArr2[2].booleanValue(), boolArr2[3].booleanValue(), boolArr2[4].booleanValue(), boolArr2[5].booleanValue(), boolArr2[6].booleanValue(), boolArr2[7].booleanValue(), boolArr2[8].booleanValue(), boolArr2[9].booleanValue(), boolArr2[10].booleanValue());
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var3.m(vj6Var, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                sg5 sg5Var4 = this.y;
                Object[] objArr4 = this.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Boolean[] boolArr3 = (Boolean[]) objArr4;
                mhe mheVar = new mhe(boolArr3[0].booleanValue(), boolArr3[1].booleanValue(), boolArr3[2].booleanValue(), boolArr3[3].booleanValue(), boolArr3[4].booleanValue(), boolArr3[5].booleanValue(), boolArr3[6].booleanValue(), boolArr3[7].booleanValue(), boolArr3[8].booleanValue(), boolArr3[9].booleanValue(), boolArr3[10].booleanValue());
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var4.m(mheVar, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                sg5 sg5Var5 = this.y;
                Object[] objArr5 = this.z;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                for (Boolean bool : (Boolean[]) objArr5) {
                    if (bool.booleanValue()) {
                        z = true;
                        boolValueOf = Boolean.valueOf(z);
                        this.y = null;
                        this.z = null;
                        this.x = true;
                        if (sg5Var5.m(boolValueOf, this) == jc3Var) {
                            return jc3Var;
                        }
                        return woiVar;
                    }
                }
                boolValueOf = Boolean.valueOf(z);
                this.y = null;
                this.z = null;
                this.x = true;
                if (sg5Var5.m(boolValueOf, this) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            default:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sg5 sg5Var6 = this.y;
                m63[] m63VarArr = (m63[]) this.z;
                int length = m63VarArr.length;
                while (true) {
                    m63Var = k63.a;
                    if (i < length) {
                        m63 m63Var3 = m63VarArr[i];
                        if (e77.i(m63Var3, m63Var)) {
                            i++;
                        } else {
                            m63Var2 = m63Var3;
                        }
                    }
                }
                if (m63Var2 != null) {
                    m63Var = m63Var2;
                }
                this.x = true;
                return sg5Var6.m(m63Var, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
