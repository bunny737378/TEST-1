package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cx8 extends ojg implements gt5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ long B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 1;
    public byte x;
    public final /* synthetic */ xx8 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx8(xx8 xx8Var, nv9 nv9Var, int i, Integer num, String str, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = xx8Var;
        this.C = nv9Var;
        this.z = i;
        this.A = num;
        this.D = str;
        this.B = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((cx8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.D;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                long j = this.B;
                return new cx8(this.y, (nv9) obj2, this.z, this.A, (String) obj, j, ja3Var);
            default:
                Integer num = this.A;
                long j2 = this.B;
                return new cx8(this.y, (n0a) obj2, (z69) obj, this.z, num, j2, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objD;
        String str;
        Integer num;
        Object objD2;
        byte b = this.w;
        Integer num2 = this.A;
        int i = this.z;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.D;
        xx8 xx8Var = this.y;
        Object obj3 = this.C;
        String string = null;
        switch (b) {
            case 0:
                nv9 nv9Var = (nv9) obj3;
                byte b2 = this.x;
                if (b2 != 0) {
                    if (b2 == 1) {
                        d26.N(obj);
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objD = obj;
                    }
                    s06.k(((Number) objD).intValue());
                    return Boolean.TRUE;
                }
                d26.N(obj);
                mv9 mv9Var = xx8Var.i;
                String str2 = nv9Var.a;
                Integer num3 = new Integer(i);
                String strS = gk7.s(nv9Var);
                if (strS == null || xcg.X0(strS)) {
                    strS = null;
                }
                ea8 ea8Var = nv9Var.j;
                string = ea8Var != null ? ea8Var.toString() : null;
                String str3 = (String) obj2;
                this.x = (byte) 1;
                if (mv9Var.E(str2, num3, strS, this.A, null, string, str3, this.B, this) == jc3Var) {
                    return jc3Var;
                }
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    w1j w1jVar = xx8Var.l;
                    String str4 = nv9Var.a;
                    this.x = (byte) 2;
                    objD = w1jVar.D(iIntValue, this, str4);
                    if (objD == jc3Var) {
                        return jc3Var;
                    }
                    s06.k(((Number) objD).intValue());
                }
                return Boolean.TRUE;
            default:
                n0a n0aVar = (n0a) obj3;
                z69 z69Var = (z69) obj2;
                zs8 zs8Var = z69Var.g;
                byte b3 = this.x;
                if (b3 != 0) {
                    if (b3 == 1) {
                        d26.N(obj);
                    } else {
                        if (b3 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objD2 = obj;
                    }
                    s06.k(((Number) objD2).intValue());
                    return Boolean.TRUE;
                }
                d26.N(obj);
                mv9 mv9Var2 = xx8Var.i;
                String str5 = n0aVar.b;
                Integer num4 = new Integer((zs8Var == null || (num = zs8Var.b) == null) ? i : num.intValue());
                if (zs8Var == null || (str = zs8Var.a) == null || xcg.X0(str)) {
                    str = null;
                }
                String str6 = z69Var.e;
                if (str6 == null || xcg.X0(str6)) {
                    str6 = null;
                }
                String str7 = z69Var.a;
                if (str7 != null && !xcg.X0(str7)) {
                    string = str7;
                }
                this.x = (byte) 1;
                if (mv9Var2.E(str5, num4, str, this.A, null, str6, string, this.B, this) == jc3Var) {
                    return jc3Var;
                }
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    w1j w1jVar2 = xx8Var.l;
                    String str8 = n0aVar.b;
                    this.x = (byte) 2;
                    objD2 = w1jVar2.D(iIntValue2, this, str8);
                    if (objD2 == jc3Var) {
                        return jc3Var;
                    }
                    s06.k(((Number) objD2).intValue());
                }
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx8(xx8 xx8Var, n0a n0aVar, z69 z69Var, int i, Integer num, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = xx8Var;
        this.C = n0aVar;
        this.D = z69Var;
        this.z = i;
        this.A = num;
        this.B = j;
    }
}
