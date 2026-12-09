package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ac9 extends ojg implements vt5 {
    public final /* synthetic */ cd9 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ List y;
    public /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac9(cd9 cd9Var, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = cd9Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        cd9 cd9Var = this.A;
        List list = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                ac9 ac9Var = new ac9(cd9Var, ja3Var, (byte) 0);
                ac9Var.y = list;
                ac9Var.z = iIntValue;
                return ac9Var.x(woiVar);
            default:
                ac9 ac9Var2 = new ac9(cd9Var, ja3Var, (byte) 1);
                ac9Var2.y = list;
                ac9Var2.z = iIntValue;
                return ac9Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                List list = this.y;
                int i = this.z;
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
                cd9 cd9Var = this.A;
                yb9 yb9Var = new yb9(cd9Var, ja3Var, b2);
                il8 il8Var = new il8((byte) 21);
                this.y = null;
                this.z = i;
                this.x = true;
                Object objD = cd9Var.d(list, i, yb9Var, il8Var, "movie", this);
                return objD == jc3Var ? jc3Var : objD;
            default:
                List list2 = this.y;
                int i2 = this.z;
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
                cd9 cd9Var2 = this.A;
                yb9 yb9Var2 = new yb9(cd9Var2, ja3Var, (byte) 2);
                il8 il8Var2 = new il8((byte) 29);
                this.y = null;
                this.z = i2;
                this.x = true;
                Object objD2 = cd9Var2.d(list2, i2, yb9Var2, il8Var2, "show", this);
                return objD2 == jc3Var ? jc3Var : objD2;
        }
    }
}
