package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yb9 extends ojg implements vt5 {
    public final /* synthetic */ cd9 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ String y;
    public /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb9(cd9 cd9Var, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = cd9Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        cd9 cd9Var = this.A;
        String str = (String) obj;
        String str2 = (String) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                yb9 yb9Var = new yb9(cd9Var, ja3Var, (byte) 0);
                yb9Var.y = str;
                yb9Var.z = str2;
                return yb9Var.x(woiVar);
            case 1:
                yb9 yb9Var2 = new yb9(cd9Var, ja3Var, (byte) 1);
                yb9Var2.y = str;
                yb9Var2.z = str2;
                return yb9Var2.x(woiVar);
            case 2:
                yb9 yb9Var3 = new yb9(cd9Var, ja3Var, (byte) 2);
                yb9Var3.y = str;
                yb9Var3.z = str2;
                return yb9Var3.x(woiVar);
            default:
                yb9 yb9Var4 = new yb9(cd9Var, ja3Var, (byte) 3);
                yb9Var4.y = str;
                yb9Var4.z = str2;
                return yb9Var4.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        cd9 cd9Var = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                String str = this.y;
                String str2 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar = cd9Var.f;
                this.y = null;
                this.z = null;
                this.x = true;
                Object objE = ydiVar.e(str, str2, this);
                return objE == jc3Var ? jc3Var : objE;
            case 1:
                String str3 = this.y;
                String str4 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar2 = cd9Var.f;
                this.y = null;
                this.z = null;
                this.x = true;
                Object objE2 = ydiVar2.e(str3, str4, this);
                return objE2 == jc3Var ? jc3Var : objE2;
            case 2:
                String str5 = this.y;
                String str6 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar3 = cd9Var.f;
                this.y = null;
                this.z = null;
                this.x = true;
                Object objG = ydiVar3.g(str5, str6, this);
                return objG == jc3Var ? jc3Var : objG;
            default:
                String str7 = this.y;
                String str8 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar4 = cd9Var.f;
                this.y = null;
                this.z = null;
                this.x = true;
                Object objG2 = ydiVar4.g(str7, str8, this);
                return objG2 == jc3Var ? jc3Var : objG2;
        }
    }
}
