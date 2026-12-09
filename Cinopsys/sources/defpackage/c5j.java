package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c5j extends ojg implements vt5 {
    public final /* synthetic */ w6j A;
    public final /* synthetic */ String B;
    public final /* synthetic */ int C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c5j(byte b, int i, ja3 ja3Var, w6j w6jVar, String str) {
        super(3, ja3Var);
        this.w = b;
        this.A = w6jVar;
        this.B = str;
        this.C = i;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                c5j c5jVar = new c5j((byte) 0, this.C, ja3Var, this.A, this.B);
                c5jVar.y = sg5Var;
                c5jVar.z = obj2;
                return c5jVar.x(woiVar);
            case 1:
                c5j c5jVar2 = new c5j((byte) 1, this.C, ja3Var, this.A, this.B);
                c5jVar2.y = sg5Var;
                c5jVar2.z = obj2;
                return c5jVar2.x(woiVar);
            case 2:
                c5j c5jVar3 = new c5j((byte) 2, this.C, ja3Var, this.A, this.B);
                c5jVar3.y = sg5Var;
                c5jVar3.z = obj2;
                return c5jVar3.x(woiVar);
            default:
                c5j c5jVar4 = new c5j((byte) 3, this.C, ja3Var, this.A, this.B);
                c5jVar4.y = sg5Var;
                c5jVar4.z = obj2;
                return c5jVar4.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = this.C;
        String str = this.B;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        w6j w6jVar = this.A;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wu4 wu4Var = w6jVar.e;
                wu4Var.getClass();
                str.getClass();
                p28 p28Var = new p28(jn4.D(wu4Var.a, new String[]{"episodes"}, new c7(str, i, ja3Var, (byte) 17)), (byte) 17);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, p28Var, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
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
                wu4 wu4Var2 = w6jVar.e;
                wu4Var2.getClass();
                str.getClass();
                p28 p28Var2 = new p28(jn4.D(wu4Var2.a, new String[]{"episodes"}, new c7(str, i, ja3Var, (byte) 18)), (byte) 18);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, p28Var2, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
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
                wu4 wu4Var3 = w6jVar.e;
                wu4Var3.getClass();
                str.getClass();
                p28 p28Var3 = new p28(jn4.D(wu4Var3.a, new String[]{"episodes"}, new c7(str, i, ja3Var, (byte) 15)), (byte) 19);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, p28Var3, this) == jc3Var ? jc3Var : woiVar;
            default:
                wu4 wu4Var4 = w6jVar.e;
                sg5 sg5Var4 = this.y;
                Object obj5 = this.z;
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
                gu3 gu3Var = gu3.a;
                String strB = gu3.B();
                wu4Var4.getClass();
                String str2 = this.B;
                str2.getClass();
                int i2 = this.C;
                ja3 ja3Var2 = null;
                c83 c83VarD = jn4.D(wu4Var4.a, new String[]{"episodes"}, new b7(strB, str2, i2, ja3Var2, (byte) 18));
                wu4Var4.getClass();
                c83 c83VarD2 = jn4.D(wu4Var4.a, new String[]{"episodes"}, new b7(i2, null, str2, strB));
                wu4Var4.getClass();
                ph5 ph5VarP = bv3.p(c83VarD, c83VarD2, jn4.D(wu4Var4.a, new String[]{"episodes"}, new c7(str2, i2, ja3Var2, (byte) 14)), new p5j(i2, null));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, ph5VarP, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
