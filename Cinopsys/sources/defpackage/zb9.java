package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zb9 extends ojg implements wt5 {
    public /* synthetic */ String A;
    public final /* synthetic */ cd9 B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ int y;
    public /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb9(cd9 cd9Var, ja3 ja3Var, byte b) {
        super(4, ja3Var);
        this.w = b;
        this.B = cd9Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        cd9 cd9Var = this.B;
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        String str2 = (String) obj3;
        ja3 ja3Var = (ja3) obj4;
        switch (b) {
            case 0:
                zb9 zb9Var = new zb9(cd9Var, ja3Var, (byte) 0);
                zb9Var.y = iIntValue;
                zb9Var.z = str;
                zb9Var.A = str2;
                return zb9Var.x(woiVar);
            case 1:
                zb9 zb9Var2 = new zb9(cd9Var, ja3Var, (byte) 1);
                zb9Var2.y = iIntValue;
                zb9Var2.z = str;
                zb9Var2.A = str2;
                return zb9Var2.x(woiVar);
            default:
                zb9 zb9Var3 = new zb9(cd9Var, ja3Var, (byte) 2);
                zb9Var3.y = iIntValue;
                zb9Var3.z = str;
                zb9Var3.A = str2;
                return zb9Var3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        cd9 cd9Var = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                int i = this.y;
                String str = this.z;
                String str2 = this.A;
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
                zmh zmhVar = cd9Var.e;
                this.z = null;
                this.A = null;
                this.y = i;
                this.x = true;
                Object objD = zmhVar.d(i, this, str, str2);
                return objD == jc3Var ? jc3Var : objD;
            case 1:
                int i2 = this.y;
                String str3 = this.z;
                String str4 = this.A;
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
                zmh zmhVar2 = cd9Var.e;
                this.z = null;
                this.A = null;
                this.y = i2;
                this.x = true;
                Object objJ = zmhVar2.j(i2, this, str3, str4);
                return objJ == jc3Var ? jc3Var : objJ;
            default:
                int i3 = this.y;
                String str5 = this.z;
                String str6 = this.A;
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
                zmh zmhVar3 = cd9Var.e;
                this.z = null;
                this.A = null;
                this.y = i3;
                this.x = true;
                Object objD2 = zmhVar3.d(i3, this, str5, str6);
                return objD2 == jc3Var ? jc3Var : objD2;
        }
    }
}
